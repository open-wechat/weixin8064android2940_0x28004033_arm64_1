package f1;

import android.view.KeyEvent;

/* loaded from: classes12.dex */
public abstract class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a2 f225010a = new d2(new b2(new kotlin.jvm.internal.a0() { // from class: f1.c2
        @Override // kotlin.jvm.internal.a0, ki5.u
        public Object get(Object obj) {
            KeyEvent isCtrlPressed = ((j2.b) obj).f276117a;
            kotlin.jvm.internal.o.g(isCtrlPressed, "$this$isCtrlPressed");
            return Boolean.valueOf(isCtrlPressed.isCtrlPressed());
        }
    }));
}
