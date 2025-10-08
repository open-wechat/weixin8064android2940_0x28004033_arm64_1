package js;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f283318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ro4.e f283319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a0 a0Var, ro4.e eVar) {
        super(1);
        this.f283318d = a0Var;
        this.f283319e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.AppMsg.SendFileTask", this.f283318d.j() + " invokeOnCancellation", null);
        ((ap4.e) this.f283319e).f();
        return f0.f319900a;
    }
}
