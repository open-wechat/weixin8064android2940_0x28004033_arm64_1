package nd2;

import com.tencent.mm.autogen.events.LiveConfigClickEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.wi;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import qb2.nc;
import wq4.jb1;
import wq4.lu1;
import y62.iv;
import zd2.t4;

/* loaded from: classes9.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f310181d = new i3();

    public i3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        return new IListener<LiveConfigClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.utils.fake.LiveConfigDebug$configEventListener$2$1
            {
                this.__eventId = -313050608;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                t4 t4Var;
                iv ivVar;
                iv ivVar2;
                iv ivVar3;
                LiveConfigClickEvent event = (LiveConfigClickEvent) iEvent;
                o.g(event, "event");
                i2 i2Var = null;
                wi wiVar = event.f51819g;
                Integer numValueOf = wiVar != null ? Integer.valueOf(wiVar.f214469a) : null;
                if (numValueOf != null && numValueOf.intValue() == 3) {
                    LiveRoomControllerStore liveRoomControllerStore = nc.F;
                    if (liveRoomControllerStore != null && (ivVar3 = (iv) liveRoomControllerStore.controller(iv.class)) != null) {
                        lu1 lu1Var = new lu1();
                        lu1Var.f404404d = 0;
                        lu1Var.f404406f = "\u5b89\u5168\u6253\u51fbtoast title";
                        lu1Var.f404407g = "\u5b89\u5168\u6253\u51fbtoast content";
                        lu1Var.f404412o = "\u5b89\u5168\u6253\u51fbtoast short_content";
                        lu1Var.f404408h = "btn_title";
                        ivVar3.R3(lu1Var);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    LiveRoomControllerStore liveRoomControllerStore2 = nc.F;
                    if (liveRoomControllerStore2 != null && (ivVar2 = (iv) liveRoomControllerStore2.controller(iv.class)) != null) {
                        ivVar2.O3();
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    LiveRoomControllerStore liveRoomControllerStore3 = nc.F;
                    if (liveRoomControllerStore3 != null && (ivVar = (iv) liveRoomControllerStore3.controller(iv.class)) != null) {
                        lu1 lu1Var2 = new lu1();
                        lu1Var2.f404404d = 2;
                        lu1Var2.f404407g = "\u8fd9\u662f\u6d4b\u8bd5\u6587\u6848\uff0c\u4e0d\u662f\u540e\u53f0\u4e0b\u53d1\u6587\u6848";
                        lu1Var2.f404408h = "test";
                        lu1Var2.f404409i = "https://mmocgame.qpic.cn/wechatgame/491KtdHdGbZZKy8RFvcVaMzw5iaVfLYgISDoOef2mFL0y7cQECIzia9bZ5FUcA1fS3/0";
                        ivVar.Q3(lu1Var2);
                    }
                } else if (numValueOf != null && numValueOf.intValue() == 4) {
                    LiveRoomControllerStore liveRoomControllerStore4 = nc.F;
                    if (liveRoomControllerStore4 != null && (t4Var = (t4) liveRoomControllerStore4.business(t4.class)) != null) {
                        i2Var = t4Var.f444102z;
                    }
                    if (i2Var != null) {
                        jb1 jb1Var = new jb1();
                        jb1Var.set(0, 2);
                        ((g3) i2Var).i(jb1Var);
                    }
                }
                return true;
            }
        };
    }
}
