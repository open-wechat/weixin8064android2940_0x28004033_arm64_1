package x63;

import android.os.Message;
import w63.x;

/* loaded from: classes13.dex */
public class b implements p {

    /* renamed from: a */
    public final /* synthetic */ e f421022a;

    public b(e eVar) {
        this.f421022a = eVar;
    }

    @Override // x63.p
    public void a(byte[] bArr, boolean z16, long j16) {
        e eVar = this.f421022a;
        if (eVar.f421044v == null) {
            int i16 = wd5.i.f391268b;
            eVar.f421044v = wd5.f.a("remuxer_encode", -2);
            eVar.f421044v.start();
            eVar.f421045w = new d(eVar, eVar.f421044v.getLooper());
        }
        if (eVar.f421045w != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            byte[] bArrM = bArr != null ? x.f389385d.m(Integer.valueOf(bArr.length)) : null;
            if (bArrM != null) {
                System.arraycopy(bArr, 0, bArrM, 0, bArrM.length);
            }
            messageObtain.obj = bArrM;
            messageObtain.arg1 = z16 ? 1 : 0;
            messageObtain.arg2 = (int) j16;
            eVar.f421045w.sendMessage(messageObtain);
        }
    }
}
