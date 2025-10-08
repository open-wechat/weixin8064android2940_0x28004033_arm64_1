package com.tencent.mm.plugin.finder.activity.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.activity.uic.u1;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.r4;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderActivityFragment extends FinderHomeTabFragment {

    /* renamed from: t */
    public int f96044t;

    /* renamed from: u */
    public long f96045u;

    /* renamed from: v */
    public String f96046v = "";

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, u1.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 59;
    }

    public FinderTabUIC d0(FragmentActivity activity) {
        o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(FinderActivityTabUIC.class);
        o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        r4 r4Var;
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Iterator it = d0(activity).M3().iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                if (o.b((FinderHomeTabFragment) next, this)) {
                    break;
                }
                i16 = i17;
            }
            m2.j("MicroMsg.UIComponentFragment", "index : " + i16, null);
            if (i16 == 0 && (r4Var = ((jz) d05.z.f207384a.b(this).a(jz.class)).f126822J) != null) {
                r4Var.f230523p = true;
            }
        }
        return viewOnCreateView;
    }
}
