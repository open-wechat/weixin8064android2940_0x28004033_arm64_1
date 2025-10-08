package kj5;

import java.util.Map;

/* loaded from: classes14.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f290709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k[] f290710e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e1 e1Var, k[] kVarArr) {
        super(1);
        this.f290709d = e1Var;
        this.f290710e = kVarArr;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map map;
        k kVar;
        int iIntValue = ((Number) obj).intValue();
        e1 e1Var = this.f290709d;
        if (e1Var != null && (map = e1Var.f290728a) != null && (kVar = (k) map.get(Integer.valueOf(iIntValue))) != null) {
            return kVar;
        }
        if (iIntValue >= 0) {
            k[] kVarArr = this.f290710e;
            if (iIntValue <= ph5.z.M(kVarArr)) {
                return kVarArr[iIntValue];
            }
        }
        return k.f290749e;
    }
}
