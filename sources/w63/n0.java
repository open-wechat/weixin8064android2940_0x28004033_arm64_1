package w63;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes13.dex */
public class n0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f389311a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(w0 w0Var, Looper looper) {
        super(looper);
        this.f389311a = w0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        byte[] bArr;
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "carson\uff1awriteYuvData ", null);
        if (message.what != 1 || (bArr = (byte[]) message.obj) == null || this.f389311a.f389367i == null) {
            return;
        }
        w0 w0Var = this.f389311a;
        Objects.toString(w0Var.f389367i);
        synchronized (w0Var.f389359a) {
            if (w0Var.f389367i != null) {
                w0Var.f389384z.a(1L);
                boolean z16 = x8.f182599a;
                SystemClock.elapsedRealtime();
                w0Var.f389367i.i(bArr, bArr.length, w0Var.f389372n, w0Var.f389373o);
                SystemClock.elapsedRealtime();
                if (!w0Var.f389381w && w0Var.K) {
                    w0Var.f389381w = true;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    ot4.d.b(new v0(w0Var, bArr2), "BigSightMediaCodecMP4MuxRecorder_saveThumb");
                }
                w0Var.D = true;
            }
        }
    }
}
