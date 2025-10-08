package u51;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.tl5;

/* loaded from: classes8.dex */
public class e0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ mq4.q f370014a;

    public e0(f0 f0Var, mq4.q qVar) {
        this.f370014a = qVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.JsApiSecureTunnel", "onGYNetEnd errType :" + i16 + " errCode: " + i17 + " errMsg :" + str, null);
        mq4.q qVar = this.f370014a;
        if (i16 == 0 && i17 == 0 && oVar.f66621b.f66604a != null) {
            m2.j("MicroMsg.JsApiSecureTunnel", "secureTunnel cgi success", null);
            qVar.onSuccess(((tl5) oVar.f66621b.f66604a).f410864d);
        } else {
            m2.e("MicroMsg.JsApiSecureTunnel", "secureTunnel cgi failed", null);
            qVar.a(str);
        }
    }
}
