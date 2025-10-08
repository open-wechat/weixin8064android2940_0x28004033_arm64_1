package xs0;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJMusicOptions;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mj_template.sns.compose.widget.b7;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.ui.MMActivity;
import j1.d5;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import ls0.l7;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gm6;
import wq4.ky5;

/* loaded from: classes6.dex */
public final class v2 extends b2 {
    public int I;

    /* renamed from: J */
    public long f427486J;
    public final boolean K;
    public final oh5.g L;
    public final oh5.g M;
    public final String N;
    public final int P;
    public final b7 Q;
    public final com.tencent.mm.mj_template.sns.compose.widget.t0 R;
    public final es0.c S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        Integer numValueOf = Integer.valueOf(v55.c1.f378898a.i(v55.y.RepairerConfig_Maas_SnsSpringOfflineStrategy_Int, -1));
        numValueOf = numValueOf.intValue() != -1 ? numValueOf : null;
        this.K = (numValueOf != null ? numValueOf.intValue() : ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsVideoTemplateCdnDownloadDisabled", 0)) == 1;
        oh5.i iVar = oh5.i.f319905f;
        this.L = oh5.h.b(iVar, new t2(this));
        this.M = oh5.h.b(iVar, new m2(this));
        this.N = "moments";
        this.P = kk3.j0.f290940a.b();
        this.Q = new n2(this);
        this.R = new p2();
        this.S = new o2(this);
    }

    @Override // xs0.b2
    public Object F3(String str, Continuation continuation) {
        return ys0.o.f439136a.b(str, 4, continuation);
    }

    @Override // xs0.b2
    public Object G3(Continuation continuation) {
        return ys0.o.f439136a.c(3, "cache_key_sns", continuation);
    }

    @Override // xs0.b2
    public os0.e K3() {
        return rs0.j.f348906a;
    }

