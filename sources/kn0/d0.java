package kn0;

import android.os.Message;
import rd5.t0;

/* loaded from: classes13.dex */
public class d0 implements v63.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f291627d;

    public d0(o0 o0Var) {
        this.f291627d = o0Var;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            o0 o0Var = this.f291627d;
            if (o0Var.f291662c.f389237a == w63.l.Start) {
                if (!o0Var.A) {
                    o0Var.A = true;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    ((t0) t0.f344539d).g(new j0(o0Var, bArr2));
                }
                if (this.f291627d.f291679t != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    messageObtain.obj = bArr;
                    this.f291627d.f291679t.sendMessage(messageObtain);
                }
                return true;
            }
        }
        return false;
    }
}
