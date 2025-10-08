package o2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class r0 {
    public static int a(s0 s0Var, u receiver, List measurables, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayList.add(new q((t) measurables.get(i17), v.Max, w.Height));
        }
        return s0Var.b(new x(receiver, receiver.getLayoutDirection()), arrayList, i3.d.b(0, i16, 0, 0, 13, null)).getHeight();
    }

    public static int b(s0 s0Var, u receiver, List measurables, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayList.add(new q((t) measurables.get(i17), v.Max, w.Width));
        }
        return s0Var.b(new x(receiver, receiver.getLayoutDirection()), arrayList, i3.d.b(0, 0, 0, i16, 7, null)).getWidth();
    }

    public static int c(s0 s0Var, u receiver, List measurables, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayList.add(new q((t) measurables.get(i17), v.Min, w.Height));
        }
        return s0Var.b(new x(receiver, receiver.getLayoutDirection()), arrayList, i3.d.b(0, i16, 0, 0, 13, null)).getHeight();
    }

    public static int d(s0 s0Var, u receiver, List measurables, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        ArrayList arrayList = new ArrayList(measurables.size());
        int size = measurables.size();
        for (int i17 = 0; i17 < size; i17++) {
            arrayList.add(new q((t) measurables.get(i17), v.Min, w.Width));
        }
        return s0Var.b(new x(receiver, receiver.getLayoutDirection()), arrayList, i3.d.b(0, 0, 0, i16, 7, null)).getWidth();
    }
}
