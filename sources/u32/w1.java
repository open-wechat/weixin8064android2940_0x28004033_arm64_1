package u32;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import fk2.f3;
import java.util.ArrayList;
import wq4.et0;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f369529d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369530e;

    /* renamed from: f */
    public final /* synthetic */ String f369531f;

    /* renamed from: g */
    public final /* synthetic */ sf2.y0 f369532g;

    /* renamed from: h */
    public final /* synthetic */ w2 f369533h;

    public w1(FinderJumpInfo finderJumpInfo, c75.s0 s0Var, String str, sf2.y0 y0Var, w2 w2Var) {
        this.f369529d = finderJumpInfo;
        this.f369530e = s0Var;
        this.f369531f = str;
        this.f369532g = y0Var;
        this.f369533h = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.y0 y0Var = this.f369532g;
        FinderJumpInfo finderJumpInfo = this.f369529d;
        w2 w2Var = this.f369533h;
        c75.s0 s0Var = this.f369530e;
        if (finderJumpInfo == null) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.Eh(context, this.f369531f, this.f369532g, w2Var.f369371e.N(), w2Var.f369371e.W());
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((f3) mVarC).gf(context2, y0Var.f355659d.field_feedId, (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 2, (8 & 32) != 0 ? false : true);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        y42.t2 t2Var = y42.t2.f429717a;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        if (advertisement_info == null || (string = advertisement_info.getString(4)) == null) {
            jt0 promotion_info = y0Var.f355659d.D0().getPromotion_info();
            string = promotion_info != null ? promotion_info.getString(4) : null;
        }
        if (string == null) {
            string = "";
        }
        l0Var.f429626p = string;
        l0Var.f429616f = w2Var.f369371e.S();
        y42.t2.g(t2Var, context3, l0Var, 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
