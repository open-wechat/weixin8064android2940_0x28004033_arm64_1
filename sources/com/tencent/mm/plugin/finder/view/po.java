package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class po extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f124812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po(to toVar) {
        super(1);
        this.f124812d = toVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(this.f124812d.f125099d.size() - 1 == ((Number) obj).intValue());
    }
}
