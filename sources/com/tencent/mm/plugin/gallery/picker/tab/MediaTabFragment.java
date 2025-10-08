package com.tencent.mm.plugin.gallery.picker.tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.b;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import is4.a;
import j45.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/tab/MediaTabFragment;", "Lcom/tencent/mm/ui/vas/VASCommonFragment;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MediaTabFragment extends VASCommonFragment {
    public boolean R;
    public boolean S;

    @Override // com.tencent.mm.ui.vas.VASCommonFragment
    public void j0() {
        VASActivity vASActivity = this.f197740p;
        b mActionBar = vASActivity != null ? vASActivity.getMActionBar() : null;
        e eVar = mActionBar instanceof e ? (e) mActionBar : null;
        ViewGroup viewGroup = eVar != null ? eVar.f276809b : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.vas.VASCommonFragment, com.tencent.mm.ui.vas.fragment.VASBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        m2.j(this.f197739o, "[" + hashCode() + "]onCreateView fixStatusBar:" + this.R, null);
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView == null) {
            return viewOnCreateView;
        }
        FrameLayout frameLayout = new FrameLayout(viewOnCreateView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (this.R) {
            layoutParams.topMargin = nk.h(getContext());
        }
        if (this.S) {
            layoutParams.bottomMargin = a.f(getContext(), R.dimen.aa6);
        }
        frameLayout.addView(viewOnCreateView, layoutParams);
        return frameLayout;
    }
}
