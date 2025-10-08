package n5;

import android.view.ViewGroup;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class i extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f308792d;

    public i(ChangeBounds changeBounds, ViewGroup viewGroup) {
        this.f308792d = viewGroup;
    }

    @Override // n5.d1, n5.b1
    public void a(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s1.a(this.f308792d, true);
    }

    @Override // n5.d1, n5.b1
    public void c(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s1.a(this.f308792d, false);
    }

    @Override // n5.b1
    public void d(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s1.a(this.f308792d, false);
        transition.D(this);
    }
}
