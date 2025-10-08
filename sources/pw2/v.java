package pw2;

import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import java.net.URLEncoder;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f0 f0Var) {
        super(2);
        this.f331343d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        t0 t0Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List result = (List) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        f0 f0Var = this.f331343d;
        if (zBooleanValue) {
            j jVar = f0Var.f331273b;
            jVar.getClass();
            ah0.v.V(new g(jVar, result));
            t0 t0Var2 = f0Var.f331272a;
            if (t0Var2 != null) {
                ah0.v.V(new g0((GameLifeConversationUI) t0Var2));
            }
            if (result.size() < 15 && (t0Var = f0Var.f331272a) != null) {
                GameLifeConversationUI gameLifeConversationUI = (GameLifeConversationUI) t0Var;
                gameLifeConversationUI.f133538i = false;
                gameLifeConversationUI.K6().f284447e.setEnableLoadMore(false);
            }
            ah0.v.V(new t(f0Var));
            f0Var.a();
            int iV = f0Var.f331273b.v();
            long j16 = nw2.a.f314870a;
            GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
            gameLifeSessionStruct.f55504d = 2L;
            gameLifeSessionStruct.f55505e = 202L;
            gameLifeSessionStruct.f55506f = 0L;
            gameLifeSessionStruct.f55507g = 1L;
            gameLifeSessionStruct.f55508h = j16;
            gameLifeSessionStruct.f55515o = iV;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("list_state", iV == 0 ? 2 : 1);
            gameLifeSessionStruct.p(URLEncoder.encode(jSONObject.toString()));
            gameLifeSessionStruct.k();
        } else {
            t0 t0Var3 = f0Var.f331272a;
            if (t0Var3 != null) {
                ah0.v.V(new i0((GameLifeConversationUI) t0Var3));
            }
        }
        return oh5.f0.f319900a;
    }
}
