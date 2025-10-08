package j53;

import android.view.MotionEvent;
import java.util.List;
import ph5.n0;

/* loaded from: classes3.dex */
public abstract class p {
    public static final String a(MotionEvent motionEvent) {
        kotlin.jvm.internal.o.g(motionEvent, "<this>");
        int action = motionEvent.getAction();
        int i16 = action & 255;
        int i17 = (action & 65280) >> 8;
        switch (i16) {
            case 0:
                return "ACTION_DOWN";
            case 1:
                return "ACTION_UP";
            case 2:
                return "ACTION_MOVE";
            case 3:
                return "ACTION_CANCEL";
            case 4:
                return "ACTION_OUTSIDE";
            case 5:
                return "ACTION_POINTER_DOWN (pointer " + i17 + ')';
            case 6:
                return "ACTION_POINTER_UP (pointer " + i17 + ')';
            default:
                return "UNKNOWN_ACTION (" + i16 + ')';
        }
    }

    public static final String b(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        return "{" + n0.e0(list, ",", null, null, 0, null, o.f277348d, 30, null) + '}';
    }
}
