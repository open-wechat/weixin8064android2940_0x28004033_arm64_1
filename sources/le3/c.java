package le3;

import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f297980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f297981e;

    public c(o oVar, String str, Map map) {
        this.f297980d = str;
        this.f297981e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((p) ((TreeMap) o.f298009q).get(this.f297980d)).a(this.f297981e);
    }
}
