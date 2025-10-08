package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.k5;
import com.tencent.wcdb.database.SQLiteDatabase;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f384254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f384256f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ UUID f384257g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k5 f384258h;

    public m(List list, int i16, long j16, UUID uuid, k5 k5Var) {
        this.f384254d = list;
        this.f384255e = i16;
        this.f384256f = j16;
        this.f384257g = uuid;
        this.f384258h = k5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.CalcWxNewService", "Refresh UUID: " + xl1.h.D0((String) this.f384254d.get(this.f384255e)), null);
        xl1.i iVarL = x.f384279a.l();
        long j16 = this.f384258h.f199920d;
        SQLiteDatabase sQLiteDatabaseR = iVarL.f424677d.r();
        Object[] objArr = new Object[3];
        UUID uuid = this.f384257g;
        objArr[0] = uuid == null ? null : ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
        objArr[1] = Long.valueOf(j16);
        objArr[2] = Long.valueOf(this.f384256f);
        sQLiteDatabaseR.execSQL("UPDATE WxFileIndex3 SET linkUUID=?, diskSpace=? WHERE rowid=?", objArr, null);
    }
}
