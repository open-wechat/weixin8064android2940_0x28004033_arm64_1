package cg3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes7.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f23697d;

    /* renamed from: e */
    public final /* synthetic */ NewBizInfoSettingUI f23698e;

    public r(NewBizInfoSettingUI newBizInfoSettingUI, vj.o oVar) {
        this.f23698e = newBizInfoSettingUI;
        this.f23697d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.o oVar = this.f23697d;
        oVar.field_hadAlert = 1;
        int i17 = NewBizInfoSettingUI.f145119w;
        this.f23698e.M6(oVar, false);
    }
}
