package com.tencent.mm.plugin.finder.presenter.contract;

import c75.c;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderHistoryDateItem;", "Lsf2/j5;", "Lc75/c;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHistoryDateItem implements j5, c {

    /* renamed from: d, reason: collision with root package name */
    public String f115725d = "";

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -21;
    }
}
