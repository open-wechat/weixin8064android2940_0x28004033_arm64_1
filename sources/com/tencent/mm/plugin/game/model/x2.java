package com.tencent.mm.plugin.game.model;

import java.util.List;

/* loaded from: classes6.dex */
public class x2 implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f132084a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f132085b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f132086c;

    public x2(String str, List list, y2 y2Var) {
        this.f132084a = str;
        this.f132085b = list;
        this.f132086c = y2Var;
    }

    @Override // xu0.d
    public void a(boolean z16, Object... objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "nav icon download %b! thumburl:%s", Boolean.valueOf(z16), this.f132084a);
        z2.K(this.f132085b, this.f132086c);
    }
}
