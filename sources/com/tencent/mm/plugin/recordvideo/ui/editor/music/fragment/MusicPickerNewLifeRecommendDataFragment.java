package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import com.tencent.mm.sdk.platformtools.x8;
import ii3.b1;
import ii3.n0;
import ii3.z0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerNewLifeRecommendDataFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicPickerNewLifeRecommendDataFragment extends MusicPickerRecommendDataFragment {
    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 11;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public ii3.e e0(jj3.a createInfo) {
        kotlin.jvm.internal.o.g(createInfo, "createInfo");
        if (!x8.K0(createInfo.f280422c)) {
            return new n0(this.f147060h, createInfo.f280422c, createInfo.f280424e, createInfo.f280425f, createInfo.f280420a, 0, 32, null);
        }
        return new z0(this.f147060h, createInfo.f280423d, createInfo.f280420a, getActivity());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public boolean f0() {
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public void h0() {
        ii3.e eVar = this.f147075o;
        z0 z0Var = eVar instanceof z0 ? (z0) eVar : null;
        if (z0Var == null) {
            return;
        }
        z0Var.D = new h(this);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public void o0(String str) {
        ii3.e eVar = this.f147075o;
        z0 z0Var = eVar instanceof z0 ? (z0) eVar : null;
        b1 b1Var = z0Var != null ? z0Var.C : null;
        if (b1Var == null) {
            return;
        }
        b1Var.f270307g = str;
    }
}
