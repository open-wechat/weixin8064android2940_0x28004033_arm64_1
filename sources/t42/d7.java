package t42;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class d7 implements b52.j {

    /* renamed from: a, reason: collision with root package name */
    public final int f360858a;

    public d7(int i16) {
        this.f360858a = i16;
    }

    @Override // b52.j
    public ViewGroup a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        c7 c7Var = j7.G;
        Integer num = (Integer) j7.H.get(Integer.valueOf(this.f360858a));
        return (ViewGroup) view.findViewById(num != null ? num.intValue() : 0);
    }
}
