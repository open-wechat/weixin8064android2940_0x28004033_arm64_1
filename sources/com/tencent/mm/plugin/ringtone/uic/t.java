package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f149154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f149155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, int i16) {
        super(2);
        this.f149154d = vVar;
        this.f149155e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        WxRecyclerAdapter wxRecyclerAdapter = this.f149154d.f149170i;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemChanged(this.f149155e, Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
