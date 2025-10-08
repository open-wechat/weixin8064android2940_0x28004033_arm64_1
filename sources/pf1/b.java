package pf1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import h70.j;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import pp4.b0;

/* loaded from: classes3.dex */
public final class b implements b0 {
    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        StringBuilder sb6 = new StringBuilder("requestCode=");
        sb6.append(i16);
        sb6.append(" and ");
        String string = Arrays.toString(iArr);
        o.f(string, "toString(...)");
        sb6.append(string);
        m2.j("MicroMsg.BluetoothUtil", sb6.toString(), null);
        n0.c(j.class);
    }
}
