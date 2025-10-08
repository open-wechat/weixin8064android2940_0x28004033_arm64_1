package w63;

import android.os.Message;

/* loaded from: classes13.dex */
public class z implements v63.o {

    /* renamed from: d */
    public final /* synthetic */ k0 f389398d;

    public z(k0 k0Var) {
        this.f389398d = k0Var;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            k0 k0Var = this.f389398d;
            if (k0Var.f389271c.f389237a == l.Start) {
                if (!k0Var.f389294z) {
                    k0Var.f389294z = true;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    ot4.d.b(new f0(k0Var, bArr2), "BigSightMediaCodecMP4MuxRecorder_saveThumb");
                }
                if (k0Var.f389288t != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    messageObtain.obj = bArr;
                    k0Var.f389288t.sendMessage(messageObtain);
                }
                return true;
            }
        }
        return false;
    }
}
