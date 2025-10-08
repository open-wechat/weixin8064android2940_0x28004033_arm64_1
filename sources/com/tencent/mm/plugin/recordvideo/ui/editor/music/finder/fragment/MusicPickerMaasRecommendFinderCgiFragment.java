package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment;
import ii3.j0;
import ii3.s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerMaasRecommendFinderCgiFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerMaasRecommendFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerMaasRecommendFinderCgiFragment extends MusicPickerMaasRecommendFragment {

    /* renamed from: y */
    public j0 f147029y;

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public boolean N() {
        return false;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public ii3.e e0(jj3.a createInfo) {
        o.g(createInfo, "createInfo");
        j0 j0Var = new j0(this.f147060h, createInfo.f280420a, 0, 4, null);
        this.f147029y = j0Var;
        return j0Var;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public void h0() {
        Object obj = this.f147075o;
        s0 s0Var = obj instanceof s0 ? (s0) obj : null;
        if (s0Var == null) {
            return;
        }
        s0Var.a(new b(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public void n0(List audioList) {
        List list;
        o.g(audioList, "audioList");
        j0 j0Var = this.f147029y;
        boolean z16 = (j0Var == null || (list = j0Var.A) == null) ? false : !list.isEmpty();
        j0 j0Var2 = this.f147029y;
        if (j0Var2 != null) {
            j0Var2.A = audioList;
        }
        super.n0(audioList);
        if (z16) {
            this.f147077q = false;
            this.f147078r = false;
            j0();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public void o0(String str) {
        Object obj = this.f147075o;
        s0 s0Var = obj instanceof s0 ? (s0) obj : null;
        if (s0Var != null) {
            s0Var.getHelper();
        }
    }
}
