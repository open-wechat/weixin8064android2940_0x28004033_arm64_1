package gb3;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import da3.h1;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f237149a;

    /* renamed from: b, reason: collision with root package name */
    public final View f237150b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f237151c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f237152d;

    /* renamed from: e, reason: collision with root package name */
    public h1 f237153e;

    /* renamed from: f, reason: collision with root package name */
    public int f237154f;

    /* renamed from: g, reason: collision with root package name */
    public final g f237155g;

    public i(Context context, View rootView) {
        o.g(context, "context");
        o.g(rootView, "rootView");
        this.f237149a = context;
        this.f237150b = rootView;
        this.f237151c = oh5.h.a(new h(this));
        this.f237152d = new ArrayList();
        this.f237154f = -1;
        this.f237155g = new g();
    }

    public final RecyclerView a() {
        return (RecyclerView) ((n) this.f237151c).getValue();
    }
}
