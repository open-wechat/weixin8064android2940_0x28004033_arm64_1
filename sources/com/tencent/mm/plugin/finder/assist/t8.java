package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import wq4.m06;

/* loaded from: classes3.dex */
public final class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final t8 f97084d = new t8();

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        synchronized (u8.f97112a) {
            StringBuilder sb6 = new StringBuilder();
            ArrayList arrayList2 = u8.f97113b;
            m06 m06Var = (m06) ph5.n0.X(arrayList2);
            long j16 = m06Var != null ? m06Var.getLong(2) : 0L;
            m06 m06Var2 = (m06) ph5.n0.i0(arrayList2);
            long j17 = (m06Var2 != null ? m06Var2.getLong(2) : 0L) - j16;
            Iterator it = arrayList2.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                m06 m06Var3 = (m06) next;
                if (i16 > 0) {
                    Object obj = u8.f97113b.get(i16 - 1);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    m06 m06Var4 = (m06) obj;
                    float f16 = j17 != 0 ? ((m06Var3.getLong(2) - m06Var4.getLong(2)) * 100.0f) / j17 : 0.0f;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(m06Var3.getString(1));
                    sb7.append(':');
                    sb7.append(m06Var3.getLong(2) - m06Var4.getLong(2));
                    sb7.append("ms,");
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f16)}, 1));
                    kotlin.jvm.internal.o.f(str, "format(...)");
                    sb7.append(str);
                    sb7.append("%\n");
                    sb6.append(sb7.toString());
                } else {
                    sb6.append("Total Cost:" + j17 + "ms... start at " + m06Var3.getLong(2) + "\n " + m06Var3.getString(1) + '\n');
                }
                i16 = i17;
            }
            StringBuilder sb8 = new StringBuilder();
            sb8.append("end at ");
            arrayList = u8.f97113b;
            m06 m06Var5 = (m06) ph5.n0.i0(arrayList);
            sb8.append(m06Var5 != null ? Long.valueOf(m06Var5.getLong(2)) : null);
            sb6.append(sb8.toString());
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            u8.f97114c = string;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", String.valueOf(sb6), null);
        }
        u8 u8Var = u8.f97112a;
        arrayList.clear();
    }
}
