package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public final class wd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f78863d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(String str) {
        super(1);
        this.f78863d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String line = (String) obj;
        kotlin.jvm.internal.o.g(line, "line");
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandLog", this.f78863d + ' ' + line, null);
        return oh5.f0.f319900a;
    }
}
