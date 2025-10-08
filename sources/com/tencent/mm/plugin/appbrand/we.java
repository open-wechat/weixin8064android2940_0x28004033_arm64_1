package com.tencent.mm.plugin.appbrand;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public enum we {
    SnapshotWebView,
    AppBrandPageContainer,
    PipContainer,
    LegacyDialogContainer,
    UpperDialogContainer,
    GlobalNativeWidgetContainerView,
    RemoteDebugFloatView,
    AuthorizeDialogContainer,
    LoadingSplash,
    DirectGameCoverViewContainer;

    public void a(AppBrandRuntime appBrandRuntime, View view) {
        Integer num = (Integer) view.getTag(R.id.a09);
        if (num != null && ordinal() != num.intValue()) {
            throw new IllegalStateException("Child has already been added with index " + num);
        }
        view.setTag(R.id.a09, Integer.valueOf(ordinal()));
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime.f70478r;
        int i16 = 0;
        if (qVar.getChildCount() != 0) {
            int childCount = qVar.getChildCount() - 1;
            while (true) {
                if (i16 <= childCount) {
                    int i17 = (i16 + childCount) >>> 1;
                    int iIntValue = ((Integer) qVar.getChildAt(i17).getTag(R.id.a09)).intValue();
                    if (iIntValue >= ordinal()) {
                        if (iIntValue <= ordinal()) {
                            i16 = i17;
                            break;
                        }
                        childCount = i17 - 1;
                    } else {
                        i16 = i17 + 1;
                    }
                } else {
                    i16 = ~i16;
                    if (i16 < 0) {
                        i16 = ~i16;
                    }
                }
            }
        }
        if (view.getParent() == qVar && i16 >= qVar.getChildCount() - 1) {
            qVar.bringChildToFront(view);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        qVar.addView(view, i16);
    }
}
