package oj2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class f extends e {

    /* renamed from: d, reason: collision with root package name */
    public final int f320250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity, Fragment fragment, int i16, List list) {
        super(activity, fragment, list, null, null, 24, null);
        o.g(activity, "activity");
        this.f320250d = i16;
    }

    @Override // oj2.b
    public void a() {
        Iterator it = this.f320249c.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setBackgroundColor(this.f320250d);
        }
    }
}
