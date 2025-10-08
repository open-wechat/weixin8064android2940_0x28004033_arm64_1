package ek2;

import android.util.Size;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import md2.j4;
import oh5.f0;

/* loaded from: classes3.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f221946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f221947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f221948f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k1 f221949g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f221950h;

    public z(a0 a0Var, ViewGroup viewGroup, Size size, k1 k1Var, boolean z16) {
        this.f221946d = a0Var;
        this.f221947e = viewGroup;
        this.f221948f = size;
        this.f221949g = k1Var;
        this.f221950h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        a0 a0Var = this.f221946d;
        a0Var.getClass();
        k1 k1Var = k1.CONTAIN;
        ViewGroup viewGroup = this.f221947e;
        Size size = this.f221948f;
        oh5.l lVarF = this.f221949g == k1Var ? j4.f304079a.f(ImageView.ScaleType.FIT_CENTER.ordinal(), viewGroup.getWidth(), viewGroup.getHeight(), size.getWidth(), size.getHeight()) : j4.f304079a.f(ImageView.ScaleType.CENTER_CROP.ordinal(), viewGroup.getWidth(), viewGroup.getHeight(), size.getWidth(), size.getHeight());
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = a0Var.f221889a;
        if (lVarF != null) {
            finderLiveThumbPlayerProxy.N(((Number) lVarF.f319907d).intValue(), ((Number) lVarF.f319908e).intValue());
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            finderLiveThumbPlayerProxy.N(viewGroup.getWidth(), viewGroup.getHeight());
        }
        StringBuilder sb6 = new StringBuilder("resetViewSize:container:");
        sb6.append(viewGroup.hashCode());
        sb6.append(" mediaSize width = ");
        sb6.append(size.getWidth());
        sb6.append(", height = ");
        sb6.append(size.getHeight());
        sb6.append(", container width = ");
        sb6.append(viewGroup.getWidth());
        sb6.append(", height = ");
        sb6.append(viewGroup.getHeight());
        sb6.append(", params width = ");
        sb6.append(lVarF != null ? (Integer) lVarF.f319907d : null);
        sb6.append(", height = ");
        sb6.append(lVarF != null ? (Integer) lVarF.f319908e : null);
        m2.j("FinderLiveReplayerWidget", sb6.toString(), null);
        a0Var.f221889a.setVideoViewFocused(true);
        a0Var.f221889a.setMute(false);
        a0Var.f221889a.setAlpha(1.0f);
        a0Var.f221889a.setVisibility(0);
        if (this.f221950h) {
            a0Var.f221889a.play();
        }
    }
}
