package u74;

import com.tencent.unit_rc.BaseObjectDef;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f370823d;

    /* renamed from: e */
    public final /* synthetic */ long f370824e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, long j16) {
        super(0);
        this.f370823d = zVar;
        this.f370824e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f370823d.m();
        if (baseObjectDefM != null) {
            ((do5.n) baseObjectDefM).c1(this.f370824e);
        }
        return f0.f319900a;
    }
}
