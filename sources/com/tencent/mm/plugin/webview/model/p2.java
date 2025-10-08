package com.tencent.mm.plugin.webview.model;

import java.util.ArrayList;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class p2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f172990a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f172991b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ vi5 f172992c;

    public p2(u2 u2Var, ArrayList arrayList, vi5 vi5Var) {
        this.f172990a = u2Var;
        this.f172991b = arrayList;
        this.f172992c = vi5Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.x3.h(new o2(i16, i17, this.f172990a, this.f172991b, this.f172992c));
    }
}
