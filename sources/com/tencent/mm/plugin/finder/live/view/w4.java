package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class w4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f110346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f110347b;

    public w4(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView, Context context) {
        this.f110346a = finderLiveCameraOptMakeupSubDetailsView;
        this.f110347b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        di5.a onRequestReset = this.f110346a.getOnRequestReset();
        if (onRequestReset != null) {
            onRequestReset.invoke();
        }
        Context context = this.f110347b;
        tw4.e1.T(context, context.getString(R.string.f47546du1), 0);
    }
}
