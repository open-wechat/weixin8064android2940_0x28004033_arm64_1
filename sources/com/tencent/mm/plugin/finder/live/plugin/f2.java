package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f106588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(List list, ViewGroup viewGroup) {
        super(0);
        this.f106588d = list;
        this.f106589e = viewGroup;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        a72.c cVar = a72.c.f1474a;
        ViewGroup infoCardContainer = this.f106589e;
        kotlin.jvm.internal.o.f(infoCardContainer, "$infoCardContainer");
        cVar.b(this.f106588d, infoCardContainer, true, null);
        return oh5.f0.f319900a;
    }
}
