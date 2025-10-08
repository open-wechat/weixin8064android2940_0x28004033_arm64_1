package v44;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.y;
import b54.x;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;
import ph5.b0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes9.dex */
public final class v implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public r3 f378337d;

    public v(di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        ((Number) obj2).intValue();
        y44.e item = (y44.e) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        String strGa = ((vx2.q) ((wx2.e) n0.c(wx2.e.class))).ga(item.field_hash_username, 1);
        m2.j("MicroMsg.TextStatus.TextStatusGreetingClickListener", "openTextStateChatting hashUserName:%s changeUserName:%s", item.field_hash_username, strGa);
        if (strGa == null || wk5.n0.K(strGa)) {
            b64.r rVarDa = ((x) n0.c(x.class)).da(item.field_session_id);
            if (rVarDa != null && rVarDa.field_canTalk == 1) {
                x xVar = (x) n0.c(x.class);
                String str = item.field_session_id;
                String str2 = item.field_encUsername;
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                xVar.ga(str, str2, context);
                y44.k kVar = y44.m.f429761f;
                String field_session_id = item.field_session_id;
                kotlin.jvm.internal.o.f(field_session_id, "field_session_id");
                kVar.d(field_session_id, 102);
            } else {
                Context context2 = view.getContext();
                bv4.m mVarC = n0.c(x.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                u uVar = new u(this, context2, item);
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                w44.a aVar = new w44.a(b0.c(new oh5.l(item.field_session_id, item.field_encUsername)), false);
                s1 s1VarD = j1.d();
                kotlin.jvm.internal.o.f(s1VarD, "getNetSceneQueue(...)");
                z44.a.a(s1VarD, aVar, (y) context2, new b54.t(aVar, uVar));
                this.f378337d = e1.O(context2, context2.getString(R.string.f46439vx), 3, context2.getString(R.string.f46439vx), false, true, new t(aVar));
            }
        } else {
            x xVar2 = (x) n0.c(x.class);
            Context context3 = view.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            kotlin.jvm.internal.o.d(strGa);
            xVar2.ma(context3, strGa);
        }
        return f0.f319900a;
    }
}
