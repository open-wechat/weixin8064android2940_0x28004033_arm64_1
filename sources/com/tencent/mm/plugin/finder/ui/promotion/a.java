package com.tencent.mm.plugin.finder.ui.promotion;

import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bo2.q f121931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(bo2.q qVar) {
        super(0);
        this.f121931d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        bo2.q qVar = this.f121931d;
        NestedScrollView nestedScrollView = qVar != null ? (NestedScrollView) qVar.findViewById(R.id.ssc) : null;
        return Boolean.valueOf(nestedScrollView == null || !nestedScrollView.canScrollVertically(-1));
    }
}
