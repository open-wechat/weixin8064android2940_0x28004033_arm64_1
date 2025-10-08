package xm2;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f425269d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f425270e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(FinderRecordPluginLayout finderRecordPluginLayout, Bundle bundle) {
        super(1);
        this.f425269d = finderRecordPluginLayout;
        this.f425270e = bundle;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fn0.b capture = (fn0.b) obj;
        kotlin.jvm.internal.o.g(capture, "capture");
        FinderRecordPluginLayout finderRecordPluginLayout = this.f425269d;
        cn2.e0 e0Var = finderRecordPluginLayout.D;
        String path = capture.f231923a;
        cn2.t tVar = finderRecordPluginLayout.f122855p;
        boolean z16 = tVar.f25483h ? tVar.f25484i : tVar.f25485m;
        e0Var.getClass();
        kotlin.jvm.internal.o.g(path, "path");
        ArrayList arrayList = e0Var.f25445d;
        arrayList.add(path);
        e0Var.f25446e.add(Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderSubVideoFilePlugin", "current video size:" + arrayList.size() + " add path:" + path + ", " + z16, null);
        boolean z17 = finderRecordPluginLayout.f122856q.f215088g;
        ki3.r3 r3Var = finderRecordPluginLayout.f122851i;
        boolean z18 = false;
        if (z17) {
            r3Var.f290225f.setTag(R.id.e5x, Boolean.TRUE);
            yi3.h.c(yi3.h.f437076a, "KEY_SUB_VIDEO_RECORD_SUCCESS_INT", 0, 2, null);
            Bundle bundle = this.f425270e;
            if (bundle == null || !bundle.getBoolean("PARAM_1_BOOLEAN")) {
                r3Var.k(false);
                r3Var.reset();
                dn0.j jVar = finderRecordPluginLayout.f122865z;
                if (jVar != null) {
                    jVar.e();
                }
                finderRecordPluginLayout.f122857r.setVisibility(0);
                finderRecordPluginLayout.f122858s.setVisibility(0);
                tVar.setVisibility(4);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecordPluginLayout", "sub record finish", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1371L, 191L, 1L, false);
                ui3.z.p(finderRecordPluginLayout, ui3.y.f373229o, null, 2, null);
            }
        } else {
            r3Var.f290225f.setTag(R.id.e5x, Boolean.FALSE);
            fk2.w4 w4Var = fk2.w4.f230678a;
            fk2.w4.a(w4Var, 211L, 0L, 2, null);
            dn0.j jVar2 = finderRecordPluginLayout.f122865z;
            if (jVar2 != null && jVar2.f215047f) {
                fk2.w4.a(w4Var, 214L, 0L, 2, null);
            } else {
                fk2.w4.a(w4Var, 213L, 0L, 2, null);
            }
            if (tVar.f25483h ? tVar.f25484i : tVar.f25485m) {
                fk2.w4.a(w4Var, 215L, 0L, 2, null);
            }
            long j16 = capture.f231927e;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1371L, 218L, j16, false);
            if (j16 < 5000) {
                fk2.w4.a(w4Var, 220L, 0L, 2, null);
            } else if (j16 < 10000) {
                fk2.w4.a(w4Var, 221L, 0L, 2, null);
            } else if (j16 < 15000) {
                fk2.w4.a(w4Var, 222L, 0L, 2, null);
            } else if (j16 < 20000) {
                fk2.w4.a(w4Var, 223L, 0L, 2, null);
            } else if (j16 < 30000) {
                fk2.w4.a(w4Var, 224L, 0L, 2, null);
            } else if (j16 < 40000) {
                fk2.w4.a(w4Var, 225L, 0L, 2, null);
            } else if (j16 < 50000) {
                fk2.w4.a(w4Var, 226L, 0L, 2, null);
            } else {
                fk2.w4.a(w4Var, 227L, 0L, 2, null);
            }
            ui3.z.p(finderRecordPluginLayout, ui3.y.f373229o, null, 2, null);
            yi3.h hVar = yi3.h.f437076a;
            dn0.j jVar3 = finderRecordPluginLayout.f122865z;
            hVar.n("KEY_MEDIA_SOURCE_INT", Integer.valueOf(jVar3 != null && jVar3.f215047f ? 2 : 1));
            um0.p pVar = um0.p.f374274a;
            String str = capture.f231923a;
            RecordConfigProvider recordConfigProvider = finderRecordPluginLayout.B;
            pVar.a(str, recordConfigProvider != null ? recordConfigProvider.f146458g : 1, recordConfigProvider != null ? recordConfigProvider.f146457f : -1);
            String str2 = capture.f231923a;
            RecordConfigProvider recordConfigProvider2 = finderRecordPluginLayout.B;
            v63.x.g(str2, recordConfigProvider2 != null ? recordConfigProvider2.f146458g : 1, recordConfigProvider2 != null ? recordConfigProvider2.F : -1);
            StoryDoPublishStruct storyDoPublishStruct = yi3.h.f437079d;
            storyDoPublishStruct.f57954j = capture.f231927e - capture.f231926d;
            dn0.j jVar4 = finderRecordPluginLayout.f122865z;
            if (jVar4 != null && jVar4.f215047f) {
                z18 = true;
            }
            storyDoPublishStruct.f57955k = z18 ? 2L : 1L;
        }
        return oh5.f0.f319900a;
    }
}
