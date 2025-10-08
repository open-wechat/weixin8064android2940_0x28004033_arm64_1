package cg3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.jsapi.k5;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes7.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f23695d;

    /* renamed from: e */
    public final /* synthetic */ NewBizInfoSettingUI f23696e;

    public q(NewBizInfoSettingUI newBizInfoSettingUI, vj.o oVar) {
        this.f23696e = newBizInfoSettingUI;
        this.f23695d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.o oVar = this.f23695d;
        oVar.field_hadAlert = 1;
        oVar.field_brandFlag |= 4;
        int i17 = NewBizInfoSettingUI.f145119w;
        NewBizInfoSettingUI newBizInfoSettingUI = this.f23696e;
        newBizInfoSettingUI.M6(oVar, true);
        fg3.g.d(newBizInfoSettingUI.f145121f.h1(), k5.CTRL_INDEX, newBizInfoSettingUI.f145127o, newBizInfoSettingUI.getIntent());
    }
}
