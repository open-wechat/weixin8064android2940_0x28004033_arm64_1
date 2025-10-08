package jg1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f279808d;

    public n(q qVar) {
        this.f279808d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupui/RoamLiteBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f279808d;
        long j16 = qVar.f279818p;
        m2.j(qVar.f279815m, "[onRefreshWholeUi] open task detail ui from banner. pkgId=" + j16, null);
        if (j16 < 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/backupui/RoamLiteBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent(view.getContext(), (Class<?>) RoamLiteTaskDetailUI.class);
        if (!(view.getContext() instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("packageId", j16);
        Context context = view.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupui/RoamLiteBanner$onInitializeView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/backupui/RoamLiteBanner$onInitializeView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupui/RoamLiteBanner$onInitializeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
