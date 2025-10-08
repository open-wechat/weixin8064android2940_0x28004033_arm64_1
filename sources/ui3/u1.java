package ui3;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordPluginLayout;

/* loaded from: classes.dex */
public final class u1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordPluginLayout f373195d;

    public u1(RecordPluginLayout recordPluginLayout) {
        this.f373195d = recordPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        RecordPluginLayout recordPluginLayout = this.f373195d;
        recordPluginLayout.f146628w = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = recordPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((g70.f) jVar).getClass();
        pp4.u.g((Activity) context);
    }
}
