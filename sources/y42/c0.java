package y42;

import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f429504d;

    /* renamed from: e, reason: collision with root package name */
    public Object f429505e;

    /* renamed from: f, reason: collision with root package name */
    public int f429506f;

    /* renamed from: g, reason: collision with root package name */
    public int f429507g;

    /* renamed from: h, reason: collision with root package name */
    public int f429508h;

    /* renamed from: i, reason: collision with root package name */
    public int f429509i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f429510m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f429511n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f429512o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f429513p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f429514q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ i0 f429515r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f429516s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ al2 f429517t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f429518u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(List list, int i16, int i17, int i18, i0 i0Var, String str, al2 al2Var, com.tencent.mm.protobuf.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f429511n = list;
        this.f429512o = i16;
        this.f429513p = i17;
        this.f429514q = i18;
        this.f429515r = i0Var;
        this.f429516s = str;
        this.f429517t = al2Var;
        this.f429518u = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c0 c0Var = new c0(this.f429511n, this.f429512o, this.f429513p, this.f429514q, this.f429515r, this.f429516s, this.f429517t, this.f429518u, continuation);
        c0Var.f429510m = obj;
        return c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:0|2|(1:(1:(1:(4:7|197|126|(2:128|(18:130|(2:131|(3:133|(1:135)(1:136)|(1:221)(1:139))(2:220|140))|141|(1:143)(1:144)|(1:146)(1:147)|148|(1:157)(12:152|(0)(1:156)|(1:169)(5:160|(1:162)(1:163)|164|(1:166)(1:167)|168)|170|(4:173|(1:225)(6:223|175|(1:177)(1:178)|(1:180)(1:181)|182|226)|224|171)|222|183|(3:185|(2:188|186)|227)|189|(1:191)(1:192)|193|(1:195)(4:196|197|126|(2:200|201)(0)))|158|(0)(0)|170|(1:171)|222|183|(0)|189|(0)(0)|193|(0)(0))(2:198|199))(0))(2:8|9))(7:10|208|11|12|54|75|(5:77|(4:80|(1:231)(3:228|83|232)|230|78)|229|84|85)(6:86|(1:88)(1:89)|(4:91|(3:94|(6:97|(2:98|(3:100|(2:102|238)(2:103|237)|(1:236)(1:239))(2:235|106))|107|(1:118)(1:117)|(2:234|120)(1:121)|95)|233)|93|(1:123))(1:124)|125|126|(0)(0))))(1:15))(4:16|(1:18)|19|(2:21|(1:23)))|24|(1:26)|27|(1:29)|214|30|31|212|32|33|206|34|(1:36)|37|(1:39)(1:40)|41|42|202|43|44|216|45|46|218|47|48|204|49|50|210|51|(1:53)|54|75|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01e0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01e3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01e4, code lost:
    
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
        r46 = " commentScene=";
        r15 = r3;
        r44 = " triggerScene=";
        r45 = r5;
        r18 = r6;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f6, code lost:
    
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
        r46 = " commentScene=";
        r15 = r3;
        r44 = " triggerScene=";
        r45 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0202, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0206, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0207, code lost:
    
        r45 = r5;
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
        r46 = " commentScene=";
        r15 = r3;
        r44 = " triggerScene=";
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0214, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0215, code lost:
    
        r44 = " triggerScene=";
        r45 = r5;
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
        r46 = " commentScene=";
        r15 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0222, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0223, code lost:
    
        r15 = r3;
        r44 = " triggerScene=";
        r45 = r5;
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
        r46 = " commentScene=";
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x022f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0230, code lost:
    
        r46 = " commentScene=";
        r15 = r3;
        r44 = " triggerScene=";
        r45 = r5;
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x023c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x023d, code lost:
    
        r46 = " commentScene=";
        r15 = r3;
        r44 = " triggerScene=";
        r45 = r5;
        r8 = null;
        r47 = "getObject_async_info_map(...)";
        r12 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:93:0x034a, B:94:0x034f], limit reached: 235 */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02e7  */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.tencent.mm.protobuf.e] */
    /* JADX WARN: Type inference failed for: r7v6, types: [wq4.vq0] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object[], kotlinx.coroutines.q2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:196:0x05a4 -> B:197:0x05a8). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r49) {
        /*
            Method dump skipped, instructions count: 1469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
