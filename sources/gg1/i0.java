package gg1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246842d;

    public i0(BackupMigratePCUI backupMigratePCUI) {
        this.f246842d = backupMigratePCUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$updateUIState$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246842d;
        backupMigratePCUI.getClass();
        m2.j("MicroMsg.BackupPcUI", "jumpToNetworkDisconnectDoc.", null);
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, backupMigratePCUI.getString(R.string.aao));
        intent.putExtra("rawUrl", backupMigratePCUI.getString(R.string.aan, k2.d()));
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(backupMigratePCUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$updateUIState$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
