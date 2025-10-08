package p92;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import md2.k4;

/* loaded from: classes3.dex */
public abstract class f {
    public static final String a(long j16) throws Resources.NotFoundException {
        k4 k4Var = k4.f304092a;
        boolean zX2 = k4Var.x2(j16);
        boolean zY2 = k4Var.y2(j16);
        boolean zW2 = k4Var.w2(j16);
        boolean zZ2 = k4Var.z2(j16);
        m2.j("LiveMicConditionUtil", "getConditionText followEnable:" + zX2 + " rewardEnable:" + zY2 + " buyProductEnable:" + zW2 + " superFansEnable: " + zZ2, null);
        if (zX2) {
            String string = a3.f181960a.getResources().getString(R.string.dur);
            o.d(string);
            return string;
        }
        if (zY2) {
            String string2 = a3.f181960a.getResources().getString(R.string.duu);
            o.d(string2);
            return string2;
        }
        if (zW2) {
            String string3 = a3.f181960a.getResources().getString(R.string.dup);
            o.d(string3);
            return string3;
        }
        if (zZ2) {
            String string4 = a3.f181960a.getResources().getString(R.string.lz6);
            o.d(string4);
            return string4;
        }
        String string5 = a3.f181960a.getResources().getString(R.string.duo);
        o.d(string5);
        return string5;
    }
}
