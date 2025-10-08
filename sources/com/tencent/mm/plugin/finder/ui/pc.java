package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class pc {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f121919a;

    /* renamed from: b, reason: collision with root package name */
    public qp2.f f121920b;

    /* renamed from: c, reason: collision with root package name */
    public final sf2.w5 f121921c;

    public pc(MMActivity context, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        this.f121919a = context;
        this.f121921c = new sf2.w5(username);
    }

    public static final boolean a(pc pcVar, boolean z16) {
        pcVar.getClass();
        boolean zL = rg0.j1.u().l();
        MMActivity mMActivity = pcVar.f121919a;
        if (!zL) {
            tw4.u7.k(mMActivity, null);
            return false;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(mMActivity, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectCoverHelper", "checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), mMActivity);
        if (!zA) {
            return false;
        }
        if (z16) {
            mc mcVar = new mc(pcVar);
            String strA = aw0.a3.a(tf1.a.a());
            kotlin.jvm.internal.o.f(strA, "genFileName(...)");
            p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
            v55.w wVar = v55.w.f378991s;
            Boolean bool = Boolean.TRUE;
            String strCb = ((y40.b) t0Var).cb(null, wVar, strA, true);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, strA, true);
            ((q90.n4) ((r90.i4) bv4.n0.c(r90.i4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getCoverVideoParam", "com.tencent.mm.feature.sns.SnsCoverConfigService");
            jw3.a aVar = jw3.a.f284448a;
            VideoTransPara videoTransParaA = aVar.a();
            SnsMethodCalculate.markEndTimeMs("getCoverVideoParam", "com.tencent.mm.feature.sns.SnsCoverConfigService");
            ((q90.n4) ((r90.i4) bv4.n0.c(r90.i4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getCoverVideoParam", "com.tencent.mm.feature.sns.SnsCoverConfigService");
            VideoTransPara videoTransParaA2 = aVar.a();
            SnsMethodCalculate.markEndTimeMs("getCoverVideoParam", "com.tencent.mm.feature.sns.SnsCoverConfigService");
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(strCb, strLb, videoTransParaA, videoTransParaA2.f66757h * 1000, 11);
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            HashMap map = (HashMap) uICustomParam.f61692h;
            map.put("plugin_filter", bool);
            map.put("plugin_poi", bool);
            map.put("plugin_tip", bool);
            map.put("plugin_menu", bool);
            recordConfigProviderF.f146463o = uICustomParam;
            Boolean bool2 = Boolean.FALSE;
            recordConfigProviderF.f146470v = bool2;
            recordConfigProviderF.f146468t = bool2;
            recordConfigProviderF.K = false;
            recordConfigProviderF.L = false;
            recordConfigProviderF.N = true;
            recordConfigProviderF.f146466r = bool;
            recordConfigProviderF.f146465q = 4;
            recordConfigProviderF.a(1, "com.tencent.mm.plugin.recordvideo.plugin.parent.DirectSendPhotoPluginLayout");
            recordConfigProviderF.a(0, "com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout");
            gi3.e.f247261c.f247262a = mcVar;
            gi3.i.f247264a.c(pcVar.f121919a, 2000, R.anim.f34723e0, R.anim.f34724e1, recordConfigProviderF);
        } else {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strA2 = py2.a.a();
            String str = "finderProfileCover." + System.currentTimeMillis() + ResourcesUtils.JPG;
            ((i70.e) oVar).getClass();
            if (!com.tencent.mm.pluginsdk.ui.tools.g7.k(mMActivity, strA2, str, 2003)) {
                co.a.makeText(mMActivity, pcVar.b(R.string.igw), 1).show();
            }
        }
        return true;
    }

    public final String b(int i16) throws Resources.NotFoundException {
        String string = this.f121919a.getResources().getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void c(String filePath) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(filePath) || !com.tencent.mm.vfs.w6.k(filePath)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.SelectCoverHelper", "no img select", null);
            return;
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        String resultFileName = "finder_profile_cover_" + System.currentTimeMillis() + ".tmp";
        j0Var.getClass();
        MMActivity context = this.f121919a;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(resultFileName, "resultFileName");
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        Intent intent = new Intent();
        intent.setClass(context, FinderCropAvatarUI.class);
        intent.putExtra("key_crop_style", 2);
        intent.putExtra("key_crop_source", 3);
        intent.putExtra("key_source_img_path", filePath);
        intent.putExtra("key_result_file_name", resultFileName);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(2002);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterCropProfileBgUI", "(Landroid/app/Activity;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void d() {
        qp2.f fVar = this.f121920b;
        if (fVar != null) {
            fVar.b();
        }
        qp2.c cVar = qp2.f.f338740d;
        MMActivity mMActivity = this.f121919a;
        qp2.f fVarA = qp2.c.a(cVar, mMActivity, mMActivity.getString(R.string.f46576zq), 300L, null, 8, null);
        this.f121920b = fVarA;
        fVarA.a();
    }
}
