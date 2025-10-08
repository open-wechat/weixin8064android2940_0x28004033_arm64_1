package com.tencent.mm.wallet_core.ui;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.ad;
import com.tenpay.android.wechat.TenpaySecureEditText;

@Deprecated
/* loaded from: classes10.dex */
public class EditHintView extends RelativeLayout implements View.OnFocusChangeListener {
    public DatePickerDialog A;
    public int B;
    public int C;
    public com.tencent.mm.ui.widget.dialog.g0 D;

    /* renamed from: d, reason: collision with root package name */
    public View.OnFocusChangeListener f200713d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f200714e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f200715f;

    /* renamed from: g, reason: collision with root package name */
    public TenpaySecureEditText f200716g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f200717h;

    /* renamed from: i, reason: collision with root package name */
    public final String f200718i;

    /* renamed from: m, reason: collision with root package name */
    public final String f200719m;

    /* renamed from: n, reason: collision with root package name */
    public int f200720n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f200721o;

    /* renamed from: p, reason: collision with root package name */
    public int f200722p;

    /* renamed from: q, reason: collision with root package name */
    public final int f200723q;

    /* renamed from: r, reason: collision with root package name */
    public int f200724r;

    /* renamed from: s, reason: collision with root package name */
    public final int f200725s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f200726t;

    /* renamed from: u, reason: collision with root package name */
    public int f200727u;

    /* renamed from: v, reason: collision with root package name */
    public final int f200728v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f200729w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f200730x;

    /* renamed from: y, reason: collision with root package name */
    public String f200731y;

    /* renamed from: z, reason: collision with root package name */
    public int f200732z;

