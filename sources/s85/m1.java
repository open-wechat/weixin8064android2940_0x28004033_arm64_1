package s85;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(int i16) {
        super(1);
        this.f353930d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.VoIPMP.Launcher", "android send remoteDevicePhysicalOrientation:" + this.f353930d + "  to flutter, res:" + Result.m318isSuccessimpl(((Result) obj).getValue()), null);
        return oh5.f0.f319900a;
    }
}
