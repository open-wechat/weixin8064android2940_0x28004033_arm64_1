package b32;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import pp2.m4;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f11568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WeakReference weakReference) {
        super(2);
        this.f11568d = weakReference;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m4 m4Var;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g((mj0.n) obj, "<anonymous parameter 0>");
        WeakReference weakReference = this.f11568d;
        if (weakReference != null && (m4Var = (m4) weakReference.get()) != null) {
            m4Var.a(Integer.valueOf(bitmap != null ? 0 : -1));
        }
        return oh5.f0.f319900a;
    }
}
