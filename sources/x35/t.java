package x35;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.aa;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import gl.cb;
import java.util.List;
import rg0.j1;
import wq4.u33;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f419945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f419945d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = u.f419946d;
        lt4.d0 d0VarI = u.f419947e.i();
        lt4.a aVar = cb.f248777i;
        u uVar = this.f419945d;
        d0VarI.f300465d = aVar.j(uVar.f419949a);
        List listK = d0VarI.a().k(sVar.a().L2(), aa.class);
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        e2 e2VarG0 = f2VarA.G0(uVar.f419949a);
        if (e2VarG0 != null && (e2VarG0.field_compactFlag & 1) == 0 && e2VarG0.field_roomInfoDetailResByte != null) {
            u33 u33Var = new u33();
            try {
                u33Var.parseFrom(e2VarG0.field_roomInfoDetailResByte);
                uVar.c(listK, u33Var.f411285s);
            } catch (Throwable th6) {
                m2.n(uVar.f419950b, th6, "init parse detail err", new Object[0]);
            }
            e2VarG0.field_compactFlag |= 1;
            f2VarA.replace(e2VarG0);
        }
        return listK;
    }
}
