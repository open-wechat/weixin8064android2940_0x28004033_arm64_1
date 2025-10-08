package v94;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import iw1.k0;

/* loaded from: classes9.dex */
public final class w implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f380480d;

    public w(y yVar) {
        this.f380480d = yVar;
    }

    @Override // iw1.k0
    public void r(String str, int i16, long j16) {
        m2.j("MicroMsg.TopStorySdkReportService", str + " FrontToBack ", null);
        y yVar = this.f380480d;
        q3 q3VarAa = yVar.aa();
        Message messageObtainMessage = yVar.aa().obtainMessage();
        messageObtainMessage.what = 1002;
        messageObtainMessage.obj = str;
        q3VarAa.sendMessage(messageObtainMessage);
    }

    @Override // iw1.k0
    public void w(String str, int i16, long j16) {
        m2.j("MicroMsg.TopStorySdkReportService", str + " BackToFront ", null);
        y yVar = this.f380480d;
        q3 q3VarAa = yVar.aa();
        Message messageObtainMessage = yVar.aa().obtainMessage();
        messageObtainMessage.what = 1001;
        messageObtainMessage.obj = str;
        q3VarAa.sendMessage(messageObtainMessage);
    }
}
