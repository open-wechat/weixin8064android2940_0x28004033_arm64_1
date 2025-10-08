package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import wq4.al2;

/* loaded from: classes2.dex */
public final class rn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeImageView f98770d;

    /* renamed from: e */
    public final /* synthetic */ sn f98771e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f98772f;

    /* renamed from: g */
    public final /* synthetic */ sf2.i3 f98773g;

    public rn(WeImageView weImageView, sn snVar, c75.s0 s0Var, sf2.i3 i3Var) {
        this.f98770d = weImageView;
        this.f98771e = snVar;
        this.f98772f = s0Var;
        this.f98773g = i3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert$bindOperateLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeImageView weImageView = this.f98770d;
        Object tag = weImageView.getTag(R.id.qco);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean z16 = !(bool != null ? bool.booleanValue() : false);
        c75.s0 s0Var = this.f98772f;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sn snVar = this.f98771e;
        snVar.getClass();
        sf2.i3 i3Var = this.f98773g;
        gl.dd ddVar = i3Var.f355358d;
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgBulletConvert", "[onLikeBullet] isLike=" + z16 + " id=" + ddVar.field_commentId, null);
        d05.z zVar = d05.z.f207384a;
        boolean z17 = context instanceof AppCompatActivity;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
        ld0 ld0Var = new ld0();
        ld0Var.D0().setCommentId(ddVar.field_commentId);
        jm2.w1 w1Var = z16 ? jm2.w1.f281229i : jm2.w1.f281230m;
        long j16 = ddVar.field_objectId;
        String field_objectNonceId = ddVar.field_objectNonceId;
        kotlin.jvm.internal.o.f(field_objectNonceId, "field_objectNonceId");
        int i16 = snVar.f98845h.f99265a;
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.or orVar = (com.tencent.mm.plugin.finder.viewmodel.component.or) zVar.a(appCompatActivity).e(com.tencent.mm.plugin.finder.viewmodel.component.or.class);
        String strH = finderMsgContract.h(orVar != null ? orVar.f127312w == 1 ? 3 : 2 : 0);
        if (!xp2.d.f425846a.a("like")) {
            jm2.m1.f281151h.d(j16, field_objectNonceId, ld0Var, w1Var, i16, null, al2VarJ3, false, null, 0, strH);
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ke(z16, ddVar.field_commentId);
        weImageView.setTag(R.id.qco, Boolean.valueOf(z16));
        Context context2 = s0Var.f20431e;
        gl.dd ddVar2 = i3Var.f355358d;
        if (z16) {
            weImageView.setImageResource(R.raw.icons_filled_good);
            weImageView.setIconColor(context2.getResources().getColor(R.color.Red_100));
            int i17 = ddVar2.field_extFlag;
            Pattern pattern = ah0.v.f3296a;
            ddVar2.field_extFlag = i17 | 128;
            kotlin.jvm.internal.o.d(view);
            j42.a1.d(view);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_star_new);
            weImageView.setIconColor(context2.getResources().getColor(R.color.FG_0));
            int i18 = ddVar2.field_extFlag;
            Pattern pattern2 = ah0.v.f3296a;
            ddVar2.field_extFlag = i18 & (-129);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert$bindOperateLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
