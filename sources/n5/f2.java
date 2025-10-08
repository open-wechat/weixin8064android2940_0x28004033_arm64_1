package n5;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes12.dex */
public class f2 implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f308780a;

    public f2(View view) {
        this.f308780a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof f2) && ((f2) obj).f308780a.equals(this.f308780a);
    }

    public int hashCode() {
        return this.f308780a.hashCode();
    }
}
