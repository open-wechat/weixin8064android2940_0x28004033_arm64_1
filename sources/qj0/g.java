package qj0;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final d f337588a;

    /* renamed from: b, reason: collision with root package name */
    public final h f337589b;

    /* renamed from: c, reason: collision with root package name */
    public final h f337590c;

    /* renamed from: d, reason: collision with root package name */
    public final int f337591d;

    /* renamed from: e, reason: collision with root package name */
    public final String f337592e;

    /* renamed from: f, reason: collision with root package name */
    public final String f337593f;

    public g(d retrySg, h lightWork, h heavyWork, h ioWork, int i16, String name) {
        o.g(retrySg, "retrySg");
        o.g(lightWork, "lightWork");
        o.g(heavyWork, "heavyWork");
        o.g(ioWork, "ioWork");
        o.g(name, "name");
        this.f337588a = retrySg;
        this.f337589b = lightWork;
        this.f337590c = heavyWork;
        this.f337591d = i16;
        this.f337592e = name;
        this.f337593f = "MicroMsg.Loader.TaskLoaderConfiguration";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(d retrySg, h lightWork, int i16, String name) {
        this(retrySg, lightWork, lightWork, lightWork, i16, name);
        o.g(retrySg, "retrySg");
        o.g(lightWork, "lightWork");
        o.g(name, "name");
    }
}
