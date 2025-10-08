package mo0;

import android.content.Context;
import g4.t;
import g4.u;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e implements or0.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f306031a;

    /* renamed from: b, reason: collision with root package name */
    public final u f306032b;

    /* renamed from: c, reason: collision with root package name */
    public final h f306033c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f306034d;

    /* renamed from: e, reason: collision with root package name */
    public d f306035e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f306036f;

    public e(Context context) {
        o.g(context, "context");
        this.f306031a = context;
        u uVar = new u(context, new b(this));
        ((t) uVar.f235952a).f235947a.setIsLongpressEnabled(false);
        this.f306032b = uVar;
        this.f306033c = new h(context, new c(this));
        this.f306035e = d.f306027d;
        this.f306036f = new ArrayList();
    }

    public final void a(a gestureCallback) {
        o.g(gestureCallback, "gestureCallback");
        ArrayList arrayList = this.f306036f;
        if (arrayList.contains(gestureCallback)) {
            return;
        }
        arrayList.add(gestureCallback);
    }
}
