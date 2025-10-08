package w63;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class m0 implements v63.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f389310d;

    public m0(w0 w0Var) {
        this.f389310d = w0Var;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            m2.e("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "preview callback data is null", null);
            return false;
        }
        w0 w0Var = this.f389310d;
        e1 e1Var = w0Var.f389374p;
        l lVar = e1Var.f389237a;
        l lVar2 = l.Start;
        l lVar3 = l.PrepareStop;
        if (lVar != lVar2 && lVar != lVar3) {
            return false;
        }
        if (lVar == lVar3) {
            e1Var.f389237a = l.WaitStop;
        }
        w0Var.A.a(1L);
        j jVar = this.f389310d.f389366h;
        if (jVar != null) {
            jVar.d();
        }
        w0 w0Var2 = this.f389310d;
        if (w0Var2.f389367i != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = bArr;
            q3 q3Var = w0Var2.f389378t;
            if (q3Var != null) {
                q3Var.sendMessage(messageObtain);
            }
        }
        return true;
    }
}
