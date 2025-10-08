package o73;

import android.graphics.BitmapFactory;
import bv4.n0;
import com.tencent.mm.repairer.config.global.RepairerConfigSendMMFGFileSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import qr.b1;
import rg0.j1;
import v55.c1;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f317202d;

    /* renamed from: e */
    public final /* synthetic */ o f317203e;

    /* renamed from: f */
    public final /* synthetic */ String f317204f;

    /* renamed from: g */
    public final /* synthetic */ int f317205g;

    public r(long j16, o oVar, String str, int i16) {
        this.f317202d = j16;
        this.f317203e = oVar;
        this.f317204f = str;
        this.f317205g = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        m2.j("MicroMsg.NetSceneMultiMediaReport", "do report, id:%d", Long.valueOf(this.f317202d));
        if (this.f317203e.f317178e != 1) {
            String[] strArrSplit = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multi_media_report_video_sample, "0,0.5,1.0", true).split(",");
            float[] fArr = new float[strArrSplit.length];
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                fArr[i16] = x8.K(strArrSplit[i16], 0.0f);
            }
            String strI = w6.i(this.f317204f, false);
            final String str = this.f317204f;
            final o oVar = this.f317203e;
            final int i17 = this.f317205g;
            final long j16 = this.f317202d;
            di5.p pVar = new di5.p() { // from class: o73.r$$a
                @Override // di5.p
                public final Object invoke(Object obj, Object obj2) {
                    int i18 = i17;
                    long j17 = j16;
                    LinkedList linkedList = (LinkedList) obj;
                    oh5.l lVar = (oh5.l) obj2;
                    if (c1.f378898a.g(new RepairerConfigSendMMFGFileSwitch()) == 1) {
                        StringBuilder sb6 = new StringBuilder();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            Iterator it5 = ((LinkedList) it.next()).iterator();
                            while (it5.hasNext()) {
                                sb6.append((Float) it5.next());
                                sb6.append("\n");
                            }
                            sb6.append("\n\n");
                        }
                        ((l80.h) ((b1) n0.c(b1.class))).Fa(String.format("mmfg_rpt_%s.txt", Long.valueOf(System.currentTimeMillis())), sb6.toString().getBytes(), true);
                    }
                    Integer numValueOf = Integer.valueOf(linkedList.size());
                    String str2 = str;
                    m2.j("MicroMsg.NetSceneMultiMediaReport", "mmfg check result:%s, path:%s", numValueOf, str2);
                    n nVar = new n();
                    LinkedList linkedList2 = new LinkedList();
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        LinkedList linkedList3 = (LinkedList) it6.next();
                        if (linkedList.size() > 38400) {
                            linkedList3 = new LinkedList(linkedList3.subList(0, 38400));
                        }
                        m mVar = new m();
                        mVar.f317175d = linkedList3;
                        linkedList2.add(mVar);
                    }
                    nVar.f317176d = linkedList2;
                    int iIntValue = ((Integer) lVar.f319907d).intValue();
                    o oVar2 = oVar;
                    oVar2.f317187q = iIntValue;
                    oVar2.f317188r = ((Integer) lVar.f319908e).intValue();
                    try {
                        byte[] byteArray = nVar.toByteArray();
                        m2.j("MicroMsg.NetSceneMultiMediaReport", "[checkImg] byte size = " + byteArray.length, null);
                        oVar2.B = new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length);
                    } catch (IOException e16) {
                        m2.n("MicroMsg.NetSceneMultiMediaReport", e16, String.format("error %s", str2), new Object[0]);
                    }
                    j1.d().g(new u(oVar2, i18, j17, null));
                    return null;
                }
            };
            l lVar = l.f317168a;
            synchronized (l.class) {
                kotlinx.coroutines.l.f(null, new e(pVar, strI, fArr, null), 1, null);
            }
            return;
        }
        BitmapFactory.Options optionsJ0 = x.j0(this.f317204f);
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multi_media_report_filter_limit, 2048);
        int i18 = optionsJ0.outWidth;
        int i19 = optionsJ0.outHeight;
        if (i18 * i19 > iSa * iSa && i18 * i19 > oj.f() * oj.g()) {
            m2.s("MicroMsg.NetSceneMultiMediaReport", "image too large (%d * %d)", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
            j1.d().g(new u(this.f317203e, this.f317205g, this.f317202d, null));
            return;
        }
        o oVar2 = this.f317203e;
        oVar2.f317187q = optionsJ0.outWidth;
        oVar2.f317188r = optionsJ0.outHeight;
        String str2 = this.f317204f;
        t tVar = new t(this);
        l lVar2 = l.f317168a;
        synchronized (l.class) {
            kotlinx.coroutines.l.f(null, new d(tVar, str2, null), 1, null);
        }
    }
}
