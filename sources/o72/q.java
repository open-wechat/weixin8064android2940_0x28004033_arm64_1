package o72;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import s65.a1;

/* loaded from: classes.dex */
public final class q extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f317100m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f317101n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f317102o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f317103p;

    /* renamed from: q, reason: collision with root package name */
    public r3 f317104q;

    /* renamed from: r, reason: collision with root package name */
    public q2 f317105r;

    /* renamed from: s, reason: collision with root package name */
    public q2 f317106s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        Context context;
        m2.j("FinderLiveScreenShotShareEntranceController", "#showOrDismissLoading show=" + z16, null);
        if (!z16) {
            r3 r3Var = this.f317104q;
            if (r3Var != null) {
                r3Var.dismiss();
                return;
            }
            return;
        }
        r3 r3Var2 = this.f317104q;
        if (r3Var2 == null) {
            RelativeLayout relativeLayout = this.f317100m;
            if (relativeLayout == null || (context = relativeLayout.getContext()) == null) {
                return;
            }
            this.f317104q = r3.g(context, context.getString(R.string.f9y), true, 2, onCancelListener);
            return;
        }
        if ((r3Var2 == null || r3Var2.isShowing()) ? false : true) {
            r3 r3Var3 = this.f317104q;
            if (r3Var3 != null) {
                r3Var3.setOnCancelListener(onCancelListener);
            }
            r3 r3Var4 = this.f317104q;
            if (r3Var4 != null) {
                r3Var4.show();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.fks, R.id.fkr);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new k(this));
        }
        if (relativeLayout != null) {
            a1.h(relativeLayout, new l());
        }
        this.f317100m = relativeLayout;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f317101n = null;
        this.f317102o = null;
        q2 q2Var = this.f317105r;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        RelativeLayout relativeLayout = this.f317100m;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        this.f317100m = null;
        r3 r3Var = this.f317104q;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f317104q = null;
    }
}
