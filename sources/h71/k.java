package h71;

import android.net.Uri;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f259571d;

    /* renamed from: e */
    public final /* synthetic */ long f259572e;

    /* renamed from: f */
    public final /* synthetic */ String f259573f;

    /* renamed from: g */
    public final /* synthetic */ l f259574g;

    public k(l lVar, g gVar, long j16, h hVar, String str) {
        this.f259574g = lVar;
        this.f259571d = gVar;
        this.f259572e = j16;
        this.f259573f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        long j17;
        String str = this.f259571d.f259563b;
        this.f259574g.getClass();
        g71.n nVar = new g71.n("com.tencent.mm.video", null, null);
        String str2 = "VideoManager/sendUrlRequest/" + this.f259573f;
        int i16 = 512;
        byte[] bArr = new byte[512];
        j71.g.p(4, str2, "sendUrlRequest start url=" + str, null);
        long j18 = -1;
        long j19 = 0;
        try {
            try {
                nVar.b(new g71.i(Uri.parse(str), 0L, 0L, -1L, null, 0, null));
                j16 = nVar.f236527t;
                long j26 = 0;
                while (true) {
                    try {
                        byte[] bArr2 = bArr;
                        long jA = nVar.a(bArr, 0, i16);
                        if (jA == -1) {
                            break;
                        }
                        j26 += jA;
                        long j27 = this.f259572e;
                        if (j27 > 0 && j27 != -1 && j26 >= j27) {
                            break;
                        }
                        bArr = bArr2;
                        i16 = 512;
                    } catch (Exception e16) {
                        e = e16;
                        j19 = j26;
                    }
                }
                j17 = j26;
            } finally {
            }
        } catch (Exception e17) {
            e = e17;
        }
        try {
            j71.g.p(4, str2, "sendUrlRequest finish, totalReadBytes=" + j17, null);
            try {
                nVar.close();
            } catch (Exception e18) {
                j71.g.p(4, str2, "sendUrlRequest closeException" + e18, null);
            }
        } catch (Exception e19) {
            e = e19;
            j19 = j17;
            j18 = j16;
            j71.g.p(4, str2, "sendUrlRequest fail with message" + e.getMessage(), null);
            try {
                nVar.close();
            } catch (Exception e26) {
                j71.g.p(4, str2, "sendUrlRequest closeException" + e26, null);
            }
            j16 = j18;
            j17 = j19;
            j71.g.p(4, str2, "sendUrlRequest totalLength=" + j16 + ", totalReadBytes=" + j17, null);
        }
        j71.g.p(4, str2, "sendUrlRequest totalLength=" + j16 + ", totalReadBytes=" + j17, null);
    }
}
