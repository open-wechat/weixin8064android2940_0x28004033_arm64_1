package kn0;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import w63.y0;

/* loaded from: classes13.dex */
public class i0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f291637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o0 o0Var, Looper looper) {
        super(looper);
        this.f291637a = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        o0 o0Var = this.f291637a;
        if (o0Var.f291680u == -1) {
            o0Var.f291680u = Process.myTid();
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "writeCameraTid: %s", Integer.valueOf(o0Var.f291680u));
        }
        if (message.what == 1) {
            a aVar = o0Var.f291660a;
            if (aVar != null) {
                aVar.f389331j = true;
            }
            byte[] bArr = (byte[]) message.obj;
            if (o0Var.f291682w) {
                o0Var.f291661b.d(bArr, bArr.length, o0Var.f291674o, o0Var.f291675p);
            } else {
                y0 y0Var = o0Var.f291661b;
                int length = bArr.length;
                int i16 = o0Var.f291676q;
                y0Var.d(bArr, length, (i16 == 90 || i16 == 270) ? o0Var.f291674o : o0Var.f291675p, (i16 == 90 || i16 == 270) ? o0Var.f291675p : o0Var.f291674o);
            }
            w63.x.f389385d.o(bArr);
            o0Var.E = true;
        }
    }
}
