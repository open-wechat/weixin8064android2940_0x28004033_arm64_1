package bh3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;

/* loaded from: classes6.dex */
public class r implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f16098a;

    public r(s sVar) {
        this.f16098a = sVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        s sVar = this.f16098a;
        if (i16 == 0) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = sVar.f16103d.getContext();
            ((g70.f) jVar).getClass();
            boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), sVar.f16103d.getContext());
            if (zA) {
                ComposeUI composeUI = sVar.f16103d;
                List list = ComposeUI.f145617p1;
                composeUI.S6();
                return;
            }
            return;
        }
        if (i16 == 1) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            ComposeUI composeUI2 = sVar.f16103d;
            ((i70.e) oVar).getClass();
            g7.g(composeUI2, 4, null);
            return;
        }
        if (i16 != 2) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("INTENT_MAX_SELECT_COUNT", 1);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.STORAGE, new q(this, intent))) {
            return;
        }
        oq4.l.v(sVar.f16103d.getContext(), "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", intent, 6);
    }
}
