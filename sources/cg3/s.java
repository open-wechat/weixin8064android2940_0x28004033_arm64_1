package cg3;

import android.content.DialogInterface;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.storage.k8;
import lv0.b0;
import nt0.g9;
import nt0.n8;
import tw4.e1;

/* loaded from: classes7.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizInfoSettingUI f23699d;

    public s(NewBizInfoSettingUI newBizInfoSettingUI) {
        this.f23699d = newBizInfoSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.o oVar;
        NewBizInfoSettingUI newBizInfoSettingUI = this.f23699d;
        vj.o oVar2 = newBizInfoSettingUI.f145122g;
        boolean z16 = oVar2 != null && oVar2.Y0();
        String strH1 = newBizInfoSettingUI.f145121f.h1();
        ((b0) n8.b().x()).f(new lv0.m(strH1, ((k8) n8.b().v()).r7(strH1).P0()));
        newBizInfoSettingUI.f145133u = false;
        newBizInfoSettingUI.f145132t = e1.P(newBizInfoSettingUI, newBizInfoSettingUI.getString(R.string.yv), newBizInfoSettingUI.getString(R.string.zq), true, true, new u(newBizInfoSettingUI));
        g9.h(strH1, new v(newBizInfoSettingUI, z16, strH1));
        x2.Ra().O0(strH1);
        ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.L(strH1, 15);
        fg3.g.d(newBizInfoSettingUI.f145121f.h1(), k51.e.CTRL_INDEX, newBizInfoSettingUI.f145127o, newBizInfoSettingUI.getIntent());
        if (newBizInfoSettingUI.f145121f == null || (oVar = newBizInfoSettingUI.f145122g) == null || !oVar.V0()) {
            return;
        }
        x2.Ca().b(newBizInfoSettingUI.f145121f.h1(), 17, 0, 0.0f, 0.0f, 0, null, 0, newBizInfoSettingUI.f145134v, null);
    }
}
