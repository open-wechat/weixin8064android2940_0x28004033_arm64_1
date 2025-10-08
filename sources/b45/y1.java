package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f12470e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12471f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12472g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i8 f12473h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12474i;

    public y1(MsgRetransmitUI msgRetransmitUI, rn0.q qVar, byte[] bArr, String str, rn0.q qVar2, i8 i8Var) {
        this.f12474i = msgRetransmitUI;
        this.f12469d = qVar;
        this.f12470e = bArr;
        this.f12471f = str;
        this.f12472g = qVar2;
        this.f12473h = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        rn0.q qVar = this.f12469d;
        boolean zQ = qVar.q();
        byte[] bArr = this.f12470e;
        MsgRetransmitUI msgRetransmitUI = this.f12474i;
        if ((!zQ && qVar.f347435i != 93) || bArr != null || x8.K0(msgRetransmitUI.f197593r)) {
            int i16 = MsgRetransmitUI.B1;
            msgRetransmitUI.W6(this.f12471f, this.f12472g, bArr, this.f12473h);
        } else {
            String str = msgRetransmitUI.f197593r;
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).fa(msgRetransmitUI.f197593r, new x1(this));
        }
    }
}
