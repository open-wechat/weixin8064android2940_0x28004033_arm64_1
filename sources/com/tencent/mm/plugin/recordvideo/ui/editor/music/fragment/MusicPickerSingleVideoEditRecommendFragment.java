package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerSingleVideoEditRecommendFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicPickerSingleVideoEditRecommendFragment extends MusicPickerRecommendDataFragment {
    public MusicPickerSingleVideoEditRecommendFragment(pj3.e eVar) {
        super(eVar, false, 2, null);
        hashCode();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 6;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public c75.s c0(di5.p pVar) {
        return new MusicPickerSingleVideoEditRecommendFragment$buildRVItemConverts$1(pVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public oj3.c d0(ArrayList initData) {
        kotlin.jvm.internal.o.g(initData, "initData");
        return new oj3.f(new MusicPickerSingleVideoEditRecommendFragment$buildRVItemConverts$1(new x(this)), initData);
    }
}
