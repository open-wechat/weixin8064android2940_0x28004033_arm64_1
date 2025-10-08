package or4;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object[] f321511d;

    /* renamed from: e */
    public final /* synthetic */ String f321512e;

    /* renamed from: f */
    public final /* synthetic */ b f321513f;

    public a(b bVar, Object[] objArr, String str) {
        this.f321513f = bVar;
        this.f321511d = objArr;
        this.f321512e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = this.f321511d;
        b bVar = this.f321513f;
        bVar.f321514d.b(bVar, this.f321512e, bVar.c(objArr));
    }
}
