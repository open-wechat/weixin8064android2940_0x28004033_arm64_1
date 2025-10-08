package xc0;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import nt0.g9;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class a {
    public static final String a(i8 msg) {
        o.g(msg, "msg");
        if (msg.J0() == 1) {
            String strS = w1.s();
            o.d(strS);
            return strS;
        }
        if (d3.E4(msg.V0())) {
            String strS2 = g9.s(msg.j());
            o.d(strS2);
            return strS2;
        }
        String strV0 = msg.V0();
        o.d(strV0);
        return strV0;
    }

    public static final String b(i8 msg) {
        o.g(msg, "msg");
        if (msg.J0() == 1) {
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            return strV0;
        }
        if (d3.E4(msg.V0())) {
            String strV02 = msg.V0();
            o.f(strV02, "getTalker(...)");
            return strV02;
        }
        String strS = w1.s();
        o.f(strS, "getUsernameFromUserInfo(...)");
        return strS;
    }
}
