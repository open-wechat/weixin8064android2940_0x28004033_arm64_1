package o2;

/* loaded from: classes12.dex */
public abstract class g0 {
    public static int a(h0 modifier, u receiver, t measurable, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        return modifier.q(new x(receiver, receiver.getLayoutDirection()), new y0(measurable, a1.Max, b1.Height), i3.d.b(0, i16, 0, 0, 13, null)).getHeight();
    }

    public static int b(h0 modifier, u receiver, t measurable, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        return modifier.q(new x(receiver, receiver.getLayoutDirection()), new y0(measurable, a1.Max, b1.Width), i3.d.b(0, 0, 0, i16, 7, null)).getWidth();
    }

    public static int c(h0 modifier, u receiver, t measurable, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        return modifier.q(new x(receiver, receiver.getLayoutDirection()), new y0(measurable, a1.Min, b1.Height), i3.d.b(0, i16, 0, 0, 13, null)).getHeight();
    }

    public static int d(h0 modifier, u receiver, t measurable, int i16) {
        kotlin.jvm.internal.o.g(receiver, "receiver");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        return modifier.q(new x(receiver, receiver.getLayoutDirection()), new y0(measurable, a1.Min, b1.Width), i3.d.b(0, 0, 0, i16, 7, null)).getWidth();
    }
}
