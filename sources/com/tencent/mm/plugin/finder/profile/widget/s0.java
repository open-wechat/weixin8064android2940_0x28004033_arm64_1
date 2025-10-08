package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import java.util.ArrayList;
import wq4.rv1;
import wq4.ym2;
import yc2.n4;

/* loaded from: classes2.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f117843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f117844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117845g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f117846h;

    public s0(s1 s1Var, String str, rv1 rv1Var, b32.s1 s1Var2, String str2) {
        this.f117842d = s1Var;
        this.f117843e = str;
        this.f117844f = rv1Var;
        this.f117845g = s1Var2;
        this.f117846h = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f117842d;
        boolean z16 = s1Var.f117851d;
        rv1 rv1Var = this.f117844f;
        if (z16) {
            AppCompatActivity activity = s1Var.f117849b;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((com.tencent.mm.plugin.finder.member.preview.b0) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.member.preview.b0.class)).L3(this.f117843e, rv1Var, s1Var.f117859l);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (s1Var.B) {
            s1Var.f117859l.performClick();
        } else {
            Intent intent = new Intent();
            b32.s1 s1Var2 = this.f117845g;
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", s1Var2 != null ? s1Var2.O0() : "");
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", rv1Var.toByteArray());
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", true);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", rv1Var.getInteger(14) == 1);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jc(s1Var.f117849b, intent, CdnLogic.kMediaTypeBeatificFile);
            lf0.g gVar = new lf0.g();
            gVar.s("source_type", 0);
            gVar.s("ref_page_type", this.f117846h);
            lf0.g gVar2 = new lf0.g();
            ym2 ym2VarA = md2.o.a(rv1Var);
            gVar2.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
            gVar2.o("ui_position", 1);
            gVar.o("notice_type", 1);
            bv4.m mVarC = bv4.n0.c(y00.w0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0.f4((y00.w0) mVarC, n4.f434181q, this.f117843e, 0L, 0, s1Var.f117853f, null, null, null, null, (rv1Var == null || (string = rv1Var.getString(3)) == null) ? "" : string, gVar.toString(), rv1Var.getString(4), gVar2.toString(), s1Var.d(), s1Var.c(), null, 33248, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget$handleFinderLiveNoticeInfo$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
