package wb3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f390351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f390353f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f390354g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f390355h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f390356i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f390357m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, int i16, int i17, int i18, String str, String str2, String str3, di5.l lVar) {
        super(1);
        this.f390351d = i16;
        this.f390352e = i17;
        this.f390353f = i18;
        this.f390354g = str;
        this.f390355h = str2;
        this.f390356i = str3;
        this.f390357m = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        oh5.f0 f0Var;
        FinderObject finderObject = (FinderObject) obj;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        di5.l lVar = this.f390357m;
        if (finderObject != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bizuin", this.f390351d);
            jSONObject.put("mid", this.f390352e);
            jSONObject.put("idx", this.f390353f);
            jSONObject.put(d4.COL_ID, this.f390354g);
            jSONObject.put("fid", this.f390355h);
            jSONObject.put("action", this.f390356i);
            jm2.o oVar = jm2.o.f281160e;
            jSONObject.put("praiseStatus", oVar.c(finderObject) ? 1 : 0);
            jSONObject.put("praiseNum", oVar.b(finderObject));
            lVar.invoke(jSONObject.toString());
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            lVar.invoke(null);
        }
        return f0Var2;
    }
}
