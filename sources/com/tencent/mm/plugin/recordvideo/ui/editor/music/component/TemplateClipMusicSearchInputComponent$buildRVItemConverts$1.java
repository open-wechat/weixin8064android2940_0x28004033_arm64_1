package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/recordvideo/ui/editor/music/component/TemplateClipMusicSearchInputComponent$buildRVItemConverts$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TemplateClipMusicSearchInputComponent$buildRVItemConverts$1 implements c75.s {
    final /* synthetic */ di5.p $itemViewBindCallback;
    final /* synthetic */ di5.a $relativeSearchWordingFunction;

    public TemplateClipMusicSearchInputComponent$buildRVItemConverts$1(di5.p pVar, di5.a aVar) {
        this.$itemViewBindCallback = pVar;
        this.$relativeSearchWordingFunction = aVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        return type == 2 ? new bk3.j() : new bk3.s(this.$itemViewBindCallback, this.$relativeSearchWordingFunction);
    }
}
