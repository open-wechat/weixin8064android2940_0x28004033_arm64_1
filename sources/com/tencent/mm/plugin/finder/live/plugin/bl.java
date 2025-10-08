package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import wq4.kw1;

/* loaded from: classes3.dex */
public final class bl extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f106116d;

    /* renamed from: e */
    public Object f106117e;

    /* renamed from: f */
    public Object f106118f;

    /* renamed from: g */
    public int f106119g;

    /* renamed from: h */
    public /* synthetic */ Object f106120h;

    /* renamed from: i */
    public final /* synthetic */ ll f106121i;

    /* renamed from: m */
    public final /* synthetic */ kw1 f106122m;

    /* renamed from: n */
    public final /* synthetic */ j82.a f106123n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(ll llVar, kw1 kw1Var, j82.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f106121i = llVar;
        this.f106122m = kw1Var;
        this.f106123n = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        bl blVar = new bl(this.f106121i, this.f106122m, this.f106123n, continuation);
        blVar.f106120h = obj;
        return blVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:233:0x019f, code lost:
    
        if ((r21 == null || r21.isEmpty()) == false) goto L234;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x024c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0279 A[Catch: CancellationException -> 0x032c, TryCatch #0 {CancellationException -> 0x032c, blocks: (B:167:0x0059, B:254:0x0251, B:260:0x0273, B:262:0x0279, B:264:0x0291, B:266:0x0297, B:268:0x02a2, B:270:0x02c8, B:263:0x0281, B:257:0x025a, B:259:0x0262, B:170:0x0070, B:173:0x0085, B:175:0x0097, B:176:0x009c, B:179:0x00b4, B:183:0x00c0, B:189:0x00e5, B:191:0x010d, B:193:0x0118, B:196:0x0127, B:198:0x012d, B:200:0x0137, B:205:0x0146, B:209:0x014f, B:213:0x015e, B:217:0x016b, B:219:0x0175, B:224:0x017f, B:228:0x0195, B:234:0x01a1, B:236:0x01b4, B:238:0x01cc, B:242:0x01eb, B:248:0x0216, B:184:0x00cd, B:188:0x00d9), top: B:293:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0281 A[Catch: CancellationException -> 0x032c, TryCatch #0 {CancellationException -> 0x032c, blocks: (B:167:0x0059, B:254:0x0251, B:260:0x0273, B:262:0x0279, B:264:0x0291, B:266:0x0297, B:268:0x02a2, B:270:0x02c8, B:263:0x0281, B:257:0x025a, B:259:0x0262, B:170:0x0070, B:173:0x0085, B:175:0x0097, B:176:0x009c, B:179:0x00b4, B:183:0x00c0, B:189:0x00e5, B:191:0x010d, B:193:0x0118, B:196:0x0127, B:198:0x012d, B:200:0x0137, B:205:0x0146, B:209:0x014f, B:213:0x015e, B:217:0x016b, B:219:0x0175, B:224:0x017f, B:228:0x0195, B:234:0x01a1, B:236:0x01b4, B:238:0x01cc, B:242:0x01eb, B:248:0x0216, B:184:0x00cd, B:188:0x00d9), top: B:293:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0297 A[Catch: CancellationException -> 0x032c, TryCatch #0 {CancellationException -> 0x032c, blocks: (B:167:0x0059, B:254:0x0251, B:260:0x0273, B:262:0x0279, B:264:0x0291, B:266:0x0297, B:268:0x02a2, B:270:0x02c8, B:263:0x0281, B:257:0x025a, B:259:0x0262, B:170:0x0070, B:173:0x0085, B:175:0x0097, B:176:0x009c, B:179:0x00b4, B:183:0x00c0, B:189:0x00e5, B:191:0x010d, B:193:0x0118, B:196:0x0127, B:198:0x012d, B:200:0x0137, B:205:0x0146, B:209:0x014f, B:213:0x015e, B:217:0x016b, B:219:0x0175, B:224:0x017f, B:228:0x0195, B:234:0x01a1, B:236:0x01b4, B:238:0x01cc, B:242:0x01eb, B:248:0x0216, B:184:0x00cd, B:188:0x00d9), top: B:293:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02c8 A[Catch: CancellationException -> 0x032c, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x032c, blocks: (B:167:0x0059, B:254:0x0251, B:260:0x0273, B:262:0x0279, B:264:0x0291, B:266:0x0297, B:268:0x02a2, B:270:0x02c8, B:263:0x0281, B:257:0x025a, B:259:0x0262, B:170:0x0070, B:173:0x0085, B:175:0x0097, B:176:0x009c, B:179:0x00b4, B:183:0x00c0, B:189:0x00e5, B:191:0x010d, B:193:0x0118, B:196:0x0127, B:198:0x012d, B:200:0x0137, B:205:0x0146, B:209:0x014f, B:213:0x015e, B:217:0x016b, B:219:0x0175, B:224:0x017f, B:228:0x0195, B:234:0x01a1, B:236:0x01b4, B:238:0x01cc, B:242:0x01eb, B:248:0x0216, B:184:0x00cd, B:188:0x00d9), top: B:293:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x030f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0321 A[Catch: CancellationException -> 0x032d, TryCatch #1 {CancellationException -> 0x032d, blocks: (B:158:0x0025, B:279:0x0310, B:281:0x0321, B:284:0x0328, B:276:0x02e5, B:250:0x022f), top: B:293:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0328 A[Catch: CancellationException -> 0x032d, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x032d, blocks: (B:158:0x0025, B:279:0x0310, B:281:0x0321, B:284:0x0328, B:276:0x02e5, B:250:0x022f), top: B:293:0x0017 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.h0] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.bl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
