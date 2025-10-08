package bf;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class w0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f15001d;

    public w0(c1 c1Var) {
        this.f15001d = c1Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        ki5.v[] vVarArr = c1.f14864m;
        c1 c1Var = this.f15001d;
        r4 r4VarD = c1Var.d();
        Long lValueOf = Long.valueOf(r4VarD != null ? r4VarD.getLong(str, 0L) : 0L);
        String str2 = (String) obj2;
        r4 r4VarD2 = c1Var.d();
        return rh5.a.b(lValueOf, Long.valueOf(r4VarD2 != null ? r4VarD2.getLong(str2, 0L) : 0L));
    }
}
