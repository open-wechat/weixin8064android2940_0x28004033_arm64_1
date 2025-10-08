package gw0;

import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import java.util.List;

/* loaded from: classes10.dex */
public class x implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SceneVoiceInputAddrProxy f256600a;

    public x(SceneVoiceInputAddrProxy sceneVoiceInputAddrProxy) {
        this.f256600a = sceneVoiceInputAddrProxy;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        this.f256600a.CLIENT_CALL("onResCli", strArr, list);
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        this.f256600a.CLIENT_CALL("onRecognizeFinishCli", new Object[0]);
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        this.f256600a.CLIENT_CALL("onErrorCli", Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i16), Long.valueOf(j16));
    }

    @Override // gw0.b
    public void g() {
        this.f256600a.CLIENT_CALL("onRecordFinCli", new Object[0]);
    }
}
