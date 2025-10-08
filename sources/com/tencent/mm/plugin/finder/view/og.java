package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Arrays;
import wq4.jt0;
import wq4.yw3;

/* loaded from: classes2.dex */
public final class og implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vg f124746d;

    public og(vg vgVar) {
        this.f124746d = vgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vg vgVar = this.f124746d;
        jt0 jt0Var = vgVar.f125182f;
        if (jt0Var == null || (string = jt0Var.getString(6)) == null) {
            string = "";
        }
        Context context = vgVar.f125179c;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        long j16 = vgVar.f125180d;
        String str = String.format("t=weixin_report/w_type&scene=%s&wechat_real_lang=%s&content_ID=%s&commentscene=%s", Arrays.copyOf(new Object[]{58, strD, ah0.v.t(j16), Integer.valueOf(i16)}, 4));
        kotlin.jvm.internal.o.f(str, "format(...)");
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(j16, i16);
        if (strMd.length() > 0) {
            str = String.format(str.concat("&session_buffer=%s"), Arrays.copyOf(new Object[]{strMd}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str2 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126832o;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            str = String.format(str.concat("&context_id=%s"), Arrays.copyOf(new Object[]{str2}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        if (string.length() > 0) {
            str = String.format(str.concat("&promotion_id=%s"), Arrays.copyOf(new Object[]{string}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        y42.t2 t2Var = y42.t2.f429717a;
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        yw3 yw3Var = new yw3();
        yw3Var.set(0, "wxalite949d20096e938e0a9b88fb5793431a26");
        yw3Var.set(2, str);
        finderJumpInfo.setLite_app_info(yw3Var);
        y42.t2.I(t2Var, context, new y42.l0(finderJumpInfo), null, null, null, 28, null);
        vgVar.dismiss();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("feedid", ah0.v.t(vgVar.f125180d));
        lVarArr[1] = new oh5.l("ad_label_option_type", 3);
        String string2 = vgVar.f125182f.getString(4);
        lVarArr[2] = new oh5.l("promotion_buffer", string2 != null ? string2 : "");
        ((kq1.a) vVar).gc("promotion_comment_ad_label_option", "view_clk", ph5.c1.j(lVarArr), 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
