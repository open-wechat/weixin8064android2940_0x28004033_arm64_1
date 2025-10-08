package c81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class c0 implements w {

    /* renamed from: a */
    public final Set f20669a = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: b */
    public final /* synthetic */ v0 f20670b;

    public c0(v0 v0Var) {
        this.f20670b = v0Var;
    }

    @Override // c81.w
    public void a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        ah0.v.V(new b0(this.f20670b, url, this));
    }

    @Override // c81.w
    public boolean b(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        if (!this.f20669a.remove(reqUrl)) {
            return false;
        }
        m2.j(this.f20670b.C1(), "overrideUrlRedirect(reason:" + i16 + ", forceRedirect:" + z16 + ", reqUrl:" + reqUrl + ", fullUrl:" + fullUrl + ") INGORED", null);
        return true;
    }

    @Override // c81.w
    public boolean c(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        if (i16 != 0 || !this.f20669a.remove(url)) {
            return false;
        }
        m2.j(this.f20670b.C1(), "overrideGetA8Key(url:" + url + ", force:" + z16 + ", reason:" + i16 + ") IGNORED", null);
        return true;
    }
}
