package u32;

import android.content.Context;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.h30;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h30 f369312d;

    /* renamed from: e */
    public final /* synthetic */ String f369313e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369314f;

    /* renamed from: g */
    public final /* synthetic */ k0 f369315g;

    /* renamed from: h */
    public final /* synthetic */ sf2.y0 f369316h;

    public d0(h30 h30Var, String str, c75.s0 s0Var, k0 k0Var, sf2.y0 y0Var) {
        this.f369312d = h30Var;
        this.f369313e = str;
        this.f369314f = s0Var;
        this.f369315g = k0Var;
        this.f369316h = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert$refreshRefFeed$1$3$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f369312d.getCustom(1);
        kotlin.jvm.internal.o.d(finderJumpInfo);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "onItemClick click, " + this.f369313e + " jumpInfo=" + j42.b0.d(finderJumpInfo), null);
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f369314f.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429616f = this.f369315g.f369371e.S();
        l0Var.f429617g = this.f369316h.f355659d.y0();
        l0Var.f429627q = CdnLogic.kAppTypeTingImage;
        y42.t2.g(t2Var, context, l0Var, 0, this.f369314f, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentBaseConvert$refreshRefFeed$1$3$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
