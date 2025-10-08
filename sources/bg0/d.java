package bg0;

import android.database.Cursor;

/* loaded from: classes9.dex */
public class d implements uf0.b {

    /* renamed from: a */
    public final /* synthetic */ int f15234a;

    /* renamed from: b */
    public final /* synthetic */ String f15235b;

    /* renamed from: c */
    public final /* synthetic */ int f15236c;

    /* renamed from: d */
    public final /* synthetic */ long f15237d;

    /* renamed from: e */
    public final /* synthetic */ long f15238e;

    /* renamed from: f */
    public final /* synthetic */ int f15239f;

    /* renamed from: g */
    public final /* synthetic */ int f15240g;

    public d(e eVar, int i16, String str, int i17, long j16, long j17, int i18, int i19) {
        this.f15234a = i16;
        this.f15235b = str;
        this.f15236c = i17;
        this.f15237d = j16;
        this.f15238e = j17;
        this.f15239f = i18;
        this.f15240g = i19;
    }

    @Override // uf0.b
    public Object getData() {
        Cursor cursorJ;
        int i16;
        int i17 = this.f15240g;
        int i18 = this.f15239f;
        long j16 = this.f15238e;
        long j17 = this.f15237d;
        int i19 = this.f15236c;
        String str = this.f15235b;
        int i26 = this.f15234a;
        if (i26 == 2) {
            dg0.a aVar = cg0.b.f23555a;
            aVar.getClass();
            cursorJ = aVar.f211076d.j("SELECT COUNT(*) FROM (select * from ChattingEvent where timestamp >= ? and timestamp <= ? and dayOfWeek = ? and hourOfDay = ? and talker = '" + str + "' and type = ? and action = 2)", new String[]{String.valueOf(j17), String.valueOf(j16), String.valueOf(i18), String.valueOf(i17), String.valueOf(i19)});
            try {
                i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
                cursorJ.close();
                return Integer.valueOf(i16);
            } finally {
            }
        }
        if (i26 != 1) {
            return 0;
        }
        dg0.a aVar2 = cg0.b.f23555a;
        aVar2.getClass();
        cursorJ = aVar2.f211076d.j("SELECT COUNT(*) FROM (select * from ChattingEvent where timestamp >= ? and timestamp <= ? and dayOfWeek = ? and hourOfDay = ? and talker = '" + str + "' and type = ? and action = 1)", new String[]{String.valueOf(j17), String.valueOf(j16), String.valueOf(i18), String.valueOf(i17), String.valueOf(i19)});
        try {
            i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
            return Integer.valueOf(i16);
        } finally {
        }
    }
}
