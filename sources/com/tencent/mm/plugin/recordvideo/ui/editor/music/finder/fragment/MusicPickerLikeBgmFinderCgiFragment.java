package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment;
import com.tencent.mm.sdk.platformtools.m2;
import ii3.f0;
import ii3.h0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerLikeBgmFinderCgiFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerLikeBgmFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerLikeBgmFinderCgiFragment extends MusicPickerLikeBgmFragment {

    /* renamed from: u, reason: collision with root package name */
    public final String f147027u;

    /* renamed from: v, reason: collision with root package name */
    public tj3.a f147028v;

    public MusicPickerLikeBgmFinderCgiFragment(pj3.e eVar, boolean z16) {
        super(eVar, z16);
        this.f147027u = "MicroMsg.MusicPickerLikeBgmFinderCgiFragment[" + hashCode() + ']';
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 9;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void S() {
        super.S();
        tj3.a aVar = this.f147028v;
        if (aVar != null) {
            aVar.e();
        }
        this.f147028v = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment
    public int c0() {
        return 12;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment
    /* renamed from: d0, reason: from getter */
    public String getF147027u() {
        return this.f147027u;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment
    public void f0(boolean z16) {
        m2.j(this.f147027u, "requestListenBgmList loadFirstPage:" + z16, null);
        if (z16) {
            Y();
        }
        tj3.a aVar = this.f147028v;
        if (aVar != null) {
            aVar.e();
        }
        tj3.a aVar2 = new tj3.a(3, 20, this.f147065p, 0L, null, null, null, f0.a(h0.f270354g, getActivity(), null, 2, null).toString(), null, 376, null);
        ma5.g gVarJ = aVar2.j();
        gVarJ.m(this.f147060h);
        gVarJ.s(new a(this, z16));
        this.f147028v = aVar2;
    }
}
