package rv2;

import android.database.Cursor;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public class d3 {

    /* renamed from: o */
    public static final String f349786o = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH) + "haowan/";

    /* renamed from: p */
    public static int f349787p = 5;

    /* renamed from: a */
    public final String f349788a;

    /* renamed from: b */
    public final LinkedList f349789b;

    /* renamed from: c */
    public final boolean f349790c;

    /* renamed from: d */
    public c3 f349791d;

    /* renamed from: e */
    public final Set f349792e;

    /* renamed from: f */
    public final Set f349793f;

    /* renamed from: g */
    public final Set f349794g;

    /* renamed from: h */
    public int f349795h;

    /* renamed from: i */
    public boolean f349796i;

    /* renamed from: j */
    public boolean f349797j;

    /* renamed from: k */
    public final HashMap f349798k;

    /* renamed from: l */
    public final Runnable f349799l;

    /* renamed from: m */
    public final com.tencent.mm.plugin.webview.model.n0 f349800m;

    /* renamed from: n */
    public final com.tencent.mm.plugin.webview.model.m0 f349801n;

    public d3(String str, int i16, LinkedList linkedList, boolean z16) {
        boolean z17;
        Cursor cursorRawQuery;
        LinkedList linkedList2 = new LinkedList();
        this.f349789b = linkedList2;
        this.f349792e = new HashSet();
        this.f349793f = new HashSet();
        this.f349794g = new HashSet();
        new HashMap();
        this.f349796i = false;
        this.f349797j = false;
        this.f349798k = new HashMap();
        this.f349799l = new x2(this);
        this.f349800m = new z2(this);
        this.f349801n = new a3(this);
        this.f349788a = str;
        this.f349790c = z16;
        if (x8.L0(linkedList)) {
            return;
        }
        if (i16 == 2) {
            linkedList2.add((String) linkedList.get(0));
        } else {
            linkedList2.addAll(linkedList);
        }
        w wVarAa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa();
        wVarAa.getClass();
        if (str == null || (cursorRawQuery = wVarAa.rawQuery(String.format("select * from %s where %s=\"%s\"", "GameHaowanMedia", "hostTaskId", str), new String[0])) == null) {
            z17 = false;
        } else {
            z17 = cursorRawQuery.getCount() != 0;
            cursorRawQuery.close();
        }
        if (!z17) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
                if (webViewJSSDKFileItemB != null) {
                    u uVar = new u();
                    uVar.field_localId = webViewJSSDKFileItemB.f172704e;
                    uVar.field_mediaId = webViewJSSDKFileItemB.f172708i;
                    uVar.field_filePath = webViewJSSDKFileItemB.f172706g;
                    uVar.field_thumbPath = webViewJSSDKFileItemB.f172705f;
                    uVar.field_mediaType = webViewJSSDKFileItemB.f172710n;
                    uVar.field_size = webViewJSSDKFileItemB.f172711o;
                    uVar.field_width = webViewJSSDKFileItemB.f172712p;
                    uVar.field_height = webViewJSSDKFileItemB.f172713q;
                    uVar.field_editFlag = webViewJSSDKFileItemB.f172718v.getInt("mark_edit_flag", 0);
                    if (webViewJSSDKFileItemB instanceof WebViewJSSDKVideoItem) {
                        uVar.field_duration = ((WebViewJSSDKVideoItem) webViewJSSDKFileItemB).f172722w;
                    }
                    if (webViewJSSDKFileItemB instanceof WebViewJSSDKImageItem) {
                        uVar.field_isGif = ((WebViewJSSDKImageItem) webViewJSSDKFileItemB).f172719w;
                    }
                    uVar.field_hostTaskId = this.f349788a;
                    if (webViewJSSDKFileItemB.f172710n == 1) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(f349786o);
                        sb6.append("microMsg.compress.");
                        sb6.append(System.currentTimeMillis());
                        sb6.append((str2 == null ? "" : str2).hashCode() & 65535);
                        String string = sb6.toString();
                        if (this.f349790c && c(string, webViewJSSDKFileItemB.f172706g)) {
                            uVar.field_compressPath = string;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "compress, originSize: %d, dstSize: %d", Long.valueOf(w6.l(webViewJSSDKFileItemB.f172706g)), Long.valueOf(w6.l(uVar.field_compressPath)));
                            webViewJSSDKFileItemB.f172706g = string;
                            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemB);
                        } else {
                            uVar.field_compressPath = webViewJSSDKFileItemB.f172706g;
                        }
                    }
                    ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().insert(uVar);
                }
            }
        }
        com.tencent.mm.plugin.webview.model.d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.n0 n0Var = this.f349800m;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172795d;
        if (copyOnWriteArraySet != null && n0Var != null && !copyOnWriteArraySet.contains(n0Var)) {
            copyOnWriteArraySet.add(n0Var);
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().b(this.f349801n);
    }

    public static int a(d3 d3Var, int i16) {
        d3Var.getClass();
        if (i16 == 4) {
            return 2;
        }
        return i16 == 1 ? 1 : 0;
    }

    public void b() {
        this.f349797j = true;
        LinkedList linkedList = this.f349789b;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.webview.modeltools.z.Ia().e((String) it.next());
        }
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().x0(linkedList);
        d();
    }

    public final boolean c(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.y1.c(str2)) {
            return false;
        }
        try {
            ((xr.g) ((yr.l3) bv4.n0.c(yr.l3.class))).getClass();
            boolean zA = com.tencent.mm.plugin.appbrand.utils.e0.a(str, str2, 1440, 1080, 70);
            if (zA) {
                w6.h(str2);
            }
            return zA;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Haowan.GameUploadMediaEngine", e16, "", new Object[0]);
            return false;
        }
    }

    public void d() {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f349800m);
        com.tencent.mm.plugin.webview.model.d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.m0 m0Var = this.f349801n;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172796e;
        if (copyOnWriteArraySet != null && m0Var != null) {
            copyOnWriteArraySet.remove(m0Var);
        }
        ((HashSet) this.f349792e).clear();
        ((HashSet) this.f349794g).clear();
        ((HashSet) this.f349793f).clear();
        this.f349789b.clear();
        this.f349791d = null;
    }

    public final synchronized void e() {
        c3 c3Var;
        if (this.f349797j) {
            return;
        }
        this.f349793f.addAll(this.f349792e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "upload, list : %s", this.f349793f.toString());
        this.f349796i = false;
        synchronized (this.f349792e) {
            Iterator it = ((HashSet) this.f349792e).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (this.f349797j) {
                    return;
                }
                u uVarG0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().G0(str);
                if (uVarG0 == null || uVarG0.field_localId == null || !x8.K0(uVarG0.field_mediaUrl)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "upload, remvoe: %s", str);
                    ((HashSet) this.f349793f).remove(str);
                } else {
                    if (com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str) == null) {
                        int i16 = uVarG0.field_mediaType;
                        if (i16 == 1) {
                            WebViewJSSDKImageItem webViewJSSDKImageItem = new WebViewJSSDKImageItem();
                            webViewJSSDKImageItem.f172704e = uVarG0.field_localId;
                            webViewJSSDKImageItem.f172708i = uVarG0.field_mediaId;
                            if (!this.f349790c || w6.k(uVarG0.field_compressPath)) {
                                webViewJSSDKImageItem.f172706g = uVarG0.field_filePath;
                            } else {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(f349786o);
                                sb6.append("microMsg.compress.");
                                sb6.append(System.currentTimeMillis());
                                sb6.append((str == null ? "" : str).hashCode() & 65535);
                                String string = sb6.toString();
                                if (c(string, uVarG0.field_filePath)) {
                                    uVarG0.field_compressPath = string;
                                } else {
                                    uVarG0.field_compressPath = uVarG0.field_filePath;
                                }
                                webViewJSSDKImageItem.f172706g = uVarG0.field_compressPath;
                            }
                            webViewJSSDKImageItem.f172705f = uVarG0.field_thumbPath;
                            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKImageItem);
                        } else if (i16 == 4) {
                            WebViewJSSDKVideoItem webViewJSSDKVideoItem = new WebViewJSSDKVideoItem();
                            webViewJSSDKVideoItem.f172704e = uVarG0.field_localId;
                            webViewJSSDKVideoItem.f172708i = uVarG0.field_mediaId;
                            webViewJSSDKVideoItem.f172706g = uVarG0.field_filePath;
                            webViewJSSDKVideoItem.f172705f = uVarG0.field_thumbPath;
                            webViewJSSDKVideoItem.f172722w = uVarG0.field_duration;
                            webViewJSSDKVideoItem.f172712p = uVarG0.field_width;
                            webViewJSSDKVideoItem.f172713q = uVarG0.field_height;
                            webViewJSSDKVideoItem.f172711o = (int) uVarG0.field_size;
                            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKVideoItem);
                        }
                    }
                    int i17 = uVarG0.field_mediaType;
                    if (i17 != 1) {
                        if (i17 == 4 && !f(str, CdnLogic.kMediaTypeAppVideo, com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, 2)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "upload, ret is false, remvoe: %s", str);
                            ((HashSet) this.f349793f).remove(str);
                        }
                    } else if (!f(str, 20301, 215, 2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "upload, ret is false, remvoe: %s", str);
                        ((HashSet) this.f349793f).remove(str);
                    }
                }
            }
            this.f349796i = true;
            if (((HashSet) this.f349793f).isEmpty() && (c3Var = this.f349791d) != null) {
                ((y) c3Var).a(true);
            }
        }
    }

    public final boolean f(String str, int i16, int i17, int i18) {
        this.f349798k.put(str, Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "uploadMediaFile, localId : %s", str);
        iv4.a.a(new b3(this, str));
        return com.tencent.mm.plugin.webview.modeltools.z.Ia().c("", str, i16, i17, i18, null);
    }
}
