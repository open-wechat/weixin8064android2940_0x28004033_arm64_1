package b45;

import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f12137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t5 f12138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12139f;

    public i5(SendAppMessageWrapperUI sendAppMessageWrapperUI, List list, t5 t5Var) {
        this.f12139f = sendAppMessageWrapperUI;
        this.f12137d = list;
        this.f12138e = t5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = new HashMap();
        int i16 = 0;
        while (true) {
            List list = this.f12137d;
            int size = list.size();
            SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12139f;
            if (i16 >= size) {
                sendAppMessageWrapperUI.runOnUiThread(new h5(this, map));
                return;
            }
            r5 r5Var = (r5) list.get(i16);
            if (r5Var != null) {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                String str = r5Var.f12300b;
                if (com.tencent.mm.pluginsdk.model.app.w.d(str) && str.startsWith("content")) {
                    qd3.p.aa();
                    String str2 = qd3.p.da() + "content_" + System.currentTimeMillis();
                    long jD = com.tencent.mm.vfs.w6.d(str, str2, false);
                    if (jD <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "run: doCheckAndCopyFile copy file fail", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "doCheckAndCopyFile:ret:%s localFilePath:%s filePath:%s ", Long.valueOf(jD), str2, str);
                        map.put(r5Var.f12299a, new s5(sendAppMessageWrapperUI, str2, str));
                    }
                }
            }
            i16++;
        }
    }
}