    public EditHintView(Context context, AttributeSet attributeSet, int i16) {
        boolean z16;
        super(context, attributeSet);
        this.f200718i = "";
        this.f200719m = "";
        this.f200720n = 1;
        this.f200721o = true;
        this.f200722p = -1;
        this.f200723q = 1;
        this.f200724r = -1;
        this.f200725s = -1;
        this.f200726t = false;
        this.f200727u = 1;
        this.f200728v = -1;
        this.f200729w = true;
        this.f200730x = true;
        this.f200731y = null;
        this.f200732z = 0;
        this.A = null;
        this.B = 0;
        this.C = 0;
        i iVar = new i(this);
        this.D = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.tencent.mm.plugin.wxpay.j.f178362a, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (resourceId != 0) {
            this.f200718i = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        if (resourceId2 != 0) {
            this.f200719m = context.getString(resourceId2);
        }
        this.f200720n = typedArrayObtainStyledAttributes.getInteger(4, 1);
        this.f200729w = typedArrayObtainStyledAttributes.getBoolean(7, true);
        int i17 = typedArrayObtainStyledAttributes.getInt(0, 19);
        this.f200721o = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f200722p = typedArrayObtainStyledAttributes.getInteger(11, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(6, 0);
        this.f200725s = integer;
        int integer2 = typedArrayObtainStyledAttributes.getInteger(5, 5);
        int color = typedArrayObtainStyledAttributes.getColor(10, R.color.a0c);
        this.f200728v = color;
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(9, R.drawable.f38200sd);
        this.f200723q = typedArrayObtainStyledAttributes.getInteger(12, 1);
        boolean z17 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = ad.b(context).inflate(R.layout.f44820a53, (ViewGroup) this, true);
        this.f200716g = (TenpaySecureEditText) viewInflate.findViewById(R.id.h0c);
        this.f200714e = (TextView) viewInflate.findViewById(R.id.o_q);
        this.f200715f = (TextView) viewInflate.findViewById(R.id.l26);
        this.f200717h = (ImageView) viewInflate.findViewById(R.id.hco);
        this.f200716g.setImeOptions(integer2);
        switch (integer) {
            case 0:
            case 10:
                break;
            case 1:
                this.f200722p = 25;
                this.f200716g.setIsBankcardFormat(true);
                this.f200720n = 2;
                break;
            case 2:
            case 9:
                this.f200722p = 30;
                this.f200720n = 3;
                break;
            case 3:
                this.f200729w = false;
                this.f200716g.setIsValidThru(true);
                setOnClickListener(new h(this));
                break;
            case 4:
                this.f200722p = 4;
                this.f200720n = 2;
                break;
            case 5:
                this.f200722p = 18;
                this.f200720n = 4;
                break;
            case 6:
                this.f200722p = 6;
                this.f200714e.setVisibility(8);
                this.f200720n = 2;
                break;
            case 7:
            case 17:
                this.f200722p = 6;
                this.f200714e.setVisibility(8);
                this.f200716g.setIsPasswordFormat(true, true);
                this.f200716g.setImeOptions(6);
                this.f200720n = 128;
                break;
            case 8:
                this.f200720n = 32;
                break;
            case 11:
            default:
                this.f200720n = 1;
                break;
            case 12:
                this.f200722p = 12;
                this.f200716g.setIsMoneyAmountFormat(true);
                break;
            case 13:
            case 16:
                this.f200716g.setIsSecurityAnswerFormat(true);
                break;
            case 14:
                this.f200722p = 3;
                this.f200714e.setVisibility(8);
                this.f200716g.setIsCvvPaymentFormat(true);
                this.f200716g.setImeOptions(6);
                this.f200720n = 128;
                break;
            case 15:
                this.f200722p = 4;
                this.f200714e.setVisibility(8);
                this.f200716g.setIsCvv4PaymentFormat(true);
                this.f200716g.setImeOptions(6);
                this.f200720n = 128;
                break;
        }
        b();
        this.f200716g.setSingleLine(z17);
        if (!z17) {
            this.f200716g.setMaxLines(1073741823);
        }
        this.f200717h.setOnClickListener(iVar);
        this.f200716g.addTextChangedListener(new a(this));
        this.f200716g.setOnFocusChangeListener(this);
        String str = this.f200718i;
        if (!x8.K0(str)) {
            this.f200716g.setHint(str);
        }
        String str2 = this.f200719m;
        if (!x8.K0(str2)) {
            this.f200714e.setText(str2);
        }
        this.f200716g.setGravity(i17);
        int i18 = this.f200720n;
        if (i18 == 2) {
            this.f200716g.setKeyListener(new b(this));
        } else if (i18 == 4) {
            this.f200716g.setKeyListener(new c(this));
        } else if (i18 == 128) {
            this.f200716g.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.f200716g.setKeyListener(new d(this));
            this.f200716g.setRawInputType(18);
        } else if (i18 == 3) {
            this.f200716g.setKeyListener(new e(this));
        } else {
            this.f200716g.setInputType(i18);
        }
        if (this.f200722p != -1) {
            z16 = false;
            this.f200716g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f200722p)});
        } else {
            z16 = false;
        }
        super.setEnabled(true);
        super.setClickable(true);
        if (!this.f200721o) {
            this.f200716g.setEnabled(z16);
            this.f200716g.setTextColor(getResources().getColor(color));
            this.f200716g.setFocusable(z16);
            this.f200716g.setClickable(z16);
            this.f200716g.setBackgroundResource(R.drawable.f38936b84);
            setBackgroundResource(R.drawable.bfj);
        }
        if (this.f200729w) {
            this.f200726t = z16;
            this.f200716g.setBackgroundResource(resourceId4);
            setBackgroundResource(R.drawable.f38936b84);
        } else {
            this.f200726t = true;
            this.f200716g.setEnabled(z16);
            this.f200716g.setTextColor(getResources().getColor(R.color.f36139vq));
            this.f200716g.setFocusable(z16);
            this.f200716g.setClickable(z16);
            this.f200716g.setBackgroundResource(R.drawable.f38936b84);
            setBackgroundResource(R.drawable.f38111q2);
        }
        if (resourceId3 > 0) {
            setBackgroundResource(resourceId3);
        }
        TextView textView = this.f200714e;
        if (textView != null && this.f200724r != -1) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = this.f200724r;
            this.f200714e.setLayoutParams(layoutParams);
        }
        if (nt0.w1.J()) {
            this.f200716g.setSecureEncrypt(new t95.a(getEncryptType()));
        }
    }

    private int getEncryptType() {
        int i16 = this.f200725s;
        if (i16 == 1) {
            return 50;
        }
        if (i16 == 4) {
            return 30;
        }
        if (i16 == 6) {
            return 60;
        }
        if (i16 == 7) {
            return 20;
        }
        switch (i16) {
            case 13:
                return 40;
            case 14:
            case 15:
                return 30;
            case 16:
                return -20;
            case 17:
                return -10;
            default:
                return 0;
        }
    }

    private Rect getValidRectOfInfoIv() {
        Rect rect = new Rect();
        this.f200717h.getHitRect(rect);
        rect.left -= 50;
        rect.right += 50;
        rect.top -= 25;
        rect.bottom += 25;
        return rect;
    }

    private void setValStrForce(String str) {
        KeyListener keyListener = this.f200716g.getKeyListener();
        this.f200716g.setKeyListener(null);
        setEnabled(false);
        setClickable(false);
        setValStr(str);
        this.f200716g.setKeyListener(keyListener);
    }

    public boolean a() {
        if (!this.f200729w && !this.f200721o) {
            return true;
        }
        int i16 = this.f200725s;
        if (i16 == 1) {
            return this.f200716g.isBankcardNum();
        }
        if (i16 == 12) {
            return this.f200716g.isMoneyAmount();
        }
        if (i16 != 17) {
            if (i16 == 4) {
                return this.f200716g.getInputLength() >= 1;
            }
            if (i16 == 5) {
                return this.f200716g.isAreaIDCardNum(this.f200727u);
            }
            if (i16 != 7) {
                return i16 != 8 ? i16 != 9 ? i16 != 14 ? i16 != 15 ? this.f200716g.getInputLength() >= this.f200723q : this.f200716g.getInputLength() == 4 : this.f200716g.getInputLength() == 3 : this.f200716g.isPhoneNum() : x8.Y0(this.f200716g.getText().toString());
            }
        }
        return this.f200716g.getInputLength() == 6;
    }

    public final void b() {
        int i16 = this.f200725s;
        if (i16 == 7 || i16 == 14 || i16 == 15) {
            return;
        }
        if (this.f200729w && !x8.K0(getText())) {
            this.f200717h.setVisibility(0);
            this.f200717h.setImageResource(R.drawable.f38680aj3);
            return;
        }
        if (i16 == 1) {
            if (!this.f200730x) {
                this.f200717h.setVisibility(8);
                return;
            } else {
                this.f200717h.setVisibility(0);
                this.f200717h.setImageResource(R.raw.wallet_scan_camera);
                return;
            }
        }
        if (i16 != 3 && i16 != 4 && i16 != 9 && i16 != 10) {
            this.f200717h.setVisibility(8);
        } else {
            this.f200717h.setVisibility(0);
            this.f200717h.setImageResource(R.drawable.f38780bl2);
        }
    }

    public String get3DesEncrptData() {
        return this.f200716g.get3DesEncrptData();
    }

    public String getMD5Value() {
        String string;
        if (this.f200725s == 3) {
            String str = this.f200731y;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            string = str.replace("/", "");
        } else {
            string = this.f200716g.getText().toString();
        }
        return z2.a(string);
    }

    public String getText() {
        switch (this.f200725s) {
            case 0:
            case 8:
            case 10:
                String string = this.f200716g.getText().toString();
                boolean z16 = x8.f182599a;
                return string == null ? "" : string;
            case 1:
            case 13:
            case 16:
                TenpaySecureEditText tenpaySecureEditText = this.f200716g;
                com.tencent.mm.wallet_core.b.a().g();
                return tenpaySecureEditText.getEncryptDataWithHash(false, true);
            case 2:
            case 9:
                String string2 = this.f200716g.getText().toString();
                boolean z17 = x8.f182599a;
                return string2 == null ? "" : string2;
            case 3:
                String str = this.f200731y;
                boolean z18 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                return str.replace("/", "");
            case 4:
            case 14:
            case 15:
                return this.f200716g.get3DesEncrptData();
            case 5:
                return this.f200716g.get3DesEncrptData();
            case 6:
                return this.f200716g.get3DesVerifyCode();
            case 7:
                TenpaySecureEditText tenpaySecureEditText2 = this.f200716g;
                com.tencent.mm.wallet_core.b.a().g();
                return tenpaySecureEditText2.getEncryptDataWithHash(true, true);
            case 11:
            case 12:
            default:
                String string3 = this.f200716g.getText().toString();
                boolean z19 = x8.f182599a;
                return string3 == null ? "" : string3;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f200713d;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        if (this.f200726t) {
            this.f200714e.setEnabled(true);
        } else {
            this.f200714e.setEnabled(false);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f200729w) {
            if (!((this.f200717h.getVisibility() == 0) && getValidRectOfInfoIv().contains((int) motionEvent.getX(), (int) motionEvent.getY()))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f200725s;
        if (i18 == 7 || i18 == 17 || i18 == 14 || i18 == 15) {
            setMeasuredDimension(View.getDefaultSize(com.tencent.mm.sdk.platformtools.j.d(getContext(), 960.0f), i16), View.getDefaultSize(com.tencent.mm.sdk.platformtools.j.d(getContext(), 720.0f), i17));
            int measuredWidth = getMeasuredWidth();
            int i19 = (i18 == 7 || i18 == 17) ? measuredWidth / 6 : i18 == 14 ? measuredWidth / 3 : measuredWidth / 4;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
            setMeasuredDimension(View.getDefaultSize(measuredWidth, iMakeMeasureSpec), View.getDefaultSize(i19, iMakeMeasureSpec2));
            i17 = iMakeMeasureSpec2;
            i16 = iMakeMeasureSpec;
        }
        super.onMeasure(i16, i17);
    }

    public void set3DesValStr(String str) {
        if (this.f200725s != 1) {
            this.f200716g.setText(str);
            TenpaySecureEditText tenpaySecureEditText = this.f200716g;
            tenpaySecureEditText.setSelection(tenpaySecureEditText.getText().length());
        } else if (x8.K0(str) || str.length() > 5) {
            this.f200716g.set3DesEncrptData(str);
            TenpaySecureEditText tenpaySecureEditText2 = this.f200716g;
            tenpaySecureEditText2.setSelection(tenpaySecureEditText2.getText().length());
        } else {
            this.f200716g.setSelection(0);
            this.f200716g.set3DesEncrptData(str);
            this.f200722p = 24 - str.length();
            this.f200716g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f200722p)});
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z16) {
        super.setClickable(z16);
        this.f200721o = z16;
        int i16 = this.f200728v;
        if (z16) {
            this.f200716g.setEnabled(true);
            if (this.f200729w) {
                this.f200716g.setTextColor(getResources().getColor(i16));
            } else {
                this.f200716g.setTextColor(getResources().getColor(R.color.f36139vq));
            }
            this.f200716g.setFocusable(true);
            this.f200716g.setClickable(true);
            return;
        }
        this.f200716g.setEnabled(false);
        if (this.f200729w) {
            this.f200716g.setTextColor(getResources().getColor(i16));
        } else {
            this.f200716g.setTextColor(getResources().getColor(R.color.f36135vm));
        }
        this.f200716g.setFocusable(false);
        this.f200716g.setClickable(false);
    }

    public void setEditBG(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200716g;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setBackgroundResource(i16);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f200716g.setEllipsize(truncateAt);
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.f200729w = z16;
        this.f200717h.setEnabled(true);
    }

    public void setEncryptType(int i16) {
        if (nt0.w1.J()) {
            this.f200716g.setSecureEncrypt(new t95.a(i16));
        }
    }

    public void setHintStr(String str) {
        this.f200716g.setHint(str);
    }

    public void setIdentifyCardType(int i16) {
        this.f200727u = i16;
        if (i16 == 1) {
            this.f200716g.setKeyListener(new f(this));
        } else {
            this.f200716g.setInputType(1);
        }
    }

    public void setImeOptions(int i16) {
        this.f200716g.setImeOptions(i16);
    }

    public void setInfoIvVisible(int i16) {
        this.f200717h.setVisibility(i16);
    }

    public void setMaxLen(int i16) {
        if (i16 != -1) {
            this.f200722p = i16;
            this.f200716g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f200716g.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(onFocusChangeListener);
        this.f200713d = onFocusChangeListener;
    }

    public void setOnInfoListener(k kVar) {
    }

    public void setOnInputValidChangeListener(l lVar) {
    }

    public void setPreFilledStr(String str) {
        if (x8.K0(str)) {
            this.f200715f.setText("");
            this.f200715f.setVisibility(8);
        } else {
            this.f200715f.setText(str);
            this.f200715f.setVisibility(0);
        }
    }

    public void setPreText(String str) {
        KeyListener keyListener = this.f200716g.getKeyListener();
        this.f200716g.setInputType(1);
        this.f200716g.setKeyListener(null);
        setValStr(str);
        this.f200716g.setKeyListener(keyListener);
        this.f200732z = 4;
    }

    public void setShowScanCamera(boolean z16) {
        this.f200730x = z16;
        b();
    }

    public void setTipStr(String str) {
        this.f200714e.setText(str);
    }

    public void setTipTextColor(int i16) {
        TextView textView = this.f200714e;
        if (textView != null) {
            textView.setTextColor(i16);
        }
    }

    public void setTipWidth(int i16) {
        this.f200724r = com.tencent.mm.sdk.platformtools.j.d(getContext(), i16 * 1.0f);
        TextView textView = this.f200714e;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = this.f200724r;
            this.f200714e.setLayoutParams(layoutParams);
        }
    }

    public void setValStr(String str) {
        if (this.f200725s != 1) {
            this.f200716g.setText(str);
            TenpaySecureEditText tenpaySecureEditText = this.f200716g;
            tenpaySecureEditText.setSelection(tenpaySecureEditText.getText().length());
        } else if (x8.K0(str) || str.length() > 5) {
            this.f200716g.setText(str);
            TenpaySecureEditText tenpaySecureEditText2 = this.f200716g;
            tenpaySecureEditText2.setSelection(tenpaySecureEditText2.getText().length());
        } else {
            this.f200716g.setSelection(0);
            this.f200716g.setBankcardTailNum(str);
            this.f200722p = 24 - str.length();
            this.f200716g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f200722p)});
        }
    }

    public EditHintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
