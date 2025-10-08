package ck1;

import com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.bo;
import wq4.tn;
import wq4.un;

/* loaded from: classes12.dex */
public class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizSearchDetailPageUI f24480a;

    public i(BizSearchDetailPageUI bizSearchDetailPageUI) {
        this.f24480a = bizSearchDetailPageUI;
    }

    @Override // ck1.l
    public void a(m mVar, vw4.c cVar, int i16, String str, int i17, int i18) {
        BizSearchDetailPageUI bizSearchDetailPageUI = this.f24480a;
        if (bizSearchDetailPageUI.f88543m == 1 && cVar.f387031a == 5) {
            bo boVar = (bo) cVar.f387032b;
            tn tnVar = boVar.f395764e;
            if (tnVar == null || tnVar.f410881f == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandService.BizSearchDetailPageUI", "bcdItem.ContactItem == null || bcdItem.ContactItem.ContactItem == null", null);
                return;
            }
            un unVarJ = mVar.j(i18);
            StringBuilder sb6 = new StringBuilder();
            String str2 = bizSearchDetailPageUI.f88541h;
            boolean z16 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            sb6.append(",");
            sb6.append(i16);
            sb6.append(",");
            sb6.append(str == null ? "" : str);
            sb6.append(",");
            sb6.append(i17);
            sb6.append(",");
            sb6.append(mVar.f24510q);
            sb6.append(",");
            if (unVarJ != null) {
                str3 = unVarJ.f411791m + ",1";
            }
            sb6.append(str3);
            String string = sb6.toString();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.kvStat(10866, string);
            if ((boVar.f395764e.f410881f.f409960n & 8) > 0) {
                g0Var.kvStat(10298, str + ",35");
            }
        }
    }
}
