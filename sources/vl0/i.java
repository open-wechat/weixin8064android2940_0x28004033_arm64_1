package vl0;

import android.content.Context;
import androidx.lifecycle.y;
import kotlin.coroutines.Continuation;
import oh5.l;
import ql0.x;

/* loaded from: classes13.dex */
public interface i extends j, h {
    Float a();

    Float b();

    int d();

    void e(boolean z16);

    boolean g(float f16);

    Float getHorizontalViewAngle();

    void h(float f16, float f17);

    Object j(int i16, int i17, Continuation continuation);

    l k();

    Object l(int i16, int i17, int i18, boolean z16, Continuation continuation);

    int m();

    Object n(Context context, y yVar, x xVar, ql0.y yVar2, Continuation continuation);

    boolean needMirror();

    Object o(em0.f fVar, Continuation continuation);

    Object p(Boolean bool, Continuation continuation);

    boolean q();

    Object r(Continuation continuation);

    Object s(Continuation continuation);

    void setLightTorch(boolean z16);

    boolean u();

    void v(int i16);

    default boolean w() {
        return ((f) this).f384197n.f4300c;
    }

    void x(int i16);
}
