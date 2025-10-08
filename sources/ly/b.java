package ly;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.g6;
import gf5.s5;
import gf5.x5;
import i40.g0;
import java.util.Iterator;
import jy.c;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class b extends jy.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public boolean a(np.a context, x5 jumpInfo) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        if (jumpInfo.c() == null) {
            return false;
        }
        String appid = jumpInfo.c().getAppid();
        return !(appid == null || appid.length() == 0);
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) throws JSONException {
        String string;
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        if (jumpInfo.c() == null) {
            callback.b("jumpInfo.liteAppInfo is null");
            return;
        }
        s5 s5VarC = jumpInfo.c();
        String appid = s5VarC.getAppid();
        if (appid == null || appid.length() == 0) {
            callback.b("jumpInfo.liteAppInfo.appid is null");
            return;
        }
        String strB = context.f313046b.b().b();
        boolean z16 = strB == null || strB.length() == 0;
        boolean[] zArr = s5VarC.f244164h;
        if (!z16) {
            g0 g0Var = (g0) n0.c(g0.class);
            String strB2 = s5VarC.b();
            String strB3 = context.f313046b.b().b();
            i iVar = (i) g0Var;
            iVar.getClass();
            try {
                JSONObject jSONObjectSd = iVar.sd(strB2);
                JSONObject jSONObjectSd2 = iVar.sd(strB3);
                JSONObject jSONObject = new JSONObject();
                Iterator<String> itKeys = jSONObjectSd.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectSd.get(next));
                }
                Iterator<String> itKeys2 = jSONObjectSd2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectSd2.get(next2));
                }
                string = jSONObject.toString();
            } catch (Exception e16) {
                m2.e("MicroMsg.LiteAppFeatureService", "processQuery fail: " + e16.getMessage(), null);
                string = "";
            }
            s5VarC.f244162f = string;
            zArr[3] = true;
        }
        StringBuilder sb6 = new StringBuilder("jumpLiteApp appid:");
        sb6.append(s5VarC.getAppid());
        sb6.append(" path:");
        sb6.append(zArr[2] ? s5VarC.f244161e : "");
        sb6.append(" query:");
        sb6.append(s5VarC.b());
        m2.j("ECS_O.Router.LiteApp", sb6.toString(), null);
        Bundle bundle = new Bundle();
        bundle.putString("appId", s5VarC.getAppid());
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, zArr[2] ? s5VarC.f244161e : "");
        bundle.putString("query", s5VarC.b());
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean("withDownloadLoading", true);
        ((i) ((g0) n0.c(g0.class))).Zd(context.f313045a, bundle, true, false, new s(), new a(s5VarC, context));
        callback.c();
    }

    @Override // jy.b
    public void c(np.a context, x5 jumpInfo, g6 g6Var, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        callback.b("handlePreload not impl");
    }
}
