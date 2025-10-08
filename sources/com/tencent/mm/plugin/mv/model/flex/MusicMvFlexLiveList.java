package com.tencent.mm.plugin.mv.model.flex;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import pb3.n0;
import qb3.f;
import ya3.c;
import ya3.d;
import ya3.e;
import zk5.k0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012$\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/mv/model/flex/MusicMvFlexLiveList;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lya3/c;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lpb3/n0;Landroidx/lifecycle/y;)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MusicMvFlexLiveList extends MvvmList<c> {
    public final k0 A;
    public final j B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvFlexLiveList(f dataSource, n0 config, y lifecycleOwner) {
        super(dataSource, config, lifecycleOwner, null, null, 24, null);
        o.g(dataSource, "dataSource");
        o.g(config, "config");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.f143245u.observe(this, new d(this));
        k0 k0Var = new k0();
        this.A = k0Var;
        this.B = new r(k0Var);
    }

    public final void C() {
        x(e.f433464d);
    }
}
