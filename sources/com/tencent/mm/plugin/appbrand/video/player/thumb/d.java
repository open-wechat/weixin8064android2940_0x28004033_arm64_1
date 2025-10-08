package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPSubtitleData;
import p003if.d0;
import p003if.e0;

/* loaded from: classes8.dex */
public final class d implements ITPPlayerListener.IOnSubtitleDataListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85623d;

    public d(k kVar) {
        this.f85623d = kVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSubtitleDataListener
    public final void onSubtitleData(ITPPlayer iTPPlayer, TPSubtitleData tPSubtitleData) {
        k kVar = this.f85623d;
        m2.j(kVar.f85632r, "onSubtitleData, subtitleData: " + tPSubtitleData.subtitleData, null);
        m71.o oVar = kVar.f302964m;
        if (oVar != null) {
            String str = tPSubtitleData.subtitleData;
            e0 e0Var = (e0) oVar;
            e0Var.getClass();
            m2.j("MicroMsg.SameLayer.VideoPluginHandler", "onSubtitleDataChange subtitleContent:%s", str);
            e0Var.f269640a.Q(new d0(e0Var, str));
        }
    }
}
