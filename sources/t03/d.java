package t03;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f360095a;

    /* renamed from: b, reason: collision with root package name */
    public final String f360096b;

    /* renamed from: c, reason: collision with root package name */
    public final int f360097c;

    /* renamed from: d, reason: collision with root package name */
    public final int f360098d;

    /* renamed from: e, reason: collision with root package name */
    public final int f360099e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f360100f;

    /* renamed from: g, reason: collision with root package name */
    public final String f360101g;

    /* renamed from: h, reason: collision with root package name */
    public final a f360102h;

    public d(int i16, String url, int i17, int i18, int i19, boolean z16, String appId, a aVar) {
        o.g(url, "url");
        o.g(appId, "appId");
        this.f360095a = i16;
        this.f360096b = url;
        this.f360097c = i17;
        this.f360098d = i18;
        this.f360099e = i19;
        this.f360100f = z16;
        this.f360101g = appId;
        this.f360102h = aVar;
    }

    public final void a(String eventName, Map params) {
        o.g(eventName, "eventName");
        o.g(params, "params");
        a aVar = this.f360102h;
        if (aVar != null) {
            f fVar = (f) aVar;
            try {
                m2.j("MicroMsg.LiteAppWebviewView", "the " + eventName + " is called, params is " + params, null);
                MethodChannel methodChannel = fVar.f360103d;
                if (methodChannel != null) {
                    methodChannel.invokeMethod(eventName, params);
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.LiteAppWebviewView", "the " + eventName + " exception: " + th6.getMessage(), null);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f360095a == dVar.f360095a && o.b(this.f360096b, dVar.f360096b) && this.f360097c == dVar.f360097c && this.f360098d == dVar.f360098d && this.f360099e == dVar.f360099e && this.f360100f == dVar.f360100f && o.b(this.f360101g, dVar.f360101g) && o.b(this.f360102h, dVar.f360102h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.f360095a) * 31) + this.f360096b.hashCode()) * 31) + Integer.hashCode(this.f360097c)) * 31) + Integer.hashCode(this.f360098d)) * 31) + Integer.hashCode(this.f360099e)) * 31) + Boolean.hashCode(this.f360100f)) * 31) + this.f360101g.hashCode()) * 31;
        a aVar = this.f360102h;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "LiteAppWebViewData(id=" + this.f360095a + ", url=" + this.f360096b + ", appUuid=" + this.f360097c + ", pageId=" + this.f360098d + ", nodeId=" + this.f360099e + ", isTransparent=" + this.f360100f + ", appId=" + this.f360101g + ", onEvent=" + this.f360102h + ')';
    }
}
