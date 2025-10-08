package com.tencent.mm.plugin.downloader_app.model;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.app.k2;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k0 extends com.tencent.mm.plugin.ball.service.d {

    /* renamed from: v */
    public static final LinkedList f91919v = new LinkedList();

    /* renamed from: q */
    public r1 f91923q;

    /* renamed from: n */
    public final LinkedList f91920n = new LinkedList();

    /* renamed from: o */
    public final LinkedList f91921o = new LinkedList();

    /* renamed from: p */
    public boolean f91922p = false;

    /* renamed from: r */
    public final l44.g0 f91924r = new c0(this);

    /* renamed from: s */
    public final k2 f91925s = new d0(this);

    /* renamed from: t */
    public boolean f91926t = false;

    /* renamed from: u */
    public final zh1.c0 f91927u = new g0(this);

    public k0(c0 c0Var) {
        x(16, "GameDownloadFloatBall");
        U1(2);
        A1().f87673f = 11;
        c2(true);
        G0();
        wh1.p pVar = wh1.o.f392050a;
        ((HashMap) pVar.f392051a).put(16, new f0(this));
    }

    public static void g2(k0 k0Var) {
        k0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("from_scene", 2);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(a3.f181960a, intent, null);
        com.tencent.mm.game.report.l.c(a3.f181960a, 34, 3403, 1, 6, 0, k0Var.h2());
    }

    public final String h2() {
        LinkedList linkedList = this.f91920n;
        if (linkedList.isEmpty()) {
            return "";
        }
        HashMap map = new HashMap();
        map.put("gamenum", String.valueOf(linkedList.size()));
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append("_");
        }
        sb6.deleteCharAt(sb6.length() - 1);
        map.put("appidg", sb6.toString());
        return xd0.a.c(map);
    }

    public final void i2(String str, boolean z16) {
        LinkedList linkedList = this.f91920n;
        linkedList.remove(str);
        this.f91921o.remove(str);
        if (!linkedList.isEmpty()) {
            Z1(this.f91926t);
            m2.j("MicroMsg.GameDownloadFloatBallHelper", "onTaskFinished, isInDownloadMainUI:%s", Boolean.valueOf(this.f91926t));
            k2();
            l2();
            return;
        }
        this.f91922p = true;
        a0();
        if (z16) {
            j2(true);
        }
    }

    public void j2(boolean z16) {
        r4.H("download_app").putBoolean("show_red_dot", z16);
        r4.H("download_app").putLong("red_dot_create_time", System.currentTimeMillis());
        Iterator it = f91919v.iterator();
        while (it.hasNext()) {
            ((ts1.u) it.next()).a(z16);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("show", z16);
        ToolsProcessIPCService.a(bundle, j0.class, null);
    }

    public final void k2() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f91920n;
        Iterator it = linkedList2.iterator();
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(str);
            if (aVarD == null || aVarD.field_status != 1) {
                linkedList.add(str);
            } else {
                j17 += aVarD.field_downloadedSize;
                j16 += aVarD.field_totalSize;
            }
        }
        if (j16 > 0) {
            long j18 = (j17 * 100) / j16;
            BallInfo ballInfo = this.f87720d;
            if (ballInfo != null && ballInfo.A != j18) {
                ballInfo.A = j18;
                G0();
            }
        }
        if (linkedList.size() > 0) {
            linkedList2.remove(linkedList);
        }
    }

    public final void l2() {
        int size = this.f91920n.size();
        if (size > 0) {
            StringBuilder sb6 = new StringBuilder();
            if (this.f91921o.size() > 0) {
                sb6.append(a3.f181964e.getString(R.string.aoh));
            }
            while (true) {
                size--;
                if (size <= 0) {
                    break;
                }
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str = (String) this.f91920n.get(size);
                ((cs.c) i0Var).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
                if (mVarG != null) {
                    sb6.append(mVarG.field_appName);
                    sb6.append("\u3001");
                }
            }
            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
            String str2 = (String) this.f91920n.get(0);
            ((cs.c) i0Var2).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG2 = com.tencent.mm.pluginsdk.model.app.w.g(str2);
            if (mVarG2 != null) {
                sb6.append(mVarG2.field_appName);
            }
            String string = sb6.toString();
            m2.j("MicroMsg.GameDownloadFloatBallHelper", "updateTitle, name = %s, length : %d", string, Integer.valueOf(string.length()));
            b2(string);
        }
    }
}
