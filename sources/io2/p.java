package io2;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingEditView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import d05.z;
import vi2.g1;

/* loaded from: classes2.dex */
public final class p implements w3, k1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f271730d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f271731e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f271732f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderExtendReadingEditView f271733g;

    /* renamed from: h, reason: collision with root package name */
    public final z3 f271734h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f271735i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f271736m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f271737n;

    public p(MMActivity activity, di5.l changeEditViewCallback, di5.p doVerify) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(changeEditViewCallback, "changeEditViewCallback");
        kotlin.jvm.internal.o.g(doVerify, "doVerify");
        this.f271730d = activity;
        this.f271731e = changeEditViewCallback;
        this.f271732f = doVerify;
        z3 z3Var = new z3(activity);
        this.f271734h = z3Var;
        this.f271735i = true;
        b32.h.f11556a.b(np2.c.e(activity));
        z3Var.f197543b = this;
        FinderExtendReadingEditView finderExtendReadingEditView = new FinderExtendReadingEditView(activity);
        this.f271733g = finderExtendReadingEditView;
        f fVar = new f(this);
        g gVar = new g(this);
        finderExtendReadingEditView.f123249d = fVar;
        finderExtendReadingEditView.f123250e = gVar;
        g1 g1Var = (g1) z.f207384a.a(activity).a(g1.class);
        g1Var.getClass();
        g1Var.f382251d = finderExtendReadingEditView;
        g1Var.C3();
        h hVar = new h(this);
        i iVar = new i(this);
        j jVar = new j(this);
        g1Var.f382256i = hVar;
        g1Var.f382254g = iVar;
        g1Var.f382255h = jVar;
        activity.getWindow().getDecorView().post(new k(this));
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        b32.h.f11556a.b(np2.c.e(this.f271730d));
    }

    public final void a() throws Resources.NotFoundException {
        this.f271731e.invoke(Boolean.FALSE);
        this.f271736m = false;
        this.f271734h.d();
        this.f271730d.hideVKB();
        boolean z16 = this.f271737n;
        FinderExtendReadingEditView finderExtendReadingEditView = this.f271733g;
        if (z16) {
            finderExtendReadingEditView.f123258p.setVisibility(0);
            finderExtendReadingEditView.f123257o.setVisibility(8);
            finderExtendReadingEditView.f123254i.setVisibility(8);
            finderExtendReadingEditView.f123255m.setVisibility(8);
            finderExtendReadingEditView.f123252g.setVisibility(8);
            finderExtendReadingEditView.f123253h.setText(finderExtendReadingEditView.getContext().getResources().getString(R.string.f47279li2));
        }
        finderExtendReadingEditView.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = finderExtendReadingEditView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = 0;
        finderExtendReadingEditView.setLayoutParams(layoutParams2);
    }

    public final void b() throws Resources.NotFoundException {
        MMActivity mMActivity = this.f271730d;
        String string = mMActivity.getResources().getString(R.string.f1n);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = mMActivity.getResources().getString(R.string.f1o);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        c(string, "", string2);
    }

    public final void c(String title, String titleTips, String hint) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(titleTips, "titleTips");
        kotlin.jvm.internal.o.g(hint, "hint");
        this.f271737n = true;
        FinderExtendReadingEditView finderExtendReadingEditView = this.f271733g;
        finderExtendReadingEditView.getClass();
        finderExtendReadingEditView.f123258p.setVisibility(8);
        TextView textView = finderExtendReadingEditView.f123257o;
        textView.setVisibility(0);
        MMEditText mMEditText = finderExtendReadingEditView.f123254i;
        mMEditText.setVisibility(0);
        finderExtendReadingEditView.f123252g.setVisibility(0);
        finderExtendReadingEditView.f123253h.setText(title);
        textView.setText(titleTips);
        mMEditText.setText("");
        mMEditText.setHint(hint);
        textView.setTextColor(finderExtendReadingEditView.getContext().getResources().getColor(R.color.FG_1));
        if (this.f271735i) {
            finderExtendReadingEditView.post(new n(this));
        }
        this.f271734h.e();
        mMEditText.requestFocus();
        this.f271730d.showVKB();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        FinderExtendReadingEditView finderExtendReadingEditView = this.f271733g;
        ViewGroup.LayoutParams layoutParams = finderExtendReadingEditView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        if (((FrameLayout.LayoutParams) layoutParams).bottomMargin != i16) {
            o oVar = new o(this, i16);
            if (i16 != 0) {
                oVar.setDuration(200L);
            } else {
                oVar.setDuration(300L);
            }
            finderExtendReadingEditView.startAnimation(oVar);
        }
        finderExtendReadingEditView.setVisibility(0);
    }
}
