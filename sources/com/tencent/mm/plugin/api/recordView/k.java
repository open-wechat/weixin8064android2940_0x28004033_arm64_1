package com.tencent.mm.plugin.api.recordView;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p41.w;
import p41.x;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f70419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f70421f;

    public k(m mVar, byte[] bArr, int i16) {
        this.f70421f = mVar;
        this.f70419d = bArr;
        this.f70420e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        t63.h hVar;
        m mVar = this.f70421f;
        o oVar = mVar.f70425c;
        int i16 = mVar.f70427e;
        int i17 = mVar.f70428f;
        int i18 = mVar.f70429g;
        oVar.getClass();
        try {
            int i19 = oVar.f70443e;
            int i26 = this.f70420e;
            boolean z16 = (i19 == i17 && oVar.f70442d == i16 && oVar.f70444f == i18 && oVar.f70458t == i26) ? false : true;
            byte[] bArr = oVar.f70441c;
            byte[] bArr2 = this.f70419d;
            if (bArr == null || bArr.length != bArr2.length) {
                oVar.f70441c = new byte[bArr2.length];
            }
            System.arraycopy(bArr2, 0, oVar.f70441c, 0, bArr2.length);
            oVar.f70442d = i16;
            oVar.f70443e = i17;
            oVar.f70444f = i18;
            oVar.f70458t = i26;
            if (z16) {
                int i27 = i17 * i16;
                oVar.f70445g = ByteBuffer.allocateDirect(i27);
                oVar.f70446h = ByteBuffer.allocateDirect(i27 / 2);
                oVar.f70445g.order(ByteOrder.nativeOrder());
                oVar.f70446h.order(ByteOrder.nativeOrder());
                oVar.f70455q.put(o.f70437x);
                oVar.f70455q.position(0);
            }
            ByteBuffer byteBuffer = oVar.f70445g;
            if (byteBuffer != null && oVar.f70446h != null) {
                int i28 = i16 * i17;
                byteBuffer.put(oVar.f70441c, 0, i28);
                oVar.f70445g.position(0);
                oVar.f70446h.put(oVar.f70441c, i28, i28 / 2);
                oVar.f70446h.position(0);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.YUVDateRenderToRGBBufferRenderer", "setDrawFrame error: %s", e16.getMessage());
        }
        mVar.f70425c.onDrawFrame(null);
        n nVar = mVar.f70426d;
        if (nVar == null || (hVar = ((wh3.h) nVar).f392094a) == null) {
            return;
        }
        x xVar = (x) hVar;
        if (!xVar.f324203c) {
            m2.j("MicroMsg.FrameDataCallbackHelper", "onDateUpdate not need callback", null);
            return;
        }
        w wVar = new w(xVar);
        wVar.p(xVar.f324201a);
        wVar.m();
    }
}
