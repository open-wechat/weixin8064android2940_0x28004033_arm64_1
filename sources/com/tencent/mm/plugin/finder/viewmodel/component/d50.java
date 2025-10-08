package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes.dex */
public final class d50 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f126066d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d50(di5.l lVar) {
        super(1);
        this.f126066d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        di5.l lVar = this.f126066d;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(fFloatValue));
        }
        return oh5.f0.f319900a;
    }
}
