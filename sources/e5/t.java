package e5;

/* loaded from: classes11.dex */
public class t extends i5.c {

    /* renamed from: b */
    public a f218625b;

    /* renamed from: c */
    public final r f218626c;

    public t(a aVar, r rVar, String str, String str2) {
        super(rVar.f218622a);
        this.f218625b = aVar;
        this.f218626c = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0076 A[EDGE_INSN: B:192:0x0076->B:138:0x0076 BREAK  A[LOOP:4: B:112:0x0020->B:195:?], SYNTHETIC] */
    @Override // i5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(i5.b r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.t.b(i5.b, int, int):void");
    }

    public final void c(i5.b bVar) {
        j5.c cVar = (j5.c) bVar;
        cVar.c("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.c("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
    }
}
