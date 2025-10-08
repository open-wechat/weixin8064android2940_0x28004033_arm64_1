package n84;

import com.tencent.unit_rc.BaseObjectDef;
import oh5.f0;
import urgen.ur_2BA9.UR_C8FE;

/* loaded from: classes9.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f309421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar) {
        super(0);
        this.f309421d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f309421d.m();
        if (baseObjectDefM != null) {
            UR_C8FE.UR_D25D(((do5.n) baseObjectDefM).getCppPointer());
        }
        return f0.f319900a;
    }
}
