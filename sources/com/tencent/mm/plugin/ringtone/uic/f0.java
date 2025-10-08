package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f149071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(v0 v0Var) {
        super(0);
        this.f149071d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f149071d.findViewById(R.id.dip);
    }
}
