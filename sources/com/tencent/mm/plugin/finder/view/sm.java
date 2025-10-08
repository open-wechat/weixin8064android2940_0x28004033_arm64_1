package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class sm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm f125023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm(wm wmVar) {
        super(1);
        this.f125023d = wmVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f125023d.f125282g.size() - 1 == ((Number) obj).intValue());
    }
}
