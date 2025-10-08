package jr1;

/* loaded from: classes14.dex */
public class a implements b {

    /* renamed from: g, reason: collision with root package name */
    public static volatile a f283129g;

    /* renamed from: d, reason: collision with root package name */
    public final b f283130d = new com.tencent.mm.plugin.datareport.monitor.adapter.page.a();

    /* renamed from: e, reason: collision with root package name */
    public final b f283131e = new pr1.a();

    /* renamed from: f, reason: collision with root package name */
    public final b f283132f = new mr1.a();

    public static a a() {
        if (f283129g == null) {
            synchronized (a.class) {
                if (f283129g == null) {
                    f283129g = new a();
                }
            }
        }
        return f283129g;
    }
}
