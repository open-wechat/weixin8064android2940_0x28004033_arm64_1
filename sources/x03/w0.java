package x03;

/* loaded from: classes7.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xv0.c f419296d;

    /* renamed from: e */
    public final /* synthetic */ String f419297e;

    /* renamed from: f */
    public final /* synthetic */ String f419298f;

    /* renamed from: g */
    public final /* synthetic */ String f419299g;

    public w0(x0 x0Var, xv0.c cVar, String str, String str2, String str3) {
        this.f419296d = cVar;
        this.f419297e = str;
        this.f419298f = str2;
        this.f419299g = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f419296d.j(this.f419297e, this.f419298f, this.f419299g);
    }
}
