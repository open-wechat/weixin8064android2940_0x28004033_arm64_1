package c6;

/* loaded from: classes11.dex */
public class c extends e5.b {
    public c(d dVar, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.b
    public void d(i5.i iVar, Object obj) {
        a aVar = (a) obj;
        String str = aVar.f19706a;
        if (str == null) {
            ((j5.h) iVar).bindNull(1);
        } else {
            ((j5.h) iVar).bindString(1, str);
        }
        String str2 = aVar.f19707b;
        if (str2 == null) {
            ((j5.h) iVar).bindNull(2);
        } else {
            ((j5.h) iVar).bindString(2, str2);
        }
    }
}
