package ii1;

import com.tencent.mm.plugin.ball.ui.floatball.FloatBallLiveDataSource;
import com.tencent.mm.plugin.ball.ui.floatball.FloatBallLiveList;
import pb3.n0;

/* loaded from: classes10.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f270236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar) {
        super(0);
        this.f270236d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f270236d;
        return new FloatBallLiveList((FloatBallLiveDataSource) ((oh5.n) zVar.f270251q).getValue(), zVar.f270249o, new n0(), zVar);
    }
}
