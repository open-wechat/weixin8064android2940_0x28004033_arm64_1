package com.tencent.mm.plugin.finder.uniComments;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f122537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f122538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f122539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f122540g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f122541h;

    public n0(View view, o0 o0Var, boolean z16, boolean z17, RecyclerView recyclerView) {
        this.f122537d = view;
        this.f122538e = o0Var;
        this.f122539f = z16;
        this.f122540g = z17;
        this.f122541h = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int[] iArr = new int[2];
        View view = this.f122537d;
        view.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        int[] iArr2 = new int[2];
        a2 a2Var = this.f122538e.f122554o;
        FrameLayout frameLayoutG = a2Var != null ? a2Var.g() : null;
        kotlin.jvm.internal.o.d(frameLayoutG);
        frameLayoutG.getLocationOnScreen(iArr2);
        int i17 = iArr2[1];
        if (this.f122539f) {
            dimensionPixelSize = -(this.f122540g ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36462bl) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        } else {
            dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36462bl);
        }
        int i18 = i17 - i16;
        int height = (view.getHeight() + i18) - dimensionPixelSize;
        if (height > 0) {
            height = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36544dp) + (i18 - dimensionPixelSize);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "transToDiscoverComment: targetY:" + height + " headerLayoutBottomY:" + i17 + " viewTopY:" + i16 + " view.height:" + view.getHeight() + " margin:" + dimensionPixelSize + ' ', null);
        if (height < 0) {
            this.f122541h.smoothScrollBy(0, -height);
        }
    }
}
