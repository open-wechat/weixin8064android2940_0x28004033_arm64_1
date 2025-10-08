package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class dm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f124065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm(em emVar) {
        super(1);
        this.f124065d = emVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f124065d.f124503c.size() - 1 == ((Number) obj).intValue());
    }
}
