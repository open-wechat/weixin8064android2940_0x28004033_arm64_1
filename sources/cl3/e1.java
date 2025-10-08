package cl3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.plugin.repairer.ui.RepairerFolderUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFolderUI f24801d;

    public e1(RepairerFolderUI repairerFolderUI) {
        this.f24801d = repairerFolderUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerFolderUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = com.tencent.mm.storage.z2.f184811a + "crash/";
        Intent intent = new Intent((Context) this.f24801d, (Class<?>) RepairerFileListUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Crash");
        intent.putExtra("dirPath", str);
        RepairerFolderUI repairerFolderUI = this.f24801d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerFolderUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerFolderUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerFolderUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerFolderUI, "com/tencent/mm/plugin/repairer/ui/RepairerFolderUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerFolderUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
