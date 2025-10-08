package ki3;

import wq4.lj0;

/* loaded from: classes13.dex */
public final class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f290147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh3.f0 f290148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ei3.r f290149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ei3.s f290150g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ lj0 f290151h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f290152i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f290153m;

    public n4(r4 r4Var, xh3.f0 f0Var, ei3.r rVar, ei3.s sVar, lj0 lj0Var, long j16, int i16) {
        this.f290147d = r4Var;
        this.f290148e = f0Var;
        this.f290149f = rVar;
        this.f290150g = sVar;
        this.f290151h = lj0Var;
        this.f290152i = j16;
        this.f290153m = i16;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(6:4|(1:10)(1:9)|11|(1:17)(1:16)|18|(1:20)(1:21))|22|208|23|(1:25)|26|27|(1:197)|(7:206|29|(5:204|31|(6:33|34|35|(1:41)(1:40)|(7:47|(1:53)(1:52)|(1:55)(1:56)|(1:58)(1:59)|60|(1:62)(1:63)|64)(1:46)|65)(4:69|210|70|(1:72)(8:74|75|76|77|193|78|83|(7:85|(7:87|88|200|89|90|91|92)(1:95)|96|(1:98)(1:99)|(1:101)|(1:107)(1:106)|(1:109))(0)))|73|(4:103|105|107|(0))(0))(0)|185|(2:187|(1:189)(1:190))|191|192)(1:114)|115|202|(4:195|117|118|119)(2:122|(4:131|132|203|(9:134|135|(6:137|212|138|139|198|140)(1:143)|(6:145|(1:151)(1:150)|(1:153)(1:154)|(1:156)(1:157)|158|(1:160)(2:161|(1:163)(1:164)))|165|(1:167)(1:168)|169|170|171)(2:174|175))(5:(1:128)(1:127)|(1:130)(0)|132|203|(0)(0)))|185|(0)|191|192|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x06aa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04bc A[Catch: Exception -> 0x06ad, TryCatch #2 {Exception -> 0x06ad, blocks: (B:35:0x00cb, B:37:0x00d5, B:43:0x00e1, B:46:0x00ec, B:65:0x016e, B:103:0x04b0, B:109:0x04bc, B:47:0x010c, B:49:0x0114, B:55:0x0122, B:58:0x012d, B:60:0x0136, B:62:0x014b, B:64:0x0152, B:63:0x014e, B:59:0x0132, B:56:0x0127, B:72:0x01bb, B:92:0x03d2, B:96:0x041f, B:98:0x042c, B:101:0x04a3, B:99:0x0495, B:114:0x04dc), top: B:197:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x057e A[Catch: Exception -> 0x06aa, TryCatch #5 {Exception -> 0x06aa, blocks: (B:119:0x04ff, B:122:0x0517, B:125:0x053e, B:130:0x0549, B:132:0x05ae, B:134:0x05d5, B:131:0x057e), top: B:202:0x04f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05d5 A[Catch: Exception -> 0x06aa, TRY_LEAVE, TryCatch #5 {Exception -> 0x06aa, blocks: (B:119:0x04ff, B:122:0x0517, B:125:0x053e, B:130:0x0549, B:132:0x05ae, B:134:0x05d5, B:131:0x057e), top: B:202:0x04f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x06a0 A[Catch: Exception -> 0x06a8, TryCatch #6 {Exception -> 0x06a8, blocks: (B:171:0x0698, B:174:0x06a0, B:175:0x06a7), top: B:203:0x05d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x041e  */
    /* JADX WARN: Type inference failed for: r0v22, types: [kk3.c0] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v50, types: [android.graphics.Point] */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r5v0, types: [xh3.f0] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [long] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.n4.run():void");
    }
}
