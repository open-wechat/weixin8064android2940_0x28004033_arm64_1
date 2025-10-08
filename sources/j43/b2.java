package j43;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import aw0.u2;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class b2 implements com.tencent.mm.pluginsdk.ui.chat.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276653a;

    public b2(MassSendMsgUI massSendMsgUI) {
        this.f276653a = massSendMsgUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void C() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void a() {
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
        oq4.l.j(this.f276653a, "subapp", ".ui.openapi.AddAppUI", new Intent(), null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void b() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.f48304gt2), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void c() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.gti), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void d(int i16) {
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            MassSendMsgUI massSendMsgUI = this.f276653a;
            ((i70.e) oVar).getClass();
            g7.c(massSendMsgUI, 1, 1, 3, 3, false, null);
            return;
        }
        z7 z7VarA = z7.a(vj0.b.m());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        boolean zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
        MassSendMsgUI massSendMsgUI2 = this.f276653a;
        if (!zB) {
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (!(z2VarO2.a() ? z2VarO2.f199952a.t(z2VarO2.f199953b) : false)) {
                co.a.makeText(massSendMsgUI2, massSendMsgUI2.getString(R.string.b69), 1).show();
                return;
            }
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = massSendMsgUI2.getContext();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), massSendMsgUI2.getContext());
        if (zA) {
            int i17 = MassSendMsgUI.f139763w;
            massSendMsgUI2.U6();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void e() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void f() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void g(com.tencent.mm.pluginsdk.model.app.m mVar) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void h() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.gta), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void i() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void j(int i16, long j16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void k() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.f48304gt2), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void l() {
        vj.z zVar = new vj.z();
        zVar.f383170a = 13;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(this.f276653a, zVar);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void m(int i16) {
        int i17 = MassSendMsgUI.f139763w;
        MassSendMsgUI massSendMsgUI = this.f276653a;
        massSendMsgUI.getClass();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(massSendMsgUI, "android.permission.CAMERA", 18, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendMsgUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), massSendMsgUI);
        if (zA) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 1);
            SightParams sightParams = new SightParams(1, i16);
            String str = massSendMsgUI.f139765f;
            rj.l lVar = u2.f10015c;
            String strA = aw0.a3.a(str);
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, strA, true);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, strA, true);
            VideoTransPara videoTransPara = sightParams.f140016f;
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(strCb, strLb, videoTransPara, videoTransPara.f66757h * 1000, 1);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_c2c_ignore_remux_without_edit, false)) {
                recordConfigProviderF.f146455d = 2;
            }
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_jump_to_record_media, true);
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            Boolean bool = Boolean.TRUE;
            HashMap map2 = (HashMap) map;
            map2.put("plugin_filter", bool);
            map2.put("plugin_poi", bool);
            map2.put("plugin_tip", bool);
            map2.put("plugin_menu", bool);
            recordConfigProviderF.f146463o = uICustomParam;
            if (zNa) {
                gi3.i.f247264a.d(massSendMsgUI, 9, R.anim.f34723e0, R.anim.f34724e1, recordConfigProviderF, 0);
            } else {
                g7.j(massSendMsgUI, 8, new Intent(), 1, massSendMsgUI.f139765f, 0, "");
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void n() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void o() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.f48304gt2), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void p() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.f48304gt2), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void q() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void r() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.gtg), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void s() {
        MassSendMsgUI massSendMsgUI = this.f276653a;
        co.a.makeText(massSendMsgUI, massSendMsgUI.getString(R.string.gtb), 0).show();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void t() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u
    public void u() {
    }
}
