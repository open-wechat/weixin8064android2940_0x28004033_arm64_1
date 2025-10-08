package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import gf5.jx;
import gf5.kx;
import gf5.o20;
import gf5.vc0;
import gf5.vy;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class ib extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vy f116914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f116915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lb f116916f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f116917g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f116918h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ jx f116919i;

    public ib(vy vyVar, int i16, lb lbVar, TextView textView, int i17, jx jxVar) {
        this.f116914d = vyVar;
        this.f116915e = i16;
        this.f116916f = lbVar;
        this.f116917g = textView;
        this.f116918h = i17;
        this.f116919i = jxVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$updateRadioRecommendDescTextView$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        vy showInfo = this.f116914d;
        LinkedList linkedList = showInfo.f245634e;
        kotlin.jvm.internal.o.f(linkedList, "getCategoryItems(...)");
        int i16 = this.f116915e;
        jx jxVar = (jx) ph5.n0.Y(linkedList, i16);
        lb lbVar = this.f116916f;
        Activity context = lbVar.getContext();
        lbVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (jxVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderProfileHeaderUIC", "handleClickRadioRecommendCategoryItem categoryItem null", null);
        } else {
            boolean[] zArr = jxVar.f241457y1;
            if ((zArr[45] ? jxVar.Z : new kx()).f241760d == 2) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1 a1Var = b32.a1.f11528a;
                Intent intent = new Intent();
                intent.putExtra("key_enter_profile_tab", 6);
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(37, 42, 1200001, intent);
                intent.putExtra("finder_username", (zArr[25] ? jxVar.E : new o20()).b().getFinderUsername());
                intent.putExtra("key_enter_profile_type", 42);
                intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
                intent.putExtra("key_from_comment_scene", 1200001);
                a1Var.t(context, intent);
            } else {
                vj.h9.e(((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka(), context, jxVar, vc0.TingScene_FinderProfilePage, new x74.e(null, 0, 1616, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null), null, 16, null);
            }
        }
        lbVar.getClass();
        TextView radioRecommendDesc = this.f116917g;
        kotlin.jvm.internal.o.g(radioRecommendDesc, "radioRecommendDesc");
        jx categoryItem = this.f116919i;
        kotlin.jvm.internal.o.g(categoryItem, "categoryItem");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        String strY3 = lbVar.Y3(showInfo);
        LinkedList linkedList2 = showInfo.f245634e;
        kotlin.jvm.internal.o.f(linkedList2, "getCategoryItems(...)");
        jx jxVar2 = (jx) ph5.n0.Y(linkedList2, i16);
        String strF = jxVar2 != null ? jxVar2.f() : null;
        if (strF == null) {
            strF = "";
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, ph5.c1.j(new oh5.l("view_id", "tyt_radio_v3_rec_bar"), new oh5.l("currscene", Integer.valueOf(this.f116918h)), new oh5.l("actioncategoryid", categoryItem.c()), new oh5.l("actioncategorytype", Integer.valueOf(categoryItem.f241433n)), new oh5.l("display_usernamelist", strY3), new oh5.l("clk_username", strF)), 5, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$updateRadioRecommendDescTextView$clickableSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setUnderlineText(false);
    }
}
