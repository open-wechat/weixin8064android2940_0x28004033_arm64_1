package u64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f370384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(h0 h0Var) {
        super(1);
        this.f370384d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h0 h0Var;
        r64.a aVar;
        y64.b it = (y64.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y64.v vVar = (y64.v) it;
        y64.c cVar = vVar.f432460c;
        long propertyLong = cVar != null ? ((y64.f0) cVar).getPropertyLong(205) : 0L;
        y64.c cVar2 = vVar.f432460c;
        int videoWidth = cVar2 != null ? ((y64.f0) cVar2).getVideoWidth() : 0;
        y64.c cVar3 = vVar.f432460c;
        int videoHeight = cVar3 != null ? ((y64.f0) cVar3).getVideoHeight() : 0;
        h0 h0Var2 = this.f370384d;
        r64.a aVar2 = vVar.f432461d;
        h0Var2.f370330y = aVar2;
        if (videoWidth > 0 && videoHeight > 0 && propertyLong >= 0) {
            if (aVar2 != null) {
                aVar2.f342886v = videoWidth;
            }
            if (aVar2 != null) {
                aVar2.f342887w = videoHeight;
            }
            h0Var2.f370315j = videoWidth;
            this.f370384d.f370316k = videoHeight;
            r64.a aVar3 = this.f370384d.f370330y;
            if (aVar3 != null) {
                aVar3.f342875k = (int) propertyLong;
            }
        }
        if ((!this.f370384d.f370329x.isEmpty()) && (aVar = (h0Var = this.f370384d).f370330y) != null) {
            h0Var.f370331z = h0Var.f370329x.indexOf(aVar);
        }
        m2.j(this.f370384d.f370306a, "onPlayStarted player width:" + videoWidth + ", height:" + videoHeight + ", rotate: " + propertyLong + ", currentMediaInfoIndex:" + this.f370384d.f370331z + ", playerPosition:" + vVar.o(), null);
        return oh5.f0.f319900a;
    }
}
