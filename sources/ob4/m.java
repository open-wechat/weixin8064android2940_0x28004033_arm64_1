package ob4;

import android.content.Context;
import com.tencent.mm.plugin.vlog.model.e1;
import com.tencent.mm.plugin.vlog.model.l1;
import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.plugin.vlog.model.n0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.plugin.vlog.model.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g84;
import wq4.kb6;
import wq4.lj0;
import wq4.te0;
import wq4.uj6;
import wq4.xm6;

/* loaded from: classes13.dex */
public final class m implements ai3.f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.tencent.mm.plugin.vlog.model.p1] */
    @Override // ai3.f
    public ai3.g a(xh3.g editorData, lj0 extraConfig) {
        te0 te0Var;
        m1 m1Var;
        ArrayList arrayList;
        l1 l1Var;
        m1 m1Var2;
        Iterator it;
        long j16;
        n0 n0Var;
        kotlin.jvm.internal.o.g(editorData, "editorData");
        kotlin.jvm.internal.o.g(extraConfig, "extraConfig");
        te0 te0Var2 = new te0();
        byte[] bArr = editorData.field_baseItemData;
        if (bArr == null) {
            te0Var = null;
        } else {
            try {
                te0Var2.parseFrom(bArr);
                te0Var = te0Var2;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (te0Var != null) {
            l1 l1Var2 = l1Var;
            l1 l1Var3 = new l1(0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 2047, null);
            l1Var2.f165591g = editorData.field_audioBitrate;
            l1Var2.f165590f = editorData.field_videoBitrate;
            l1Var2.f165588d = editorData.field_targetWidth;
            l1Var2.f165589e = editorData.field_targetHeight;
            l1Var2.f165592h = editorData.field_frameRate;
            l1Var2.f165594j = editorData.field_audioSampleRate;
            l1Var2.f165595k = editorData.field_audioChannelCount;
            l1Var2.f165593i = editorData.field_videoRotate;
            l1Var2.f165586b = te0Var.f410702h;
            l1Var2.f165585a = (int) te0Var.f410700f;
            String outputVideoPath = extraConfig.f404102o;
            kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
            l1Var2.f165587c = outputVideoPath;
            uj6 uj6Var = new uj6();
            try {
                uj6Var.parseFrom(te0Var.E.g());
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
                uj6Var = null;
            }
            if (uj6Var != null) {
                xm6 xm6Var = uj6Var.f411690d;
                float[] fArr = {te0Var.f410709r, te0Var.f410711t, te0Var.f410710s, te0Var.f410712u};
                xh3.n nVar = xh3.n.f423880a;
                LinkedList baseItemData = te0Var.f410713v;
                kotlin.jvm.internal.o.f(baseItemData, "baseItemData");
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ArrayList arrayListC = nVar.c(baseItemData, context);
                if (xm6Var != null) {
                    long j17 = xm6Var.f414483d;
                    LinkedList materials = xm6Var.f414487h;
                    kotlin.jvm.internal.o.f(materials, "materials");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it5 = materials.iterator();
                    while (it5.hasNext()) {
                        g84 g84Var = (g84) it5.next();
                        long j18 = g84Var.f399703e;
                        if (j18 == 2) {
                            String path = g84Var.f399716u;
                            kotlin.jvm.internal.o.f(path, "path");
                            long j19 = g84Var.f399710o;
                            it = it5;
                            boolean z16 = g84Var.f399711p;
                            arrayList = arrayListC;
                            l1Var = l1Var2;
                            float f16 = (float) g84Var.f399712q;
                            j16 = j17;
                            long j26 = g84Var.f399704f;
                            m1Var2 = m1Var;
                            n0Var = new p1(path, j19, 0L, z16, f16, j26, j26 + g84Var.f399705g);
                        } else {
                            arrayList = arrayListC;
                            l1Var = l1Var2;
                            m1Var2 = m1Var;
                            it = it5;
                            j16 = j17;
                            if (j18 == 1) {
                                String path2 = g84Var.f399716u;
                                kotlin.jvm.internal.o.f(path2, "path");
                                long j27 = g84Var.f399704f;
                                n0Var = new n0(path2, j27, j27 + g84Var.f399705g, null, 8, null);
                            } else {
                                n0Var = null;
                            }
                        }
                        if (n0Var != null) {
                            if (g84Var.f399708m == 3) {
                                x0 x0Var = x0.f165709d;
                            } else {
                                x0 x0Var2 = x0.f165709d;
                            }
                            kb6 kb6Var = g84Var.f399715t;
                            if (kb6Var != null && kb6Var.f403024d == 2) {
                                e1 e1Var = e1.f165516d;
                            } else {
                                e1 e1Var2 = e1.f165516d;
                            }
                        } else {
                            n0Var = null;
                        }
                        if (n0Var != null) {
                            arrayList2.add(n0Var);
                        }
                        it5 = it;
                        j17 = j16;
                        l1Var2 = l1Var;
                        arrayListC = arrayList;
                        m1Var = m1Var2;
                    }
                    String music_url = xm6Var.f414484e.f406571f;
                    kotlin.jvm.internal.o.f(music_url, "music_url");
                    m1 m1Var3 = new m1(j17, arrayList2, music_url, xm6Var, null, null, null, null, 240, null);
                    m1Var3.f165608g = fArr;
                    m1Var3.f165606e = arrayListC;
                    y yVar = new y(m1Var3, l1Var2);
                    m2.j("MicroMsg.VLogMixerInstanceManager", "music url:" + xm6Var.f414484e.f406576n + " exist:" + w6.k(xm6Var.f414484e.f406576n), null);
                    String str = xm6Var.f414484e.f406576n;
                    m2.j("MicroMsg.VLogRemuxer", "setMusicPath path", null);
                    yVar.f317745j = str;
                    int i16 = uj6Var.f411691e;
                    int i17 = uj6Var.f411692f;
                    l1 l1Var4 = yVar.f317737b;
                    yVar.f317748m = i16 / l1Var4.f165588d;
                    yVar.f317749n = i17 / l1Var4.f165589e;
                    m2.j("MicroMsg.VLogRemuxer", "setPreviewSurfaceSize: [" + i16 + ", " + i17 + "], scale:[" + yVar.f317748m + ", " + yVar.f317749n + ']', null);
                    return yVar;
                }
            }
        }
        m2.e("MicroMsg.VLogMixerInstanceManager", "return null mixer", null);
        return null;
    }
}
