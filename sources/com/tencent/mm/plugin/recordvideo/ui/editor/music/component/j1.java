package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import wq4.v64;

/* loaded from: classes12.dex */
public class j1 extends a1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ViewGroup parent, z status) {
        super(parent, status, false);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void M(ArrayList audioList, boolean z16) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        super.M(audioList, z16);
        oj3.c cVar = this.f146913y;
        if (cVar != null) {
            cVar.D0();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public c75.s e(di5.a aVar, di5.p pVar) {
        return new TemplateClipMusicSearchInputComponent$buildRVItemConverts$1(pVar, aVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public oj3.c g(ArrayList initData) {
        kotlin.jvm.internal.o.g(initData, "initData");
        return new oj3.f(new TemplateClipMusicSearchInputComponent$buildRVItemConverts$1(new i1(this), new h1(this)), initData);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public AudioCacheInfo h(v64 protoInfo) {
        kotlin.jvm.internal.o.g(protoInfo, "protoInfo");
        AudioCacheInfo audioCacheInfoH = super.h(protoInfo);
        audioCacheInfoH.f146496e = audioCacheInfoH.C.hashCode();
        return audioCacheInfoH;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public boolean p() {
        return this.D > 0;
    }
}
