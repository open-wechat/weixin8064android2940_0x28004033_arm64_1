package tw;

import com.tencent.mm.vfs.w6;
import java.util.concurrent.ConcurrentHashMap;
import ph5.b1;
import rw.x;

/* loaded from: classes9.dex */
public final class a implements rw.w {

    /* renamed from: e */
    public static final ConcurrentHashMap f367299e = new ConcurrentHashMap(b1.d(new oh5.l(x.f350250e, new w("resource_downloader_2"))));

    /* renamed from: d */
    public final x f367300d;

    public a(x workspaceFolder) {
        kotlin.jvm.internal.o.g(workspaceFolder, "workspaceFolder");
        this.f367300d = workspaceFolder;
    }

    public final w b() {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = f367299e;
        x xVar = this.f367300d;
        Object wVar = concurrentHashMap.get(xVar);
        if (wVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(xVar, (wVar = new w(xVar.f350253d)))) != null) {
            wVar = objPutIfAbsent;
        }
        return (w) wVar;
    }

    public String f(String str, String nameAppendix) {
        kotlin.jvm.internal.o.g(nameAppendix, "nameAppendix");
        return str == null || str.length() == 0 ? "" : b().e(str, nameAppendix);
    }

    public boolean l(String str, String nameAppendix) {
        kotlin.jvm.internal.o.g(nameAppendix, "nameAppendix");
        w wVarB = b();
        if (str == null || str.length() == 0) {
            return false;
        }
        return w6.k(wVarB.e(str, nameAppendix));
    }
}
