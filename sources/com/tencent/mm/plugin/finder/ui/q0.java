package com.tencent.mm.plugin.finder.ui;

import wq4.bb2;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f121984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumUI f121985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bb2 f121986f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ii3.q0 f121987g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f121988h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String str, FinderAlbumUI finderAlbumUI, bb2 bb2Var, ii3.q0 q0Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        super(2);
        this.f121984d = str;
        this.f121985e = finderAlbumUI;
        this.f121986f = bb2Var;
        this.f121987g = q0Var;
        this.f121988h = r3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "success:" + zBooleanValue + " , filePath:" + ((String) obj2) + ", fileExist:" + up4.a.b(this.f121984d), null);
        ah0.v.V(new p0(zBooleanValue, this.f121984d, this.f121985e, this.f121986f, this.f121987g, this.f121988h));
        return oh5.f0.f319900a;
    }
}
