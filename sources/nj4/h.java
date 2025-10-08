package nj4;

/* loaded from: classes6.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f311887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f311888e;

    public h(n nVar, String str) {
        this.f311888e = nVar;
        this.f311887d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*com.tencent.mm.ui.widget.MMWebView*/.loadUrl(this.f311887d);
    }
}
