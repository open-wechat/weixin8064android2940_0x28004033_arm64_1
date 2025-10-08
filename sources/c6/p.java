package c6;

/* loaded from: classes11.dex */
public class p extends e5.b {
    public p(q qVar, e5.q qVar2) {
        super(qVar2);
    }

    @Override // e5.w
    public String b() {
        return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.b
    public void d(i5.i iVar, Object obj) {
        n nVar = (n) obj;
        String str = nVar.f19732a;
        if (str == null) {
            ((j5.h) iVar).bindNull(1);
        } else {
            ((j5.h) iVar).bindString(1, str);
        }
        String str2 = nVar.f19733b;
        if (str2 == null) {
            ((j5.h) iVar).bindNull(2);
        } else {
            ((j5.h) iVar).bindString(2, str2);
        }
    }
}
