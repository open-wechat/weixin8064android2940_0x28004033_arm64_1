package y62;

import wq4.d52;

/* loaded from: classes.dex */
public final class l5 extends qb2.y8 {
    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        d52 result = (d52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        if ((result.getInteger(0) & 1) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderGestureEffectVisitorDataController", "#polling success MMFinderLiveesourceLoadFlag_Gesture", null);
            h82.a0.f259810a.b(result.getList(1), false);
        }
    }
}
