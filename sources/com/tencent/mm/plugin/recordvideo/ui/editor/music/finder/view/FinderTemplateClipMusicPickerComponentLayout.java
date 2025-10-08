package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uj3.c;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/view/FinderTemplateClipMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/drawer/TemplateClipMusicPickerComponentLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderTemplateClipMusicPickerComponentLayout extends TemplateClipMusicPickerComponentLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTemplateClipMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout, com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public a m() {
        c cVar = new c(this, this, null, 4, null);
        g gVarD = d();
        cVar.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        cVar.F = gVarD2 != null ? gVarD2.f146949q : null;
        return cVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.TemplateClipMusicPickerComponentLayout
    public AudioCacheInfo o(MJMusicInfo it) {
        o.g(it, "it");
        AudioCacheInfo audioCacheInfoB = AudioCacheInfo.f146494J.b(it, 1);
        audioCacheInfoB.f146504p = 8;
        audioCacheInfoB.f146507s = true;
        String musicID = it.getMusicID();
        if (!(musicID != null && i0.w(musicID, "Listen_", false))) {
            String musicID2 = it.getMusicID();
            i = ((musicID2 == null || !i0.w(musicID2, "wxfinderobject_", false)) ? 0 : 1) != 0 ? 2 : 3;
        }
        audioCacheInfoB.G = i;
        return audioCacheInfoB;
    }
}
