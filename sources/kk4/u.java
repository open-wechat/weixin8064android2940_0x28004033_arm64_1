package kk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class u {

    /* renamed from: a */
    public final /* synthetic */ v f291102a;

    public u(v vVar) {
        this.f291102a = vVar;
    }

    public void a() {
        String strReplace;
        v vVar = this.f291102a;
        if (vVar.f291105c == 0) {
            return;
        }
        vVar.f291103a = System.currentTimeMillis() - vVar.f291105c;
        if (vVar.f291106d != 0) {
            vVar.f291104b += System.currentTimeMillis() - vVar.f291106d;
        }
        m2.j("MicroMsg.GamePageTimeReport", "visit page(%s), stayTime:%sms, foregroundTime:%sms", Integer.valueOf(vVar.hashCode()), Long.valueOf(vVar.f291103a), Long.valueOf(vVar.f291104b));
        Bundle bundle = vVar.f291107e;
        if (bundle == null) {
            m2.j("MicroMsg.GamePageTimeReport", "report game page time fail. ReportData is null", null);
            return;
        }
        String string = bundle.getString("game_page_report_format_data");
        String string2 = vVar.f291107e.getString("game_page_report_tabs_format_data");
        if (!x8.K0(string)) {
            String strReplace2 = string.replace("__ALLSTAYTIME__", String.valueOf(vVar.f291103a / 1000)).replace("__FOREGROUNDTIME__", String.valueOf(vVar.f291104b / 1000));
            vVar.f291107e.putString("game_page_report_format_data", strReplace2);
            m2.j("MicroMsg.GamePageTimeReport", "visit page(%s), after replace time, reportFormatData:%s", Integer.valueOf(vVar.hashCode()), strReplace2);
        } else {
            if (x8.K0(string2)) {
                return;
            }
            Matcher matcher = Pattern.compile("\\(.*?\\)").matcher(string2);
            while (matcher.find()) {
                try {
                    String strGroup = matcher.group();
                    boolean z16 = x8.f182599a;
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    String strReplace3 = strGroup.replace("(", "").replace(")", "").replace(" ", "");
                    if (strReplace3.contains("__ALLSTAYTIME__")) {
                        String str = strGroup;
                        String strReplace4 = strReplace3.replace("__ALLSTAYTIME__", String.valueOf(vVar.f291103a / 1000));
                        String[] strArrSplit = strReplace4.split("\\+");
                        if (strArrSplit.length == 2) {
                            strReplace4 = String.valueOf(x8.E1(strArrSplit[0]) + x8.E1(strArrSplit[1]));
                        }
                        strReplace = string2.replace(str, strReplace4);
                    } else {
                        String str2 = strGroup;
                        if (str2.contains("__FOREGROUNDTIME__")) {
                            String strReplace5 = strReplace3.replace("__FOREGROUNDTIME__", String.valueOf(vVar.f291104b / 1000));
                            String[] strArrSplit2 = strReplace5.split("\\+");
                            if (strArrSplit2.length == 2) {
                                strReplace5 = String.valueOf(x8.E1(strArrSplit2[0]) + x8.E1(strArrSplit2[1]));
                            }
                            strReplace = string2.replace(str2, strReplace5);
                        }
                    }
                    string2 = strReplace;
                } catch (NumberFormatException e16) {
                    m2.j("MicroMsg.GamePageTimeReport", "matchTimeMark, err:%s", e16.getMessage());
                    string2 = null;
                }
            }
            if (x8.K0(string2)) {
                return;
            }
            vVar.f291107e.putString("game_page_report_tabs_format_data", string2);
            m2.j("MicroMsg.GamePageTimeReport", "visit page(%s), after replace time, reportTabsFormatdata:%s", Integer.valueOf(vVar.hashCode()), string2);
        }
        if (a3.q()) {
            v.a(vVar.f291107e);
        } else {
            vVar.b(vVar.f291107e);
        }
        vVar.f291107e = null;
    }

    public void b() {
        v vVar = this.f291102a;
        if (vVar.f291106d != 0) {
            vVar.f291104b += System.currentTimeMillis() - vVar.f291106d;
        }
    }

    public void c(Bundle bundle) {
        v vVar = this.f291102a;
        vVar.f291107e = bundle;
        m2.j("MicroMsg.GamePageTimeReport", "setGamePageReportData", null);
        if (bundle == null || !bundle.getBoolean("game_page_report_time_begin")) {
            return;
        }
        vVar.f291104b = 0L;
        vVar.f291105c = System.currentTimeMillis();
        vVar.f291106d = System.currentTimeMillis();
    }

    public void d() {
        v vVar = this.f291102a;
        if (vVar.f291106d != 0) {
            vVar.f291106d = System.currentTimeMillis();
        }
    }
}
