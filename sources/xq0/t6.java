package xq0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes.dex */
public final class t6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426742d;

    public t6(ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426742d = shootComposingPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426742d;
        shootComposingPluginLayout.f65463q1 = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = shootComposingPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((g70.f) jVar).getClass();
        pp4.u.g((Activity) context);
    }
}
