package d35;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.MvvmOptimizeReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.UUID;
import nt0.kc;

/* loaded from: classes.dex */
public final class x2 extends ob3.a {

    /* renamed from: d */
    public long f208003d;

    /* renamed from: e */
    public String f208004e;

    /* renamed from: f */
    public String f208005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f208004e = "";
        this.f208005f = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        this.f208003d = kc.c();
        this.f208004e = getActivity().getClass().getSimpleName() + '-' + getIntent().getIntExtra("list_type", -1);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f208005f = string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!x8.K0(this.f208005f)) {
            MvvmOptimizeReportStruct mvvmOptimizeReportStruct = new MvvmOptimizeReportStruct();
            mvvmOptimizeReportStruct.f56710d = mvvmOptimizeReportStruct.b("Type", this.f208004e, true);
            mvvmOptimizeReportStruct.f56711e = mvvmOptimizeReportStruct.b("SessionId", this.f208005f, true);
            mvvmOptimizeReportStruct.f56713g = 0L;
            mvvmOptimizeReportStruct.f56712f = kc.c() - this.f208003d;
            mvvmOptimizeReportStruct.k();
            mvvmOptimizeReportStruct.o();
            this.f208005f = "";
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        AppCompatActivity activity = getActivity();
        Intent intent = getIntent();
        qq1.c cVar = qq1.c.MainUI;
        kq1.a aVar = (kq1.a) vVar;
        aVar.Kd(activity, intent.getIntExtra("key_select_contact_report_page_id", 1107));
        aVar.sd(getActivity(), qq1.a.NewGroupChat);
    }
}
