package bl;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ArrayBlockingQueue;
import jt.e1;
import wk.h0;

/* loaded from: classes10.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f16911a;

    /* renamed from: b, reason: collision with root package name */
    public String f16912b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.qqpinyin.voicerecoapi.a f16913c;

    public g() {
        new ArrayBlockingQueue(1024);
        e1.a();
    }

    @Override // bl.b
    public int a(h0 h0Var, int i16) {
        return e(h0Var, i16, false);
    }

    @Override // bl.b
    public boolean b(String str) {
        m2.j("MicroMsg.SpeexWriter", "initWriter, path: " + str, null);
        if (str == null) {
            return false;
        }
        this.f16912b = str;
        try {
            this.f16911a = w6.L(str, false);
            com.tencent.qqpinyin.voicerecoapi.a aVar = new com.tencent.qqpinyin.voicerecoapi.a();
            this.f16913c = aVar;
            int iE = aVar.e();
            if (iE == 0) {
                return true;
            }
            m2.e("MicroMsg.SpeexWriter", "speexInit failed: " + iE, null);
            return false;
        } catch (Exception e16) {
            OutputStream outputStream = this.f16911a;
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
            m2.e("MicroMsg.SpeexWriter", "Error on init file: ", e16);
            return false;
        }
    }

    @Override // bl.b
    public boolean c() {
        com.tencent.qqpinyin.voicerecoapi.a aVar = this.f16913c;
        if (aVar != null) {
            aVar.f();
            this.f16913c = null;
        }
        com.tencent.qqpinyin.voicerecoapi.a aVar2 = new com.tencent.qqpinyin.voicerecoapi.a();
        this.f16913c = aVar2;
        int iE = aVar2.e();
        if (iE == 0) {
            return true;
        }
        m2.e("MicroMsg.SpeexWriter", "resetWriter speexInit failed: " + iE, null);
        return false;
    }

    @Override // bl.b
    public void d() {
        m2.j("MicroMsg.SpeexWriter", "wait Stop", null);
        synchronized (this) {
        }
        com.tencent.qqpinyin.voicerecoapi.a aVar = this.f16913c;
        if (aVar != null) {
            aVar.f();
            this.f16913c = null;
        }
        OutputStream outputStream = this.f16911a;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception e16) {
                m2.e("MicroMsg.SpeexWriter", "close silk file: " + this.f16912b + "msg: " + e16.getMessage(), null);
            }
            this.f16911a = null;
        }
    }

    @Override // bl.b
    public int e(h0 h0Var, int i16, boolean z16) throws IOException {
        byte[] bArr;
        int i17;
        com.tencent.qqpinyin.voicerecoapi.a aVar = this.f16913c;
        if (aVar == null || (bArr = h0Var.f392575a) == null || (i17 = h0Var.f392576b) == 0) {
            m2.e("MicroMsg.SpeexWriter", "try write invalid data to file", null);
            return -1;
        }
        try {
            byte[] bArrD = aVar.d(bArr, 0, i17);
            if (bArrD == null || bArrD.length <= 0) {
                m2.e("MicroMsg.SpeexWriter", "convert failed: ".concat(bArrD == null ? "outBuffer is null" : "size is zero"), null);
                return -1;
            }
            this.f16911a.write(bArrD);
            this.f16911a.flush();
            return bArrD.length;
        } catch (Exception e16) {
            m2.e("MicroMsg.SpeexWriter", "write to file failed", e16);
            return -1;
        }
    }
}
