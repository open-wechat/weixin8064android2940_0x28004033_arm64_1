package ui3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes13.dex */
public final class v1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373198d;

    public v1(RecordPluginLayout recordPluginLayout) {
        this.f373198d = recordPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = RecordPluginLayout.f146615x;
        this.f373198d.y(false);
    }
}
