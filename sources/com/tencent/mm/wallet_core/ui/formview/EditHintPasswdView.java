package com.tencent.mm.wallet_core.ui.formview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TenpaySecureEditText;
import com.tenpay.android.wechat.TenpayTTSUtil;
import is4.a;
import iw1.c0;
import iw1.e0;
import oy1.e;
import z95.q;
import z95.r;
import z95.s;
import z95.t;
import z95.y;
import z95.z;

/* loaded from: classes10.dex */
public final class EditHintPasswdView extends RelativeLayout implements View.OnFocusChangeListener, MyKeyboardWindow.IMyKeyboardWindowActionEvent {

    /* renamed from: d */
    public TenpaySecureEditText f200786d;

    /* renamed from: e */
    public int f200787e;

    /* renamed from: f */
    public final int f200788f;

    /* renamed from: g */
    public int f200789g;

    /* renamed from: h */
    public int f200790h;

    /* renamed from: i */
    public int f200791i;

    /* renamed from: m */
    public t f200792m;

    /* renamed from: n */
    public View.OnFocusChangeListener f200793n;

    /* renamed from: o */
    public String f200794o;

    /* renamed from: p */
    public long f200795p;

    /* renamed from: q */
    public String f200796q;

    /* renamed from: r */
    public int f200797r;

    /* renamed from: s */
    public boolean f200798s;

