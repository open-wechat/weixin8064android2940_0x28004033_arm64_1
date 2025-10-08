package pg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;

/* loaded from: classes7.dex */
public class e implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f326987a;

    public e(f fVar) {
        this.f326987a = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00dc  */
    @Override // com.tencent.mm.sdk.platformtools.v3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            Method dump skipped, instructions count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pg1.e.a():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        m2.j("MicroMsg.BakOldTempDbModel", "initTempDB onPostExecute", null);
        this.f326987a.f326989e.run();
        k.f327003f--;
        return false;
    }

    public String toString() {
        return super.toString() + "|initTempDB";
    }
}
