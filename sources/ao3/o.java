package ao3;

import android.graphics.RectF;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.protocal.protobuf.GoodsObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import wq4.ih;
import wq4.jh;
import wq4.ri5;
import xn3.a0;
import xn3.z;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f8301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ri5 f8302f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f8303g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f8304h;

    public o(int i16, p pVar, ri5 ri5Var, List list, String str) {
        this.f8300d = i16;
        this.f8301e = pVar;
        this.f8302f = ri5Var;
        this.f8303g = list;
        this.f8304h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList;
        Iterator it;
        Iterator it5;
        p pVar = this.f8301e;
        long j16 = pVar.f8305e;
        xn3.p pVar2 = pVar.f8306f;
        int i16 = pVar2.f425572g;
        int i17 = this.f8300d;
        a0 a0Var = new a0(i17, j16, i16);
        ri5 response = this.f8302f;
        kotlin.jvm.internal.o.g(response, "response");
        ArrayList arrayList = a0Var.f425491d;
        arrayList.clear();
        a0Var.f425493f = response.BaseResponse.f403044d;
        LinkedList linkedList2 = response.f409080d;
        if (linkedList2 != null) {
            Iterator it6 = linkedList2.iterator();
            while (it6.hasNext()) {
                jh jhVar = (jh) it6.next();
                if (jhVar != null && (linkedList = jhVar.f402368h) != null) {
                    Iterator it7 = linkedList.iterator();
                    while (it7.hasNext()) {
                        ih ihVar = (ih) it7.next();
                        if (ihVar != null) {
                            z zVar = new z();
                            zVar.f425601c = a0Var.f425490c;
                            String str = ihVar.f401580g;
                            if (str == null) {
                                str = "";
                            }
                            zVar.f425607i = str;
                            zVar.f425606h = ihVar.f401577d;
                            GoodsObject goodsObject = ihVar.f401578e;
                            if (goodsObject == null || goodsObject.obj_w <= 0.0f || goodsObject.obj_h <= 0.0f) {
                                it = it6;
                                it5 = it7;
                            } else {
                                it = it6;
                                it5 = it7;
                                zVar.f425608j = new RectF(goodsObject.relative_minx, goodsObject.relative_miny, goodsObject.relative_maxx, goodsObject.relative_maxy);
                            }
                            zVar.f425613o = response.f409083g;
                            zVar.f425614p = ihVar.f401581h;
                            String str2 = jhVar.f402366f;
                            zVar.f425609k = str2 != null ? str2 : "";
                            zVar.f425612n = jhVar.f402365e;
                            m2.j("MicroMsg.ScanProductRecognizeResult", "convertFromUploadResponse reqKey: %s, trackId: %s, scanImageType: %s, goodsRect: %s, needPoi: %s", zVar.f425607i, Integer.valueOf(zVar.f425606h), Integer.valueOf(zVar.f425601c), zVar.f425608j, Boolean.valueOf(response.f409082f));
                            arrayList.add(zVar);
                            it6 = it;
                            it7 = it5;
                        }
                    }
                }
            }
        }
        a0Var.f425492e = pVar2.f425571f.f425519k;
        h1.f149566h = false;
        if (!(!arrayList.isEmpty())) {
            Iterator it8 = this.f8303g.iterator();
            while (it8.hasNext()) {
                int iIntValue = ((Number) it8.next()).intValue();
                z zVar2 = new z();
                pVar.a(pVar2, zVar2);
                zVar2.f425606h = iIntValue;
                zVar2.f425605g = 3;
                arrayList.add(zVar2);
            }
            m2.e("MicroMsg.AiScanImageUploadTask", "onUploadSuccessWrapper failed because of no req key, source: %d, scanImageType: %s, requestTrackIdList: %s", Integer.valueOf(i17), Integer.valueOf(pVar2.f425572g), n0.e0(this.f8303g, ",", null, null, 0, null, null, 62, null));
            if (pVar.f8308h) {
                return;
            }
            pVar.f8307g.b(a0Var, this.f8300d, pVar.f8305e, 4, -1, this.f8304h);
            return;
        }
        Iterator it9 = arrayList.iterator();
        while (it9.hasNext()) {
            z zVar3 = (z) it9.next();
            pVar.a(pVar2, zVar3);
            zVar3.f425605g = 2;
            com.tencent.mm.plugin.scanner.model.h hVar = a0Var.f425492e;
            if (hVar != null) {
                String str3 = zVar3.f425613o;
                hVar.f149556h = (str3 == null || !str3.equals("retrieval_by_req_key_circle_search")) ? 1 : 2;
            }
        }
        m2.j("MicroMsg.AiScanImageUploadTask", "onUploadSuccess source: %d, scanImageType: %s, requestTrackIdList: %s, isCancelled: %b", Integer.valueOf(i17), Integer.valueOf(pVar2.f425572g), n0.e0(this.f8303g, ",", null, null, 0, null, null, 62, null), Boolean.valueOf(pVar.f8308h));
        if (pVar.f8308h) {
            return;
        }
        pVar.f8307g.a(a0Var);
    }
}
