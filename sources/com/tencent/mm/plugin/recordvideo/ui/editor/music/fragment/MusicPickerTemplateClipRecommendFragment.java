package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerTemplateClipRecommendFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicPickerTemplateClipRecommendFragment extends MusicPickerDataFragment {

    /* renamed from: m, reason: collision with root package name */
    public final pj3.e f147092m;

    /* renamed from: n, reason: collision with root package name */
    public final String f147093n;

    /* renamed from: o, reason: collision with root package name */
    public oj3.f f147094o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f147095p;

    public MusicPickerTemplateClipRecommendFragment(pj3.e eVar) {
        super(eVar);
        this.f147092m = eVar;
        this.f147093n = "MicroMsg.MusicPickerSnsTemplateRecommendFragment";
        ArrayList arrayList = new ArrayList();
        final y yVar = new y(this);
        oj3.f fVar = new oj3.f(new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerTemplateClipRecommendFragment$buildRVItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new bk3.r(yVar);
            }
        }, arrayList);
        fVar.f20416o = new z(this, fVar);
        this.f147094o = fVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 5;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2.j(this.f147093n, "onDestroy: ", null);
        S();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        m2.j(this.f147093n, "onViewCreated: ", null);
        if (this.f147095p) {
            return;
        }
        Y();
    }
}
