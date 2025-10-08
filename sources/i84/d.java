package i84;

import com.tencent.unit_rc.BaseObjectDef;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f268333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f268333d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f268333d.m();
        if (baseObjectDefM != null) {
            ((do5.n) baseObjectDefM).stop();
        }
        return f0.f319900a;
    }
}
