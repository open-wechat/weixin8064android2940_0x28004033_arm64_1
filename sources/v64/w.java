package v64;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x f379504d;

    /* renamed from: e */
    public final /* synthetic */ long f379505e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f379506f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, long j16, di5.a aVar) {
        super(1);
        this.f379504d = xVar;
        this.f379505e = j16;
        this.f379506f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j(this.f379504d.f379507k, "seek:" + this.f379505e + " finished", null);
        di5.a aVar = this.f379506f;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
