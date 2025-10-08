package s02;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vz1.v3;
import wq4.xl0;

@cv4.b
/* loaded from: classes13.dex */
public final class i extends w implements v3 {
    public void aa(Context context, String searchId, long j16, int i16) {
        o.g(context, "context");
        o.g(searchId, "searchId");
        xl0 xl0Var = (xl0) ((y80.e) ((z80.e) n0.c(z80.e.class))).sa(context, 1, 17, xl0.class);
        z02.a aVar = new z02.a();
        if (!aVar.d(xl0Var)) {
            m2.j("MicroMsg.ReportSearchCTR", "this page is not open from fav search", null);
            return;
        }
        aVar.f440937g = searchId;
        aVar.f440931a = i16;
        aVar.f440934d = ((int) (System.currentTimeMillis() - j16)) / 1000;
        aVar.b();
    }

    public void da(Intent intent, String searchId, long j16, int i16) {
        o.g(intent, "intent");
        o.g(searchId, "searchId");
        xl0 xl0Var = new xl0();
        try {
            xl0Var.parseFrom(intent.getByteArrayExtra("key_fav_search_report_obj"));
            z02.a aVar = new z02.a();
            if (!aVar.d(xl0Var)) {
                m2.j("MicroMsg.ReportSearchCTR", "this FavSearchReportObj is null", null);
                return;
            }
            aVar.f440937g = searchId;
            aVar.f440931a = i16;
            aVar.f440934d = ((int) (System.currentTimeMillis() - j16)) / 1000;
            aVar.b();
        } catch (Exception unused) {
        }
    }
}
