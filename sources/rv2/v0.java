package rv2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class v0 {

    /* renamed from: e */
    public vt2.o1 f349988e;

    /* renamed from: a */
    public final LinkedList f349984a = new LinkedList();

    /* renamed from: b */
    public final Set f349985b = new HashSet();

    /* renamed from: c */
    public final HashMap f349986c = new HashMap();

    /* renamed from: d */
    public boolean f349987d = false;

    /* renamed from: f */
    public final LinkedList f349989f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f349990g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f349991h = new LinkedList();

    /* renamed from: i */
    public String f349992i = "";

    /* renamed from: j */
    public final com.tencent.mm.plugin.webview.model.m0 f349993j = new s0(this);

    /* renamed from: k */
    public final com.tencent.mm.plugin.webview.model.n0 f349994k = new u0(this);

    public static boolean a(v0 v0Var, String str, int i16, int i17, int i18) {
        v0Var.f349986c.put(str, Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "uploadMediaFile, localId : %s", str);
        return com.tencent.mm.plugin.webview.modeltools.z.Ia().c("", str, i16, i17, i18, null);
    }

    public static void b(v0 v0Var) {
        v0Var.f349989f.clear();
        v0Var.f349990g.clear();
        v0Var.f349991h.clear();
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(v0Var.f349994k);
        com.tencent.mm.plugin.webview.model.d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.m0 m0Var = v0Var.f349993j;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172796e;
        if (copyOnWriteArraySet == null || m0Var == null) {
            return;
        }
        copyOnWriteArraySet.remove(m0Var);
    }
}
