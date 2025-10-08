package m11;

/* loaded from: classes8.dex */
public class a implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ boolean f301946a;

    /* renamed from: b */
    public final /* synthetic */ int f301947b;

    /* renamed from: c */
    public final /* synthetic */ e65.b f301948c;

    public a(e eVar, boolean z16, int i16, e65.b bVar) {
        this.f301946a = z16;
        this.f301947b = i16;
        this.f301948c = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        boolean z16 = this.f301946a;
        o11.f.INSTANCE.b(this.f301947b, zBooleanValue ? z16 ? 52 : 47 : z16 ? 53 : 48);
        this.f301948c.c(bool);
        return null;
    }
}
