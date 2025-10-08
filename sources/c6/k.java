package c6;

/* loaded from: classes11.dex */
public class k extends e5.b {
    public k(m mVar, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.b
    public void d(i5.i iVar, Object obj) {
        String str = ((i) obj).f19725a;
        if (str == null) {
            ((j5.h) iVar).bindNull(1);
        } else {
            ((j5.h) iVar).bindString(1, str);
        }
        ((j5.h) iVar).bindLong(2, r5.f19726b);
    }
}
