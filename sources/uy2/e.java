package uy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.m2;
import wk.v;

/* loaded from: classes13.dex */
public class e implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f376891a;

    public e(h hVar) {
        this.f376891a = hVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        synchronized (this.f376891a.f376895b) {
            if (r.Ia().f134012a == 5) {
                h hVar = this.f376891a;
                if (hVar.f376898e) {
                    m2.j("MicroMsg.IPCallRecorder", "isFirstRecordCallback", null);
                    hVar.f376898e = false;
                }
                r.ma().f387172a.recordCallback(bArr, i16);
            }
        }
    }
}
