package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerMaasRecommendFinderCgiFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import ii3.e0;
import ii3.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerRecommendDataFragment extends MusicPickerDataFragment {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f147073m;

    /* renamed from: n, reason: collision with root package name */
    public final String f147074n;

    /* renamed from: o, reason: collision with root package name */
    public ii3.e f147075o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f147076p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f147077q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f147078r;

    /* renamed from: s, reason: collision with root package name */
    public oj3.c f147079s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f147080t;

    /* renamed from: u, reason: collision with root package name */
    public di5.l f147081u;

    public /* synthetic */ MusicPickerRecommendDataFragment(pj3.e eVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(eVar, (i16 & 2) != 0 ? false : z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void S() {
        super.S();
        this.f147076p = true;
        ii3.e eVar = this.f147075o;
        if (eVar != null) {
            eVar.c();
        }
        ii3.e eVar2 = this.f147075o;
        if (eVar2 == null) {
            return;
        }
        eVar2.f270339w = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void W() {
        j0();
    }

    public c75.s c0(final di5.p pVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment$buildRVItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new bk3.j();
                }
                di5.p pVar2 = pVar;
                MusicPickerRecommendDataFragment musicPickerRecommendDataFragment = this;
                musicPickerRecommendDataFragment.getClass();
                return new bk3.k(pVar2, new a(musicPickerRecommendDataFragment), this.f147073m);
            }
        };
    }

    public oj3.c d0(ArrayList initData) {
        kotlin.jvm.internal.o.g(initData, "initData");
        return new oj3.e(c0(new j(this)), initData);
    }

    public ii3.e e0(jj3.a createInfo) {
        kotlin.jvm.internal.o.g(createInfo, "createInfo");
        return !x8.K0(createInfo.f280422c) ? new p0(this.f147060h, createInfo.f280422c, createInfo.f280424e, createInfo.f280425f, createInfo.f280420a) : new e0(this.f147060h, createInfo.f280423d, createInfo.f280420a);
    }

    public boolean f0() {
        return this instanceof MusicPickerMaasRecommendFinderCgiFragment;
    }

    public void h0() {
        ii3.e eVar = this.f147075o;
        if (eVar == null) {
            return;
        }
        eVar.f270339w = new k(this);
    }

    public final void j0() {
        if (this.f147077q) {
            return;
        }
        m2.j(this.f147074n, "loadFirstPage: ", null);
        this.f147077q = true;
        Y();
        int i16 = hi3.p.f261969a;
        q3 q3VarD = j1.e().d();
        kotlin.jvm.internal.o.f(q3VarD, "getWorkerHandler(...)");
        q3VarD.post(new o(this));
    }

    public final void k0() {
        m2.j(this.f147074n, "onActivate: ", null);
        j0();
    }

    public final void l0(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        info.I = true;
        oj3.c cVar = this.f147079s;
        if (cVar != null) {
            cVar.M0(info.a());
        }
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            pj3.e.c(eVar, O(), info, true, false, 8, null);
        }
    }

    public void n0(List audioList) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        m2.j(this.f147074n, "setLocalAudioList: size=" + audioList.size(), null);
        oj3.c cVar = this.f147079s;
        if (cVar != null) {
            oj3.c.B0(cVar, audioList, false, 2, null);
        }
    }

    public void o0(String str) {
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2.j(this.f147074n, "onDestroy: ", null);
        S();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m2.j(this.f147074n, "onDestroyView: ", null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        WxRecyclerView wxRecyclerView;
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        m2.j(this.f147074n, "onViewCreated: ", null);
        if (this.f147077q && !this.f147078r) {
            Y();
        }
        if (f0() && (wxRecyclerView = this.f147057e) != null) {
            wxRecyclerView.f(new l(this));
        }
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            eVar.d(O(), new n(this));
        }
        WxRecyclerView wxRecyclerView2 = this.f147057e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(this.f147079s);
        }
        WxRecyclerView wxRecyclerView3 = this.f147057e;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.post(new p(this));
        }
        di5.l lVar = this.f147081u;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    public final void p0(jj3.a createInfo) {
        kotlin.jvm.internal.o.g(createInfo, "createInfo");
        m2.j(this.f147074n, "setupFetchDataTask: ", null);
        this.f147075o = e0(createInfo);
        h0();
        ii3.e eVar = this.f147075o;
        if (eVar != null) {
            eVar.h();
        }
        ii3.e eVar2 = this.f147075o;
        if (eVar2 != null) {
            eVar2.f270329m = 30;
        }
        if (eVar2 != null) {
            eVar2.f270328l = createInfo.f280426g && ((fi3.a) fi3.b.f229606b.a()).f229604h;
        }
        ii3.e eVar3 = this.f147075o;
        if (eVar3 != null) {
            eVar3.b();
        }
        q0();
    }

    public final void q0() {
        bk3.g gVarG0;
        AudioCacheInfo audioCacheInfo;
        oj3.c cVar = this.f147079s;
        if (cVar == null || (gVarG0 = cVar.G0()) == null || (audioCacheInfo = gVarG0.f16837d) == null) {
            return;
        }
        l0(audioCacheInfo);
    }

    public MusicPickerRecommendDataFragment(pj3.e eVar, boolean z16) {
        super(eVar);
        this.f147073m = z16;
        this.f147074n = "MicroMsg.MusicPickerRecommendFragment[" + hashCode() + ']';
        this.f147080t = true;
        oj3.c cVarD0 = d0(new ArrayList());
        cVarD0.f20416o = new i(this, cVarD0);
        this.f147079s = cVarD0;
    }
}
