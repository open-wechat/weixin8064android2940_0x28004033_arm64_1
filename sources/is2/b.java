package is2;

import android.content.Context;
import android.view.View;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class b implements k {

    /* renamed from: d, reason: collision with root package name */
    public final j f272323d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f272324e;

    /* renamed from: f, reason: collision with root package name */
    public final int f272325f;

    public b(Context context, j jVar, int i16) {
        this.f272324e = context;
        this.f272323d = jVar;
        this.f272325f = i16;
    }

    @Override // is2.k
    public boolean f(View view, js2.g gVar, boolean z16) {
        return false;
    }

    public boolean k(List list) {
        return list != null && list.size() > 0;
    }
}