    public EditHintPasswdView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f200786d = null;
        this.f200787e = 6;
        this.f200788f = 1;
        this.f200789g = R.drawable.rn;
        this.f200790h = 1;
        this.f200792m = null;
        this.f200793n = null;
        this.f200794o = "";
        this.f200795p = 0L;
        this.f200796q = "";
        this.f200797r = 0;
        this.f200798s = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178367f, i16, 0);
        this.f200788f = typedArrayObtainStyledAttributes.getInteger(3, 1);
        this.f200789g = typedArrayObtainStyledAttributes.getResourceId(0, R.drawable.rn);
        this.f200790h = typedArrayObtainStyledAttributes.getInteger(1, 1);
        this.f200791i = typedArrayObtainStyledAttributes.getInteger(2, 1);
        typedArrayObtainStyledAttributes.recycle();
        b(context);
        TenpaySecureEditText.setSalt(r1.D());
    }

    private int getNumberSize() {
        int i16 = this.f200788f;
        if (i16 == 1) {
            return 6;
        }
        if (i16 == 8) {
            return 4;
        }
        if (i16 == 3) {
            return 3;
        }
        if (i16 == 4) {
            return 4;
        }
        m2.j("MicroMsg.EditHintPasswdView", "hy: error or not set format. use default", null);
        return 6;
    }

    public void a() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.ClearInput();
        }
    }

    public void b(Context context) {
        TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) ad.b(context).inflate(R.layout.bjf, (ViewGroup) this, true).findViewById(R.id.pbn);
        this.f200786d = tenpaySecureEditText;
        tenpaySecureEditText.set993EnvCallBackListener(new q(this));
        if (this.f200789g == R.drawable.rn && oj.C()) {
            this.f200789g = R.drawable.ro;
        }
        int i16 = this.f200791i;
        if (i16 == 1) {
            this.f200789g = R.color.a9e;
        }
        y.a(this.f200786d, this.f200788f, i16 == 1);
        this.f200787e = getNumberSize();
        TenpaySecureEditText tenpaySecureEditText2 = this.f200786d;
        if (tenpaySecureEditText2 != null) {
            tenpaySecureEditText2.setBackgroundResource(this.f200789g);
            this.f200786d.setImeOptions(6);
            this.f200786d.setInputType(128);
            if (((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_revert_password_edittext_event_v2, false)) {
                this.f200786d.setIgnoreTextChangeEvent(false);
                this.f200786d.addTextChangedListener(new s(this, context));
            } else {
                m2.j("MicroMsg.EditHintPasswdView", "set secureEditText ignore textchange", null);
                this.f200786d.setPasswdInputChangeListener(new r(this, context));
                this.f200786d.setIgnoreTextChangeEvent(true);
            }
            this.f200786d.setOnFocusChangeListener(this);
            this.f200786d.setClickable(false);
            this.f200786d.setLongClickable(false);
            setEnabled(true);
            setClickable(true);
        } else {
            m2.e("MicroMsg.EditHintPasswdView", "hy: no edit text view", null);
        }
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_password_view_accessibility_security_switch, false);
        this.f200798s = zNa;
        m2.j("MicroMsg.EditHintPasswdView", "isAccessibilitySecuritySwitchSvrOpen: %s", Boolean.valueOf(zNa));
        if (!this.f200798s) {
            setContentDescription(context.getString(R.string.l3p, "0"));
        }
        this.f200786d.setImportantForAccessibility(2);
    }

    public final boolean c() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        return tenpaySecureEditText != null && tenpaySecureEditText.getInputLength() == this.f200787e;
    }

    public void d(int i16) {
        this.f200791i = i16;
        if (i16 == 1) {
            this.f200789g = R.color.a9e;
        } else if (oj.C()) {
            this.f200789g = R.drawable.ro;
        } else {
            this.f200789g = R.drawable.rn;
        }
        this.f200786d.setBackgroundResource(this.f200789g);
        y.a(this.f200786d, this.f200788f, this.f200791i == 1);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!this.f200798s) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        m2.j("MicroMsg.EditHintPasswdView", "onInitializeAccessibilityEvent accessibilitySecuritySwitchSvrOpen", null);
        if (accessibilityEvent.getText() == null) {
            return true;
        }
        accessibilityEvent.getText().clear();
        return true;
    }

    public TenpaySecureEditText getEditText() {
        return this.f200786d;
    }

    public int getEncrType() {
        return this.f200790h;
    }

    public int getFormat() {
        return this.f200788f;
    }

    public String getMd5Value() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getPasswordHash();
        }
        m2.s("MicroMsg.EditHintPasswdView", "hy: edit view is null", null);
        return "";
    }

    public t getOnEditInputValidListener() {
        return this.f200792m;
    }

    @Override // android.view.View
    public View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.f200793n;
    }

    public int getPwdInputTextLength() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getInputLength();
        }
        return 0;
    }

    public String getPwdNonce() {
        return this.f200794o;
    }

    public long getPwdTimestamp() {
        return this.f200795p;
    }

    public String getText() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            return z.a(this.f200790h, tenpaySecureEditText, this.f200795p, this.f200794o, this.f200796q);
        }
        m2.s("MicroMsg.EditHintPasswdView", "hy: no edit view", null);
        return "";
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f200793n;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        if (this.f200792m != null) {
            m2.j("MicroMsg.EditHintPasswdView", "on Focus change", null);
            this.f200792m.onInputValidChange(c());
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.f200798s) {
            m2.j("MicroMsg.EditHintPasswdView", "onInitializeAccessibilityEvent accessibilitySecuritySwitchSvrOpen", null);
            if (accessibilityEvent.getText() != null) {
                accessibilityEvent.getText().clear();
            }
            if ((accessibilityEvent.getEventType() & 32768) == 32768) {
                TenpayTTSUtil.init(getContext());
                TenpayTTSUtil.speak(getContext().getString(R.string.l3p, this.f200797r + ""));
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f200798s) {
            m2.j("MicroMsg.EditHintPasswdView", "onInitializeAccessibilityNodeInfo accessibilitySecuritySwitchSvrOpen", null);
            accessibilityNodeInfo.setText("");
            accessibilityNodeInfo.setContentDescription("");
            if (Build.VERSION.SDK_INT >= 26) {
                accessibilityNodeInfo.setHintText("");
            }
            accessibilityNodeInfo.setFocusable(true);
        }
    }

    @Override // com.tenpay.android.wechat.MyKeyboardWindow.IMyKeyboardWindowActionEvent
    public int onKeyboardActionGetInputLength() {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getInputLength();
        }
        return -1;
    }

    @Override // com.tenpay.android.wechat.MyKeyboardWindow.IMyKeyboardWindowActionEvent
    public void onKeyboardActionWithCode(int i16) {
        m2.j("MicroMsg.EditHintPasswdView", "keyboard action", null);
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.handlePwdKeyBoardEvent(i16);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        setMeasuredDimension(View.getDefaultSize(com.tencent.mm.sdk.platformtools.j.d(getContext(), 960.0f), i16), View.getDefaultSize(com.tencent.mm.sdk.platformtools.j.d(getContext(), 720.0f), i17));
        if (this.f200791i == 0) {
            int measuredWidth = getMeasuredWidth();
            int i18 = this.f200787e;
            int i19 = i18 == 0 ? measuredWidth / 6 : measuredWidth / i18;
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
            setMeasuredDimension(View.getDefaultSize(measuredWidth, iMakeMeasureSpec2), View.getDefaultSize(i19, iMakeMeasureSpec));
        } else {
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int iB = a.b(getContext(), 8);
            int i26 = this.f200787e;
            int i27 = (measuredWidth2 - (iB * (i26 - 1))) / i26;
            if (measuredHeight < i27) {
                measuredHeight = i27;
            }
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2 + 1, 1073741824);
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            setMeasuredDimension(View.getDefaultSize(measuredWidth2, iMakeMeasureSpec3), View.getDefaultSize(i27, iMakeMeasureSpec));
            iMakeMeasureSpec2 = iMakeMeasureSpec3;
        }
        super.onMeasure(iMakeMeasureSpec2, iMakeMeasureSpec);
    }

    public void setEditTextMaxLength(int i16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            InputFilter[] filters = tenpaySecureEditText.getFilters();
            int length = filters.length + 1;
            InputFilter[] inputFilterArr = new InputFilter[length];
            for (int i17 = 0; i17 < filters.length; i17++) {
                inputFilterArr[i17] = filters[i17];
            }
            inputFilterArr[length - 1] = new InputFilter.LengthFilter(i16);
            this.f200786d.setFilters(inputFilterArr);
        }
    }

    public void setEditTextSize(float f16) {
        TenpaySecureEditText tenpaySecureEditText = this.f200786d;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setTextSize(f16);
        }
    }

    public void setEncrType(int i16) {
        this.f200790h = i16;
    }

    public void setEncryptSoftSalt(String str) {
        this.f200796q = str;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f200793n = onFocusChangeListener;
    }

    public void setOnInputValidListener(t tVar) {
        this.f200792m = tVar;
    }

    public void setPwdNonce(String str) {
        this.f200794o = str;
    }

    public void setPwdTimestamp(long j16) {
        this.f200795p = j16;
    }

    public EditHintPasswdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public EditHintPasswdView(Context context) {
        super(context);
        this.f200786d = null;
        this.f200787e = 6;
        this.f200788f = 1;
        this.f200789g = R.drawable.rn;
        this.f200790h = 1;
        this.f200792m = null;
        this.f200793n = null;
        this.f200794o = "";
        this.f200795p = 0L;
        this.f200796q = "";
        this.f200797r = 0;
        this.f200798s = false;
        b(context);
    }
}
