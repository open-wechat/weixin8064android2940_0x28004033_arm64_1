package b45;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class x1 implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ y1 f12457a;

    public x1(y1 y1Var) {
        this.f12457a = y1Var;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) throws Throwable {
        boolean zK = com.tencent.mm.vfs.w6.k(str);
        y1 y1Var = this.f12457a;
        if (zK) {
            byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1);
            MsgRetransmitUI msgRetransmitUI = y1Var.f12474i;
            String str2 = y1Var.f12471f;
            rn0.q qVar = y1Var.f12472g;
            i8 i8Var = y1Var.f12473h;
            int i16 = MsgRetransmitUI.B1;
            msgRetransmitUI.W6(str2, qVar, bArrO, i8Var);
            return;
        }
        MsgRetransmitUI msgRetransmitUI2 = y1Var.f12474i;
        String str3 = y1Var.f12471f;
        rn0.q qVar2 = y1Var.f12472g;
        byte[] bArr = y1Var.f12470e;
        i8 i8Var2 = y1Var.f12473h;
        int i17 = MsgRetransmitUI.B1;
        msgRetransmitUI2.W6(str3, qVar2, bArr, i8Var2);
    }
}
