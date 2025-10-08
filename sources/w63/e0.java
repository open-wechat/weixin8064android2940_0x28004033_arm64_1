package w63;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class e0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ k0 f389236a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(k0 k0Var, Looper looper) {
        super(looper);
        this.f389236a = k0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        k0 k0Var = this.f389236a;
        if (k0Var.f389289u == -1) {
            k0Var.f389289u = Process.myTid();
            m2.j("MicroMsg.MMSightFFMpegRecorder", "writeCameraTid: %s", Integer.valueOf(k0Var.f389289u));
        }
        if (message.what == 1) {
            k0Var.f389269a.d();
            byte[] bArr = (byte[]) message.obj;
            if (k0Var.f389291w) {
                k0Var.f389270b.d(bArr, bArr.length, k0Var.f389283o, k0Var.f389284p);
            } else {
                y0 y0Var = k0Var.f389270b;
                int length = bArr.length;
                int i16 = k0Var.f389285q;
                y0Var.d(bArr, length, (i16 == 0 || i16 == 180) ? k0Var.f389283o : k0Var.f389284p, (i16 == 0 || i16 == 180) ? k0Var.f389284p : k0Var.f389283o);
            }
            x.f389385d.o(bArr);
            k0Var.D = true;
        }
    }
}
