package nd4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f310446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f310447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f310448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(kotlin.jvm.internal.g0 g0Var, c1 c1Var, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f310446d = g0Var;
        this.f310447e = c1Var;
        this.f310448f = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        long j16 = this.f310446d.f292780d;
        xg.b bVar = this.f310447e.f436320l;
        float fB = x.b(j16, bVar != null ? bVar.f423250n : 0L);
        StringBuilder sb6 = new StringBuilder("thread r: REMAINS(");
        kotlin.jvm.internal.f0 f0Var = this.f310448f;
        sb6.append(f0Var.f292775d);
        sb6.append(") = ");
        sb6.append(fB);
        m2.j("MicroMsg.VoIPProfileReport", sb6.toString(), null);
        subJson.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "REMAINS");
        subJson.put("count", f0Var.f292775d);
        subJson.put("cpuLoad", Float.valueOf(fB));
        return oh5.f0.f319900a;
    }
}
