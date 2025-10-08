package ge3;

import android.content.DialogInterface;
import com.tencent.mm.autogen.mmdata.rpt.PatSuffixActionReportStruct;
import nt0.kc;

/* loaded from: classes7.dex */
public final class t implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final t f237806d = new t();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        PatSuffixActionReportStruct patSuffixActionReportStruct = new PatSuffixActionReportStruct();
        patSuffixActionReportStruct.f56925d = patSuffixActionReportStruct.b("SessionId", String.valueOf(kc.c()), true);
        patSuffixActionReportStruct.f56926e = 3;
        patSuffixActionReportStruct.f56928g = 3;
        patSuffixActionReportStruct.f56927f = 0;
        patSuffixActionReportStruct.k();
        patSuffixActionReportStruct.o();
    }
}
