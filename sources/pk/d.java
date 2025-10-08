package pk;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import ok.n;

/* loaded from: classes13.dex */
public class d extends n {

    /* renamed from: g */
    public final h f327845g;

    /* renamed from: h */
    public boolean f327846h;

    /* renamed from: i */
    public tk.c f327847i;

    public d(h hVar, String str, int i16) {
        super(str, i16);
        this.f327846h = false;
        this.f327845g = hVar;
    }

    @Override // ok.n
    public void h() {
        this.f327846h = false;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Object[] objArr = {this.f320323d};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDownloadTask", "run task %s", objArr);
        if (this.f327846h) {
            ((c) this.f327845g).a(this);
            return;
        }
        Process.setThreadPriority(10);
        h hVar = this.f327845g;
        tk.c cVar = this.f327847i;
        c cVar2 = (c) hVar;
        cVar2.f327842b = false;
        if (cVar == null) {
            f fVar = cVar2.f327843c;
            if (fVar != null) {
                ((a) fVar).a(null);
            }
            m2.e("MicroMsg.Mix.AudioDownloadProcess", "process source is null", null);
            cVar2.f327842b = true;
        } else {
            cVar2.f327841a = false;
            yt0.b bVarA = cVar.a();
            if (bVarA != null) {
                m2.j("MicroMsg.Mix.AudioDownloadProcess", "audio:%s, url:%s", bVarA.f439313a, bVarA.f439314b);
            }
            cVar2.f327844d = bVarA;
            cVar.connect();
            m2.j("MicroMsg.Mix.AudioDownloadProcess", "source connect, stop:%b", Boolean.valueOf(cVar2.f327842b));
            long size = -1;
            String strB = "";
            int i17 = 0;
            while (true) {
                if (i17 >= 3 || cVar2.f327842b) {
                    break;
                }
                i17++;
                if (size <= 0) {
                    size = cVar.getSize();
                }
                long j16 = size;
                if (TextUtils.isEmpty(strB)) {
                    strB = cVar.b();
                }
                m2.j("MicroMsg.Mix.AudioDownloadProcess", "fileSize:%d, mimetype:%s, tryCount:%d", Long.valueOf(j16), strB, Integer.valueOf(i17));
                if (j16 <= 0 || TextUtils.isEmpty(strB)) {
                    size = j16;
                } else if (TextUtils.isEmpty(strB) || !strB.contains("text/")) {
                    byte[] bArr = new byte[8192];
                    int i18 = 0;
                    while (true) {
                        long j17 = i18;
                        if (j17 >= j16 || cVar2.f327842b) {
                            break;
                        }
                        int at5 = cVar.readAt(j17, bArr, 0, 8192);
                        if (at5 < 0) {
                            m2.e("MicroMsg.Mix.AudioDownloadProcess", "readSize:%d, terminal process or read end", Integer.valueOf(at5));
                            break;
                        }
                        i18 += at5;
                    }
                    m2.j("MicroMsg.Mix.AudioDownloadProcess", "offSize:%d", Integer.valueOf(i18));
                    cVar2.f327841a = true;
                } else {
                    m2.e("MicroMsg.Mix.AudioDownloadProcess", "mimetype not support", null);
                }
            }
            cVar.disconnect();
            m2.j("MicroMsg.Mix.AudioDownloadProcess", "source disconnect", null);
        }
        ((c) this.f327845g).a(this);
        this.f327846h = true;
        m2.j("MicroMsg.Mix.AudioDownloadTask", "run task %s end", this.f320323d);
    }
}
