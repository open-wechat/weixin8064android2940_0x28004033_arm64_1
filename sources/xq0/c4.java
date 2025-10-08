package xq0;

import android.content.DialogInterface;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class c4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426261d;

    public c4(ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426261d = shootComposingPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ShootComposingPluginLayout.j0(this.f426261d);
    }
}
