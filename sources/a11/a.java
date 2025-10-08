package a11;

import com.tencent.mm.autogen.mmdata.rpt.CalendarStatisticsStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a */
    public String f425a = null;

    public final r4 a() {
        int iM = qy1.d.g().m();
        if (iM == 0) {
            return null;
        }
        String str = iM + "_WxExptAiMMKV";
        if (!x8.D0(this.f425a, str)) {
            m2.j("MicroMsg.AiMMKV", "%s get mmkv change uin old[%s] new[%s]", hashCode() + "", this.f425a, str);
            this.f425a = str;
        }
        return r4.H(this.f425a);
    }

    public CalendarStatisticsStruct b(String str) {
        boolean z16 = x8.f182599a;
        int iA = y01.a.a(System.currentTimeMillis());
        b bVarAa = b.aa();
        bVarAa.requireAccountInitialized();
        r4 r4VarA = bVarAa.f426d.a();
        String string = r4VarA != null ? r4VarA.getString(str, "") : "";
        CalendarStatisticsStruct calendarStatisticsStruct = !x8.K0(string) ? new CalendarStatisticsStruct(string) : null;
        if (calendarStatisticsStruct != null && calendarStatisticsStruct.f52778d == iA) {
            return calendarStatisticsStruct;
        }
        CalendarStatisticsStruct calendarStatisticsStruct2 = new CalendarStatisticsStruct();
        calendarStatisticsStruct2.f52778d = iA;
        return calendarStatisticsStruct2;
    }

    public void c(String str, long j16) {
        r4 r4VarA = a();
        if (r4VarA == null) {
            return;
        }
        r4VarA.putLong(str, j16);
    }

    public void d(String str, CalendarStatisticsStruct calendarStatisticsStruct) {
        b bVarAa = b.aa();
        bVarAa.requireAccountInitialized();
        a aVar = bVarAa.f426d;
        String strM = calendarStatisticsStruct.m();
        r4 r4VarA = aVar.a();
        if (r4VarA == null) {
            return;
        }
        r4VarA.putString(str, strM);
    }
}
