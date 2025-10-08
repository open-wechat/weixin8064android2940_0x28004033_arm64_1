package nj4;

import java.util.Map;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f311889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f311890e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f311891f;

    public i(n nVar, String str, Map map) {
        this.f311891f = nVar;
        this.f311889d = str;
        this.f311890e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*com.tencent.xweb.WebView*/.loadUrl(this.f311889d, this.f311890e);
    }
}
