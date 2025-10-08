package s85;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f353937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(boolean z16) {
        super(1);
        this.f353937d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.VoIPMP.Launcher", "android send systemRotateLocked:" + this.f353937d + "  to flutter, res:" + Result.m318isSuccessimpl(((Result) obj).getValue()), null);
        return oh5.f0.f319900a;
    }
}
