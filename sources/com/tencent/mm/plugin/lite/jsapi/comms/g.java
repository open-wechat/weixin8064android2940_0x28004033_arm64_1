package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes10.dex */
public final class g implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f135044a;

    public g(i iVar) {
        this.f135044a = iVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        lf0.g gVar = new lf0.g();
        gVar.h(MimeTypes.BASE_TYPE_TEXT, str);
        i.a(this.f135044a, "emoji", gVar);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        i iVar = this.f135044a;
        iVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.h("type", "backspace");
        LiteAppCenter.publishGlobalEvent(iVar.f135071b, iVar.f135072c, "emoticon.buttonClick", gVar);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        i iVar = this.f135044a;
        iVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.h("type", "send");
        LiteAppCenter.publishGlobalEvent(iVar.f135071b, iVar.f135072c, "emoticon.buttonClick", gVar);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Md(iVar.f135071b, "__LiteAppEmoticonContextTag", null);
        iVar.d();
    }
}
