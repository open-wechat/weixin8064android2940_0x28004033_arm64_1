package w84;

import bv4.n0;
import com.tencent.mm.plugin.finder.assist.g4;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import com.tencent.wechat.aff.newlife.FinderCommonReddotSyncResponse;
import com.tencent.wechat.aff.newlife.FinderSyncClientInfo;
import dz0.w6;
import dz0.x7;
import f74.k8;
import gf5.j3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.o;
import pa0.a4;
import pa0.e4;
import pp2.f5;
import pp2.p;
import pp2.w8;
import vj.f9;
import vj.i9;
import vj.j9;
import w01.e;
import wq4.kr2;
import wq4.lk2;
import z20.f;

/* loaded from: classes9.dex */
public final class a implements f {
    @Override // z20.f
    public void a(String path) {
        o.g(path, "path");
        b.a(path);
    }

    @Override // z20.f
    public boolean b(int i16, j3 j3Var) {
        ((a4) ((f9) n0.c(f9.class))).getClass();
        return z84.c.f442847a.b();
    }

    @Override // z20.f
    public byte[] c(int i16) {
        byte[] bytes = ((z01.a) ((e) n0.c(e.class))).aa().getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // z20.f
    public byte[] d(String path) {
        lk2 lk2Var;
        o.g(path, "path");
        boolean z16 = b.f389852a;
        try {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0(path);
            if (raVarI0 != null && (lk2Var = raVarI0.field_ctrInfo) != null) {
                return lk2Var.toByteArray();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TingRedDotManager", e16, "getReddotCtrlInfo exception", new Object[0]);
        }
        return null;
    }

    @Override // z20.f
    public byte[] e(int i16) {
        return wp2.c.f394224a.g(0).toByteArray();
    }

    @Override // z20.f
    public boolean f(int i16) {
        return i16 == 10;
    }

    @Override // z20.f
    public boolean g(String path) {
        o.g(path, "path");
        return o.b(path, "Listen.Entrance") || o.b(path, "Listen.MentionEntrance") || o.b(path, "Listen.Music.Bubble") || o.b(path, "Listen.NonMusic.Bubble") || o.b(path, "Listen.CircleX.Bubble") || o.b(path, "Listen.SlideOver");
    }

    @Override // z20.f
    public void h(int i16, int i17, byte[] bArr) {
        ((z84.c) ((k8) ((i9) n0.c(i9.class))).f226803i.getValue()).getClass();
        StringBuilder sb6 = new StringBuilder("handleSyncResponse businessType: ");
        sb6.append(i16);
        sb6.append(", scene: ");
        sb6.append(i17);
        sb6.append(", finderCommonReddotSyncResponse: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        m2.j("MicroMsg.TingSyncExtension", sb6.toString(), null);
        CopyOnWriteArraySet copyOnWriteArraySet = z84.c.f442848b;
        if (bArr == null || bArr.length == 0) {
            m2.s("MicroMsg.TingSyncExtension", "handleSyncResponse finderCommonReddotSyncResponse is null", null);
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((z84.b) ((z84.a) it.next())).getClass();
                m2.j("MicroMsg.TingRedDotSyncHandler", "handleSyncResponseError scene: " + i17, null);
                if (i17 == 8) {
                    ((e4) ((j9) n0.c(j9.class))).da(null);
                }
            }
            return;
        }
        try {
            FinderCommonReddotSyncResponse finderCommonReddotSyncResponseNewBuilder = FinderCommonReddotSyncResponse.newBuilder();
            finderCommonReddotSyncResponseNewBuilder.mergeFrom(bArr);
            LinkedList<FinderCmdItem> cmdList = finderCommonReddotSyncResponseNewBuilder.build().getCmdList();
            Object[] objArr = new Object[1];
            objArr[0] = cmdList != null ? Integer.valueOf(cmdList.size()) : null;
            m2.j("MicroMsg.TingSyncExtension", "handleSyncResponse cmdListSize: %s", objArr);
            if (cmdList != null) {
                for (FinderCmdItem finderCmdItem : cmdList) {
                    Iterator it5 = copyOnWriteArraySet.iterator();
                    while (it5.hasNext()) {
                        z84.a aVar = (z84.a) it5.next();
                        o.d(finderCmdItem);
                        ((z84.b) aVar).b(finderCmdItem, i17);
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TingSyncExtension", e16, "handleSyncResponse exception", new Object[0]);
        }
    }

    @Override // z20.f
    public byte[] i(int i16) {
        w8 w8Var = (w8) n0.c(w8.class);
        p source = p.Ting;
        ((x7) w8Var).getClass();
        o.g(source, "source");
        int iB = g4.f96694a.b(source, null);
        FinderSyncClientInfo finderSyncClientInfoNewBuilder = FinderSyncClientInfo.newBuilder();
        finderSyncClientInfoNewBuilder.setFinderEntranceTitleLengthLimit(iB * 2);
        finderSyncClientInfoNewBuilder.setFinderEntranceSingleTitleLengthLimit(iB);
        return finderSyncClientInfoNewBuilder.build().toByteArray();
    }

    @Override // z20.f
    public String j(String path) {
        o.g(path, "path");
        return ((a4) ((f9) n0.c(f9.class))).da(path);
    }

    @Override // z20.f
    public byte[] k(String path) {
        o.g(path, "path");
        boolean z16 = b.f389852a;
        try {
            kr2 kr2VarG0 = ((w6) ((f5) n0.c(f5.class))).ke().G0(path);
            if (kr2VarG0 != null) {
                return kr2VarG0.toByteArray();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TingRedDotManager", e16, "getFinderTipsShowInfoAtPath exception", new Object[0]);
        }
        return null;
    }
}
