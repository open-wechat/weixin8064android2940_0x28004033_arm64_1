package com.tencent.mm.plugin.finder.activity.poi.uic;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f96253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(di5.l lVar, String str) {
        super(0);
        this.f96253d = lVar;
        this.f96254e = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f96254e;
        if (str == null) {
            str = "";
        }
        this.f96253d.invoke(str);
        return oh5.f0.f319900a;
    }
}
