package j10;

import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.q;
import oh5.n;
import sn0.f0;
import sn0.g0;

/* loaded from: classes7.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f275913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.f275913d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f275913d;
        long jB = iVar.b();
        oh5.g gVar = iVar.f275917d;
        if (jB <= 0 && ((Number) ((n) gVar).getValue()).longValue() == 0) {
            return null;
        }
        f0 f0Var = g0.U0;
        oh5.g gVar2 = iVar.f275918e;
        i8 i8VarK = f0Var.k((String) ((n) gVar2).getValue(), iVar.b());
        return i8VarK == null ? f0Var.l((String) ((n) gVar2).getValue(), ((Number) ((n) gVar).getValue()).longValue()) : i8VarK;
    }
}
