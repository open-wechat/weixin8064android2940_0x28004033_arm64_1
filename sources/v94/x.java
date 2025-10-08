package v94;

import android.os.Message;
import com.tencent.mm.app.e5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public final class x implements e5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f380481d;

    public x(y yVar) {
        this.f380481d = yVar;
    }

    @Override // com.tencent.mm.app.e5
    public void S0(String str) {
        m2.j("MicroMsg.TopStorySdkReportService", str + " onProcessBackground ", null);
        y yVar = this.f380481d;
        q3 q3VarAa = yVar.aa();
        Message messageObtainMessage = yVar.aa().obtainMessage();
        messageObtainMessage.what = 1002;
        messageObtainMessage.obj = str;
        q3VarAa.sendMessage(messageObtainMessage);
    }

    @Override // com.tencent.mm.app.e5
    public void d6(String str) {
        m2.j("MicroMsg.TopStorySdkReportService", str + " onProcessForeground ", null);
        y yVar = this.f380481d;
        q3 q3VarAa = yVar.aa();
        Message messageObtainMessage = yVar.aa().obtainMessage();
        messageObtainMessage.what = 1001;
        messageObtainMessage.obj = str;
        q3VarAa.sendMessage(messageObtainMessage);
    }
}
