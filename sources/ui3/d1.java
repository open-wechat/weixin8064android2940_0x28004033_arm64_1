package ui3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout;

/* loaded from: classes6.dex */
public final class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordCheckAudioPermissionPluginLayout f373102d;

    public d1(RecordCheckAudioPermissionPluginLayout recordCheckAudioPermissionPluginLayout) {
        this.f373102d = recordCheckAudioPermissionPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f373102d.A(false);
    }
}
