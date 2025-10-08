package rv2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f349938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f349939e;

    public r0(v0 v0Var, int i16) {
        this.f349939e = v0Var;
        this.f349938d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        v0 v0Var = this.f349939e;
        LinkedList linkedList = new LinkedList(v0Var.f349984a);
        Set set = v0Var.f349985b;
        set.addAll(linkedList);
        com.tencent.mm.plugin.webview.model.d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.n0 n0Var = v0Var.f349994k;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172795d;
        if (copyOnWriteArraySet != null && n0Var != null && !copyOnWriteArraySet.contains(n0Var)) {
            copyOnWriteArraySet.add(n0Var);
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().b(v0Var.f349993j);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload, list : %s", linkedList.toString());
        v0Var.f349987d = false;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int i16 = this.f349938d;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload image", null);
                if (!v0.a(v0Var, str, 20301, 215, 2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload, ret is false, remove: %s", str);
                    ((HashSet) set).remove(str);
                    vt2.o1 o1Var = v0Var.f349988e;
                    if (o1Var != null) {
                        ((c03.m) o1Var).a(false, -1, null, null, null, null);
                    }
                    v0.b(v0Var);
                    return;
                }
            } else if (i16 != 2) {
                continue;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload video", null);
                if (v0Var.f349992i.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "thumbLocalId is empty", null);
                } else {
                    WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
                    if (webViewJSSDKFileItemB == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Haowan.GameHaowanUploadTask", "get webview file chooser item  by local id failed : %s", str);
                        vt2.o1 o1Var2 = v0Var.f349988e;
                        if (o1Var2 != null) {
                            ((c03.m) o1Var2).a(false, -2, null, null, null, null);
                            return;
                        }
                        return;
                    }
                    WebViewJSSDKFileItem webViewJSSDKFileItemB2 = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(v0Var.f349992i);
                    if (webViewJSSDKFileItemB2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Haowan.GameHaowanUploadTask", "get thumb webview file chooser item  by local id failed : %s", v0Var.f349992i);
                        vt2.o1 o1Var3 = v0Var.f349988e;
                        if (o1Var3 != null) {
                            ((c03.m) o1Var3).a(false, -2, null, null, null, null);
                            return;
                        }
                        return;
                    }
                    String str2 = webViewJSSDKFileItemB2.f172706g;
                    webViewJSSDKFileItemB.f172705f = str2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "item.thumFilePath:%s", str2);
                }
                if (!v0.a(v0Var, str, CdnLogic.kMediaTypeAppVideo, com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, 2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload, ret is false, remove: %s", str);
                    ((HashSet) set).remove(str);
                    vt2.o1 o1Var4 = v0Var.f349988e;
                    if (o1Var4 != null) {
                        ((c03.m) o1Var4).a(false, -1, null, null, null, null);
                    }
                    v0.b(v0Var);
                    return;
                }
            }
        }
        v0Var.f349987d = true;
    }
}
