package d23;

import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class a {
    public static int a() {
        j1.i();
        return ((Integer) j1.u().d().m(y2.USERINFO_NEWYEAR_2016_HONGBAO_IS_OPEN_SNS_PAY_INT_SYNC, 0)).intValue();
    }

    public static String b() {
        j1.i();
        return (String) j1.u().d().m(y2.USERINFO_NEWYEAR_2016_HONGBAO_SET_SNS_PAY_TITLE_STRING_SYNC, "");
    }

    public static String c() {
        j1.i();
        return (String) j1.u().d().m(y2.USERINFO_NEWYEAR_2016_HONGBAO_SET_SNS_PAY_WORDING_STRING_SYNC, "");
    }

    public static void d(int i16) {
        j1.i();
        j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_IS_OPEN_SNS_PAY_INT_SYNC, Integer.valueOf(i16));
        j1.i();
        j1.u().d().i(true);
    }
}
