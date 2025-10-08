package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public di5.a f123898h;

    /* renamed from: i, reason: collision with root package name */
    public View f123899i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111735g.f389042c.b().setGravity(80);
        this.f111735g.f389042c.b().setWindowAnimations(R.style.f49604dp);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dme;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.f40426bz2);
        viewFindViewById.setOnClickListener(new b(this));
        this.f123899i = viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return false;
    }
}
