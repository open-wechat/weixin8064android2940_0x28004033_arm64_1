package com.tencent.mm.plugin.finder.member.ui;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import ff2.b;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;
import wq4.n94;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberAreaTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderMemberAreaTabFragment extends FinderHomeTabFragment {

    /* renamed from: u, reason: collision with root package name */
    public int f114461u;

    /* renamed from: w, reason: collision with root package name */
    public int f114463w;

    /* renamed from: y, reason: collision with root package name */
    public n94 f114465y;

    /* renamed from: t, reason: collision with root package name */
    public String f114460t = "";

    /* renamed from: v, reason: collision with root package name */
    public String f114462v = "";

    /* renamed from: x, reason: collision with root package name */
    public final String f114464x = "";

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{jz.class, b.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    public int W() {
        return 204;
    }

    public final void d0(String str) {
        o.g(str, "<set-?>");
        this.f114460t = str;
    }
}
