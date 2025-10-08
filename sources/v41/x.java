package v41;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.t8;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f378282d;

    /* renamed from: e */
    public final /* synthetic */ boolean f378283e;

    /* renamed from: f */
    public final /* synthetic */ y f378284f;

    /* renamed from: g */
    public final /* synthetic */ Context f378285g;

    /* renamed from: h */
    public final /* synthetic */ int f378286h;

    /* renamed from: i */
    public final /* synthetic */ String f378287i;

    /* renamed from: m */
    public final /* synthetic */ String f378288m;

    /* renamed from: n */
    public final /* synthetic */ t8 f378289n;

    /* renamed from: o */
    public final /* synthetic */ int f378290o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z16, y yVar, Context context, int i16, String str, String str2, t8 t8Var, int i17, Continuation continuation) {
        super(2, continuation);
        this.f378283e = z16;
        this.f378284f = yVar;
        this.f378285g = context;
        this.f378286h = i16;
        this.f378287i = str;
        this.f378288m = str2;
        this.f378289n = t8Var;
        this.f378290o = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f378283e, this.f378284f, this.f378285g, this.f378286h, this.f378287i, this.f378288m, this.f378289n, this.f378290o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:160|162|(1:303)|(3:164|314|(2:166|(5:168|169|233|311|(2:235|(16:237|(2:240|238)|319|241|242|308|243|244|245|246|312|247|248|249|297|298)(2:260|261))(2:262|263))(2:170|171))(2:172|173))(2:180|(14:317|182|183|305|184|185|310|186|187|315|188|189|190|(1:192))(8:224|(1:226)(1:227)|(1:229)|230|(1:232)|233|311|(0)(0)))|193|(0)(0)|(0)|230|(0)|233|311|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0224, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0226, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0229, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0162 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0169 A[Catch: Exception -> 0x00a8, c -> 0x00af, d -> 0x00b8, TryCatch #11 {Exception -> 0x00a8, blocks: (B:233:0x0163, B:235:0x0169, B:237:0x016d, B:238:0x0178, B:240:0x017e, B:241:0x018a, B:243:0x019c, B:244:0x019f, B:245:0x01a9, B:193:0x00a4, B:230:0x014b, B:190:0x009d, B:224:0x0127), top: B:303:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0212 A[Catch: Exception -> 0x0224, c -> 0x0226, d -> 0x0229, TryCatch #19 {d -> 0x0229, c -> 0x0226, Exception -> 0x0224, blocks: (B:249:0x01c0, B:260:0x01d9, B:261:0x0211, B:262:0x0212, B:263:0x0223), top: B:311:0x0167 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x02ea  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v17, types: [wq4.fr3] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.tencent.mm.plugin.appbrand.jsapi.j0] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.plugin.appbrand.jsapi.j0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.tencent.mm.plugin.appbrand.jsapi.m] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.tencent.mm.plugin.appbrand.jsapi.m] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws org.json.JSONException, v41.c {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
