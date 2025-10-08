package pw4;

import hw4.d;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class c {
    public static final void a(a aVar, int i16) {
        o.g(aVar, "<this>");
        int visibility = aVar.getView().getVisibility();
        if (i16 != visibility) {
            if (visibility == 4 && i16 == 0) {
                aVar.e(i16);
                d.a(aVar.getView(), new ji5.d(0.0d, 1.0d), false, null, 6, null);
            } else if (visibility == 8 && i16 == 0) {
                aVar.e(i16);
                d.a(aVar.getView(), new ji5.d(0.0d, 1.0d), false, null, 6, null);
            } else if (visibility == 0) {
                d.a(aVar.getView(), new ji5.d(1.0d, 0.0d), false, new b(aVar, i16), 2, null);
            }
        }
    }
}
