package u04;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.kc;
import rg0.j1;

/* loaded from: classes4.dex */
public final class m0 extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicGoAlbumPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicGoAlbumPc");
        return "SnsPublish.PicGoAlbumPc";
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("goAlbumUI", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicGoAlbumPc");
        int iF = 9 - m().v().f();
        if (iF <= 0) {
            m2.e("MicroMsg.PicWidget", "has select the max image count", null);
            SnsMethodCalculate.markEndTimeMs("goAlbumUI", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicGoAlbumPc");
            return;
        }
        String string = c().getSharedPreferences(a3.e(), 0).getString("gallery", "1");
        String str = string != null ? string : "1";
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 2, pw3.x0.l(), Long.valueOf(kc.c()));
        if (wk5.i0.n(str, "0", true)) {
            g7.c(c(), 2, 1, 0, 1, false, null);
        } else if (iF < 9) {
            Intent intent = new Intent();
            intent.putExtra("key_can_select_video_and_pic", true);
            intent.putExtra("Gallery_LivePhoto_Need_Query", fz3.e.f234392a.a());
            g7.c(c(), 9, iF, 4, 1, SnsTimeLineUI.x7(), intent);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
            intent2.putExtra("key_can_select_video_and_pic", !(j1.u().d().r(y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false)));
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            if (ps0.o.f330478a.h()) {
                intent2.putExtra("key_sns_publish_template", true);
                iF = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iF, null);
            }
            intent2.putExtra("key_can_select_video_and_pic", false);
            intent2.putExtra("Gallery_LivePhoto_Need_Query", fz3.e.f234392a.a());
            g7.c(c(), 9, iF, 4, 3, SnsTimeLineUI.x7(), intent2);
        }
        n().q(2);
        SnsMethodCalculate.markEndTimeMs("goAlbumUI", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicGoAlbumPc");
    }
}
