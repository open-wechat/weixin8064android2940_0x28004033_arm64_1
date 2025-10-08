package p22;

import g32.b2;
import kotlin.jvm.internal.o;
import wq4.al2;
import wq4.kr4;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class b {
    public final void a(kw5 location, int i16, int i17, Long l16, boolean z16, al2 al2Var, di5.l onSucceed, di5.a onFailed) {
        o.g(location, "location");
        o.g(onSucceed, "onSucceed");
        o.g(onFailed, "onFailed");
        String string = location.getString(5);
        if (string == null) {
            string = "";
        }
        String str = string;
        if (!(str.length() == 0)) {
            new b2(str, i16, i17, l16, z16, al2Var).j().s(new a(onSucceed, onFailed, str, location, i16, i17));
            return;
        }
        kr4 kr4Var = new kr4();
        kr4Var.set(6, location.getString(4));
        kr4Var.set(4, location.getString(3));
        kr4Var.set(2, Long.valueOf(i16));
        kr4Var.set(3, Long.valueOf(i17));
        kr4Var.set(11, Float.valueOf(location.getFloat(1)));
        kr4Var.set(12, Float.valueOf(location.getFloat(0)));
        onSucceed.invoke(kr4Var);
    }
}
