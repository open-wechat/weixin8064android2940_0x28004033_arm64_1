package fg0;

import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import gl.ia;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f228935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228937f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f228938g;

    public p(q qVar, String str, int i16, String str2) {
        this.f228938g = qVar;
        this.f228935d = str;
        this.f228936e = i16;
        this.f228937f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ia iaVar;
        q qVar = this.f228938g;
        HashSet hashSet = qVar.f228939a.f228942a;
        int i16 = this.f228936e;
        if (hashSet.contains(Integer.valueOf(i16))) {
            pg0.b.b("MomentVideo", 501);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i17 = calendar.get(11);
            int i18 = calendar.get(7);
            ia iaVar2 = new ia();
            String str = this.f228935d;
            iaVar2.field_snsid = str;
            iaVar2.field_type = i16;
            iaVar2.field_owner = this.f228937f;
            dg0.d dVar = qVar.f228939a.f228943b;
            dVar.getClass();
            Cursor cursorJ = dVar.f211082d.j("select * from SnsFeature where owner = '" + iaVar2.field_owner + "' and snsid = '" + iaVar2.field_snsid + "' and type = ?", new String[]{String.valueOf(iaVar2.field_type)});
            try {
                if (cursorJ.moveToFirst()) {
                    iaVar = new ia();
                    iaVar.field_snsid = cursorJ.getString(cursorJ.getColumnIndex("snsid"));
                    iaVar.field_owner = cursorJ.getString(cursorJ.getColumnIndex("owner"));
                    iaVar.field_city = cursorJ.getString(cursorJ.getColumnIndex("city"));
                    iaVar.field_type = cursorJ.getInt(cursorJ.getColumnIndex("type"));
                    iaVar.field_weishang = cursorJ.getInt(cursorJ.getColumnIndex("weishang"));
                    iaVar.field_dayOfWeek = cursorJ.getInt(cursorJ.getColumnIndex("dayOfWeek"));
                    iaVar.field_hourOfDay = cursorJ.getInt(cursorJ.getColumnIndex("hourOfDay"));
                    iaVar.field_action = cursorJ.getInt(cursorJ.getColumnIndex("action"));
                    iaVar.field_timestamp = cursorJ.getLong(cursorJ.getColumnIndex(AppMeasurement.Param.TIMESTAMP));
                } else {
                    cursorJ.close();
                    iaVar = null;
                }
                if (iaVar == null) {
                    m2.e("MicroMsg.SnsScanner", "find failed! %s", str);
                    return;
                }
                iaVar.field_hourOfDay = i17;
                iaVar.field_dayOfWeek = i18;
                iaVar.field_timestamp = jCurrentTimeMillis;
                iaVar.field_action = 12;
                qVar.f228939a.f228943b.R0(iaVar);
                if (i16 == 15) {
                    qVar.f228939a.getClass();
                    qf0.e eVar = new qf0.e("MomentVideo", str);
                    eVar.f336425h = System.currentTimeMillis();
                    eVar.a();
                }
            } finally {
                cursorJ.close();
            }
        }
    }
}
