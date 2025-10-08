package com.tencent.mm.plugin.appbrand.ui.autofill;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.b;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;
import com.tencent.mm.ui.j;
import com.tenpay.android.wechat.MyKeyboardWindow;
import dw4.w0;
import eo.h;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import nc1.c0;
import nc1.m0;
import nc1.n0;
import nc1.q0;
import nc1.t0;
import nc1.u0;
import nc1.v0;
import ql3.f;
import qy1.d;
import wq4.mb;
import wq4.nb;

/* loaded from: classes8.dex */
public class AppBrandIDCardVerifyPwdFrag extends MMFragment {

    /* renamed from: d, reason: collision with root package name */
    public m0 f84324d;

    /* renamed from: e, reason: collision with root package name */
    public nb f84325e;

    /* renamed from: f, reason: collision with root package name */
    public mb f84326f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f84327g;

    /* renamed from: h, reason: collision with root package name */
    public View f84328h;

    /* renamed from: i, reason: collision with root package name */
    public j f84329i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f84330m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f84331n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f84332o;

    /* renamed from: p, reason: collision with root package name */
    public Button f84333p;

    /* renamed from: q, reason: collision with root package name */
    public MMFormVerifyCodeInputView f84334q;

    /* renamed from: r, reason: collision with root package name */
    public MyKeyboardWindow f84335r;

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View view) {
        nb nbVar;
        View.AccessibilityDelegate w0Var;
        m0 m0Var = this.f84324d;
        if (m0Var == null || (nbVar = ((c0) m0Var).f309813a.f84314q) == null) {
            m2.e("MicroMsg.AppBrandIDCardVerifyPwdFrag", "idCardUILogic or idCardUILogic.getIDCardShowInfo() is null, err", null);
            return;
        }
        LinkedList linkedList = nbVar.f405549f;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.e("MicroMsg.AppBrandIDCardVerifyPwdFrag", "sms.get(0) is null, err, return", null);
            return;
        }
        this.f84327g = (LinearLayout) view.findViewById(R.id.f39893y1);
        this.f84330m = (TextView) view.findViewById(R.id.f39890xy);
        this.f84331n = (TextView) view.findViewById(R.id.f39894y2);
        this.f84332o = (TextView) view.findViewById(R.id.f39895y3);
        this.f84333p = (Button) view.findViewById(R.id.f39879xn);
        this.f84334q = (MMFormVerifyCodeInputView) view.findViewById(R.id.f39891xz);
        this.f84335r = (MyKeyboardWindow) view.findViewById(R.id.f39892y0);
        View viewInflate = ad.b(getContext()).inflate(R.layout.b_, (ViewGroup) null);
        this.f84328h = viewInflate;
        viewInflate.setBackgroundColor(getResources().getColor(R.color.a07));
        this.f84329i = new j(this.f84328h);
        this.f84327g.addView(this.f84328h, 0, new LinearLayout.LayoutParams(-1, b.a(getActivity())));
        nb nbVar2 = ((c0) this.f84324d).f309813a.f84314q;
        this.f84325e = nbVar2;
        this.f84329i.g(nbVar2.f405547d);
        this.f84329i.c(new n0(this));
        this.f84330m.setText(this.f84325e.f405548e);
        this.f84326f = (mb) this.f84325e.f405549f.get(0);
        this.f84331n.setText(((mb) this.f84325e.f405549f.get(0)).f404824e);
        if (this.f84325e.f405549f.size() > 1) {
            this.f84332o.setVisibility(0);
            this.f84332o.setOnClickListener(new q0(this));
        } else {
            this.f84332o.setVisibility(8);
        }
        this.f84334q.setVisibility(0);
        this.f84334q.setSendSmsBtnClickListener(new t0(this));
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.f84334q;
        u0 u0Var = new u0(this);
        MMClearEditText mMClearEditText = mMFormVerifyCodeInputView.f185775f;
        if (mMClearEditText != null) {
            mMClearEditText.addTextChangedListener(u0Var);
        } else {
            m2.s("MicroMsg.MMFormVerifyCodeInputView", "watcher : %s, contentET : %s", u0Var, mMClearEditText);
        }
        EditText contentEditText = this.f84334q.getContentEditText();
        if (contentEditText != null) {
            contentEditText.setShowSoftInputOnFocus(false);
        }
        if (this.f84334q.getText() == null || this.f84334q.getText().toString().length() <= 0) {
            this.f84333p.setEnabled(false);
        } else {
            this.f84333p.setEnabled(true);
        }
        this.f84333p.setVisibility(0);
        this.f84333p.setOnClickListener(new v0(this));
        this.f84335r.setXMode(0);
        this.f84335r.setInputEditText(this.f84334q.getContentEditText());
        int i16 = w0.f216916b;
        if ((d.g().i("clicfg_accessibility_strategy_android_r", 1, true, true) == 1) && h.c(30) && dw4.b.f216875a.g(true)) {
            f.INSTANCE.s(1624, 11);
            w0Var = new dw4.v0();
        } else {
            w0Var = new w0();
        }
        this.f84335r.setAccessibilityDelegate(w0Var);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.f44144fd;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isSupportNavigationSwipeBack()) {
            View contentView = getContentView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(contentView, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getSwipeBackLayout().setEnableGesture(true);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onSwipeBack() {
        m0 m0Var = this.f84324d;
        if (m0Var != null) {
            ((c0) m0Var).f309813a.onSwipeBack();
            View contentView = getContentView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag", "onSwipeBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(contentView, "com/tencent/mm/plugin/appbrand/ui/autofill/AppBrandIDCardVerifyPwdFrag", "onSwipeBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (isSupportNavigationSwipeBack()) {
                getSwipeBackLayout().setEnableGesture(false);
            }
        }
    }
}
