package uh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBarExtend;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        super(0);
        this.f373031d = finderRedPacketCoverEditUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerThumbSeekBarExtend) this.f373031d.findViewById(R.id.p0o);
    }
}
