package du4;

import ah0.v;
import android.content.ClipboardManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import fu4.t;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import rd5.t0;
import wk5.i0;
import yt4.n1;

/* loaded from: classes8.dex */
public final class b implements n1 {

    /* renamed from: a */
    public final /* synthetic */ c f216178a;

    public b(c cVar) {
        this.f216178a = cVar;
    }

    @Override // yt4.n1
    public oh5.l a(Object obj, Method method, Object[] objArr) {
        boolean z16;
        String name;
        boolean z17;
        ClipboardManager clipboardManager;
        c cVar = this.f216178a;
        boolean z18 = false;
        if (kotlin.jvm.internal.o.b(cVar.a(), "phone") && method != null) {
            String name2 = method.getName();
            kotlin.jvm.internal.o.f(name2, "getName(...)");
            if (i0.w(name2, "requestCellInfoUpdate", false) && Build.VERSION.SDK_INT == 29) {
                return new oh5.l(Boolean.FALSE, null);
            }
        }
        if (kotlin.jvm.internal.o.b(cVar.a(), "clipboard") && method != null) {
            List listI = c0.i("getPrimaryClip", "getPrimaryClipDescription");
            if (listI.isEmpty()) {
                z17 = false;
                if (z17 && (clipboardManager = (ClipboardManager) a3.f181960a.getSystemService(ClipboardManager.class)) != null && !clipboardManager.hasPrimaryClip()) {
                    return new oh5.l(Boolean.FALSE, null);
                }
            } else {
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(method.getName(), (String) it.next())) {
                        z17 = true;
                        break;
                    }
                }
                z17 = false;
                if (z17) {
                    return new oh5.l(Boolean.FALSE, null);
                }
            }
        }
        bu4.c cVar2 = (bu4.c) bu4.d.f18160a.get(method != null ? method.getName() : null);
        oh5.l lVarValue = cVar2 != null ? cVar2.value() : null;
        if (lVarValue != null) {
            boolean z19 = (method == null || (name = method.getName()) == null || !name.equals("getConnectionInfo")) ? false : true;
            Object obj2 = lVarValue.f319908e;
            if (z19 && (obj2 instanceof WifiInfo)) {
                StringBuilder sb6 = new StringBuilder("[onServiceMethodIntercept] methodName = ");
                String name3 = method != null ? method.getName() : null;
                if (name3 == null) {
                    name3 = "";
                }
                sb6.append(name3);
                sb6.append(", return cache: ");
                sb6.append(obj2);
                m2.s("BaseHookSysServiceProcessor", sb6.toString(), null);
            } else {
                StringBuilder sb7 = new StringBuilder("[onServiceMethodIntercept] methodName = ");
                String name4 = method != null ? method.getName() : null;
                if (name4 == null) {
                    name4 = "";
                }
                sb7.append(name4);
                sb7.append(", return cache:");
                if (obj2 == null) {
                    obj2 = "null";
                }
                sb7.append(obj2);
                m2.s("BaseHookSysServiceProcessor", sb7.toString(), null);
            }
            if (((Boolean) lVarValue.f319907d).booleanValue()) {
                z16 = false;
            } else {
                if (method != null) {
                    method.getName();
                }
                z16 = true;
            }
            eu4.g gVar = eu4.g.f224072a;
            String serviceName = cVar.a();
            String name5 = method != null ? method.getName() : null;
            String str = name5 != null ? name5 : "";
            kotlin.jvm.internal.o.g(serviceName, "serviceName");
            v.L(eu4.g.f224073b, false, new eu4.d(serviceName, str, z16), 2, null);
        }
        if (lVarValue != null && !((Boolean) lVarValue.f319907d).booleanValue()) {
            return lVarValue;
        }
        if (method != null) {
            t tVar = t.f233727a;
            String name6 = method.getName();
            kotlin.jvm.internal.o.f(name6, "getName(...)");
            if (t.b(tVar, name6, null, 2, null)) {
                z18 = true;
            }
        }
        if (!z18) {
            return new oh5.l(Boolean.TRUE, null);
        }
        try {
            return new oh5.l(Boolean.FALSE, method.getReturnType().newInstance());
        } catch (Exception unused) {
            return new oh5.l(Boolean.FALSE, null);
        }
    }

    @Override // yt4.n1
    public void b(Method method, Object[] objArr) {
        if (!kotlin.jvm.internal.o.b(this.f216178a.a(), "phone") && !kotlin.jvm.internal.o.b(this.f216178a.a(), "clipboard")) {
            if (method != null) {
                method.getName();
            }
            List list = bu4.e.f18161a;
            String name = method != null ? method.getName() : null;
            if (name == null) {
                name = "";
            }
            if (bu4.e.f18161a.contains(name)) {
                m2.o("MicroMsg.TraceMethodConfig", "sensitive method:".concat(name), new Object[0]);
                return;
            }
            return;
        }
        if (!v9.f182561c || m2.g() > 1) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[onServiceMethodInvoke] methodName = ");
        sb6.append(this.f216178a.a());
        sb6.append('#');
        sb6.append(method != null ? method.getName() : null);
        m2.j("Kenneth-methodCall", sb6.toString(), null);
        ((t0) t0.f344539d).g(new a(new Throwable(), this.f216178a, method));
    }

    @Override // yt4.n1
    public void c(Method method, Object obj) {
        String name = method != null ? method.getName() : null;
        if (name == null || obj == null) {
            return;
        }
        HashMap map = bu4.d.f18160a;
        bu4.c cVar = (bu4.c) bu4.d.f18160a.get(name);
        if (cVar != null) {
            cVar.a(obj);
        }
    }
}
