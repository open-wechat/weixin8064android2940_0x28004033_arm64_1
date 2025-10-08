package nj4;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f311892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f311893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f311894f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f311895g;

    public j(n nVar, String str, String str2, String str3) {
        this.f311895g = nVar;
        this.f311892d = str;
        this.f311893e = str2;
        this.f311894f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*com.tencent.xweb.WebView*/.loadData(this.f311892d, this.f311893e, this.f311894f);
    }
}
