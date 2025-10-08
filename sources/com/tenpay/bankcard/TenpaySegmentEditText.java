package com.tenpay.bankcard;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.b;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TenpayUtil;
import com.tenpay.ndk.Encrypt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class TenpaySegmentEditText extends LinearLayout {
    private static String mTimeStamp;
    private final int BG_LINE_COLOR;
    private final int BG_LINE_HEIGHT;
    private final int BG_LINE_SIZE;
    private final String TAG;
    private Context mContext;
    private List<EditText> mEditArray;
    EditState mEditState;
    private MyKeyboardWindow mKeyboard;
    private boolean mNoFocus;
    private View.OnClickListener mOnClickListener;
    private Paint mPaintBg;
    private Paint mPaintSplit;

    /* renamed from: com.tenpay.bankcard.TenpaySegmentEditText$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ EditText val$edit;

        public AnonymousClass1(EditText editText) {
            editText = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TenpaySegmentEditText.this.mOnClickListener != null) {
                TenpaySegmentEditText.this.mOnClickListener.onClick(view);
            }
            if (TenpaySegmentEditText.this.mNoFocus) {
                TenpaySegmentEditText.this.setFocusable(true);
                editText.requestFocus();
                TenpaySegmentEditText.this.mNoFocus = false;
            }
        }
    }

    /* renamed from: com.tenpay.bankcard.TenpaySegmentEditText$2 */
    public class AnonymousClass2 implements View.OnFocusChangeListener {
        final /* synthetic */ EditText val$edit;

        public AnonymousClass2(EditText editText) {
            editText = editText;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            LogUtil.d("MyTag", "edit onFocusChange hasFocus=" + z16);
            if (z16) {
                if (TenpaySegmentEditText.this.mOnClickListener != null) {
                    TenpaySegmentEditText.this.mOnClickListener.onClick(view);
                }
                if (TenpaySegmentEditText.this.mKeyboard != null) {
                    LogUtil.d("MyTag", "keyboard is not null");
                    TenpaySegmentEditText.this.mKeyboard.setXMode(0);
                    TenpaySegmentEditText.this.mKeyboard.setInputEditText(editText);
                }
            }
        }
    }

    public enum EditState {
        DEFAULT,
        BANKCARD,
        BANKCARD_WITH_TAILNUM
    }

    public TenpaySegmentEditText(Context context) {
        this(context, null);
        this.mContext = context;
        init();
    }

    private void drawBackgroundLine(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f16 = height - 4;
        canvas.drawRect(0.0f, f16, width, height, this.mPaintBg);
        float f17 = f16 - 9.0f;
        int size = this.mEditArray.size();
        canvas.drawRect(0.0f, f17, 4.0f, f16, this.mPaintBg);
        int i16 = 0;
        float f18 = 0.0f;
        while (i16 < size) {
            int i17 = i16 == size + (-1) ? -4 : -2;
            float width2 = f18 + this.mEditArray.get(i16).getWidth() + i17;
            canvas.drawRect(width2, f17, width2 + 4.0f, f16, this.mPaintBg);
            f18 = width2 - i17;
            i16++;
        }
    }

    private String getInputText() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < this.mEditArray.size(); i16++) {
            stringBuffer.append(this.mEditArray.get(i16).getText().toString());
        }
        String string = stringBuffer.toString();
        if (string == null || string.length() == 0) {
            return null;
        }
        string.trim().replaceAll(" ", "");
        return string;
    }

    private void init() {
        setBackgroundColor(getResources().getColor(R.color.aaw));
        setOrientation(0);
        setIsBankcardFormat(true);
        Paint paint = new Paint();
        this.mPaintSplit = paint;
        paint.setStrokeWidth(0.0f);
        this.mPaintSplit.setColor(-7829368);
        Paint paint2 = new Paint();
        this.mPaintBg = paint2;
        paint2.setColor(-11615450);
        this.mPaintBg.setStyle(Paint.Style.FILL);
    }

    public static void setNoSystemInputOnEditText(EditText editText) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            try {
                Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
                method.setAccessible(true);
                method.invoke(editText, Boolean.FALSE);
            } catch (NoSuchMethodException unused) {
                Method method2 = EditText.class.getMethod("setSoftInputShownOnFocus", Boolean.TYPE);
                method2.setAccessible(true);
                method2.invoke(editText, Boolean.FALSE);
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            editText.setInputType(0);
        }
    }

    public static void setSalt(String str) {
        mTimeStamp = str;
    }

    public void ClearInput() {
    }

    public String get3DesEncrptData() {
        String inputText = getInputText();
        if (inputText == null || inputText.length() == 0) {
            return null;
        }
        Encrypt encrypt = new Encrypt();
        return encrypt.desedeEncode(inputText, encrypt.getRandomKey());
    }

    public String getEncryptDataWithHash(boolean z16) throws NoSuchAlgorithmException {
        String inputText = getInputText();
        if (inputText == null || inputText.length() == 0) {
            return null;
        }
        if (z16) {
            inputText = TenpayUtil.md5HexDigest(inputText);
        }
        Encrypt encrypt = new Encrypt();
        String str = mTimeStamp;
        if (str != null) {
            encrypt.setTimeStamp(str);
        }
        b.a().g();
        return encrypt.encryptPasswdWithRSA2048(inputText);
    }

    public int getInputLength() {
        String inputText = getInputText();
        if (inputText == null) {
            return 0;
        }
        return inputText.length();
    }

    public boolean isMatchPattern(String str) {
        if (str != null) {
            try {
                return Pattern.compile(str).matcher(getInputText()).matches();
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBackgroundLine(canvas);
    }

    @Override // android.view.View
    public void setFocusable(boolean z16) {
        LogUtil.d("MyTag", "setFocusable " + z16);
        for (int i16 = 0; i16 < this.mEditArray.size(); i16++) {
            EditText editText = this.mEditArray.get(i16);
            editText.setFocusable(z16);
            editText.setFocusableInTouchMode(z16);
        }
    }

    public void setIsBankcardFormat(boolean z16) {
        if (z16) {
            this.mEditState = EditState.BANKCARD;
        } else if (EditState.BANKCARD == this.mEditState) {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setKeyboard(MyKeyboardWindow myKeyboardWindow) {
        this.mKeyboard = myKeyboardWindow;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public void setText(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setText(str, null);
    }

    public void setText(String str, String str2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Encrypt encrypt = new Encrypt();
        if (x8.K0(str2)) {
            str2 = encrypt.getRandomKey();
        }
        String[] strArrSplit = encrypt.desedeDecode(str, str2).split("-");
        removeAllViews();
        this.mNoFocus = true;
        this.mEditArray.clear();
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            EditText editText = new EditText(this.mContext);
            editText.setText(strArrSplit[i16]);
            editText.setMaxLines(1);
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(strArrSplit[i16].length())});
            editText.setGravity(17);
            editText.setInputType(2);
            editText.setBackgroundColor(0);
            editText.setSelectAllOnFocus(true);
            editText.setOnClickListener(new View.OnClickListener() { // from class: com.tenpay.bankcard.TenpaySegmentEditText.1
                final /* synthetic */ EditText val$edit;

                public AnonymousClass1(EditText editText2) {
                    editText = editText2;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TenpaySegmentEditText.this.mOnClickListener != null) {
                        TenpaySegmentEditText.this.mOnClickListener.onClick(view);
                    }
                    if (TenpaySegmentEditText.this.mNoFocus) {
                        TenpaySegmentEditText.this.setFocusable(true);
                        editText.requestFocus();
                        TenpaySegmentEditText.this.mNoFocus = false;
                    }
                }
            });
            setNoSystemInputOnEditText(editText2);
            ((InputMethodManager) this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(editText2.getWindowToken(), 2);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tenpay.bankcard.TenpaySegmentEditText.2
                final /* synthetic */ EditText val$edit;

                public AnonymousClass2(EditText editText2) {
                    editText = editText2;
                }

                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z16) {
                    LogUtil.d("MyTag", "edit onFocusChange hasFocus=" + z16);
                    if (z16) {
                        if (TenpaySegmentEditText.this.mOnClickListener != null) {
                            TenpaySegmentEditText.this.mOnClickListener.onClick(view);
                        }
                        if (TenpaySegmentEditText.this.mKeyboard != null) {
                            LogUtil.d("MyTag", "keyboard is not null");
                            TenpaySegmentEditText.this.mKeyboard.setXMode(0);
                            TenpaySegmentEditText.this.mKeyboard.setInputEditText(editText);
                        }
                    }
                }
            });
            addView(editText2, new LinearLayout.LayoutParams(-2, -1, strArrSplit[i16].length()));
            this.mEditArray.add(editText2);
        }
        setFocusable(false);
    }

    public TenpaySegmentEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "MyTag";
        this.BG_LINE_COLOR = -11615450;
        this.BG_LINE_SIZE = 4;
        this.BG_LINE_HEIGHT = 9;
        this.mOnClickListener = null;
        this.mNoFocus = true;
        this.mEditState = EditState.DEFAULT;
        this.mContext = null;
        this.mEditArray = new ArrayList();
        this.mKeyboard = null;
        this.mContext = context;
        init();
    }

    private boolean isMatchPattern(String str, String str2) {
        if (str2 != null) {
            try {
                return Pattern.compile(str2).matcher(str).matches();
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
