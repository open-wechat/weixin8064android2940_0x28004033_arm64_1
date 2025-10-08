package w91;

import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import ok0.t;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f389884d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f389885e;

    /* renamed from: f */
    public final /* synthetic */ l f389886f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f389887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, JSONObject jSONObject, l lVar, di5.l lVar2) {
        super(0);
        this.f389884d = pVar;
        this.f389885e = jSONObject;
        this.f389886f = lVar;
        this.f389887g = lVar2;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f389884d;
        if (pVar.f389901c == null) {
            m2.j("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], mbBizHandle  is null", null);
        } else {
            JSONObject jSONObject = this.f389885e;
            String strOptString = jSONObject.optString("frameSetName");
            String strOptString2 = jSONObject.optString("frameSetData");
            String strOptString3 = jSONObject.optString("frameSetRootPath");
            int iOptInt = jSONObject.optInt("viewId");
            kotlin.jvm.internal.o.d(strOptString3);
            qk0.d dVar = new qk0.d(strOptString3, "", 0, 0, 12, null);
            t tVar = (t) n0.c(t.class);
            qk0.c cVar = pVar.f389901c;
            kotlin.jvm.internal.o.d(cVar);
            FrameLayout frameLayout = (FrameLayout) ((oh5.n) pVar.f389903e).getValue();
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            ((uk0.m) tVar).da(cVar, dVar, frameLayout, strOptString, strOptString2, iOptInt, new j(this.f389886f, this.f389884d, strOptString, strOptString3, strOptString2, this.f389887g));
        }
        return f0.f319900a;
    }
}
