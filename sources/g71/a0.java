package g71;

import android.net.Uri;
import java.net.HttpURLConnection;

/* loaded from: classes8.dex */
public class a0 extends n {
    public static int A = 3;
    public static boolean B;

    /* renamed from: x */
    public final h71.s f236446x;

    /* renamed from: y */
    public int f236447y;

    /* renamed from: z */
    public String f236448z;

    public a0(String str, j71.h hVar, j0 j0Var, h71.c cVar, j71.d dVar, h71.s sVar) {
        super(str, hVar, j0Var, 30000, 12000, true, dVar);
        this.f236447y = 0;
        this.f236446x = sVar;
        if (B) {
            return;
        }
        A = e71.a.a().f219503l;
        B = true;
    }

    @Override // g71.n, g71.g
    public int a(byte[] bArr, int i16, int i17) throws q, InterruptedException {
        try {
            return super.a(bArr, i16, i17);
        } catch (q e16) {
            j71.g.p(4, i(), "read source error occurred " + e16.toString(), null);
            int i18 = this.f236447y + 1;
            this.f236447y = i18;
            long j16 = this.f236517j.f236483c + this.f236524q;
            int i19 = i18 * 2000;
            j71.g.p(4, i(), "retrying after " + i19 + " ms, read start at offset " + j16 + " retry " + this.f236447y + "/" + A, null);
            try {
                Thread.sleep(i19);
                HttpURLConnection httpURLConnection = this.f236518k;
                i iVar = new i(Uri.parse(httpURLConnection == null ? null : httpURLConnection.getURL().toString()), 0L, j16, -1L, null, 0, this.f236448z, this.f236517j.f236488h);
                if (Thread.currentThread().isInterrupted() || this.f236447y >= A) {
                    throw e16;
                }
                h71.s sVar = this.f236446x;
                if (!sVar.a(1)) {
                    b(iVar);
                    return a(bArr, i16, i17);
                }
                j71.g.p(4, i(), "abort retry videoRequest is cancelling " + sVar, null);
                throw new s("readRetry interrupted " + sVar, this.f236517j);
            } catch (InterruptedException unused) {
                j71.g.p(5, i(), "readRetry interrupted", null);
                throw e16;
            }
        }
    }

    @Override // g71.n, g71.g
    public long b(i iVar) throws q {
        this.f236448z = iVar.f236487g;
        try {
            return k(iVar, null);
        } catch (q e16) {
            int i16 = e16 instanceof v ? ((v) e16).f236537d : 0;
            String string = iVar.f236481a.toString();
            j71.g.p(4, i(), "retryOpen url=" + string + " with responseCode=" + i16, null);
            if (!Thread.currentThread().isInterrupted() && A > 0) {
                j71.g.p(4, i(), "httpRetryLogic is null", null);
            }
            throw e16;
        }
    }
}
