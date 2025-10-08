package ub2;

import ah0.v;
import com.tencent.mm.plugin.finder.live.model.danmakuitem.LiveFreeFloatMsgConvert;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes3.dex */
public final class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveFreeFloatMsgConvert f371848d;

    public q(LiveFreeFloatMsgConvert liveFreeFloatMsgConvert) {
        this.f371848d = liveFreeFloatMsgConvert;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        v.V(new p(this.f371848d));
        return true;
    }
}
