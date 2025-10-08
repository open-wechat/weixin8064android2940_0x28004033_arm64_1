package uh3;

import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373024d;

    /* renamed from: e */
    public final /* synthetic */ String f373025e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI, String str) {
        super(1);
        this.f373024d = finderRedPacketCoverEditUI;
        this.f373025e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373024d;
        finderRedPacketCoverEditUI.f146409q = 0L;
        long j16 = finderRedPacketCoverEditUI.f146403h;
        if (jLongValue <= j16) {
            j16 = jLongValue;
        }
        finderRedPacketCoverEditUI.f146410r = j16;
        ah0.v.V(new o(finderRedPacketCoverEditUI, this.f373025e, jLongValue));
        return oh5.f0.f319900a;
    }
}
