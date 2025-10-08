package uh3;

import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBarExtend;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        super(2);
        this.f373020d = finderRedPacketCoverEditUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        if (jLongValue % 1000 == 0) {
            m2.j("FinderRedPacketCoverEditUI", "loadVideo onProgressChange " + jLongValue + '/' + jLongValue2, null);
        }
        int i16 = FinderRedPacketCoverEditUI.f146399u;
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtendM6 = this.f373020d.M6();
        if (recyclerThumbSeekBarExtendM6 != null) {
            recyclerThumbSeekBarExtendM6.setCurrentCursorPosition(jLongValue / jLongValue2);
        }
        return oh5.f0.f319900a;
    }
}
