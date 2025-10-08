package com.tencent.mm.plugin.finder.member.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.plugin.finder.viewmodel.component.z7;
import hf2.a0;
import hf2.g;
import hf2.x;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import p55.d;
import ph5.z;
import pp2.n7;
import r52.b;
import wq4.jn0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberAreaUI;", "Lcom/tencent/mm/plugin/finder/activity/base/ui/BaseProfileUI;", "Lwq4/jn0;", "Lr52/b;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class FinderMemberAreaUI extends BaseProfileUI<jn0> implements b {
    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.b
    public int H2() {
        return R.layout.b2l;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 204;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{ff2.b.class, g.class, x.class, a0.class, d05.a0.a(i0.a(n7.class)), y7.class, z7.class});
    }
}
