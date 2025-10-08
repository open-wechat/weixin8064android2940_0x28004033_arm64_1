package dj2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.n;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f211914d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Context context = it.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        return Boolean.valueOf(appCompatActivity == null || appCompatActivity.getLifecycle().b() == n.RESUMED);
    }
}
