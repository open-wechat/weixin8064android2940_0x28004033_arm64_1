package gc;

import android.content.Context;
import io.flutter.embedding.engine.FlutterShellArgs;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f237171a;

    /* renamed from: b, reason: collision with root package name */
    public final String f237172b;

    /* renamed from: c, reason: collision with root package name */
    public final FlutterShellArgs f237173c;

    /* renamed from: d, reason: collision with root package name */
    public final qf5.n f237174d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f237175e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f237176f;

    /* renamed from: g, reason: collision with root package name */
    public List f237177g;

    public b(Context appContext, String dartEntryPoint) {
        kotlin.jvm.internal.o.g(appContext, "appContext");
        kotlin.jvm.internal.o.g(dartEntryPoint, "dartEntryPoint");
        this.f237173c = new FlutterShellArgs(new String[0]);
        qf5.n nVarI = qf5.n.i();
        kotlin.jvm.internal.o.f(nVarI, "getInstance(...)");
        this.f237174d = nVarI;
        this.f237175e = new HashSet();
        this.f237171a = appContext;
        this.f237172b = dartEntryPoint;
    }
}
