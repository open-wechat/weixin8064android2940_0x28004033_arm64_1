package bg5;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.w3;

/* loaded from: classes6.dex */
public class f implements com.tencent.xweb.w {

    /* renamed from: a, reason: collision with root package name */
    public PSCoreWrapper f15748a;

    /* renamed from: b, reason: collision with root package name */
    public final gg5.j0 f15749b = new gg5.j0((Class) null, "setValue", new Class[0]);

    /* renamed from: c, reason: collision with root package name */
    public final gg5.j0 f15750c = new gg5.j0((Class) null, "setValue", new Class[0]);

    /* renamed from: d, reason: collision with root package name */
    public final gg5.j0 f15751d = new gg5.j0((Class) null, "setValue", new Class[0]);

    /* renamed from: e, reason: collision with root package name */
    public final gg5.j0 f15752e = new gg5.j0((Class) null, "getValue", new Class[0]);

    /* renamed from: f, reason: collision with root package name */
    public final gg5.j0 f15753f = new gg5.j0((Class) null, "getBooleanValue", new Class[0]);

    /* renamed from: g, reason: collision with root package name */
    public final gg5.j0 f15754g = new gg5.j0((Class) null, "getIntegerValue", new Class[0]);

    /* renamed from: h, reason: collision with root package name */
    public final gg5.j0 f15755h = new gg5.j0((Class) null, "getStringValue", new Class[0]);

    public final void a() throws NoSuchMethodException, SecurityException {
        if (this.f15748a != null) {
            return;
        }
        if (PSCoreWrapper.getInstance() == null) {
            w3.g("PinusPreferences", "reflectionInit, pinus core wrapper is null");
            return;
        }
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        this.f15748a = pSCoreWrapper;
        Class<?> cls = pSCoreWrapper.getClass("org.xwalk.core.internal.XWalkPreferencesBridge");
        this.f15749b.a(null, cls, "setValue", String.class, Boolean.TYPE);
        this.f15750c.a(null, cls, "setValue", String.class, Integer.TYPE);
        this.f15751d.a(null, cls, "setValue", String.class, String.class);
        this.f15752e.a(null, cls, "getValue", String.class);
        this.f15753f.a(null, cls, "getBooleanValue", String.class);
        this.f15754g.a(null, cls, "getIntegerValue", String.class);
        this.f15755h.a(null, cls, "getStringValue", String.class);
    }
}
