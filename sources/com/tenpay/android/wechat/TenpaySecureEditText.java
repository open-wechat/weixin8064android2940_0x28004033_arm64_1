package com.tenpay.android.wechat;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tenpay.ndk.Encrypt;
import com.tenpay.ndk.FitNativeEvent;
import com.tenpay.ndk.FitScUtil;
import com.tenpay.ndk.HkWxCryptoUtil;
import com.tenpay.ndk.MessageDigestUtil;
import eo.h;
import is4.a;
import java.lang.reflect.Field;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.regex.Pattern;
import ql3.f;

/* loaded from: classes10.dex */
public final class TenpaySecureEditText extends EditText {
    public static final int AREA_ID_CARD_TYPE_HUIXIANG = 5;
    public static final int AREA_ID_CARD_TYPE_SHENFEN = 1;
    public static final int AREA_ID_CARD_TYPE_TAIBAO = 9;
    private static int PASSWD_BLACK_DOT_SIZE = 7;
    private static int PASSWD_LEFT_PADDING = -1500000;
    private static String mTimeStamp;
    private int BANK_CARD_LENGTH_LIMIT;
    private int CARD_TAIL_SPACE;
    private int CVV_4_PAYMENT_LENGTH;
    private int CVV_PAYMENT_LENGTH;
    private int PASSWD_LENGTH;
    private int VALID_THRU_LEN;
    private ArrayList<TextWatcher> mBackupListeners;
    private String mCardTailNum;
    private Drawable mClearBtnImg;
    private float mDensity;
    EditState mEditState;
    private char[] mFilterChar;
    private String mFixedHeaderText;
    private Paint mIDCardPaint;
    private ISecureEncrypt mIEncrypt;
    private boolean mIgnoreTextChange;
    private boolean mIsCardTailNumCanDisplay;
    private boolean mIsSelfSet;
    private boolean mIsUseOfKinda;
    private IKindaEditTextCallBackListener mKindaEditTextCallBackListener;
    private boolean mNewPwdStyle;
    private Paint mPaintBackground;
    private Paint mPasswdBgPaint;
    private IPasswdInputChangeListener mPasswdInputChangeListener;
    private OnPasswdInputListener mPasswdListener;
    private Paint mPasswdSeparedPaint;
    private Paint mTitlePaint;
    private I993EnvListener m_envCallBackListener;
    private boolean noUpdate;
    private byte[] randomKey;
    private byte[] realContent;
    private int realLength;
    private String regExFilterInput;

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$1 */
    public class AnonymousClass1 implements TextWatcher {
        public AnonymousClass1() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$2 */
    public class AnonymousClass2 implements View.OnFocusChangeListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            if (!z16) {
                TenpaySecureEditText tenpaySecureEditText = TenpaySecureEditText.this;
                tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], TenpaySecureEditText.this.getCompoundDrawables()[1], null, TenpaySecureEditText.this.getCompoundDrawables()[3]);
            } else {
                if (TenpaySecureEditText.this.getText().toString().equals("")) {
                    return;
                }
                EditState editState = EditState.PASSWORD;
                TenpaySecureEditText tenpaySecureEditText2 = TenpaySecureEditText.this;
                EditState editState2 = tenpaySecureEditText2.mEditState;
                if (editState == editState2 || EditState.CVV_PAYMENT == editState2 || EditState.CVV_4_PAYMENT == editState2) {
                    return;
                }
                tenpaySecureEditText2.setCompoundDrawables(tenpaySecureEditText2.getCompoundDrawables()[0], TenpaySecureEditText.this.getCompoundDrawables()[1], TenpaySecureEditText.this.mClearBtnImg, TenpaySecureEditText.this.getCompoundDrawables()[3]);
            }
        }
    }

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$3 */
    public class AnonymousClass3 implements View.OnTouchListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EditState editState = EditState.PASSWORD;
            TenpaySecureEditText tenpaySecureEditText = TenpaySecureEditText.this;
            EditState editState2 = tenpaySecureEditText.mEditState;
            if (editState != editState2 && EditState.CVV_PAYMENT != editState2 && EditState.CVV_4_PAYMENT != editState2) {
                if (motionEvent.getAction() == 1 && !tenpaySecureEditText.isFocused() && TenpaySecureEditText.this.mKindaEditTextCallBackListener != null) {
                    TenpaySecureEditText.this.mKindaEditTextCallBackListener.onCallBackKinda();
                }
                if (tenpaySecureEditText.getCompoundDrawables()[2] != null && motionEvent.getAction() == 1 && motionEvent.getX() > (tenpaySecureEditText.getWidth() - tenpaySecureEditText.getPaddingRight()) - TenpaySecureEditText.this.mClearBtnImg.getIntrinsicWidth()) {
                    tenpaySecureEditText.setText("");
                }
            }
            return false;
        }
    }

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$4 */
    public class AnonymousClass4 implements View.OnFocusChangeListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
        }
    }

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$5 */
    public class AnonymousClass5 implements View.OnTouchListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* renamed from: com.tenpay.android.wechat.TenpaySecureEditText$6 */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState;
        static final /* synthetic */ int[] $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EncryptMode;
        static final /* synthetic */ int[] $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$HKSoftEncryMode;

        static {
            int[] iArr = new int[HKSoftEncryMode.values().length];
            $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$HKSoftEncryMode = iArr;
            try {
                iArr[HKSoftEncryMode.HKSOFT_RSA2048_WITH_MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$HKSoftEncryMode[HKSoftEncryMode.HKSOFT_RSA2048_WITH_PBKDF2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EncryptMode.values().length];
            $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EncryptMode = iArr2;
            try {
                iArr2[EncryptMode.RSA1024_WITH_MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EncryptMode[EncryptMode.RSA2048_WITH_MD5.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EncryptMode[EncryptMode.SM2_WITH_MD5.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EncryptMode[EncryptMode.SM2_WITH_PBKDF2.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[EditState.values().length];
            $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState = iArr3;
            try {
                iArr3[EditState.BANKCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.BANKCARD_WITH_TAILNUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.VALID_THRU.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.SECURITY_ANSWER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.COMMON_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.PASSWORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.CVV_PAYMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.CVV_4_PAYMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[EditState.DEFAULT.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public enum EditState {
        DEFAULT,
        PASSWORD,
        BANKCARD,
        BANKCARD_WITH_TAILNUM,
        VALID_THRU,
        MONEY_AMOUNT,
        CVV_PAYMENT,
        CVV_4_PAYMENT,
        SECURITY_ANSWER,
        IDCARD_TAIL,
        COMMON_TEXT
    }

    public enum EncryptMode {
        RSA1024_WITH_MD5,
        RSA2048_WITH_MD5,
        SM2_WITH_MD5,
        SM2_WITH_PBKDF2
    }

    public static class EventLogger implements FitNativeEvent.Logger {
        private EventLogger() {
        }

        public /* synthetic */ EventLogger(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.tenpay.ndk.FitNativeEvent.Logger
        public void onLog(int i16, String str) {
            m2.j("TenpaySMLogger", "native event: [" + i16 + "], [" + str + "]", null);
        }
    }

    public enum HKSoftEncryMode {
        HKSOFT_RSA2048_WITH_MD5,
        HKSOFT_RSA2048_WITH_PBKDF2
    }

    public interface I993EnvListener {
        boolean is993Env();
    }

    public interface IKindaEditTextCallBackListener {
        void onCallBackKinda();
    }

    public interface IPasswdInputChangeListener {
        void onInputChanged();
    }

    public TenpaySecureEditText(Context context) {
        this(context, null);
    }

    private void drawCardTailNum(Canvas canvas) {
        if (EditState.BANKCARD_WITH_TAILNUM == this.mEditState && this.mIsCardTailNumCanDisplay) {
            int baseline = getBaseline();
            if (baseline == -1) {
                baseline = 44;
            }
            canvas.drawText(this.mCardTailNum, (this.CARD_TAIL_SPACE * this.mDensity) + getPaint().measureText(getText().toString()), baseline, this.mTitlePaint);
        }
    }

    private void drawCvv4PaymentDot(Canvas canvas) {
        if (EditState.CVV_4_PAYMENT != this.mEditState || this.mPaintBackground == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i16 = width / this.CVV_4_PAYMENT_LENGTH;
        int length = getText().length();
        for (int i17 = 0; i17 < length; i17++) {
            canvas.drawCircle((i16 / 2) + (i17 * i16), height / 2, PASSWD_BLACK_DOT_SIZE * this.mDensity, this.mPaintBackground);
        }
    }

    private void drawCvvPaymentDot(Canvas canvas) {
        if (EditState.CVV_PAYMENT != this.mEditState || this.mPaintBackground == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i16 = width / this.CVV_PAYMENT_LENGTH;
        int length = getText().length();
        for (int i17 = 0; i17 < length; i17++) {
            canvas.drawCircle((i16 / 2) + (i17 * i16), height / 2, PASSWD_BLACK_DOT_SIZE * this.mDensity, this.mPaintBackground);
        }
    }

    private void drawIdCardTail(Canvas canvas) {
        if (EditState.IDCARD_TAIL != this.mEditState || this.mIDCardPaint == null) {
            return;
        }
        int width = getWidth() / 4;
        String string = getText().toString();
        int length = string.length();
        this.mIDCardPaint.setTextSize(getTextSize());
        int i16 = 0;
        while (i16 < length) {
            int i17 = i16 + 1;
            canvas.drawText(string.substring(i16, i17), (width / 2) + (i16 * width), getBaseline(), this.mIDCardPaint);
            i16 = i17;
        }
    }

    private void drawPasswdDot(Canvas canvas) {
        if (EditState.PASSWORD != this.mEditState || this.mPaintBackground == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i16 = width / this.PASSWD_LENGTH;
        int length = getText().length();
        int i17 = 0;
        if (!this.mNewPwdStyle) {
            while (i17 < length) {
                canvas.drawCircle((i16 / 2) + (i17 * i16), height / 2, PASSWD_BLACK_DOT_SIZE * this.mDensity, this.mPaintBackground);
                i17++;
            }
            for (int i18 = 1; i18 < this.PASSWD_LENGTH; i18++) {
                float f16 = i16 * i18;
                canvas.drawLine(f16, 0.0f, f16, height, this.mPasswdSeparedPaint);
            }
            return;
        }
        int iB = a.b(getContext(), 8);
        int i19 = this.PASSWD_LENGTH;
        int i26 = (width - ((i19 - 1) * iB)) / i19;
        int i27 = height - i26;
        while (i17 < this.PASSWD_LENGTH) {
            float f17 = (i26 + iB) * i17;
            float f18 = i26;
            float f19 = f17 + f18;
            float f26 = i27;
            RectF rectF = new RectF(f17, f26, f19, i26 + i27);
            float fB = a.b(getContext(), 4);
            canvas.drawRoundRect(rectF, fB, fB, this.mPasswdBgPaint);
            if (i17 < length) {
                canvas.drawCircle((f17 + f19) / 2.0f, (f18 / 2.0f) + f26, a.b(getContext(), 4), this.mPaintBackground);
            }
            i17++;
        }
    }

    private void eventLog(int i16, String str) {
        m2.j("TenpaySecureEditText", "err:%d %s" + i16, str);
        FitNativeEvent.Logger listener = FitNativeEvent.getListener();
        if (listener != null) {
            listener.onLog(i16, str);
        }
    }

    private String getInputStringFromKeyCode(int i16) {
        return i16 == 7 ? "0" : i16 == 8 ? "1" : i16 == 9 ? "2" : i16 == 10 ? "3" : i16 == 11 ? "4" : i16 == 12 ? "5" : i16 == 13 ? "6" : i16 == 14 ? "7" : i16 == 15 ? "8" : i16 == 16 ? "9" : "";
    }

    private String getInputText() {
        String string = this.mEditState == EditState.SECURITY_ANSWER ? getText().toString() : getText().toString().trim();
        if (string == null || string.length() == 0) {
            return null;
        }
        int i16 = AnonymousClass6.$SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[this.mEditState.ordinal()];
        if (i16 == 1) {
            string = string.replaceAll(" ", "");
        } else if (i16 == 2) {
            string = string.replaceAll(" ", "");
            String str = this.mCardTailNum;
            if (str != null && str.length() > 0) {
                string = string + this.mCardTailNum;
            }
        } else if (i16 == 3) {
            string = string.replaceAll("/", "");
            if (string != null && string.length() == this.VALID_THRU_LEN) {
                String strSubstring = string.substring(0, 2);
                string = string.substring(2) + strSubstring;
            }
        } else if (i16 != 4 && i16 != 5) {
            string = string.replaceAll(" ", "").replaceAll("x", "X");
        }
        if (x8.K0(this.regExFilterInput)) {
            return string;
        }
        String strTrim = Pattern.compile(this.regExFilterInput).matcher(string).replaceAll("").trim();
        m2.j("TenpaySecureEditText", "use filter", null);
        return strTrim;
    }

    private boolean handleDelPwdEvent() {
        m2.j("TenpaySecureEditText", "handleDelPwdEvent", null);
        int i16 = this.realLength;
        if (i16 == 0) {
            m2.j("TenpaySecureEditText", "handleDelPwdEvent real len is 0", null);
            return false;
        }
        this.realLength = i16 - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i17 = 0; i17 < this.realLength; i17++) {
            stringBuffer.append('*');
        }
        removeAllListeners();
        setText(stringBuffer.toString());
        setSelection(this.realLength);
        restoreAllListeners();
        return true;
    }

    private boolean handleInputPwdEvent(int i16) {
        OnPasswdInputListener onPasswdInputListener;
        m2.j("TenpaySecureEditText", "handleInputPwdEvent", null);
        if (this.realLength >= this.PASSWD_LENGTH) {
            m2.j("TenpaySecureEditText", "handleInputPwdEvent real len >= pwd len", null);
            return false;
        }
        String inputStringFromKeyCode = getInputStringFromKeyCode(i16);
        int i17 = this.realLength;
        this.realContent[i17] = (byte) (inputStringFromKeyCode.charAt(0) ^ this.randomKey[i17]);
        this.realLength++;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i18 = 0; i18 < this.realLength; i18++) {
            stringBuffer.append('*');
        }
        removeAllListeners();
        setText(stringBuffer.toString());
        setSelection(this.realLength);
        restoreAllListeners();
        if (this.realLength == this.PASSWD_LENGTH && (onPasswdInputListener = this.mPasswdListener) != null) {
            onPasswdInputListener.onDone();
        }
        return true;
    }

    private void init(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int[] resourceDeclareStyleableIntArray;
        TypedArray typedArrayObtainStyledAttributes;
        this.mDensity = getResources().getDisplayMetrics().density;
        initLogger();
        if (attributeSet != null && (resourceDeclareStyleableIntArray = TenpayUtil.getResourceDeclareStyleableIntArray(context, "TenpaySecureEditText")) != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, resourceDeclareStyleableIntArray)) != null) {
            setIsPasswordFormat(typedArrayObtainStyledAttributes.getBoolean(TenpayUtil.getResourceDeclareStyleableIndex(context, "TenpaySecureEditText_isPassword"), false), true);
            setIsBankcardFormat(typedArrayObtainStyledAttributes.getBoolean(TenpayUtil.getResourceDeclareStyleableIndex(context, "TenpaySecureEditText_isBankcard"), false));
            setIsValidThru(typedArrayObtainStyledAttributes.getBoolean(TenpayUtil.getResourceDeclareStyleableIndex(context, "TenpaySecureEditText_isValidThru"), false));
            setBankcardTailNum(typedArrayObtainStyledAttributes.getString(TenpayUtil.getResourceDeclareStyleableIndex(context, "TenpaySecureEditText_bankcardTailNum")));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(TenpayUtil.getResourceDeclareStyleableIndex(context, "TenpaySecureEditText_rightClearDrawable"), 0);
            if (resourceId != 0) {
                setClearBtnDrawableId(resourceId);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        addTextChangedListener(new TextWatcher() { // from class: com.tenpay.android.wechat.TenpaySecureEditText.1
            public AnonymousClass1() {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            }
        });
    }

    private void initLogger() {
        FitNativeEvent.setListener(new EventLogger());
    }

    private boolean is993Abtest() {
        I993EnvListener i993EnvListener = this.m_envCallBackListener;
        if (i993EnvListener != null) {
            return i993EnvListener.is993Env();
        }
        return false;
    }

    private void removeAllListeners() {
        ArrayList<TextWatcher> arrayList = this.mBackupListeners;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                super.removeTextChangedListener(arrayList.get(i16));
            }
        }
    }

    private void restoreAllListeners() {
        ArrayList<TextWatcher> arrayList = this.mBackupListeners;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                super.addTextChangedListener(arrayList.get(i16));
            }
        }
    }

    public static void setSalt(String str) {
        m2.j("TenpaySecureEditText", "check salt: %s", str);
        if ((Integer.decode(z.f182622g).intValue() & 255) < 48) {
            boolean z16 = x8.f182599a;
            m2.j("TenpaySecureEditText", "check salt stack: %s", new c4());
        }
        mTimeStamp = str;
    }

    private void updateText(String str) {
        if (this.noUpdate) {
            this.noUpdate = false;
            return;
        }
        int length = str.length();
        if (this.randomKey == null || length > this.PASSWD_LENGTH) {
            return;
        }
        if (this.realLength == 0) {
            new SecureRandom().nextBytes(this.randomKey);
        }
        int i16 = this.realLength;
        if (length < i16) {
            this.realLength = i16 - 1;
            return;
        }
        int i17 = length - 1;
        this.realContent[i17] = (byte) (str.charAt(i17) ^ this.randomKey[i17]);
        this.realLength = length;
        this.noUpdate = true;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i18 = 0; i18 < this.realLength; i18++) {
            stringBuffer.append('*');
        }
        removeAllListeners();
        setText(stringBuffer.toString());
        setSelection(this.realLength);
        restoreAllListeners();
    }

    public void ClearInput() {
        setText("");
        this.realLength = 0;
        for (int i16 = 0; i16 < this.PASSWD_LENGTH; i16++) {
            this.realContent[i16] = 0;
        }
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        if (this.mBackupListeners == null) {
            this.mBackupListeners = new ArrayList<>();
        }
        this.mBackupListeners.add(textWatcher);
        super.addTextChangedListener(textWatcher);
    }

    public String get3DesEncrptData() {
        String inputText = getInputText();
        if (inputText == null || inputText.length() == 0) {
            return null;
        }
        ISecureEncrypt iSecureEncrypt = this.mIEncrypt;
        return iSecureEncrypt != null ? iSecureEncrypt.desedeEncode(inputText, mTimeStamp) : new Encrypt().desedeEncode(inputText);
    }

    public String get3DesVerifyCode() {
        String inputText = getInputText();
        if (inputText == null || inputText.length() == 0) {
            return null;
        }
        ISecureEncrypt iSecureEncrypt = this.mIEncrypt;
        return iSecureEncrypt != null ? iSecureEncrypt.desedeVerifyCode(inputText, mTimeStamp) : new Encrypt().desedeVerifyCode(inputText);
    }

    public String get993EncryptPassword(long j16, String str, String str2, int i16) {
        FitScUtil fitScUtil = new FitScUtil();
        fitScUtil.initTsm();
        return fitScUtil.encryptPassWithCert("-----BEGIN CERTIFICATE-----\nMIICcTCCAhigAwIBAgIKMTIzNDU2Nzg5MDAKBggqgRzPVQGDdTB5MRMwEQYDVQQD\nDAp0ZW5wYXkuY29tMQswCQYDVQQGEwJDTjESMBAGA1UECAwJR3VhbmdEb25nMREw\nDwYDVQQHDAhTaGVuWmhlbjEUMBIGA1UECgwLVGVucGF5IEluYy4xGDAWBgkqhkiG\n9w0BCQEWCWNhQHFxLmNvbTAiGA8yMDIyMDYxMzExNDAyN1oYDzIwMjcwNjEyMTE0\nMDI3WjCBoTETMBEGA1UEAwwKdGVucGF5LmNvbTELMAkGA1UEBhMCQ04xEDAOBgNV\nBAgMB0JlaWppbmcxEDAOBgNVBAcMB0JlaWppbmcxHjAcBgkqhkiG9w0BCQEWDzM0\nNTM4NDU2QHFxLmNvbTEQMA4GA1UECwwHT1UtRklUMTEQMA4GA1UECwwHT1UtRklU\nMjEVMBMGA1UECgwMQ3J5b3RvZ3JhcGh5MFkwEwYHKoZIzj0CAQYIKoEcz1UBgi0D\nQgAE1JmRUm1KUMdQHqSZuQu+5VreMmgzKsAIiMMltBxV9ofXvB/P7PGm+ih3ZaFl\nmT7KYaRm38p2CcuIhDiCiaSd8KNbMFkwHwYDVR0jBBgwFoAUV8nOG6rZPfnCPMWW\nMYZERrLJgGgwHQYDVR0OBBYEFPDKv4y/f8TYo2yPaa/ZnrbYg/V6MAkGA1UdEwQC\nMAAwDAYDVR0PBAUDAwc4ADAKBggqgRzPVQGDdQNHADBEAiASVMWU+SxnJdLppc11\nup7KAgFrCV/CJFYclN+OEb7chAIgGMV7ihaSfnEkRz3GInIWTVDhHubW3JXdNhXj\nCKObm4k=\n-----END CERTIFICATE-----", str2.getBytes(), "wxpay-pbkdf2".getBytes(), j16, str, i16, false);
    }

    public Drawable getClearBtnDrawable() {
        return this.mClearBtnImg;
    }

    public EditState getEditState() {
        return this.mEditState;
    }

    public String getEncryptDataWithHash(boolean z16) {
        return getEncryptDataWithHash(z16, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getEncryptPassword(com.tenpay.android.wechat.TenpaySecureEditText.EncryptMode r18, long r19, java.lang.String r21) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tenpay.android.wechat.TenpaySecureEditText.getEncryptPassword(com.tenpay.android.wechat.TenpaySecureEditText$EncryptMode, long, java.lang.String):java.lang.String");
    }

    public String getHKSoftEncryptPassword(HKSoftEncryMode hKSoftEncryMode, long j16, String str, String str2) {
        int i16 = this.realLength;
        if (i16 != this.PASSWD_LENGTH) {
            return null;
        }
        byte[] bArr = new byte[i16];
        for (int i17 = 0; i17 < this.realLength; i17++) {
            bArr[i17] = (byte) (this.realContent[i17] ^ this.randomKey[i17]);
        }
        if (str2 == null || j16 == 0) {
            return null;
        }
        return HkWxCryptoUtil.encryptPassword(bArr, str2.getBytes(), j16, str, AnonymousClass6.$SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$HKSoftEncryMode[hKSoftEncryMode.ordinal()] != 1 ? 2 : 1);
    }

    public int getInputLength() {
        if (this.mEditState == EditState.PASSWORD) {
            m2.j("TenpaySecureEditText", "pwd scene, len is %s", Integer.valueOf(this.realLength));
            return this.realLength;
        }
        String inputText = getInputText();
        if (inputText == null) {
            return 0;
        }
        return inputText.length();
    }

    public String getPasswordHash() {
        if (this.mEditState != EditState.PASSWORD) {
            return null;
        }
        byte[] bArr = new byte[this.realLength];
        for (int i16 = 0; i16 < this.realLength; i16++) {
            bArr[i16] = (byte) (this.realContent[i16] ^ this.randomKey[i16]);
        }
        return new MessageDigestUtil().getSHA256Hex(bArr);
    }

    public void handlePwdKeyBoardEvent(int i16) {
        IPasswdInputChangeListener iPasswdInputChangeListener;
        m2.j("TenpaySecureEditText", "handlePwdKeyBoardEvent", null);
        if (this.randomKey == null) {
            m2.j("TenpaySecureEditText", "random key is null", null);
            return;
        }
        if (this.realLength == 0) {
            new SecureRandom().nextBytes(this.randomKey);
        }
        if (!(i16 == 67 ? handleDelPwdEvent() : handleInputPwdEvent(i16)) || (iPasswdInputChangeListener = this.mPasswdInputChangeListener) == null) {
            return;
        }
        iPasswdInputChangeListener.onInputChanged();
    }

    public boolean isAreaIDCardNum(int i16) {
        String strTrim = getText().toString().trim();
        if (strTrim == null || strTrim.length() == 0) {
            return false;
        }
        strTrim.replaceAll(" ", "");
        if (i16 != 1) {
            return true;
        }
        return isUserIdNum();
    }

    public boolean isBankcardNum() {
        return getInputLength() >= this.BANK_CARD_LENGTH_LIMIT || getText().toString().contains("**");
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

    public boolean isMoneyAmount() {
        return isMatchPattern("^\\d+(\\.\\d{0,2})?$");
    }

    public boolean isPhoneNum() {
        return getText().toString().trim().length() == 11 || getText().toString().contains("**");
    }

    public boolean isUserIdNum() {
        return getInputLength() == 15 ? isMatchPattern("^\\d{15}$") : TenpayUtil.invalidateID(getText().toString().trim());
    }

    public boolean isValidThru() {
        return isMatchPattern("[1-9][0-9]0[1-9]$|[1-9][0-9]1[0-2]$");
    }

    @Override // android.widget.TextView, android.view.View
    public void onCreateContextMenu(ContextMenu contextMenu) {
        if ((getInputType() & 128) <= 0) {
            EditState editState = EditState.PASSWORD;
            EditState editState2 = this.mEditState;
            if (editState == editState2 || EditState.CVV_PAYMENT == editState2 || EditState.CVV_4_PAYMENT == editState2) {
                return;
            }
            super.onCreateContextMenu(contextMenu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        EditState editState = this.mEditState;
        if (editState == EditState.IDCARD_TAIL) {
            drawIdCardTail(canvas);
        } else if (editState == EditState.PASSWORD || editState == EditState.CVV_PAYMENT || editState == EditState.CVV_4_PAYMENT) {
            drawPasswdDot(canvas);
            drawCvvPaymentDot(canvas);
            drawCvv4PaymentDot(canvas);
        } else {
            super.onDraw(canvas);
            drawCardTailNum(canvas);
        }
        if (TextUtils.isEmpty(this.mFixedHeaderText) || getText().length() <= 0) {
            return;
        }
        canvas.drawText(this.mFixedHeaderText, getWidth() - getPaint().measureText(this.mFixedHeaderText + getText().toString()), getBaseline(), getPaint());
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int length;
        int length2;
        int length3;
        OnPasswdInputListener onPasswdInputListener;
        OnPasswdInputListener onPasswdInputListener2;
        OnPasswdInputListener onPasswdInputListener3;
        super.onTextChanged(charSequence, i16, i17, i18);
        EditState editState = this.mEditState;
        EditState editState2 = EditState.PASSWORD;
        if (editState == editState2 && this.mIgnoreTextChange) {
            m2.j("TenpaySecureEditText", "pwd scene, ignore textchange", null);
            return;
        }
        if (this.mFilterChar != null && !TextUtils.isEmpty(charSequence) && this.mEditState != editState2) {
            for (int i19 = i16; i19 < i16 + i18; i19++) {
                for (char c16 : this.mFilterChar) {
                    if (c16 == charSequence.charAt(i19)) {
                        String string = charSequence.toString();
                        setText(string.substring(0, i19) + string.substring(i19 + 1));
                        setSelection(i19);
                        return;
                    }
                }
            }
        }
        String string2 = getText().toString();
        this.mIsCardTailNumCanDisplay = string2 != null && string2.length() > 0;
        int i26 = 3;
        if (isFocused() && this.mClearBtnImg != null) {
            EditState editState3 = EditState.PASSWORD;
            EditState editState4 = this.mEditState;
            if (editState3 != editState4 && EditState.CVV_PAYMENT != editState4 && EditState.CVV_4_PAYMENT != editState4) {
                if (getText().toString().equals("")) {
                    setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], null, getCompoundDrawables()[3]);
                } else {
                    setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], this.mClearBtnImg, getCompoundDrawables()[3]);
                }
            }
        }
        EditState editState5 = this.mEditState;
        if (editState5 != null) {
            try {
                int i27 = AnonymousClass6.$SwitchMap$com$tenpay$android$wechat$TenpaySecureEditText$EditState[editState5.ordinal()];
                if (i27 == 1 || i27 == 2) {
                    if (this.mIsSelfSet) {
                        this.mIsSelfSet = false;
                        return;
                    }
                    int i28 = i16 + i18;
                    if (string2.length() > 0) {
                        if (i28 <= string2.length()) {
                            String strSubstring = string2.substring(0, i28);
                            length = strSubstring.length() - strSubstring.replaceAll(" ", "").length();
                        } else {
                            length = 0;
                        }
                        String strReplaceAll = string2.replaceAll(" ", "");
                        StringBuffer stringBuffer = new StringBuffer();
                        int length4 = strReplaceAll.length();
                        int i29 = 0;
                        while (true) {
                            int i36 = i29 + 4;
                            if (i36 >= length4) {
                                break;
                            }
                            stringBuffer.append(strReplaceAll.substring(i29, i36));
                            stringBuffer.append(" ");
                            i29 = i36;
                        }
                        stringBuffer.append(strReplaceAll.substring(i29));
                        String string3 = stringBuffer.toString();
                        if (i28 <= string3.length()) {
                            String strSubstring2 = string3.substring(0, i28);
                            String strReplaceAll2 = strSubstring2.replaceAll(" ", "");
                            length2 = strSubstring2.length();
                            length3 = strReplaceAll2.length();
                        } else {
                            String strReplaceAll3 = string3.replaceAll(" ", "");
                            length2 = string3.length();
                            length3 = strReplaceAll3.length();
                        }
                        this.mIsSelfSet = true;
                        setText(string3);
                        setSelection((i28 + (length2 - length3)) - length);
                        return;
                    }
                    return;
                }
                if (i27 != 3) {
                    if (i27 == 6) {
                        updateText(string2);
                        if (string2.length() != this.PASSWD_LENGTH || (onPasswdInputListener = this.mPasswdListener) == null) {
                            return;
                        }
                        onPasswdInputListener.onDone();
                        return;
                    }
                    if (i27 == 7) {
                        if (string2.length() != this.CVV_PAYMENT_LENGTH || (onPasswdInputListener2 = this.mPasswdListener) == null) {
                            return;
                        }
                        onPasswdInputListener2.onDone();
                        return;
                    }
                    if (i27 == 8 && string2.length() == this.CVV_4_PAYMENT_LENGTH && (onPasswdInputListener3 = this.mPasswdListener) != null) {
                        onPasswdInputListener3.onDone();
                        return;
                    }
                    return;
                }
                if (this.mIsSelfSet) {
                    this.mIsSelfSet = false;
                    return;
                }
                int length5 = string2.length();
                if (length5 != 0 && length5 != 1) {
                    String strReplace = string2.replace("/", "");
                    if (length5 != 2 || !string2.contains("/")) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(strReplace.substring(0, 2));
                        sb6.append("/");
                        if (strReplace.length() > 2) {
                            sb6.append(strReplace.substring(2));
                        }
                        strReplace = sb6.toString();
                    }
                    int selectionStart = getSelectionStart();
                    this.mIsSelfSet = true;
                    setText(strReplace);
                    if (length5 != 2) {
                        setSelection(selectionStart);
                        return;
                    }
                    if (string2.contains("/")) {
                        setSelection(1);
                    } else if (selectionStart == 2) {
                        if (i18 <= i17) {
                            i26 = 2;
                        }
                        setSelection(i26);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        if ((getInputType() & 128) > 0) {
            return true;
        }
        EditState editState = EditState.PASSWORD;
        EditState editState2 = this.mEditState;
        if (editState == editState2 || EditState.CVV_PAYMENT == editState2 || EditState.CVV_4_PAYMENT == editState2 || editState2 == EditState.IDCARD_TAIL) {
            return true;
        }
        return super.onTextContextMenuItem(i16);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.mIsUseOfKinda) {
            clearFocus();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        int iIndexOf;
        ArrayList<TextWatcher> arrayList = this.mBackupListeners;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(textWatcher)) >= 0) {
            this.mBackupListeners.remove(iIndexOf);
        }
        super.removeTextChangedListener(textWatcher);
    }

    public void set3DesEncrptData(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Encrypt encrypt = new Encrypt();
        setText(encrypt.desedeDecode(str, encrypt.getRandomKey()));
    }

    public void set993EnvCallBackListener(I993EnvListener i993EnvListener) {
        this.m_envCallBackListener = i993EnvListener;
    }

    public void setBankcardTailNum(String str) {
        this.mCardTailNum = str;
        if (str == null || str.length() <= 0) {
            return;
        }
        this.mEditState = EditState.BANKCARD_WITH_TAILNUM;
        Paint paint = new Paint();
        this.mTitlePaint = paint;
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        this.mTitlePaint.setAntiAlias(true);
        this.mTitlePaint.setTextSize(getTextSize());
        this.mIDCardPaint.setColor(getResources().getColor(R.color.f5));
    }

    public void setClearBtnDrawableId(int i16) throws Resources.NotFoundException {
        setClearBtnDrawableId(i16, 0);
    }

    public void setCursorStyle(int i16) {
        if (i16 == -1) {
            return;
        }
        if (h.c(29)) {
            Drawable drawable = getContext().getDrawable(i16);
            if (drawable != null) {
                setCursorStyle(drawable);
                return;
            }
            return;
        }
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(i16));
        } catch (Exception unused) {
        }
    }

    public void setFilterChar(char[] cArr) {
        this.mFilterChar = cArr;
    }

    public void setFixedHeaderText(String str) {
        this.mFixedHeaderText = str;
        setPadding(((int) getPaint().measureText(this.mFixedHeaderText)) + getPaddingLeft(), getPaddingTop(), getPaddingBottom(), getPaddingRight());
        invalidate();
    }

    public void setIgnoreTextChangeEvent(boolean z16) {
        this.mIgnoreTextChange = z16;
    }

    public void setIsBankcardFormat(boolean z16) {
        if (z16) {
            this.mEditState = EditState.BANKCARD;
        } else if (EditState.BANKCARD == this.mEditState) {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setIsCommonTextFormat(boolean z16) {
        if (z16) {
            this.mEditState = EditState.COMMON_TEXT;
        } else {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setIsCvv4PaymentFormat(boolean z16) {
        if (!z16) {
            this.mPaintBackground = null;
            if (EditState.CVV_4_PAYMENT == this.mEditState) {
                this.mEditState = EditState.DEFAULT;
                return;
            }
            return;
        }
        setPadding(PASSWD_LEFT_PADDING, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        Paint paint = new Paint(1);
        this.mPaintBackground = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mIDCardPaint.setColor(getResources().getColor(R.color.f5));
        this.mEditState = EditState.CVV_4_PAYMENT;
    }

    public void setIsCvvPaymentFormat(boolean z16) {
        if (!z16) {
            this.mPaintBackground = null;
            if (EditState.CVV_PAYMENT == this.mEditState) {
                this.mEditState = EditState.DEFAULT;
                return;
            }
            return;
        }
        setPadding(PASSWD_LEFT_PADDING, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        Paint paint = new Paint(1);
        this.mPaintBackground = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mIDCardPaint.setColor(getResources().getColor(R.color.f5));
        this.mEditState = EditState.CVV_PAYMENT;
    }

    public void setIsIdCardTailFormat(boolean z16) {
        if (!z16) {
            this.mEditState = EditState.DEFAULT;
            return;
        }
        setPadding(PASSWD_LEFT_PADDING, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        this.mEditState = EditState.IDCARD_TAIL;
        Paint paint = new Paint();
        this.mIDCardPaint = paint;
        paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        this.mIDCardPaint.setTextAlign(Paint.Align.CENTER);
        this.mIDCardPaint.setAntiAlias(true);
        this.mIDCardPaint.setTextSize(getTextSize());
        this.mIDCardPaint.setColor(getResources().getColor(R.color.f5));
    }

    public void setIsMoneyAmountFormat(boolean z16) {
        if (z16) {
            this.mEditState = EditState.MONEY_AMOUNT;
        } else if (EditState.MONEY_AMOUNT == this.mEditState) {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setIsPasswordFormat(boolean z16, boolean z17) {
        if (!z16) {
            this.mPaintBackground = null;
            if (EditState.PASSWORD == this.mEditState) {
                this.mEditState = EditState.DEFAULT;
                return;
            }
            return;
        }
        this.mNewPwdStyle = z17;
        setPadding(PASSWD_LEFT_PADDING, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        Paint paint = new Paint(1);
        this.mPaintBackground = paint;
        paint.setStyle(Paint.Style.FILL);
        if (oj.C()) {
            this.mPaintBackground.setColor(getResources().getColor(R.color.BW_100_Alpha_0_8));
        } else {
            this.mPaintBackground.setColor(getResources().getColor(R.color.BW_0));
        }
        this.mEditState = EditState.PASSWORD;
        Paint paint2 = new Paint(1);
        this.mPasswdSeparedPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.mPasswdSeparedPaint.setStrokeWidth(1.5f);
        if (oj.C()) {
            this.mPasswdSeparedPaint.setColor(getResources().getColor(R.color.FG_4));
        } else {
            this.mPasswdSeparedPaint.setColor(getResources().getColor(R.color.FG_3));
        }
        Paint paint3 = new Paint(1);
        this.mPasswdBgPaint = paint3;
        paint3.setStyle(Paint.Style.FILL);
        if (oj.C()) {
            this.mPasswdBgPaint.setColor(218103807);
        } else {
            this.mPasswdBgPaint.setColor(getResources().getColor(R.color.a));
        }
    }

    public void setIsSecurityAnswerFormat(boolean z16) {
        if (z16) {
            this.mEditState = EditState.SECURITY_ANSWER;
        } else {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setIsValidThru(boolean z16) {
        if (z16) {
            this.mEditState = EditState.VALID_THRU;
        } else if (EditState.VALID_THRU == this.mEditState) {
            this.mEditState = EditState.DEFAULT;
        }
    }

    public void setKindaEditTextCallBackListener(IKindaEditTextCallBackListener iKindaEditTextCallBackListener) {
        this.mKindaEditTextCallBackListener = iKindaEditTextCallBackListener;
    }

    public void setOnPasswdInputListener(OnPasswdInputListener onPasswdInputListener) {
        this.mPasswdListener = onPasswdInputListener;
    }

    public void setPasswdInputChangeListener(IPasswdInputChangeListener iPasswdInputChangeListener) {
        this.mPasswdInputChangeListener = iPasswdInputChangeListener;
    }

    public void setPwdLength(int i16) {
        this.PASSWD_LENGTH = i16;
    }

    public void setSecureEncrypt(ISecureEncrypt iSecureEncrypt) {
        this.mIEncrypt = iSecureEncrypt;
    }

    public void setUseOfKinda(boolean z16) {
        this.mIsUseOfKinda = z16;
    }

    public void setValidThru(String str) {
        if (str == null || str.length() != this.VALID_THRU_LEN) {
            return;
        }
        setText(str);
        this.mEditState = EditState.VALID_THRU;
    }

    public void setregExFilterInput(String str) {
        this.regExFilterInput = str;
    }

    public TenpaySecureEditText(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mEditState = EditState.DEFAULT;
        this.mNewPwdStyle = true;
        this.PASSWD_LENGTH = 6;
        this.CVV_PAYMENT_LENGTH = 3;
        this.CVV_4_PAYMENT_LENGTH = 4;
        this.BANK_CARD_LENGTH_LIMIT = 14;
        this.CARD_TAIL_SPACE = 15;
        this.VALID_THRU_LEN = 4;
        this.mIEncrypt = new TenpaySecureEncrypt();
        this.mIgnoreTextChange = false;
        int i16 = this.PASSWD_LENGTH;
        this.randomKey = new byte[i16];
        this.realContent = new byte[i16];
        this.realLength = 0;
        this.noUpdate = false;
        init(context, attributeSet);
    }

    public String getEncryptDataWithHash(boolean z16, boolean z17) throws NoSuchAlgorithmException {
        String inputText;
        if (this.mEditState == EditState.PASSWORD) {
            int i16 = this.realLength;
            if (i16 != this.PASSWD_LENGTH) {
                return null;
            }
            byte[] bArr = new byte[i16];
            for (int i17 = 0; i17 < this.realLength; i17++) {
                bArr[i17] = (byte) (this.realContent[i17] ^ this.randomKey[i17]);
            }
            inputText = new String(bArr);
        } else {
            inputText = getInputText();
            if (inputText == null || inputText.length() == 0) {
                return null;
            }
        }
        m2.j("TenpaySecureEditText", "timestamp: %s, 2048: %s", mTimeStamp, Boolean.valueOf(z17));
        ISecureEncrypt iSecureEncrypt = this.mIEncrypt;
        if (iSecureEncrypt == null) {
            if (z16) {
                inputText = TenpayUtil.md5HexDigest(inputText);
            }
            Encrypt encrypt = new Encrypt();
            String str = mTimeStamp;
            if (str != null) {
                encrypt.setTimeStamp(str);
            }
            return z17 ? encrypt.encryptPasswdWithRSA2048(inputText) : encrypt.encryptPasswd(inputText);
        }
        if (z17) {
            String strEncryptPasswdWithRSA2048 = iSecureEncrypt.encryptPasswdWithRSA2048(z16, inputText, mTimeStamp);
            if (strEncryptPasswdWithRSA2048 == null || strEncryptPasswdWithRSA2048.length() == 0) {
                f.INSTANCE.c(25425, 1, 1, 1);
            }
            return strEncryptPasswdWithRSA2048;
        }
        String strEncryptPasswd = iSecureEncrypt.encryptPasswd(z16, inputText, mTimeStamp);
        if (strEncryptPasswd == null || strEncryptPasswd.length() == 0) {
            f.INSTANCE.c(25425, 0, 1, 1);
        }
        return strEncryptPasswd;
    }

    public void setClearBtnDrawableId(int i16, int i17) throws Resources.NotFoundException {
        setClearBtnDrawableId(i16, i17, 0, 0);
    }

    public void setClearBtnDrawableId(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        try {
            Drawable drawable = getResources().getDrawable(i16);
            this.mClearBtnImg = drawable;
            if (i17 != 0) {
                drawable.setColorFilter(i17, PorterDuff.Mode.SRC_ATOP);
            }
        } catch (Exception unused) {
            this.mClearBtnImg = null;
        }
        Drawable drawable2 = this.mClearBtnImg;
        if (drawable2 != null) {
            if (i18 != 0 && i19 != 0) {
                drawable2.setBounds(0, 0, lk.a(getContext(), i18), lk.a(getContext(), i19));
            } else {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.mClearBtnImg.getIntrinsicHeight());
            }
            setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tenpay.android.wechat.TenpaySecureEditText.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z16) {
                    if (!z16) {
                        TenpaySecureEditText tenpaySecureEditText = TenpaySecureEditText.this;
                        tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], TenpaySecureEditText.this.getCompoundDrawables()[1], null, TenpaySecureEditText.this.getCompoundDrawables()[3]);
                    } else {
                        if (TenpaySecureEditText.this.getText().toString().equals("")) {
                            return;
                        }
                        EditState editState = EditState.PASSWORD;
                        TenpaySecureEditText tenpaySecureEditText2 = TenpaySecureEditText.this;
                        EditState editState2 = tenpaySecureEditText2.mEditState;
                        if (editState == editState2 || EditState.CVV_PAYMENT == editState2 || EditState.CVV_4_PAYMENT == editState2) {
                            return;
                        }
                        tenpaySecureEditText2.setCompoundDrawables(tenpaySecureEditText2.getCompoundDrawables()[0], TenpaySecureEditText.this.getCompoundDrawables()[1], TenpaySecureEditText.this.mClearBtnImg, TenpaySecureEditText.this.getCompoundDrawables()[3]);
                    }
                }
            });
            setOnTouchListener(new View.OnTouchListener() { // from class: com.tenpay.android.wechat.TenpaySecureEditText.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    EditState editState = EditState.PASSWORD;
                    TenpaySecureEditText tenpaySecureEditText = TenpaySecureEditText.this;
                    EditState editState2 = tenpaySecureEditText.mEditState;
                    if (editState != editState2 && EditState.CVV_PAYMENT != editState2 && EditState.CVV_4_PAYMENT != editState2) {
                        if (motionEvent.getAction() == 1 && !tenpaySecureEditText.isFocused() && TenpaySecureEditText.this.mKindaEditTextCallBackListener != null) {
                            TenpaySecureEditText.this.mKindaEditTextCallBackListener.onCallBackKinda();
                        }
                        if (tenpaySecureEditText.getCompoundDrawables()[2] != null && motionEvent.getAction() == 1 && motionEvent.getX() > (tenpaySecureEditText.getWidth() - tenpaySecureEditText.getPaddingRight()) - TenpaySecureEditText.this.mClearBtnImg.getIntrinsicWidth()) {
                            tenpaySecureEditText.setText("");
                        }
                    }
                    return false;
                }
            });
            return;
        }
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tenpay.android.wechat.TenpaySecureEditText.4
            public AnonymousClass4() {
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z16) {
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.tenpay.android.wechat.TenpaySecureEditText.5
            public AnonymousClass5() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return false;
            }
        });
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

    public String get3DesEncrptData(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ISecureEncrypt iSecureEncrypt = this.mIEncrypt;
        if (iSecureEncrypt != null) {
            return iSecureEncrypt.desedeEncode(str, mTimeStamp);
        }
        return new Encrypt().desedeEncode(str);
    }

    public void setCursorStyle(Drawable drawable) {
        Drawable textCursorDrawable = getTextCursorDrawable();
        if (textCursorDrawable == null) {
            setTextCursorDrawable(new LayerDrawable(new Drawable[]{drawable}));
        } else if (textCursorDrawable instanceof LayerDrawable) {
            ((LayerDrawable) textCursorDrawable).setDrawable(0, drawable);
        } else {
            m2.s("TenpaySecureEditText", "can't change cursor drawable, check if you have set cursor on xml", null);
        }
    }

    public TenpaySecureEditText(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.mEditState = EditState.DEFAULT;
        this.mNewPwdStyle = true;
        this.PASSWD_LENGTH = 6;
        this.CVV_PAYMENT_LENGTH = 3;
        this.CVV_4_PAYMENT_LENGTH = 4;
        this.BANK_CARD_LENGTH_LIMIT = 14;
        this.CARD_TAIL_SPACE = 15;
        this.VALID_THRU_LEN = 4;
        this.mIEncrypt = new TenpaySecureEncrypt();
        this.mIgnoreTextChange = false;
        int i17 = this.PASSWD_LENGTH;
        this.randomKey = new byte[i17];
        this.realContent = new byte[i17];
        this.realLength = 0;
        this.noUpdate = false;
        init(context, attributeSet);
    }
}
