package n84;

import com.tencent.unit_rc.BaseObjectDef;
import oh5.f0;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f309419d;

    /* renamed from: e */
    public final /* synthetic */ long f309420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, long j16) {
        super(0);
        this.f309419d = sVar;
        this.f309420e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f309419d.m();
        if (baseObjectDefM != null) {
            ((do5.n) baseObjectDefM).c1(this.f309420e);
        }
        return f0.f319900a;
    }
}
