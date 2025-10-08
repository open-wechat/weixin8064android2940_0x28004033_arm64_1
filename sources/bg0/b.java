package bg0;

import android.database.Cursor;

/* loaded from: classes9.dex */
public class b implements uf0.b {

    /* renamed from: a */
    public final /* synthetic */ int f15206a;

    /* renamed from: b */
    public final /* synthetic */ String f15207b;

    /* renamed from: c */
    public final /* synthetic */ int f15208c;

    /* renamed from: d */
    public final /* synthetic */ long f15209d;

    /* renamed from: e */
    public final /* synthetic */ long f15210e;

    /* renamed from: f */
    public final /* synthetic */ int f15211f;

    public b(e eVar, int i16, String str, int i17, long j16, long j17, int i18) {
        this.f15206a = i16;
        this.f15207b = str;
        this.f15208c = i17;
        this.f15209d = j16;
        this.f15210e = j17;
        this.f15211f = i18;
    }

    @Override // uf0.b
    public Object getData() {
        Cursor cursorJ;
        int i16;
        int i17 = this.f15211f;
        long j16 = this.f15210e;
        long j17 = this.f15209d;
        int i18 = this.f15208c;
        String str = this.f15207b;
        int i19 = this.f15206a;
        if (i19 == 2) {
            dg0.a aVar = cg0.b.f23555a;
            aVar.getClass();
            cursorJ = aVar.f211076d.j("SELECT COUNT(*) FROM (select * from ChattingEvent where timestamp >= ? and timestamp <= ? and dayOfWeek = ? and talker = '" + str + "' and type = ? and action = 2)", new String[]{String.valueOf(j17), String.valueOf(j16), String.valueOf(i17), String.valueOf(i18)});
            try {
                i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
                cursorJ.close();
                return Integer.valueOf(i16);
            } finally {
            }
        }
        if (i19 != 1) {
            return 0;
        }
        dg0.a aVar2 = cg0.b.f23555a;
        aVar2.getClass();
        cursorJ = aVar2.f211076d.j("SELECT COUNT(*) FROM (select * from ChattingEvent where timestamp >= ? and timestamp <= ? and dayOfWeek = ? and talker = '" + str + "' and type = ? and action = 1)", new String[]{String.valueOf(j17), String.valueOf(j16), String.valueOf(i17), String.valueOf(i18)});
        try {
            i16 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
            return Integer.valueOf(i16);
        } finally {
        }
    }
}
