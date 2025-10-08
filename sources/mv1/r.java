package mv1;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static r f307314b;

    /* renamed from: a, reason: collision with root package name */
    public long f307315a;

    public r() {
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("exdevice_pref", 0);
        long j16 = 0;
        if (sharedPreferences != null) {
            j16 = sharedPreferences.getLong("local_message_seq", 0L);
            m2.j("MicroMsg.exdevice.Util", "lasted seq id is %d", Long.valueOf(j16));
        }
        this.f307315a = j16;
    }

    public static long a() {
        if (f307314b == null) {
            f307314b = new r();
        }
        r rVar = f307314b;
        if (Database.DictDefaultMatchValue == rVar.f307315a) {
            m2.s("MicroMsg.MMSendDataToManufacturerLogic", "Sequence Data-overrun!!!", null);
            rVar.f307315a = 0L;
        }
        long j16 = rVar.f307315a + 1;
        rVar.f307315a = j16;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("exdevice_pref", 0);
        if (sharedPreferences != null) {
            m2.j("MicroMsg.exdevice.Util", "save locall seq id : %d", Long.valueOf(j16));
            sharedPreferences.edit().putLong("local_message_seq", j16).commit();
        }
        return j16;
    }
}
