package un3;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f374414a;

    public c(e eVar) {
        this.f374414a = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.ScanCodeOcrNormalReporter", "scanCodeReportOcrNormal callback codeContent: " + this.f374414a.f374419c + ", errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
        return f0.f319900a;
    }
}
