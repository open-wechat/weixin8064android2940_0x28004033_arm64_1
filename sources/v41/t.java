package v41;

import com.tencent.mm.plugin.appbrand.service.c0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f378264d;

    /* renamed from: e */
    public Object f378265e;

    /* renamed from: f */
    public Object f378266f;

    /* renamed from: g */
    public Object f378267g;

    /* renamed from: h */
    public int f378268h;

    /* renamed from: i */
    public final /* synthetic */ JSONObject f378269i;

    /* renamed from: m */
    public final /* synthetic */ u f378270m;

    /* renamed from: n */
    public final /* synthetic */ c0 f378271n;

    /* renamed from: o */
    public final /* synthetic */ int f378272o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(JSONObject jSONObject, u uVar, c0 c0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f378269i = jSONObject;
        this.f378270m = uVar;
        this.f378271n = c0Var;
        this.f378272o = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f378269i, this.f378270m, this.f378271n, this.f378272o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x00cd A[Catch: c -> 0x010d, Exception -> 0x021c, TRY_LEAVE, TryCatch #4 {Exception -> 0x021c, blocks: (B:182:0x00b2, B:184:0x00c1, B:190:0x00cd), top: B:280:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x026e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws org.json.JSONException, v41.c {
        /*
            Method dump skipped, instructions count: 681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
