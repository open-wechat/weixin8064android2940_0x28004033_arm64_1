package oo1;

import android.util.SparseArray;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;
import no1.f;
import oh5.n;
import qo1.k;
import xo1.g;

/* loaded from: classes13.dex */
public final class c implements j {

    /* renamed from: a */
    public final /* synthetic */ e f321167a;

    public c(e eVar) {
        this.f321167a = eVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j
    public final void a(int i16, ByteBuffer byteBuffer, int i17, int i18, int i19) {
        ByteBuffer byteBuffer2;
        int renderRotation;
        boolean z16;
        String str;
        uo1.c cVarA;
        boolean z17;
        WeakReference weakReference;
        yo1.b bVar = this.f321167a.f321170b;
        int i26 = ((i17 * i18) * 3) / 2;
        SparseArray sparseArray = bVar.f438125e;
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(i26);
        do {
            byteBuffer2 = (concurrentLinkedDeque == null || (weakReference = (WeakReference) concurrentLinkedDeque.poll()) == null) ? null : (ByteBuffer) weakReference.get();
            renderRotation = 0;
            if ((concurrentLinkedDeque != null ? concurrentLinkedDeque.size() : 0) <= 0) {
                break;
            }
        } while (byteBuffer2 == null);
        int i27 = bVar.f438126f;
        bVar.f438126f = i27 + 1;
        if (i27 % 200 == 0) {
            m2.j("MicroMsg.MTR.BufferManager", "clear cache", null);
            sparseArray.clear();
        }
        yo1.a aVar = new yo1.a(bVar, null, byteBuffer2 == null ? ByteBuffer.allocateDirect(i26) : byteBuffer2, 1, null);
        long j16 = 200;
        if (System.currentTimeMillis() - aVar.f438120c <= 200) {
            z16 = aVar.f438121d;
        } else {
            aVar.a();
            z16 = false;
        }
        ByteBuffer byteBuffer3 = z16 ? aVar.f438119b : null;
        if (byteBuffer3 != null) {
            synchronized (byteBuffer3) {
                byteBuffer3.clear();
                byteBuffer.clear().limit(byteBuffer3.capacity());
                byteBuffer3.put(byteBuffer);
            }
            e eVar = this.f321167a;
            int i28 = 1;
            boolean z18 = (i19 & 128) == 128;
            if (z18) {
                str = "" + i16 + "_screen";
            } else {
                str = "" + i16 + "_video";
            }
            String str2 = str;
            m2.j("MicroMsg.MTR.OpenVoiceEngineOp", "weiranli: framecallback, " + i17 + 'x' + i18 + ", viewname:" + str2, null);
            HashMap map = (HashMap) eVar.f321171c.get(Integer.valueOf(i16));
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    j jVar = (j) ((Map.Entry) it.next()).getValue();
                    if (System.currentTimeMillis() - aVar.f438120c <= j16) {
                        z17 = aVar.f438121d;
                    } else {
                        aVar.a();
                        z17 = false;
                    }
                    jVar.a(i16, z17 ? aVar.f438119b : null, i17, i18, i19);
                    str2 = str2;
                    aVar = aVar;
                    j16 = 200;
                }
            }
            String username = str2;
            yo1.a aVar2 = aVar;
            a aVar3 = eVar.f321169a;
            if (!z18) {
                i28 = -1;
            } else if ((i19 & 256) == 0) {
                int i29 = (i19 & 512) == 0 ? 1 : 2;
                if ((i19 & 1024) != 0) {
                    i29 += 2;
                }
                i28 = i29;
            }
            o.g(username, "username");
            f fVar = (f) aVar3;
            fVar.getClass();
            k kVar = (k) ((n) fVar.f312995a.f347631n).getValue();
            uo1.b bVarA = fVar.f312996b.c().f347629i.a(username);
            if (bVarA != null && (cVarA = bVarA.a()) != null) {
                renderRotation = ((y2) cVarA).getRenderRotation();
            }
            so1.n nVar = new so1.n(aVar2, username, new g(i17, i18, (renderRotation + 90) % v2helper.VOIP_ENC_HEIGHT_LV1, false, 0, 24, null), i28);
            kVar.getClass();
            zk5.o oVar = (zk5.o) kVar.f338374f;
            if (oVar.k()) {
                return;
            }
            oVar.g(nVar);
        }
    }
}
