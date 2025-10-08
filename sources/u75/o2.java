package u75;

import com.tencent.pigeon.voipmp.ILinkVoIPFlutterFeature;
import kotlin.Result;

/* loaded from: classes.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ILinkVoIPFlutterFeature f371073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f371074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f371075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(ILinkVoIPFlutterFeature iLinkVoIPFlutterFeature, byte[] bArr, boolean z16) {
        super(1);
        this.f371073d = iLinkVoIPFlutterFeature;
        this.f371074e = bArr;
        this.f371075f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o6 o6Var;
        Object value = ((Result) obj).getValue();
        t2 t2Var = t2.f371180d;
        t2.f371194u = false;
        boolean z16 = this.f371075f;
        if (Result.m318isSuccessimpl(value) && ((Boolean) value).booleanValue() && z16 && (o6Var = t2.f371185i) != null) {
            o6Var.c(n2.f371063d);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "receiveNotify: finish call ret " + this.f371073d + ",  " + this.f371074e.length + ", cancel " + this.f371075f, null);
        return oh5.f0.f319900a;
    }
}
