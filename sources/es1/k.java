package es1;

import android.content.Context;
import bv4.w;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;
import rd5.t0;
import vj.y6;
import vj.z6;

@cv4.b
/* loaded from: classes14.dex */
public final class k extends w implements z6, a {

    /* renamed from: i */
    public static final d f223614i = new d(null);

    /* renamed from: m */
    public static final oh5.g f223615m = oh5.h.a(b.f223602d);

    /* renamed from: n */
    public static final oh5.g f223616n = oh5.h.a(c.f223603d);

    /* renamed from: e */
    public boolean f223618e;

    /* renamed from: d */
    public final oh5.g f223617d = oh5.h.a(i.f223612d);

    /* renamed from: f */
    public final n f223619f = new n();

    /* renamed from: g */
    public final ConcurrentHashMap f223620g = new ConcurrentHashMap();

    /* renamed from: h */
    public final ConcurrentHashMap f223621h = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:204:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void aa(es1.k r19, android.net.LocalSocket r20, fs1.d r21, java.io.OutputStream r22, fs1.h r23, fs1.i r24) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: es1.k.aa(es1.k, android.net.LocalSocket, fs1.d, java.io.OutputStream, fs1.h, fs1.i):void");
    }

    public synchronized void da(y6 attachable) {
        kotlin.jvm.internal.o.g(attachable, "attachable");
        StringBuilder sb6 = new StringBuilder("add attachable: ");
        d dVar = f223614i;
        sb6.append(dVar.d(attachable));
        m2.j("MicroMsg.DevTools.DevToolsService", sb6.toString(), null);
        this.f223620g.put(dVar.d(attachable), attachable);
        if (!this.f223618e) {
            this.f223618e = true;
            ((t0) t0.f344539d).a(new j(this));
        }
    }

    public synchronized void fa(y6 attachable) {
        kotlin.jvm.internal.o.g(attachable, "attachable");
        m2.j("MicroMsg.DevTools.DevToolsService", "remove attachable: " + attachable.name(), null);
        ConcurrentHashMap concurrentHashMap = this.f223620g;
        d dVar = f223614i;
        concurrentHashMap.remove(dVar.d(attachable));
        fs1.q qVar = (fs1.q) this.f223621h.remove(dVar.d(attachable));
        if (qVar != null) {
            qVar.c(1000, "");
            qVar.b(1000, "");
        }
    }

    public synchronized void ga(y6 attachable, String msg) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(attachable, "attachable");
        kotlin.jvm.internal.o.g(msg, "msg");
        ConcurrentHashMap concurrentHashMap = this.f223621h;
        d dVar = f223614i;
        fs1.q qVar = (fs1.q) concurrentHashMap.get(dVar.d(attachable));
        if (qVar != null) {
            int i16 = fs1.m.f233021a;
            try {
                byte[] bytes = msg.getBytes(rv.f32703b);
                qVar.a(fs1.b.a((byte) 1, bytes, bytes.length));
                f0Var = f0.f319900a;
            } catch (UnsupportedEncodingException e16) {
                throw new RuntimeException(e16);
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.DevTools.DevToolsService", "sendInspectorMsg failed, " + dVar.d(attachable), null);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f223618e = false;
        release();
    }

    public final synchronized void release() {
        m2.j("MicroMsg.DevTools.DevToolsService", "release", null);
        Collection<fs1.q> collectionValues = this.f223621h.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (fs1.q qVar : collectionValues) {
            qVar.c(1011, "");
            qVar.b(1011, "");
        }
        this.f223621h.clear();
        this.f223620g.clear();
    }
}
