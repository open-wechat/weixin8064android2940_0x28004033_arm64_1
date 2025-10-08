package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderAtSearchHalfScreenDialogFragment;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroidx/lifecycle/x;", "Landroid/content/Context;", "context", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderAtSearchHalfScreenDialogFragment extends MMHalfScreenDialogFragment {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAtSearchHalfScreenDialogFragment(Context context, l15.a halfScreenParam) {
        super(context, halfScreenParam);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(halfScreenParam, "halfScreenParam");
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public int T() {
        return (int) (Y() * 0.75d);
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public float V() {
        return 0.5f;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflaterOri, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        Resources resources;
        kotlin.jvm.internal.o.g(inflaterOri, "inflaterOri");
        View viewOnCreateView = super.onCreateView(inflaterOri, viewGroup, bundle);
        View viewFindViewById = viewOnCreateView.findViewById(R.id.gwe);
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            int color = resources.getColor(R.color.a9e);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(color);
            }
        }
        return viewOnCreateView;
    }
}
