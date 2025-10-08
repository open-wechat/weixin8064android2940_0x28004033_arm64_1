package s74;

import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes9.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.z f353614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353615e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(qa0.z zVar, String str) {
        super(0);
        this.f353614d = zVar;
        this.f353615e = str;
    }

    @Override // di5.a
    public Object invoke() {
        qa0.z zVar = this.f353614d;
        if (zVar != null) {
            ((u2) m1.f353629b).put(this.f353615e, zVar);
        }
        return oh5.f0.f319900a;
    }
}
