package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class bz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ gz f100564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz(gz gzVar) {
        super(0);
        this.f100564d = gzVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f100564d.f100992d.getIntent().getIntExtra("FROM_SCENE_KEY", 2) == 6);
    }
}
