package i52;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.z8;
import y42.t2;

/* loaded from: classes2.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267059d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f267060e;

    /* renamed from: f */
    public final /* synthetic */ Context f267061f;

    public e0(FinderProfileCardFragment finderProfileCardFragment, FinderJumpInfo finderJumpInfo, Context context) {
        this.f267059d = finderProfileCardFragment;
        this.f267060e = finderJumpInfo;
        this.f267061f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onAbnormalAccount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        FinderProfileCardFragment finderProfileCardFragment = this.f267059d;
        z8VarKe.D("PersonalCenterBanEntry", finderProfileCardFragment.f104298p);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        FinderJumpInfo finderJumpInfo = this.f267060e;
        if (finderJumpInfo != null) {
            t2.g(t2.f429717a, this.f267061f, new y42.l0(finderJumpInfo), 0, null, 12, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Context context = this.f267061f;
            q12.b bVarT = k12.a.T(k12.b.f285577e, finderProfileCardFragment.f104298p, false, 2, null);
            if (bVarT == null || (string = bVarT.D0().getString(32)) == null) {
                f0Var2 = null;
            } else {
                m2.j("MicroMsg.UIComponentFragment", "[handleJumpError] jumpJson=".concat(string), null);
                q52.o oVar = new q52.o();
                Context context2 = view.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                oVar.d((MMActivity) context2, 0, string, 0);
            }
            if (f0Var2 == null) {
                String str = finderProfileCardFragment.f104298p;
                Intent intent = new Intent();
                intent.putExtra("finder_username", str);
                intent.putExtra("KEY_FINDER_SELF_FLAG", true);
                fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$onAbnormalAccount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
