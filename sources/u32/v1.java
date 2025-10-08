package u32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import java.util.ArrayList;
import wq4.et0;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f369511d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369512e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f369513f;

    /* renamed from: g */
    public final /* synthetic */ w2 f369514g;

    public v1(FinderJumpInfo finderJumpInfo, c75.s0 s0Var, sf2.y0 y0Var, w2 w2Var) {
        this.f369511d = finderJumpInfo;
        this.f369512e = s0Var;
        this.f369513f = y0Var;
        this.f369514g = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string2 = null;
        FinderJumpInfo finderJumpInfo = this.f369511d;
        c75.s0 s0Var = this.f369512e;
        sf2.y0 y0Var = this.f369513f;
        if (finderJumpInfo == null) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            String strE1 = y0Var.f355659d.e1();
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.Ye(strE1, context);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            if (jzVar != null) {
                ((f3) bv4.n0.c(f3.class)).ya(1, y0Var.f355659d.field_feedId, jzVar.J3(), 2, y0Var.f355659d.e1());
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        y42.t2 t2Var = y42.t2.f429717a;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        et0 advertisement_info = y0Var.f355659d.D0().getAdvertisement_info();
        if (advertisement_info == null || (string = advertisement_info.getString(4)) == null) {
            jt0 promotion_info = y0Var.f355659d.D0().getPromotion_info();
            if (promotion_info != null) {
                string2 = promotion_info.getString(4);
            }
        } else {
            string2 = string;
        }
        if (string2 == null) {
            string2 = "";
        }
        l0Var.f429626p = string2;
        l0Var.f429616f = this.f369514g.f369371e.S();
        y42.t2.g(t2Var, context3, l0Var, 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
