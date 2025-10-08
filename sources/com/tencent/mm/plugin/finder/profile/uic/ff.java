package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class ff extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rf f116773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(rf rfVar) {
        super(0);
        this.f116773d = rfVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f116773d.getActivity().getIntent().getLongExtra("finder_from_feed_id", 0L));
    }
}
