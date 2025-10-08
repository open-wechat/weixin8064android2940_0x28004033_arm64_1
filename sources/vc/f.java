package vc;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final p f380903a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f380904b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f380905c = false;

    public f(p pVar) {
        this.f380903a = pVar;
    }

    public synchronized void a(e eVar) {
        if (this.f380905c || eVar.f380899b.optLong("liteCallbackId", 0L) != 0) {
            b(eVar);
        } else {
            this.f380904b.add(eVar);
        }
    }

    public final void b(e eVar) {
        long jOptLong = eVar.f380899b.optLong("liteCallbackId", 0L);
        p pVar = this.f380903a;
        if (jOptLong != 0) {
            pVar.evaluateJavascript(eVar.toString(), null);
        } else {
            pVar.evaluateJavascript(String.format("if(typeof luggageBridge !== 'undefined') luggageBridge._processMessageFromJava(%s);", eVar.toString()), null);
        }
    }
}
