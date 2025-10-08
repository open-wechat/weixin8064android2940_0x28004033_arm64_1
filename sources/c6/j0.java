package c6;

/* loaded from: classes11.dex */
public class j0 extends e5.b {
    public j0(k0 k0Var, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.b
    public void d(i5.i iVar, Object obj) {
        h0 h0Var = (h0) obj;
        String str = h0Var.f19723a;
        if (str == null) {
            ((j5.h) iVar).bindNull(1);
        } else {
            ((j5.h) iVar).bindString(1, str);
        }
        String str2 = h0Var.f19724b;
        if (str2 == null) {
            ((j5.h) iVar).bindNull(2);
        } else {
            ((j5.h) iVar).bindString(2, str2);
        }
    }
}
