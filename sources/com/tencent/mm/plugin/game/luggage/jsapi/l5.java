package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class l5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f131296d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.game.luggage.page.l f131297e;

    /* renamed from: f */
    public final /* synthetic */ zc.b f131298f;

    public l5(n5 n5Var, String str, com.tencent.mm.plugin.game.luggage.page.l lVar, zc.b bVar) {
        this.f131296d = str;
        this.f131297e = lVar;
        this.f131298f = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String str = this.f131296d;
        if (!x8.K0(str)) {
            this.f131297e.d0(str);
        }
        this.f131298f.a();
    }
}
