package nh;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import yg.c3;

/* loaded from: classes11.dex */
public class z0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f311446a;

    public z0(w0 w0Var) {
        this.f311446a = w0Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        c3 c3Var = (c3) obj;
        Context context = a3.f181960a;
        if (dh.m.w(context)) {
            return c3.f436329o;
        }
        long jH = dh.m.h(context);
        if (jH == -1) {
            return c3.f436329o;
        }
        long jF = wi.i.f(jH, 3000L);
        m2.j("MicroMsg.battery.MMCompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + jH + "/" + jF, null);
        ArrayList arrayList = new ArrayList();
        w0 w0Var = this.f311446a;
        long[] longArray = w0Var.f436317i.getLongArray("extra_batt_curr_list");
        if (longArray != null) {
            for (long j16 : longArray) {
                arrayList.add(Long.valueOf(j16));
            }
        }
        if (arrayList.size() >= 10) {
            arrayList.remove(0);
        }
        arrayList.add(Long.valueOf(jF));
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i16 = 0; i16 < size; i16++) {
            jArr[i16] = ((Long) arrayList.get(i16)).longValue();
        }
        w0Var.f436317i.putLongArray("extra_batt_curr_list", jArr);
        return Long.valueOf(jF);
    }
}
