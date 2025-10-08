package i10;

import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.q;
import sn0.f0;
import sn0.g0;

/* loaded from: classes7.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f266181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(0);
        this.f266181d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f266181d;
        cn.a aVarO3 = iVar.O3();
        if (aVarO3.getLong(aVarO3.f25376d + 0) <= 0) {
            cn.a aVarO32 = iVar.O3();
            if (aVarO32.getLong(aVarO32.f25376d + 2) == 0) {
                return null;
            }
        }
        f0 f0Var = g0.U0;
        cn.a aVarO33 = iVar.O3();
        String string = aVarO33.getString(aVarO33.f25376d + 1);
        cn.a aVarO34 = iVar.O3();
        i8 i8VarK = f0Var.k(string, aVarO34.getLong(aVarO34.f25376d + 0));
        if (i8VarK != null) {
            return i8VarK;
        }
        cn.a aVarO35 = iVar.O3();
        String string2 = aVarO35.getString(aVarO35.f25376d + 1);
        cn.a aVarO36 = iVar.O3();
        return f0Var.l(string2, aVarO36.getLong(aVarO36.f25376d + 2));
    }
}
