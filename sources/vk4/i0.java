package vk4;

import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.json.JSONObject;
import qo4.h2;

/* loaded from: classes6.dex */
public final class i0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f384012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f384013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f384014f;

    public i0(String str, k0 k0Var, di5.a aVar) {
        this.f384012d = str;
        this.f384013e = k0Var;
        this.f384014f = aVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        k0 k0Var = this.f384013e;
        String str = this.f384012d;
        Looper.myQueue().removeIdleHandler(this);
        System.currentTimeMillis();
        try {
            kotlin.jvm.internal.o.d(str);
            String strSubstring = str.substring(1, str.length() - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            JSONObject jSONObject = new JSONObject(ym5.k.e(strSubstring));
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                kotlin.jvm.internal.o.f(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    jSONObjectOptJSONObject.optLong(next);
                    k0Var.a(next, jSONObjectOptJSONObject.optLong(next));
                }
            }
            this.f384014f.invoke();
        } catch (Exception e16) {
            m2.n("MicroMsg.WebViewPerformanceHelper", e16, "fetchDocumentTime exception", new Object[0]);
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = k0Var.f338523b;
        if (concurrentLinkedDeque != null && !concurrentLinkedDeque.isEmpty()) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = concurrentLinkedDeque.iterator();
            while (it.hasNext()) {
                h2 h2Var = (h2) it.next();
                sb6.append("[");
                sb6.append(h2Var.f338517a);
                sb6.append(": ");
                sb6.append(h2Var.f338518b);
                if (h2Var.f338518b > k0Var.f384036v) {
                    sb6.append(", ");
                    sb6.append(h2Var.f338518b - k0Var.f384036v);
                }
                String str2 = h2Var.f338519c;
                if (!x8.K0(str2)) {
                    sb6.append(", ");
                    sb6.append(str2);
                }
                sb6.append("] ");
            }
            m2.j("MicroMsg.WebViewPerformanceHelper", "WebView-Trace#" + k0Var.f384035u + ", webViewPerformance: %s", sb6.toString());
            concurrentLinkedDeque.clear();
        }
        System.currentTimeMillis();
        return false;
    }
}
