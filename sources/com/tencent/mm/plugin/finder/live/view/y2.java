package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class y2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f110404b;

    public y2(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, Context context) {
        this.f110403a = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f110404b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        di5.a onRequestReset = this.f110403a.getOnRequestReset();
        if (onRequestReset != null) {
            onRequestReset.invoke();
        }
        Context context = this.f110404b;
        tw4.e1.T(context, context.getString(R.string.f47546du1), 0);
    }
}
