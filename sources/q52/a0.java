package q52;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes2.dex */
public final class a0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f333188d;

    public a0(Context context) {
        this.f333188d = context;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.j("FinderOpenRedPacketEditPageHelper", "[showLoading] onCancel", null);
        FinderVideoViewForTopic finderVideoViewForTopic = b0.f333192b;
        if (finderVideoViewForTopic != null) {
            finderVideoViewForTopic.stop();
        }
        m2.j("FinderOpenRedPacketEditPageHelper", "[onFailed]", null);
        FinderVideoViewForTopic finderVideoViewForTopic2 = b0.f333192b;
        if (finderVideoViewForTopic2 != null) {
            finderVideoViewForTopic2.stop();
        }
        b0.f333192b = null;
        r3 r3Var = b0.f333193c;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        b0.f333193c = null;
    }
}
