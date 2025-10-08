package gc1;

import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes8.dex */
public abstract class e extends l0 {

    /* renamed from: d */
    public final i0 f237243d;

    public e(i0 i0Var, e0 e0Var, String str, String[] strArr) {
        super(i0Var, e0Var, str, strArr);
        this.f237243d = i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht4.l0, ht4.g0
    public boolean delete(f0 f0Var, boolean z16, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = ((d) f0Var).getKeys();
        }
        return super.delete(f0Var, z16, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht4.l0, ht4.g0
    public boolean get(f0 f0Var, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = ((d) f0Var).getKeys();
        }
        return super.get(f0Var, strArr);
    }

    @Override // ht4.l0
    public boolean insertNotify(f0 f0Var, boolean z16) {
        super.insertNotify(f0Var, z16);
        return get(f0Var, new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht4.l0
    public boolean updateNotify(f0 f0Var, boolean z16, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = ((d) f0Var).getKeys();
        }
        return super.updateNotify(f0Var, z16, strArr);
    }
}
