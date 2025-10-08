package kw4;

import android.view.View;

/* loaded from: classes10.dex */
public abstract class a {
    public static final void a(View view, b animInAction, long j16, di5.a aVar) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(animInAction, "animInAction");
        animInAction.f294420d = view;
        if (animInAction.g()) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            animInAction.f();
            View view2 = animInAction.f294420d;
            if (view2 != null) {
                view2.post(new f(animInAction, j16, aVar));
            }
        }
    }

    public static void b(View view, float f16, long j16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0.0f;
        }
        if ((i16 & 2) != 0) {
            j16 = 300;
        }
        if ((i16 & 4) != 0) {
            aVar = null;
        }
        kotlin.jvm.internal.o.g(view, "<this>");
        a(view, new i(f16), j16, aVar);
    }

    public static void c(View view, int i16, long j16, di5.a aVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 4;
        }
        if ((i17 & 2) != 0) {
            j16 = 300;
        }
        if ((i17 & 4) != 0) {
            aVar = null;
        }
        kotlin.jvm.internal.o.g(view, "<this>");
        j jVar = new j(i16);
        jVar.f294420d = view;
        if (jVar.f()) {
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            View view2 = jVar.f294420d;
            if (view2 != null) {
                view2.post(new f(jVar, j16, aVar));
            }
        }
    }
}
