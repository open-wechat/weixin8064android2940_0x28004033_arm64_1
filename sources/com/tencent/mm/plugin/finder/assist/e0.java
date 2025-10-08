package com.tencent.mm.plugin.finder.assist;

import android.R;
import com.tencent.mm.ui.widget.listview.PullDownListView;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bo2.q f96638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(bo2.q qVar) {
        super(0);
        this.f96638d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        bo2.q qVar = this.f96638d;
        PullDownListView pullDownListView = qVar != null ? (PullDownListView) qVar.findViewById(R.id.list) : null;
        return Boolean.valueOf(pullDownListView == null || !pullDownListView.canScrollVertically(-1));
    }
}
