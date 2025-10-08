package rq0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348493d;

    /* renamed from: e */
    public int f348494e;

    /* renamed from: f */
    public int f348495f;

    /* renamed from: g */
    public Object f348496g;

    /* renamed from: h */
    public int f348497h;

    /* renamed from: i */
    public final /* synthetic */ la f348498i;

    /* renamed from: m */
    public final /* synthetic */ List f348499m;

    /* renamed from: n */
    public final /* synthetic */ di5.a f348500n;

    /* renamed from: o */
    public final /* synthetic */ di5.a f348501o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(la laVar, List list, di5.a aVar, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f348498i = laVar;
        this.f348499m = list;
        this.f348500n = aVar;
        this.f348501o = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x9(this.f348498i, this.f348499m, this.f348500n, this.f348501o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:351:0x029f, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:199:0x0067, B:226:0x00b0], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:218:0x009c, B:211:0x0091], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:220:0x009f, B:223:0x00ab], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:223:0x00ab, B:209:0x008b], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:310:0x0268, B:312:0x026c], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:312:0x026c, B:310:0x0268], limit reached: 176 */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0268 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x026f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[LOOP:1: B:200:0x006b->B:363:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [bo0.c] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v3, types: [bo0.e] */
    /* JADX WARN: Type inference failed for: r11v4, types: [bo0.b] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:319:0x0295 -> B:321:0x0298). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:325:0x02a9 -> B:322:0x029f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.x9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
