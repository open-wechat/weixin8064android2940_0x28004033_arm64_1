package pw2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f331325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331326e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331327f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f331328g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f331329h;

    public q(s sVar, iw2.i iVar, int i16, b bVar, View view) {
        this.f331325d = sVar;
        this.f331326e = iVar;
        this.f331327f = i16;
        this.f331328g = bVar;
        this.f331329h = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f331327f;
        s sVar = this.f331325d;
        s.a(sVar, this.f331326e, 2L, i16);
        iw2.i iVar = (iw2.i) this.f331328g.f20435i;
        c cVar = sVar.f331338b;
        if (cVar != null) {
            kotlin.jvm.internal.o.d(iVar);
            View view2 = this.f331329h;
            kotlin.jvm.internal.o.g(view2, "view");
            ((mw2.e) ((dw2.b0) bv4.n0.c(dw2.b0.class))).aa();
            t0 t0Var = ((d0) cVar).f331264a.f331272a;
            if (t0Var != null) {
                String field_sessionId = iVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                String field_selfUserName = iVar.field_selfUserName;
                kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
                String field_talker = iVar.field_talker;
                kotlin.jvm.internal.o.f(field_talker, "field_talker");
                Intent intent = new Intent();
                intent.putExtra("Chat_Self", field_selfUserName);
                intent.putExtra("Chat_User", field_sessionId);
                intent.putExtra("finish_direct", true);
                oq4.l.u(((GameLifeConversationUI) t0Var).getContext(), ".ui.chatting.ChattingUI", intent, null);
                ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).aa(field_talker);
                ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).aa(field_selfUserName);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$onBindViewHolder$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
