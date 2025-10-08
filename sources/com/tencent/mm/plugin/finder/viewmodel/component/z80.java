package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class z80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f128473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f128474e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z80(String str, FinderVideoRecycler finderVideoRecycler) {
        super(1);
        this.f128473d = str;
        this.f128474e = finderVideoRecycler;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        xm2.ha f122832n = it.getF122832n();
        String str = f122832n != null ? f122832n.f424937c : null;
        String mediaId = this.f128473d;
        if (kotlin.jvm.internal.o.b(str, mediaId) && it.getIsViewFocused() && (it.getParentView() instanceof FinderVideoLayout)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.VideoRecycler", "[videoSourceChange] mediaId=" + mediaId + " isPlaying...", null);
            xm2.ha f122832n2 = it.getF122832n();
            com.tencent.mm.vfs.w6.h(f122832n2 != null ? f122832n2.f424936b : null);
            dl2.w wVar = dl2.w.f214876a;
            kotlin.jvm.internal.o.f(mediaId, "$mediaId");
            sf2.d3 d3VarC = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
            d3VarC.field_cacheSize = 0L;
            d3VarC.field_totalSize = 0L;
            d3VarC.field_hasPlayed = false;
            d3VarC.field_reqFormat = 0;
            d3VarC.field_fileFormat = "";
            d3VarC.field_state = 0;
            d3VarC.field_moovReady = false;
            d3VarC.field_audioBitrate = 0;
            d3VarC.field_videoBitrate = 0;
            d3VarC.field_frameRate = 0;
            d3VarC.field_netProfile = "";
            wVar.g(d3VarC, "onlineVideoEventListener");
            this.f128474e.f125666h.post(new y80(it));
        }
        return Boolean.FALSE;
    }
}
