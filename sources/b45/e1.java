package b45;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class e1 implements mp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12036b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12037c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f12038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12039e;

    public e1(MsgRetransmitUI msgRetransmitUI, rn0.q qVar, rn0.q qVar2, String str, byte[] bArr) {
        this.f12039e = msgRetransmitUI;
        this.f12035a = qVar;
        this.f12036b = qVar2;
        this.f12037c = str;
        this.f12038d = bArr;
    }

    @Override // mp4.d
    public void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        String strG1 = x8.G1(str3);
        String strG12 = x8.G1(str4);
        rn0.q qVar = this.f12035a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "summerbig CheckBigFile callback new, errMsg:[%s], md5[%s], aesKey[%s], signature[%s], old aeskey[%s], faesKey[%s], fsignature[%s]", str, str2, strG1, strG12, x8.G1(qVar.S), x8.G1(str5), x8.G1(str6));
        boolean zK0 = x8.K0(str4);
        MsgRetransmitUI msgRetransmitUI = this.f12039e;
        if (zK0) {
            tw4.e1.r(msgRetransmitUI, msgRetransmitUI.getString(R.string.bkr), "");
            msgRetransmitUI.finish();
        } else {
            Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(this.f12036b, qVar.f347415d, qVar.G, this.f12037c, "", this.f12038d, msgRetransmitUI.f197579J, str4, "", g73.a.f236579c).second;
            if (obj != null) {
                MsgRetransmitUI.G6(this.f12037c, (Long) obj);
            }
        }
    }
}
