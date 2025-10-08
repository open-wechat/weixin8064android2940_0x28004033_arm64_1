package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;
import wq4.rv1;
import wq4.ym2;
import yc2.n4;

/* loaded from: classes2.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f117832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f117833g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f117834h;

    public r0(s1 s1Var, b32.s1 s1Var2, rv1 rv1Var, String str, String str2) {
        this.f117830d = s1Var;
        this.f117831e = s1Var2;
        this.f117832f = rv1Var;
        this.f117833g = str;
        this.f117834h = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f117830d;
        if (s1Var.f117851d) {
            AppCompatActivity appCompatActivity = s1Var.f117849b;
            u7.m(appCompatActivity, appCompatActivity.getString(R.string.dzx));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        b32.s1 s1Var2 = this.f117831e;
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", s1Var2 != null ? s1Var2.O0() : "");
        rv1 rv1Var = this.f117832f;
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", rv1Var.toByteArray());
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", false);
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", rv1Var.getInteger(14) == 1);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jc(s1Var.f117849b, intent, CdnLogic.kMediaTypeBeatificFile);
        lf0.g gVar = new lf0.g();
        gVar.s("source_type", 0);
        gVar.s("ref_page_type", this.f117833g);
        lf0.g gVar2 = new lf0.g();
        ym2 ym2VarA = md2.o.a(rv1Var);
        gVar2.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
        gVar2.o("ui_position", 1);
        gVar.o("notice_type", 1);
        bv4.m mVarC = bv4.n0.c(y00.w0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0.f4((y00.w0) mVarC, n4.f434181q, this.f117834h, 0L, 0, s1Var.f117853f, null, null, null, null, (rv1Var == null || (string = rv1Var.getString(3)) == null) ? "" : string, gVar.toString(), rv1Var.getString(4), gVar2.toString(), s1Var.d(), s1Var.c(), null, 33248, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
