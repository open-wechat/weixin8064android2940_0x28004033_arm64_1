package pw2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONException;
import vt2.l1;
import vv2.h3;

/* loaded from: classes9.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f331315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f331317g;

    public o(iw2.i iVar, s sVar, int i16, View view) {
        this.f331314d = iVar;
        this.f331315e = sVar;
        this.f331316f = i16;
        this.f331317g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        h3 h3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$bindHistoryConversation$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iw2.i iVar = this.f331314d;
        if (iVar.field_unReadCount != Integer.MAX_VALUE) {
            iVar.field_unReadCount = Integer.MAX_VALUE;
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya().update(iVar.systemRowid, iVar, false);
            ((cw2.m0) bv4.n0.c(cw2.m0.class)).ya().doNotify("single", 4, iVar);
        }
        s.a(this.f331315e, iVar, 7L, this.f331316f);
        l1 l1Var = (l1) bv4.n0.c(l1.class);
        Context context = this.f331317g.getContext();
        ((com.tencent.mm.plugin.game.p0) l1Var).getClass();
        vv2.l1 l1VarI = com.tencent.mm.plugin.game.commlib.i.i();
        if (l1VarI != null && (h3Var = l1VarI.f386573e) != null && !x8.K0(h3Var.f386463d)) {
            aw2.f.u(context, l1VarI.f386573e.f386463d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$bindHistoryConversation$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
