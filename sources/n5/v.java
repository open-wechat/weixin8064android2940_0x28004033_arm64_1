package n5;

import android.view.View;
import androidx.transition.Fade;
import androidx.transition.Transition;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class v extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f308870d;

    public v(Fade fade, View view) {
        this.f308870d = view;
    }

    @Override // n5.b1
    public void d(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        w1.c(this.f308870d, 1.0f);
        transition.D(this);
    }
}
