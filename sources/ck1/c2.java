package ck1;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.un;

/* loaded from: classes12.dex */
public class c2 implements l {

    /* renamed from: a */
    public final /* synthetic */ d2 f24446a;

    public c2(d2 d2Var) {
        this.f24446a = d2Var;
    }

    @Override // ck1.l
    public void a(m mVar, vw4.c cVar, int i16, String str, int i17, int i18) {
        d2 d2Var = this.f24446a;
        un unVarJ = d2Var.j(i18);
        StringBuilder sb6 = new StringBuilder();
        String str2 = d2Var.f24506m;
        boolean z16 = x8.f182599a;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(",");
        sb6.append(i17);
        sb6.append(",");
        sb6.append(mVar.f24510q);
        sb6.append(",");
        if (unVarJ != null) {
            str3 = unVarJ.f411791m + ",0";
        }
        sb6.append(str3);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10866, sb6.toString());
    }
}
