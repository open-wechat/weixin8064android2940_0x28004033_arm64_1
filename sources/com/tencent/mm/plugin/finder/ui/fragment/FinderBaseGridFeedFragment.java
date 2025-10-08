package com.tencent.mm.plugin.finder.ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.ui.MMActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.ia;
import tl2.f;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/feed/j1;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tencent/mm/plugin/finder/feed/t0;", "P", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderBaseGridFeedFragment<V extends j1, P extends t0> extends FinderHomeTabFragment {

    /* renamed from: t */
    public final g f121569t = h.a(new f(this));

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return null;
    }

    public final MMActivity d0() {
        return (MMActivity) ((n) this.f121569t).getValue();
    }

    public abstract t0 e0();

    public abstract j1 f0();

    public void h0() {
    }

    public abstract void j0(View view);

    public void k0(int i16) {
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            d0().setMMSubTitle(d0().getResources().getString(R.string.f7m));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public boolean onBackPressed() {
        e0().getClass();
        return false;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0().onDetach();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        e0().r();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        e0().s();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        j0(view);
        e0().n(f0());
        h0();
    }
}
