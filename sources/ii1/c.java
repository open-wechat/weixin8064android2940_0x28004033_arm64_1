package ii1;

import c75.r;
import com.tencent.mm.plugin.ball.ui.floatball.FloatBallLiveList;
import com.tencent.mm.sdk.platformtools.m2;
import ei1.a;
import pb3.t0;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f270195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(z zVar) {
        super(0);
        this.f270195d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        t0 t0Var = new t0((FloatBallLiveList) ((oh5.n) this.f270195d.f270252r).getValue(), new c75.s() { // from class: com.tencent.mm.plugin.ball.ui.floatball.FloatBallRecyclerViewHelperV2$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "type: " + type, null);
                return new a();
            }
        }, false, 4, null);
        t0Var.setHasStableIds(true);
        return t0Var;
    }
}
