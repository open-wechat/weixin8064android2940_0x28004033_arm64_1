package cl3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.plugin.repairer.ui.RepairerXLogUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXLogUI f24807d;

    public e6(RepairerXLogUI repairerXLogUI) {
        this.f24807d = repairerXLogUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent((Context) this.f24807d, (Class<?>) RepairerFileListUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "XLog");
        intent.putExtra("dirPath", vj0.b.h0());
        RepairerXLogUI repairerXLogUI = this.f24807d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerXLogUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerXLogUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerXLogUI, "com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerXLogUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
