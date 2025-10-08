package vj4;

import android.graphics.Bitmap;
import bl4.w;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.Iterator;
import ph5.x0;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f383507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f383508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383509f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f383510g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f383511h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f383512i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f383513m;

    public h(Bitmap bitmap, m mVar, String str, int i16, int i17, String str2, int i18) {
        this.f383507d = bitmap;
        this.f383508e = mVar;
        this.f383509f = str;
        this.f383510g = i16;
        this.f383511h = i17;
        this.f383512i = str2;
        this.f383513m = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA;
        ne0.e eVar = (ne0.e) n0.c(ne0.e.class);
        Bitmap bitmap = this.f383507d;
        kotlin.jvm.internal.o.f(bitmap, "$bitmap");
        w wVar = (w) eVar;
        wVar.getClass();
        String str = "";
        if (wVar.ma()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            int length = bArrArray.length / 4;
            int i16 = length * 3;
            byte[] bArr = new byte[i16];
            Iterator it = ji5.p.l(0, length).iterator();
            while (((ji5.j) it).hasNext()) {
                int iB = ((x0) it).b();
                int i17 = iB * 3;
                int i18 = iB * 4;
                bArr[i17] = bArrArray[i18];
                bArr[i17 + 1] = bArrArray[i18 + 1];
                bArr[i17 + 2] = bArrArray[i18 + 2];
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            byteBufferAllocateDirect.put(bArr);
            al4.e eVar2 = w.f16967d;
            if (eVar2 != null && (strA = eVar2.a(byteBufferAllocateDirect, bitmap.getWidth(), bitmap.getHeight())) != null) {
                str = strA;
            }
            wVar.aa();
        }
        String str2 = str;
        m2.j(this.f383508e.f383536a, "doReportCaptureOCRResult url=" + this.f383509f + ", scene=" + this.f383510g + ", keyWordScanTime=" + this.f383511h, null);
        xc3.r.INSTANCE.Ha(this.f383509f, this.f383512i, str2, this.f383513m, this.f383510g);
    }
}
