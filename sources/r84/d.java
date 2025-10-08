package r84;

import com.tencent.unit_rc.BaseObjectDef;
import do5.n;
import kotlin.jvm.internal.q;
import oh5.f0;
import urgen.ur_2BA9.UR_C8FE;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f343395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(0);
        this.f343395d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        BaseObjectDef baseObjectDefM = this.f343395d.m();
        if (baseObjectDefM != null) {
            UR_C8FE.UR_D25D(((n) baseObjectDefM).getCppPointer());
        }
        return f0.f319900a;
    }
}
