package l93;

import bv4.n0;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import lq1.v;
import oh5.f0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f296863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f296864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, int i16) {
        super(0);
        this.f296863d = tVar;
        this.f296864e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        t tVar = this.f296863d;
        if (tVar.p()) {
            boolean z16 = tVar.f296883e;
            if (z16) {
                d dVar = tVar.f296882d;
                if (dVar != null && (multiTaskNewFloatBallView = dVar.f296846a) != null) {
                    multiTaskNewFloatBallView.setNeedTranslateAnimation(z16);
                }
                tVar.f296883e = false;
            }
            d dVar2 = tVar.f296882d;
            if (dVar2 != null) {
                MultiTaskNewFloatBallView multiTaskNewFloatBallView2 = dVar2.f296846a;
                if (multiTaskNewFloatBallView2 != null && multiTaskNewFloatBallView2.getVisibility() == 0) {
                    MultiTaskNewFloatBallView multiTaskNewFloatBallView3 = dVar2.f296846a;
                    Boolean boolValueOf = multiTaskNewFloatBallView3 != null ? Boolean.valueOf(multiTaskNewFloatBallView3.f141744z) : null;
                    m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "detachFromWindow, hide floatBallView, needTranslateAnimation: %b", boolValueOf);
                    if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
                        MultiTaskNewFloatBallView multiTaskNewFloatBallView4 = dVar2.f296846a;
                        if (multiTaskNewFloatBallView4 != null) {
                            multiTaskNewFloatBallView4.q(new a(dVar2));
                        }
                    } else {
                        MultiTaskNewFloatBallView multiTaskNewFloatBallView5 = dVar2.f296846a;
                        if (multiTaskNewFloatBallView5 != null) {
                            multiTaskNewFloatBallView5.p(false, false, null);
                        }
                        dVar2.a();
                    }
                } else {
                    dVar2.a();
                }
            }
            tVar.f296882d = null;
            tVar.s(0L);
            Map map = f93.c.f227527a;
            ((LinkedHashMap) map).clear();
            map.put("suspended_ball_source", Integer.valueOf(f93.c.f227530d));
            map.put("suspended_ball_close_type", Integer.valueOf(this.f296864e));
            map.put("suspended_ball_sid", f93.c.f227528b);
            map.put("suspended_ball_startms", Long.valueOf(f93.c.f227529c));
            map.put("suspended_ball_endms", Long.valueOf(System.currentTimeMillis()));
            ((kq1.a) ((v) n0.c(v.class))).lc("close_suspended_ball", map, 33488);
        }
        return f0.f319900a;
    }
}
