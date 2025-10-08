package p42;

import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.zj3;

/* loaded from: classes9.dex */
public final class j0 extends vh5.l implements di5.p {
    public int A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ List D;
    public final /* synthetic */ RenderView E;
    public final /* synthetic */ int F;
    public final /* synthetic */ zj3 G;
    public final /* synthetic */ t H;
    public final /* synthetic */ boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ zj3 f324268J;
    public final /* synthetic */ b K;

    /* renamed from: d, reason: collision with root package name */
    public Object f324269d;

    /* renamed from: e, reason: collision with root package name */
    public Object f324270e;

    /* renamed from: f, reason: collision with root package name */
    public Object f324271f;

    /* renamed from: g, reason: collision with root package name */
    public Object f324272g;

    /* renamed from: h, reason: collision with root package name */
    public Object f324273h;

    /* renamed from: i, reason: collision with root package name */
    public Object f324274i;

    /* renamed from: m, reason: collision with root package name */
    public Object f324275m;

    /* renamed from: n, reason: collision with root package name */
    public Object f324276n;

    /* renamed from: o, reason: collision with root package name */
    public Object f324277o;

    /* renamed from: p, reason: collision with root package name */
    public Object f324278p;

    /* renamed from: q, reason: collision with root package name */
    public Object f324279q;

    /* renamed from: r, reason: collision with root package name */
    public Object f324280r;

    /* renamed from: s, reason: collision with root package name */
    public Object f324281s;

    /* renamed from: t, reason: collision with root package name */
    public long f324282t;

    /* renamed from: u, reason: collision with root package name */
    public long f324283u;

    /* renamed from: v, reason: collision with root package name */
    public int f324284v;

    /* renamed from: w, reason: collision with root package name */
    public int f324285w;

    /* renamed from: x, reason: collision with root package name */
    public int f324286x;

    /* renamed from: y, reason: collision with root package name */
    public int f324287y;

    /* renamed from: z, reason: collision with root package name */
    public int f324288z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(List list, RenderView renderView, int i16, zj3 zj3Var, t tVar, boolean z16, zj3 zj3Var2, b bVar, Continuation continuation) {
        super(2, continuation);
        this.D = list;
        this.E = renderView;
        this.F = i16;
        this.G = zj3Var;
        this.H = tVar;
        this.I = z16;
        this.f324268J = zj3Var2;
        this.K = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j0 j0Var = new j0(this.D, this.E, this.F, this.G, this.H, this.I, this.f324268J, this.K, continuation);
        j0Var.C = obj;
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:364:0x096a, code lost:
    
        r47 = r8;
        r8 = r26;
        r30 = r47;
        r47 = r0;
        r1 = r47;
        r7 = r29;
        r0 = r18;
        r2 = r27;
        r3 = r28;
        r6 = r6;
        r20 = r35;
        r18 = r47;
        r5 = r5;
        r17 = r22;
        r22 = r13;
        r13 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:154:0x03aa, B:161:0x03cf], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:177:0x04df, B:247:0x05bd], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:200:0x0530, B:223:0x0560], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:223:0x0560, B:200:0x0530], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:223:0x0560, B:210:0x0544], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:347:0x099d, B:349:0x09b7], limit reached: 411 */
    /* JADX WARN: Path cross not found for [B:90:0x0228, B:71:0x01ba], limit reached: 411 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0564 A[LOOP:11: B:186:0x0505->B:226:0x0564, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0a40  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0a8d A[LOOP:3: B:359:0x0a87->B:361:0x0a8d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0569 A[EDGE_INSN: B:398:0x0569->B:228:0x0569 BREAK  A[LOOP:11: B:186:0x0505->B:226:0x0564], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v96, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:317:0x07ff -> B:318:0x083a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:323:0x08a6 -> B:324:0x08be). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r47) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