    @Override // xs0.b2
    public os0.h L3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zW3 = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).W3();
        boolean z16 = !zW3;
        boolean z17 = !zW3;
        int i16 = mu0.r.Ka().cb().f66757h;
        ps0.o oVar = ps0.o.f330478a;
        List listE = oVar.e();
        int i17 = mu0.r.Ka().cb().f66757h;
        boolean zA = oVar.a();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(oVar.e());
        a aVarO3 = O3();
        if (aVarO3 != null) {
            arrayList.add(aVarO3.f427283a);
        }
        return new os0.h("MomentsTemplateRecommendv2", z16, z17, i16, true, listE, i17, zA, arrayList, oVar.b());
    }

    @Override // xs0.b2
    public a O3() {
        return (a) this.M.getValue();
    }

    @Override // xs0.b2
    public Object P3(Continuation continuation) {
        return ps0.o.f330478a.f(continuation);
    }

    @Override // xs0.b2
    public b Q3() {
        return null;
    }

    @Override // xs0.b2
    public String R3() {
        return this.N;
    }

    @Override // xs0.b2
    public int S3() {
        return this.P;
    }

    @Override // xs0.b2
    public b7 U3() {
        return this.Q;
    }

    @Override // xs0.b2
    public es0.c V3() {
        return this.S;
    }

    @Override // xs0.b2
    public com.tencent.mm.mj_template.sns.compose.widget.t0 W3() {
        return this.R;
    }

    @Override // xs0.b2
    public boolean Y3() {
        return this.K;
    }

    @Override // xs0.b2
    public boolean c4() {
        return !TextUtils.isEmpty(((ky5) this.L.getValue()) != null ? r0.f403610m : null);
    }

    @Override // xs0.b2
    public boolean d4() {
        return true;
    }

    @Override // xs0.b2
    public void e4(Throwable th6) throws JSONException {
        d5 d5Var;
        d5 d5Var2;
        lp1.f fVar = lp1.g.f299044a;
        es0.b1 b1Var = this.f427301m;
        int i16 = 0;
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "musicStatus", Integer.valueOf(((b1Var == null || (d5Var2 = b1Var.f223353d) == null || !((Boolean) d5Var2.getValue()).booleanValue()) ? 0 : 1) ^ 1), null, false, null, null, 240, null);
        es0.b1 b1Var2 = this.f427301m;
        if (b1Var2 != null && (d5Var = b1Var2.f223354e) != null && ((Boolean) d5Var.getValue()).booleanValue()) {
            i16 = 1;
        }
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "oriMusicStatus", Integer.valueOf(i16 ^ 1), null, false, null, null, 240, null);
        if (th6 == null) {
            fVar.i("SnsTemplate", "egendcnt", 1);
        }
    }

    @Override // xs0.b2
    public void f4(Throwable th6, String musicId) throws JSONException {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        if (th6 == null) {
            lp1.f fVar = lp1.g.f299044a;
            jp1.u uVar = jp1.u.f281697e;
            fVar.j("SnsTemplate", "musiccnt", 1, uVar);
            lp1.f.o(fVar, "SnsTemplate", "editdetail", "musiccnt", 1, uVar, false, null, null, 224, null);
            v4(b4().a());
        }
    }

    @Override // xs0.b2, os0.k
    public void g1() throws JSONException {
        Object next;
        super.g1();
        String strA = b4().a();
        lp1.f fVar = lp1.g.f299044a;
        fVar.j("SnsTemplate", "egpreviewcnt", 1, jp1.u.f281697e);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "td", Integer.valueOf(this.I), null, true, "egtd", null, 144, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "maasSessionKey", ms0.a.f306465a, null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "egid", strA, null, false, null, null, 240, null);
        Iterator it = b4().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((l5) next).f65955a, strA)) {
                    break;
                }
            }
        }
        l5 l5Var = (l5) next;
        Integer numValueOf = l5Var != null ? Integer.valueOf(b4().b().indexOf(l5Var)) : null;
        lp1.f fVar2 = lp1.g.f299044a;
        lp1.f.o(fVar2, "SnsTemplate", "editdetail", "eglocation", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0), null, false, null, null, 240, null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lp1.f.o(fVar2, "SnsTemplate", "editdetail", "vediotime", Long.valueOf(((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).M3()), null, false, null, null, 240, null);
        fVar2.i("SnsPublishProcess", "Maaskey", ms0.a.f306465a);
        lp1.f.o(fVar2, "SnsTemplate", "mediadetail", "maasSessionKey", ms0.a.f306465a, null, false, null, null, 240, null);
        lp1.f.o(fVar2, "SnsTemplate", "editdetail", "musicSearchFlag", 0, null, false, null, null, 240, null);
        jp1.u uVar = jp1.u.f281697e;
        fVar2.j("SnsTemplate", "musiccnt", 0, uVar);
        lp1.f.o(fVar2, "SnsTemplate", "editdetail", "musiccnt", 0, uVar, false, null, null, 224, null);
        ms0.j jVar = ms0.j.f306493a;
        jVar.a(strA, "");
        jVar.b(strA, "");
        v4(strA);
        this.f427486J = System.currentTimeMillis();
    }

    @Override // xs0.b2
    public void g4(kk3.o0 launchType) {
        kotlin.jvm.internal.o.g(launchType, "launchType");
        kk3.o0 o0Var = kk3.o0.f290967i;
        yi3.f fVar = yi3.f.f437074a;
        if (launchType == o0Var) {
            fVar.b(getContext(), launchType);
            return;
        }
        ms0.j jVar = ms0.j.f306493a;
        ms0.j.f306494b.f56126m = 1;
        fVar.b(getContext(), launchType);
    }

    @Override // xs0.b2
    public void h4(Throwable th6, String templateId) throws JSONException {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        this.f427486J = System.currentTimeMillis();
        lp1.f fVar = lp1.g.f299044a;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "vediotime", Long.valueOf(((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).M3()), null, false, null, null, 240, null);
        v4(templateId);
    }

    @Override // xs0.b2
    public void j4() {
        ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
        if (ps0.o.f330478a.c()) {
            kotlinx.coroutines.l.d(getMainScope(), kotlinx.coroutines.p1.f293216c, null, new q2(this, null), 2, null);
        } else {
            super.j4();
        }
    }

    @Override // xs0.b2
    public void k4(ls0.b0 exportInfoHolder) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String str;
        Object next;
        d5 d5Var;
        d5 d5Var2;
        MJMusicInfo mJMusicInfo;
        String musicID;
        d5 d5Var3;
        kotlin.jvm.internal.o.g(exportInfoHolder, "exportInfoHolder");
        String str2 = exportInfoHolder.f299445a;
        String str3 = exportInfoHolder.f299446b;
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        lp1.g.f299044a.i("SnsTemplate", "installMiaojian", Integer.valueOf(kk3.c.f290903a.b(context, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF") ? 1 : 2));
        kk3.c0.f290904a.u(true, "", str2, true, false, true);
        AppCompatActivity activity = getActivity();
        Intent intent = new Intent();
        intent.putExtra("key_export_video_path", str2);
        intent.putExtra("key_export_video_cover_path", str3);
        ky5 ky5Var = new ky5();
        ky5Var.f403604d = "miaojian";
        l5 l5Var = b4().f65978r;
        String str4 = "";
        if (l5Var == null || (str = l5Var.f65955a) == null) {
            str = "";
        }
        ky5Var.f403605e = str;
        String str5 = exportInfoHolder.f299449e;
        if (str5 == null) {
            str5 = "";
        }
        ky5Var.f403609i = str5;
        String str6 = exportInfoHolder.f299450f;
        if (str6 == null) {
            str6 = "";
        }
        ky5Var.f403610m = str6;
        Iterator it = b4().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((l5) next).f65955a, b4().a())) {
                    break;
                }
            }
        }
        l5 l5Var2 = (l5) next;
        Integer numValueOf = l5Var2 != null ? Integer.valueOf(b4().b().indexOf(l5Var2)) : null;
        lp1.f fVar = lp1.g.f299044a;
        int i16 = 0;
        fVar.i("SnsPublishProcess", "egLocation", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
        String templateId = ky5Var.f403605e;
        kotlin.jvm.internal.o.f(templateId, "templateId");
        fVar.i("SnsPublishProcess", "egID", templateId);
        es0.b1 b1Var = this.f427301m;
        if ((b1Var == null || (d5Var3 = b1Var.f223353d) == null || ((Boolean) d5Var3.getValue()).booleanValue()) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "performPost has music id", null);
            es0.b1 b1Var2 = this.f427301m;
            if (b1Var2 != null && (d5Var2 = b1Var2.f223351b) != null && (mJMusicInfo = (MJMusicInfo) d5Var2.getValue()) != null && (musicID = mJMusicInfo.getMusicID()) != null) {
                str4 = musicID;
            }
            ky5Var.f403606f = str4;
            fVar.i("SnsPublishProcess", "musicID", str4);
        }
        es0.b1 b1Var3 = this.f427301m;
        if (b1Var3 != null && (d5Var = b1Var3.f223354e) != null && ((Boolean) d5Var.getValue()).booleanValue()) {
            i16 = 1;
        }
        fVar.i("SnsPublishProcess", "ifVoice", Integer.valueOf(i16 ^ 1));
        j5 j5Var = l5Var instanceof j5 ? (j5) l5Var : null;
        if (j5Var != null) {
            ky5Var.f403608h = j5Var.f65906g;
            ky5Var.f403607g = j5Var.f65907h;
        }
        intent.putExtra("key_video_template_info", ky5Var.toByteArray());
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // xs0.b2
    public void l4() {
        ys0.o.f439136a.f(3, "cache_key_sns");
    }

    @Override // xs0.b2, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lp1.f fVar = lp1.g.f299044a;
        fVar.i("SnsTemplate", "moreAction", 2);
        fVar.i("SnsPublishProcess", "ifMiaojian", 1);
        fVar.i("SnsTemplate", "goToMJAppResult", 0);
    }

    @Override // xs0.b2, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        lp1.f fVar = lp1.g.f299044a;
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        fVar.j("SnsPublishProcess", "egEditTime", Long.valueOf(mMActivity != null ? mMActivity.getActivityBrowseTimeMs() : 0L), jp1.u.f281697e);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        lp1.f.o(lp1.g.f299044a, "SnsTemplate", "editdetail", "egpreviewtime", Long.valueOf(System.currentTimeMillis() - this.f427486J), jp1.u.f281697e, false, null, null, 224, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f427486J = System.currentTimeMillis();
    }

    @Override // xs0.b2
    public void p4(List defaultTemplateList, gm6 gm6Var) throws JSONException {
        kotlin.jvm.internal.o.g(defaultTemplateList, "defaultTemplateList");
        ms0.j jVar = ms0.j.f306493a;
        ArrayList arrayList = new ArrayList(ph5.d0.q(defaultTemplateList, 10));
        Iterator it = defaultTemplateList.iterator();
        while (it.hasNext()) {
            gm6 gm6Var2 = (gm6) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", gm6Var2.f400051d);
            if (kotlin.jvm.internal.o.b(gm6Var2.f400051d, gm6Var != null ? gm6Var.f400051d : null)) {
                jSONObject.put("src", 0);
            } else {
                jSONObject.put("src", 3);
            }
            arrayList.add(jSONObject);
        }
        ms0.j.f306498f = arrayList;
    }

    @Override // xs0.b2
    public void q4(ArrayList mediaList) {
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        this.I = lp1.f.o(lp1.g.f299044a, "SnsTemplate", "mediadetail", "data", "", null, true, null, null, 208, null);
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new s2(mediaList, null), 3, null);
    }

    @Override // xs0.b2
    public void r4(String curSelectedItemId, AudioCacheInfo info) {
        List list;
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
        kotlin.jvm.internal.o.g(info, "info");
        super.r4(curSelectedItemId, info);
        ms0.j jVar = ms0.j.f306493a;
        String musicId = info.C;
        kotlin.jvm.internal.o.g(musicId, "musicId");
        List list2 = ms0.j.f306502j;
        List list3 = (List) ph5.n0.i0(list2);
        ms0.g gVar = list3 != null ? (ms0.g) ph5.n0.i0(list3) : null;
        ((ArrayList) list2).size();
        if (list3 != null) {
            list3.size();
        }
        kotlin.jvm.internal.o.b(curSelectedItemId, gVar != null ? gVar.f306482a : null);
        if (gVar == null || (list = gVar.f306486e) == null) {
            return;
        }
        list.add(musicId);
    }

    @Override // xs0.b2
    public void s4(String curSelectedItemId, AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
        kotlin.jvm.internal.o.g(info, "info");
        super.s4(curSelectedItemId, info);
        ms0.j jVar = ms0.j.f306493a;
        String musicId = info.C;
        String musicName = info.f146508t;
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(musicName, "musicName");
        List list = ms0.j.f306502j;
        List list2 = (List) ph5.n0.i0(list);
        ms0.g gVar = list2 != null ? (ms0.g) ph5.n0.i0(list2) : null;
        ((ArrayList) list).size();
        if (list2 != null) {
            list2.size();
        }
        kotlin.jvm.internal.o.b(curSelectedItemId, gVar != null ? gVar.f306482a : null);
        if (gVar != null) {
            List list3 = gVar.f306484c;
            if (list3.contains(musicId)) {
                return;
            }
            list3.add(musicId);
            gVar.f306485d.add(musicName);
        }
    }

    @Override // xs0.b2
    public void t4(String curSelectedItemId, String str) {
        kotlin.jvm.internal.o.g(curSelectedItemId, "curSelectedItemId");
        ms0.j.f306493a.b(b4().a(), str);
    }

    public final void v4(String str) {
        int iValueOf;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.TemplateControlUIC", "refreshFinalReport: ", null);
        lp1.f fVar = lp1.g.f299044a;
        fVar.i("SnsTemplate", "final_egid", str);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        l7 l7Var = ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65677d;
        MJMusicOptions currentMusicOptions = l7Var != null ? l7Var.f299793a.getCurrentMusicOptions() : null;
        if (currentMusicOptions != null) {
            String musicID = currentMusicOptions.getMusicInfo().getMusicID();
            if (musicID == null) {
                musicID = "";
            }
            fVar.i("SnsTemplate", "final_musicid", musicID);
            iValueOf = Integer.valueOf(Integer.valueOf(currentMusicOptions.getSourceType().getValue()).intValue());
        } else {
            iValueOf = 0;
        }
        fVar.i("SnsTemplate", "final_musictype", iValueOf);
    }

    @Override // xs0.b2, os0.k
    public Object y3(Continuation continuation) {
        ms0.j jVar = ms0.j.f306493a;
        ms0.j.f306494b.f56135v = ((ky5) this.L.getValue()) != null ? 2 : 1;
        Object objJ3 = b2.J3(this, continuation);
        return objJ3 == uh5.a.f373049d ? objJ3 : oh5.f0.f319900a;
    }
}
