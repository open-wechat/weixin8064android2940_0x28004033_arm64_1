package uh3;

import com.tencent.mm.plugin.mmsight.segment.FinderSliderSeekBar;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBarExtend;
import com.tencent.mm.plugin.mmsight.segment.l0;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f373022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f373023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI, String str, long j16) {
        super(0);
        this.f373021d = finderRedPacketCoverEditUI;
        this.f373022e = str;
        this.f373023f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373021d;
        a aVar = finderRedPacketCoverEditUI.f146406n;
        if (aVar != null) {
            aVar.u(finderRedPacketCoverEditUI.f146409q, finderRedPacketCoverEditUI.f146410r);
        }
        long j16 = finderRedPacketCoverEditUI.f146402g;
        long j17 = finderRedPacketCoverEditUI.f146403h;
        StringBuilder sb6 = new StringBuilder("attachThumbSeekBar duration:");
        long j18 = this.f373023f;
        sb6.append(j18);
        sb6.append(" min:");
        sb6.append(j16);
        sb6.append(" max:");
        sb6.append(j17);
        m2.j("FinderRedPacketCoverEditUI", sb6.toString(), null);
        finderRedPacketCoverEditUI.M6().setOnPreparedListener(e.f373006a);
        finderRedPacketCoverEditUI.M6().setThumbBarSeekListener(new f(finderRedPacketCoverEditUI));
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtendM6 = finderRedPacketCoverEditUI.M6();
        recyclerThumbSeekBarExtendM6.f140086e = (int) j18;
        recyclerThumbSeekBarExtendM6.f140096r = j17;
        recyclerThumbSeekBarExtendM6.f140097s = j16;
        recyclerThumbSeekBarExtendM6.f140098t = 500L;
        if (j18 <= j16) {
            FinderSliderSeekBar finderSliderSeekBar = recyclerThumbSeekBarExtendM6.f140095q;
            if (finderSliderSeekBar == null) {
                kotlin.jvm.internal.o.o("innerSeekBar");
                throw null;
            }
            finderSliderSeekBar.f140138f = true;
        }
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtendM62 = finderRedPacketCoverEditUI.M6();
        recyclerThumbSeekBarExtendM62.getClass();
        String path = this.f373022e;
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("RecyclerThumbSeekBar", "initAsync %s", path);
        if (x8.K0(path) || !w6.k(path)) {
            x3.h(new l0(recyclerThumbSeekBarExtendM62));
        } else {
            recyclerThumbSeekBarExtendM62.f140085d = path;
            recyclerThumbSeekBarExtendM62.post(recyclerThumbSeekBarExtendM62.f140100v);
        }
        return oh5.f0.f319900a;
    }
}
