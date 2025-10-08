package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.os.Bundle;
import android.view.View;
import ii3.l0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerMaasRecommendFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerMaasRecommendFragment extends MusicPickerRecommendDataFragment {

    /* renamed from: v, reason: collision with root package name */
    public final String f147070v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f147071w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f147072x;

    public MusicPickerMaasRecommendFragment(pj3.e eVar, boolean z16) {
        super(eVar, z16);
        this.f147070v = "MicroMsg.Maas.MusicPickerRecommendFragment[" + hashCode() + ']';
        this.f147071w = true;
        this.f147072x = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 4;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    public ii3.e e0(jj3.a createInfo) {
        kotlin.jvm.internal.o.g(createInfo, "createInfo");
        return createInfo.f280421b ? new l0(this.f147060h, createInfo.f280420a) : super.e0(createInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(java.util.List r22) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment.n0(java.util.List):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment, com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        di5.l lVar = this.f147081u;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }
}
