package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TeenModeBindStruct;
import nt0.kc;
import wq4.jf3;

/* loaded from: classes7.dex */
public final class z0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindGuardianUI f163292a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f163293b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f163294c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f163295d;

    public z0(BindGuardianUI bindGuardianUI, String str, int i16, com.tencent.mm.modelbase.f fVar) {
        this.f163292a = bindGuardianUI;
        this.f163293b = str;
        this.f163294c = i16;
        this.f163295d = fVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            rn0.q qVar = new rn0.q();
            BindGuardianUI bindGuardianUI = this.f163292a;
            qVar.f347423f = bindGuardianUI.getString(R.string.jra);
            qVar.f347427g = bindGuardianUI.getString(R.string.jr6);
            String str2 = this.f163293b;
            qVar.f347448l0 = str2;
            qVar.f347435i = this.f163294c == 101 ? 83 : 102;
            qVar.f347439j = "https://support.weixin.qq.com/update/";
            qVar.f347499y = "http://wxapp.tc.qq.com/251/20304/stodownload?m=adb36df21d075a4c2148a2c0fc361304&filekey=30450201010420301e020200fb0402535a0410adb36df21d075a4c2148a2c0fc3613040202188a041e000000046274667300000001310000000861707073746f72650000000131&hy=SZ&storeid=32303231303932383030353631353030303362636238303062633631346565633763333930613030303030306662&dotrans=0&sourceflag=1&bizid=1023&adaptivelytrans=0";
            tn0.e eVar = new tn0.e();
            com.tencent.mm.modelbase.f fVar = this.f163295d;
            eVar.f365975b = ((jf3) fVar.f66523d).f402337d;
            qVar.f(eVar);
            rn0.e1 e1VarA = rn0.d1.a();
            String str3 = this.f163293b;
            ((ww.w0) e1VarA).getClass();
            com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", str3, "", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).B7(bindGuardianUI.getContext(), this.f163293b, nt0.w1.s(), ((jf3) fVar.f66523d).f402337d, kc.a(), qVar.f347435i, false);
            if (!(str == null || wk5.n0.K(str))) {
                ((b45.u5) p53.s1.a()).Fa(str2, str, nt0.b2.A(str2), 0);
            }
            TeenModeBindStruct teenModeBindStruct = new TeenModeBindStruct();
            teenModeBindStruct.f58156d = 1L;
            teenModeBindStruct.f58157e = 1L;
            teenModeBindStruct.f58158f = 1L;
            teenModeBindStruct.f58159g = teenModeBindStruct.b("targetUsername", str2, true);
            teenModeBindStruct.k();
            ah0.v.T(200L, new y0(bindGuardianUI));
        }
    }
}
