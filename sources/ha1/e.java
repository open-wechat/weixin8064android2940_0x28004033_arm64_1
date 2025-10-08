package ha1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.ad.jsapi.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Locale;
import rg0.j1;
import wq4.mu6;
import wq4.nu6;

/* loaded from: classes8.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f260227d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f260228e;

    /* renamed from: f, reason: collision with root package name */
    public nu6 f260229f;

    public e() {
        l lVar = new l();
        lVar.f66574a = new mu6();
        lVar.f66575b = new nu6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/weappsearchtitle";
        lVar.f66577d = r.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f260227d = oVarA;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetWeAppSearchTitle", "doScene", null);
        this.f260228e = u0Var;
        return dispatch(sVar, this.f260227d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetWeAppSearchTitle", "onGYNetEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f260229f = (nu6) this.f260227d.f66621b.f66604a;
        u0 u0Var = this.f260228e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        if (this.f260229f.f406032d == null) {
            return;
        }
        r2 r2VarD = j1.u().d();
        r2VarD.x(y2.USERINFO_WXA_SEARCH_INPUT_HINT_LANG_STRING_SYNC, Locale.getDefault().getLanguage());
        r2VarD.x(y2.USERINFO_WXA_SEARCH_INPUT_HINT_CONTENT_STRING_SYNC, this.f260229f.f406032d.f406821d);
        r2VarD.x(y2.USERINFO_WXA_SEARCH_INPUT_HINT_CONTENT_ID_STRING_SYNC, this.f260229f.f406032d.f406822e);
        r2VarD.x(y2.USERINFO_WXA_SEARCH_INPUT_HINT_UPDATE_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
        r2VarD.x(y2.USERINFO_WXA_SEARCH_FROM_DESKTOP_INPUT_HINT_CONTENT_STRING_SYNC, this.f260229f.f406033e.f406821d);
        r2VarD.x(y2.USERINFO_WXA_SEARCH_FROM_DESKTOP_MORE_INPUT_HINT_CONTENT_STRING_SYNC, this.f260229f.f406034f.f406821d);
    }
}
