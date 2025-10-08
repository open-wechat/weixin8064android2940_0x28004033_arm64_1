package c6;

/* loaded from: classes11.dex */
public class g extends e5.b {
    public g(h hVar, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e5.b
    public void d(i5.i iVar, Object obj) {
        e eVar = (e) obj;
        String str = eVar.f19710a;
        if (str == null) {
            ((j5.h) iVar).bindNull(1);
        } else {
            ((j5.h) iVar).bindString(1, str);
        }
        Long l16 = eVar.f19711b;
        if (l16 == null) {
            ((j5.h) iVar).bindNull(2);
        } else {
            ((j5.h) iVar).bindLong(2, l16.longValue());
        }
    }
}
