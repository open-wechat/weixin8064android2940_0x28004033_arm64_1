package ps0;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import at0.r;
import bv4.n0;
import bv4.w;
import com.tencent.mm.mj_template.album_template.multi_template.MaasAlbumMultiTemplatePreviewUI;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import d05.q;
import gl.n9;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;
import ns0.t;
import rd5.t0;
import v55.y;

@cv4.b
/* loaded from: classes10.dex */
public final class i extends w implements m1, fs0.g {

    /* renamed from: d */
    public r f330450d;

    /* renamed from: e */
    public final x0 f330451e = y0.b();

    /* renamed from: f */
    public final q f330452f = new q();

    public void aa(Context context, Intent originIntent, MaasAlbumMultiTemplateRequestParams params) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(originIntent, "originIntent");
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("MicroMsg.PluginMJTemplate", "enterMultiTemplatePreviewUI", null);
        originIntent.setClass(context, MaasAlbumMultiTemplatePreviewUI.class);
        originIntent.putExtra("request_params", params);
        ArrayList arrayList = new ArrayList();
        arrayList.add(originIntent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/mj_template/plugin/PluginMaasTemplate", "enterMultiTemplatePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/mj_template/api/MaasAlbumMultiTemplateRequestParams;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/mj_template/plugin/PluginMaasTemplate", "enterMultiTemplatePreviewUI", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/mj_template/api/MaasAlbumMultiTemplateRequestParams;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void da(boolean z16) {
        g5.s(g5.f299614a, false, null, z16, 3, null);
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f330452f.f207366f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            zs0.c.f447277g.e();
            zs0.c.f447278h.e();
        }
        t tVar = t.f313988a;
        m2.j("MicroMsg.MaasSdkResMgr", "init: " + t.f313989b, null);
        if (!z.f182626k) {
            m2.s("MicroMsg.MaasSdkResMgr", "check res only arm64", null);
            return;
        }
        List listDa = ((qw.a) ((rw.r) n0.c(rw.r.class))).da(103);
        StringBuilder sb6 = new StringBuilder("init: resList ");
        sb6.append(listDa != null ? ph5.n0.e0(listDa, null, null, null, 0, null, ns0.q.f313985d, 31, null) : null);
        m2.j("MicroMsg.MaasSdkResMgr", sb6.toString(), null);
        if (listDa != null) {
            Iterator it = listDa.iterator();
            while (it.hasNext()) {
                int i16 = ((n9) it.next()).field_subType;
                if (!w6.k(ns0.i.f313976b + '/' + i16)) {
                    String strFa = ((qw.a) ((rw.r) n0.c(rw.r.class))).fa(103, i16);
                    m2.j("MicroMsg.MaasSdkResMgr", "init: get cached file " + i16 + ", " + strFa, null);
                    if (strFa != null) {
                        t tVar2 = t.f313988a;
                        ReentrantLock reentrantLock = t.f313991d;
                        reentrantLock.lock();
                        try {
                            tVar2.i(i16, strFa);
                            w6.f(ns0.i.f313977c);
                        } finally {
                            reentrantLock.unlock();
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        ((t0) t0.f344539d).j(ns0.r.f313986d, 5000L);
        v.J(null, ns0.l.f313981d);
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).ya(c0.clicfg_maas_clean_legacy_res, y.RepairerConfig_Maas_CleanLegacyRes_Int, 1) == 1;
        m2.j("MicroMsg.MaasSdkResMgr", "isEnableCleanLegacyRes: " + z16, null);
        if (z16) {
            v.J(null, ns0.m.f313982d);
        }
        m2.j("MicroMsg.MaasSdkResMgr", "init: end", null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f330452f.c();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f330452f.b("PluginMaasTemplate");
    }
}
