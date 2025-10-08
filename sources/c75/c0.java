package c75;

import android.database.Observable;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f20328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(n0 n0Var) {
        super(0);
        this.f20328d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f20328d;
        n0Var.getClass();
        boolean z16 = false;
        try {
            Field declaredField = c2.class.getDeclaredField("mObservable");
            declaredField.setAccessible(true);
            Constructor<?> declaredConstructor = declaredField.get(n0Var).getClass().getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type android.database.Observable<androidx.recyclerview.widget.RecyclerView.AdapterDataObserver>");
            Observable observable = (Observable) objNewInstance;
            n0Var.f20410f = observable;
            declaredField.set(n0Var, observable);
            if (n0Var.f20410f != null) {
                z16 = true;
            }
        } catch (Throwable th6) {
            m2.n("RecyclerViewAdapterEx", th6, "", new Object[0]);
        }
        return Boolean.valueOf(z16);
    }
}
