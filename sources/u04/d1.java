package u04;

import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.SnsBeforePostImageInfoStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import wq4.ix5;

/* loaded from: classes4.dex */
public final class d1 extends t {

    /* renamed from: n */
    public String f368818n;

    /* renamed from: o */
    public final HashMap f368819o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368818n = "";
        this.f368819o = new HashMap();
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        return "SnsPublish.PicReportPc";
    }

    @Override // s04.a
    public boolean h(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        if (!super.h(bundle)) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
            return false;
        }
        String stringExtra = c().getIntent().getStringExtra("KSessionID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f368818n = stringExtra;
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        return true;
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        super.i();
        this.f368819o.clear();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
    }

    public final void p(SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem, boolean z16) {
        x1 x1VarM;
        SnsMethodCalculate.markStartTimeMs("addReportInfoFromPicItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        if (snsPublishBaseMultiPicItem != null) {
            try {
                String strB = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB);
                z7 z7VarA = z7.a(strB);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                d1 d1VarN = n();
                String strB2 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB2);
                int i16 = z16 ? 1 : 2;
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                long j16 = 0;
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                    j16 = x1VarM.f199921e;
                }
                long uxtimeDatatimeOriginal = Exif.fromFile(snsPublishBaseMultiPicItem.b()).getUxtimeDatatimeOriginal();
                d1VarN.getClass();
                SnsMethodCalculate.markStartTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
                ix5 ix5Var = new ix5();
                ix5Var.f401962h = i16;
                ix5Var.f401964m = j16 / 1000;
                ix5Var.f401963i = uxtimeDatatimeOriginal;
                d1VarN.f368819o.put(strB2, ix5Var);
                SnsMethodCalculate.markEndTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
            } catch (Exception e16) {
                f("get report info error " + e16.getMessage());
            }
        }
        SnsMethodCalculate.markEndTimeMs("addReportInfoFromPicItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
    }

    public final void q(int i16) {
        SnsMethodCalculate.markStartTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
        SnsBeforePostImageInfoStruct snsBeforePostImageInfoStruct = new SnsBeforePostImageInfoStruct();
        snsBeforePostImageInfoStruct.f57546f = snsBeforePostImageInfoStruct.i();
        snsBeforePostImageInfoStruct.f57544d = i16;
        snsBeforePostImageInfoStruct.f57545e = snsBeforePostImageInfoStruct.b("SessionId", this.f368818n, true);
        snsBeforePostImageInfoStruct.k();
        SnsMethodCalculate.markEndTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicReportPc");
    }
}
