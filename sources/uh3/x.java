package uh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        super(0);
        this.f373035d = finderRedPacketCoverEditUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373035d;
        pg pgVarA = qg.a(finderRedPacketCoverEditUI);
        return Integer.valueOf(pgVarA.f196354a - (finderRedPacketCoverEditUI.getResources().getDimensionPixelSize(R.dimen.bo) * 2));
    }
}
