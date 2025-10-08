package com.tencent.mm.plugin.game.model;

import java.util.List;
import wq4.y94;

/* loaded from: classes4.dex */
public class j implements xu0.d {

    /* renamed from: a */
    public final /* synthetic */ y94 f131905a;

    /* renamed from: b */
    public final /* synthetic */ List f131906b;

    /* renamed from: c */
    public final /* synthetic */ k f131907c;

    public j(y94 y94Var, List list, k kVar) {
        this.f131905a = y94Var;
        this.f131906b = list;
        this.f131907c = kVar;
    }

    @Override // xu0.d
    public void a(boolean z16, Object... objArr) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCommOpertionProcessor", "menu icon download success! thumburl:%s", this.f131905a.f415013f);
            l.a(this.f131906b, this.f131907c);
        }
    }
}
