package com.tencent.mm.ui.halfscreen;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.MaxHeightFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l15.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/halfscreen/MMHalfScreenMaxHeightDialogFragment;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class MMHalfScreenMaxHeightDialogFragment extends MMHalfScreenDialogFragment {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMHalfScreenMaxHeightDialogFragment(Context activityContext, a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int T() {
        return -2;
    }

    public int d0() {
        return super.T();
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int getLayoutId() {
        return R.layout.e8d;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflaterOri, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflaterOri, "inflaterOri");
        View viewOnCreateView = super.onCreateView(inflaterOri, viewGroup, bundle);
        View viewS = S();
        MaxHeightFrameLayout maxHeightFrameLayout = viewS instanceof MaxHeightFrameLayout ? (MaxHeightFrameLayout) viewS : null;
        if (maxHeightFrameLayout != null) {
            maxHeightFrameLayout.setMaxHeight(d0());
        }
        return viewOnCreateView;
    }
}
