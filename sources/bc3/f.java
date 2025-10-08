package bc3;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import f60.b0;
import f60.x;
import oh5.f0;
import org.json.JSONException;
import pp2.f5;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f14161d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        b0 state = (b0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof g60.c)) {
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.Entrance");
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.MentionEntrance");
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.OfficialMsgEntrance");
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.SquareTab");
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.OfficialMsgSquareTab");
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof g60.d)) {
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NewLife.Entrance");
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof g60.g)) {
            ra raVar = ((g60.g) dVar3).f236171b;
            int i16 = raVar.field_ctrType;
            if (i16 >= 100001 && i16 < 199999) {
                fc3.n0 n0Var = (fc3.n0) ((x) n0.c(x.class));
                n0Var.getClass();
                m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotExpired", true);
                n0Var.Ba("red_dot_expired", raVar, null, 1);
            } else if (i16 >= 300000 && i16 < 399999) {
                fc3.n0 n0Var2 = (fc3.n0) ((x) n0.c(x.class));
                n0Var2.getClass();
                m2.j("MicroMsg.NewLifeReporter", "reportNewLifeRedDotExpired", true);
                n0Var2.Ba("red_dot_expired", raVar, null, 2);
            }
        }
        return f0.f319900a;
    }
}
