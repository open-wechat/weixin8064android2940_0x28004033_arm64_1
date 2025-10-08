package uh3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        super(0);
        this.f373034d = finderRedPacketCoverEditUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f373034d.findViewById(R.id.qsn);
    }
}
