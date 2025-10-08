package com.tencent.mm.plugin.finder.ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import com.tencent.mm.plugin.finder.viewmodel.component.ds;
import com.tencent.mm.plugin.finder.viewmodel.component.hr;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderNotifyFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNotifyFragment extends FinderHomeTabFragment {
    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{ds.class, hr.class});
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        m2.j("FinderNotifyFragment", "index:" + this.f121580p, null);
        d05.z zVar = d05.z.f207384a;
        ((ds) zVar.b(this).a(ds.class)).f126148d = this.f121580p;
        hr hrVar = (hr) zVar.b(this).a(hr.class);
        hrVar.f126585f = this.f121580p;
        Activity context = hrVar.getContext();
        o.g(context, "context");
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        hrVar.f126584e = (((or) zVar.a((AppCompatActivity) context).a(or.class)).f127312w == 1 ? FinderFinderMsgUI.f120896t : FinderFinderMsgUI.f120895s)[this.f121580p];
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        m2.j("FinderNotifyFragment", " onCreateView", null);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        m2.j("FinderNotifyFragment", "onViewCreated", null);
        super.onViewCreated(view, bundle);
    }
}
