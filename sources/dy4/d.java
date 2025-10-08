package dy4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import rg0.j1;
import wq4.uv2;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f217030a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final LifecycleScope f217031b;

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f217032c;

    /* renamed from: d, reason: collision with root package name */
    public static g f217033d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f217034e;

    /* renamed from: f, reason: collision with root package name */
    public static final List f217035f;

    /* renamed from: g, reason: collision with root package name */
    public static final List f217036g;

    static {
        rg0.b bVar = j1.b().f345549g;
        f217031b = bVar != null ? bVar.f345451e : null;
        f217032c = new LinkedHashMap();
        f217034e = new ArrayList();
        f217035f = new ArrayList();
        f217036g = new ArrayList();
    }

    public static final void a(d dVar, List list) {
        dVar.getClass();
        LinkedHashMap linkedHashMap = f217032c;
        linkedHashMap.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uv2 uv2Var = (uv2) it.next();
            String cliMsgId = uv2Var.f412001d;
            o.f(cliMsgId, "cliMsgId");
            linkedHashMap.put(Long.valueOf(Long.parseLong(cliMsgId)), uv2Var);
        }
        m2.j("MicroMsg.MultiSendToWeWorkHelper", "MessageCache initialized. Cached " + list.size() + " messages", null);
    }

    public final void b(uv2 uv2Var) {
        if (uv2Var == null) {
            m2.j("MicroMsg.MultiSendToWeWorkHelper", "Rejected null message in addPendingMessage", null);
            return;
        }
        if (!c(uv2Var)) {
            ((ArrayList) f217034e).add(uv2Var);
            return;
        }
        m2.j("MicroMsg.MultiSendToWeWorkHelper", "Message[" + uv2Var.f412001d + "] already in pending list", null);
    }

    public final boolean c(uv2 uv2Var) {
        if (uv2Var == null) {
            return false;
        }
        List list = f217034e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (o.b(((uv2) it.next()).f412001d, uv2Var.f412001d)) {
                return true;
            }
        }
        return false;
    }

    public final uv2 d(i8 i8Var) {
        uv2 uv2Var = new uv2();
        uv2Var.f412001d = String.valueOf(i8Var.P0());
        uv2Var.f412002e = 49;
        String strJ = i8Var.j();
        if (strJ != null) {
            Charset charsetForName = Charset.forName(rv.f32703b);
            o.f(charsetForName, "forName(...)");
            byte[] bytes = strJ.getBytes(charsetForName);
            o.f(bytes, "getBytes(...)");
            uv2Var.f412003f = new g(bytes, 0, bytes.length);
        }
        return uv2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(wq4.zk0 r9) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dy4.d.e(wq4.zk0):void");
    }
}
