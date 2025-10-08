package ui3;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout;

/* loaded from: classes.dex */
public final class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordCheckAudioPermissionPluginLayout f373097d;

    public c1(RecordCheckAudioPermissionPluginLayout recordCheckAudioPermissionPluginLayout) {
        this.f373097d = recordCheckAudioPermissionPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        RecordCheckAudioPermissionPluginLayout recordCheckAudioPermissionPluginLayout = this.f373097d;
        recordCheckAudioPermissionPluginLayout.setCheckAudioPermission(true);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = recordCheckAudioPermissionPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((g70.f) jVar).getClass();
        pp4.u.g((Activity) context);
    }
}
