package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes7.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ck f121206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(ck ckVar) {
        super(1);
        this.f121206d = ckVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "do not get maas permission", null);
        ck.a(this.f121206d, true);
        return oh5.f0.f319900a;
    }
}
