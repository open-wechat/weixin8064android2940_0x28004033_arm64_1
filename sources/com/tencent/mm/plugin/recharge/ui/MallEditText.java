package com.tencent.mm.plugin.recharge.ui;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes13.dex */
public class MallEditText extends LinearLayout implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public l f145867d;

    /* renamed from: e, reason: collision with root package name */
    public View.OnFocusChangeListener f145868e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f145869f;

    /* renamed from: g, reason: collision with root package name */
    public AutoCompleteTextView f145870g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f145871h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f145872i;

    /* renamed from: m, reason: collision with root package name */
    public k f145873m;

    /* renamed from: n, reason: collision with root package name */
    public final String f145874n;

    /* renamed from: o, reason: collision with root package name */
    public int f145875o;

    /* renamed from: p, reason: collision with root package name */
    public int f145876p;

    /* renamed from: q, reason: collision with root package name */
    public int f145877q;

    /* renamed from: r, reason: collision with root package name */
    public final int f145878r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f145879s;

    /* renamed from: t, reason: collision with root package name */
    public List f145880t;

    /* renamed from: u, reason: collision with root package name */
    public ih3.a f145881u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f145882v;

    /* renamed from: w, reason: collision with root package name */
    public int f145883w;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MallEditText(android.content.Context r13, android.util.AttributeSet r14, int r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recharge.ui.MallEditText.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void setInputForce(ih3.a aVar) {
        this.f145881u = aVar;
        if (aVar == null) {
            this.f145870g.setText("");
            b();
            this.f145869f.setText("");
            this.f145869f.setVisibility(8);
            return;
        }
        KeyListener keyListener = this.f145870g.getKeyListener();
        this.f145870g.setKeyListener(null);
        this.f145870g.setText(aVar.f270049a);
        AutoCompleteTextView autoCompleteTextView = this.f145870g;
        autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
        this.f145870g.setKeyListener(keyListener);
        b();
        if (x8.K0(aVar.f270050b) || !this.f145879s) {
            this.f145869f.setText("");
            this.f145869f.setVisibility(8);
        } else {
            this.f145869f.setText(aVar.f270050b);
            this.f145869f.setVisibility(0);
        }
    }

    public boolean a() {
        if (this.f145878r != 1) {
            return this.f145870g.getText().length() >= this.f145877q;
        }
        String string = this.f145870g.getText().toString();
        return string.length() >= this.f145877q && string.length() <= this.f145876p && PhoneNumberUtils.isGlobalPhoneNumber(ih3.b.a(string));
    }

    public final void b() {
        boolean zA = a();
        if (zA != this.f145879s) {
            this.f145879s = zA;
            l lVar = this.f145867d;
            if (lVar != null) {
                RechargeUI rechargeUI = (RechargeUI) lVar;
                if (!zA) {
                    ((HashMap) rechargeUI.B).clear();
                    rechargeUI.f145906f.setText("");
                    rechargeUI.f145907g.setVisibility(4);
                }
                rechargeUI.K6();
            }
            if (!zA) {
                if (this.f145869f.getVisibility() == 0) {
                    this.f145869f.setText("");
                    this.f145869f.setVisibility(8);
                }
                this.f145881u = null;
            }
        }
        l lVar2 = this.f145867d;
        if (lVar2 != null) {
            ((RechargeUI) lVar2).R6();
        }
    }

    public void getFocus() {
        this.f145870g.findFocus();
    }

    public ih3.a getInputRecord() {
        ih3.a aVar = this.f145881u;
        if (aVar != null) {
            return aVar;
        }
        ih3.a aVar2 = new ih3.a(getText(), this.f145869f.getText().toString(), 0);
        this.f145881u = aVar2;
        return aVar2;
    }

    public String getText() {
        if (this.f145878r != 1) {
            String string = this.f145870g.getText().toString();
            boolean z16 = x8.f182599a;
            return string == null ? "" : string;
        }
        String string2 = this.f145870g.getText().toString();
        boolean z17 = x8.f182599a;
        return string2 == null ? "" : string2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f145868e;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        l lVar = this.f145867d;
        if (lVar != null) {
            RechargeUI rechargeUI = (RechargeUI) lVar;
            if (!this.f145879s) {
                ((HashMap) rechargeUI.B).clear();
                rechargeUI.f145906f.setText("");
                rechargeUI.f145907g.setVisibility(4);
            }
            rechargeUI.K6();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f145882v;
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f145870g.setEllipsize(truncateAt);
    }

    public void setHintStr(String str) {
        this.f145870g.setHint(str);
    }

    public void setImeOptions(int i16) {
        this.f145870g.setImeOptions(i16);
    }

    public void setInfoTvImageResource(int i16) {
        this.f145872i = i16 == R.drawable.f38680aj3;
        this.f145871h.setImageResource(i16);
    }

    public void setInfoTvOnClickListener(View.OnClickListener onClickListener) {
        this.f145871h.setOnClickListener(onClickListener);
    }

    public void setInput(ih3.a aVar) {
        this.f145881u = aVar;
        if (aVar == null) {
            this.f145870g.setText("");
            b();
            this.f145869f.setText("");
            this.f145869f.setVisibility(8);
            return;
        }
        this.f145870g.setText(aVar.f270049a);
        AutoCompleteTextView autoCompleteTextView = this.f145870g;
        autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
        b();
        if (x8.K0(aVar.f270050b) || !this.f145879s) {
            this.f145869f.setText("");
            this.f145869f.setVisibility(8);
        } else {
            this.f145869f.setText(aVar.f270050b);
            this.f145869f.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f145870g.setOnClickListener(onClickListener);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.f145870g.setOnEditorActionListener(onEditorActionListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(onFocusChangeListener);
        this.f145868e = onFocusChangeListener;
    }

    public void setOnInputValidChangeListener(l lVar) {
        this.f145867d = lVar;
    }

    public MallEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
