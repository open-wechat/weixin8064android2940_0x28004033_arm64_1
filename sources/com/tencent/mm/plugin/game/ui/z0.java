package com.tencent.mm.plugin.game.ui;

import java.util.List;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f133439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(di5.l lVar, List list) {
        super(1);
        this.f133439d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f133439d.get(((Number) obj).intValue());
        return null;
    }
}
