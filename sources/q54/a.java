package q54;

import android.content.Context;
import android.content.Intent;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.textstatus.ui.TextStatusLikeListActivity;
import com.tencent.mm.repairer.config.textstatus.flutter.RepairerConfigTextStatusMessageUseFlutter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ja0.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import qy1.d;
import r44.f0;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f333369a = new a();

    public final void a(Context context, int i16, boolean z16) {
        o.g(context, "context");
        if (z16 && f0.f341985a.k().a() == 0) {
            return;
        }
        boolean z17 = d.g().c(new RepairerConfigTextStatusMessageUseFlutter()) == 1;
        m2.j("MicroMsg.FLTStatusEntranceConfig", "isMessagePageUseFlutter config: " + z17, null);
        if (z17) {
            Map mapK = c1.k(new l("is_unread_mode", Boolean.valueOf(z16)));
            m mVarC = n0.c(c0.class);
            o.f(mVarC, "getService(...)");
            c0.gb((c0) mVarC, context, "MessagePage", mapK, null, null, 24, null);
            if (z16) {
                f0.f341985a.v();
                return;
            }
            return;
        }
        if (z16) {
            int i17 = TextStatusLikeListActivity.f163703g;
            Intent intent = new Intent(context, (Class<?>) TextStatusLikeListActivity.class);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
            intent.putExtra("reportEnterScene", i16);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListActivity$Companion", "startForUnRead", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListActivity$Companion", "startForUnRead", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        int i18 = TextStatusLikeListActivity.f163703g;
        Intent intent2 = new Intent(context, (Class<?>) TextStatusLikeListActivity.class);
        intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        intent2.putExtra("reportEnterScene", i16);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListActivity$Companion", "startForSelfAllHistory", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListActivity$Companion", "startForSelfAllHistory", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
