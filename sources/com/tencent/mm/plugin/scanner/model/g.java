package com.tencent.mm.plugin.scanner.model;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.protocal.protobuf.GoodsObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.lh;
import wq4.mh;
import wq4.nh;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a */
    public final int f149535a;

    /* renamed from: b */
    public long f149536b;

    /* renamed from: c */
    public boolean f149537c;

    /* renamed from: d */
    public boolean f149538d;

    /* renamed from: e */
    public c f149539e;

    /* renamed from: f */
    public nh f149540f;

    /* renamed from: g */
    public boolean f149541g;

    /* renamed from: h */
    public boolean f149542h;

    /* renamed from: i */
    public d f149543i;

    /* renamed from: j */
    public d f149544j;

    public g(int i16, c callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149535a = i16;
        this.f149539e = callback;
    }

    public final void a(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AiScanImageUploader", "cancelResult session: %d", Long.valueOf(j16));
        if (this.f149536b == j16) {
            this.f149538d = true;
            this.f149541g = false;
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            d dVar = this.f149544j;
            s1VarD.d(dVar != null ? dVar.f149508d : null);
            this.f149543i = null;
            this.f149544j = null;
        }
    }

    public final void b(long j16, Bundle bundle) {
        ScanGoodsRequest scanGoodsRequest;
        mh mhVar;
        lh lhVar;
        if (bundle == null) {
            return;
        }
        if (this.f149536b != j16) {
            this.f149537c = false;
            this.f149536b = j16;
        }
        int i16 = bundle.getInt("scan_source", 0);
        byte[] byteArray = bundle.getByteArray("result_best_img");
        int i17 = bundle.getInt("key_scan_goods_mode", 0);
        try {
            scanGoodsRequest = (ScanGoodsRequest) bundle.getParcelable("key_scan_request");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AiScanImageUploader", e16, "getScanGoodsRequest exception", new Object[0]);
            scanGoodsRequest = null;
        }
        if (scanGoodsRequest == null) {
            mhVar = null;
        } else {
            try {
                mh mhVar2 = new mh();
                mhVar2.f404905f = scanGoodsRequest.f149339w;
                mhVar = mhVar2;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AiScanImageUploader", e17, "getJsApiInfo exception", new Object[0]);
            }
        }
        int i18 = scanGoodsRequest != null ? scanGoodsRequest.f149330n : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AiScanImageUploader", "AiScanImage doHandleResult session: %d, source: %d, mode: %d", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1) {
            if (i16 != 2) {
                e();
                return;
            } else if (byteArray != null) {
                g(j16, 0, byteArray, i17, i18, i16, 0, 0, null, false, false, null, mhVar, null);
                return;
            } else {
                e();
                return;
            }
        }
        int i19 = bundle.getInt("result_best_img_id", 0);
        int i26 = bundle.getInt("result_img_origin_width", 0);
        int i27 = bundle.getInt("result_img_origin_height", 0);
        GoodsObject goodsObject = new GoodsObject();
        try {
            goodsObject.parseFrom(bundle.getByteArray("result_crop_object"));
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AiScanImageUploader", e18, "handleResult cropObject parseFrom exception", new Object[0]);
        }
        if (byteArray == null) {
            e();
            return;
        }
        if (scanGoodsRequest == null) {
            lhVar = null;
        } else {
            try {
                lhVar = new lh();
                Bundle bundle2 = scanGoodsRequest.f149328i;
                lhVar.f404057d = bundle2 != null ? bundle2.getString("key_sns_ad_ux_info", "") : "";
                Bundle bundle3 = scanGoodsRequest.f149328i;
                lhVar.f404058e = x8.D1(bundle3 != null ? bundle3.getString("key_gesture_id", "") : "", 0);
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AiScanImageUploader", e19, "getAdInfo exception", new Object[0]);
            }
        }
        boolean z16 = h1.f149572n;
        boolean z17 = h1.f149573o;
        d dVar = this.f149544j;
        g(j16, i19, byteArray, i17, i18, i16, i26, i27, goodsObject, z16, z17, lhVar, mhVar, dVar != null ? dVar.f149509e : null);
    }

    public final void c(long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AiScanImageUploader", "finishResult current: %d, session: %d, success: %b", Long.valueOf(this.f149536b), Long.valueOf(j16), Boolean.valueOf(z16));
        if (this.f149536b == j16) {
            this.f149541g = false;
            this.f149537c = true;
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            d dVar = this.f149544j;
            s1VarD.d(dVar != null ? dVar.f149508d : null);
            this.f149543i = null;
            this.f149544j = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(long r5, android.os.Bundle r7) {
        /*
            r4 = this;
            if (r7 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "scan_source"
            r1 = 0
            r7.getInt(r0, r1)
            com.tencent.mm.plugin.scanner.model.d r0 = r4.f149544j
            if (r0 == 0) goto L37
            if (r0 == 0) goto L15
            boolean r0 = r0.f149506b
            r2 = 1
            if (r0 != r2) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L19
            goto L37
        L19:
            r0 = 0
            java.lang.String r2 = "MicroMsg.AiScanImageUploader"
            java.lang.String r3 = "handleResult replace waiting request"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            com.tencent.mm.plugin.scanner.model.d r0 = r4.f149543i
            if (r0 != 0) goto L2c
            com.tencent.mm.plugin.scanner.model.d r0 = new com.tencent.mm.plugin.scanner.model.d
            r0.<init>(r4)
            r4.f149543i = r0
        L2c:
            com.tencent.mm.plugin.scanner.model.d r0 = r4.f149543i
            if (r0 == 0) goto L4b
            r0.f149505a = r5
            r0.f149506b = r1
            r0.f149507c = r7
            goto L4b
        L37:
            com.tencent.mm.plugin.scanner.model.d r0 = new com.tencent.mm.plugin.scanner.model.d
            r0.<init>(r4)
            r0.f149505a = r5
            r0.f149506b = r1
            r0.f149507c = r7
            wq4.nh r1 = r4.f149540f
            r0.f149509e = r1
            r4.f149544j = r0
            r4.b(r5, r7)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.g.d(long, android.os.Bundle):void");
    }

    public final void e() {
        c cVar = this.f149539e;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AiImageHandler", "onUploadError errCode: %d", 2);
            ((wn3.a) cVar).f394003a.a(2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r14, int r15, java.lang.String r16, com.tencent.mm.modelbase.n1 r17) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.model.g.f(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public final void g(long j16, int i16, byte[] bArr, int i17, int i18, int i19, int i26, int i27, GoodsObject goodsObject, boolean z16, boolean z17, lh lhVar, mh mhVar, nh nhVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AiScanImageUploader", "uploadImage imageData: %d, mode: %d", Integer.valueOf(bArr.length), Integer.valueOf(i17));
        z zVar = new z(bArr, i19, i17, i18, j16, i16, z16, z17, i26, i27, goodsObject, lhVar, mhVar, nhVar);
        d dVar = this.f149544j;
        if (dVar != null) {
            dVar.f149508d = zVar;
        }
        rg0.j1.d().g(zVar);
    }
}
