package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class o2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsView f110178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f110179b;

    public o2(FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView, Context context) {
        this.f110178a = finderLiveCameraOptBeautyPowerfulDetailsView;
        this.f110179b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        di5.a onRequestReset = this.f110178a.getOnRequestReset();
        if (onRequestReset != null) {
            onRequestReset.invoke();
        }
        Context context = this.f110179b;
        tw4.e1.T(context, context.getString(R.string.f47546du1), 0);
    }
}
