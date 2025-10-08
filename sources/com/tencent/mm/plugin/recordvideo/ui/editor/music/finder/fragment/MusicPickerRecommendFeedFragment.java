package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import android.os.Bundle;
import android.view.View;
import bk3.j;
import c75.r;
import c75.s;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.p;
import ii3.d0;
import ii3.n0;
import ii3.s0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xj3.k;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "Lpj3/c;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MusicPickerRecommendFeedFragment extends MusicPickerDataFragment implements pj3.c {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f147030m;

    /* renamed from: n, reason: collision with root package name */
    public final i0 f147031n;

    /* renamed from: o, reason: collision with root package name */
    public final String f147032o;

    /* renamed from: p, reason: collision with root package name */
    public nj3.d f147033p;

    /* renamed from: q, reason: collision with root package name */
    public ii3.e f147034q;

    /* renamed from: r, reason: collision with root package name */
    public oj3.d f147035r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f147036s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f147037t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f147038u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f147039v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f147040w;

    /* renamed from: x, reason: collision with root package name */
    public k f147041x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPickerRecommendFeedFragment(pj3.e eVar, boolean z16, i0 scene) {
        super(eVar);
        o.g(scene, "scene");
        this.f147030m = z16;
        this.f147031n = scene;
        this.f147032o = "MicroMsg.MusicPickerRecommendFeedFragment[" + hashCode() + ']';
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public boolean N() {
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 12;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void S() {
        super.S();
        m2.j(this.f147032o, "onDeactivate", null);
        oj3.d dVar = this.f147035r;
        if (dVar != null) {
            dVar.f320255J = 0;
        }
        this.f147037t = true;
        ii3.e eVar = this.f147034q;
        if (eVar != null) {
            eVar.c();
        }
        ii3.e eVar2 = this.f147034q;
        if (eVar2 != null) {
            eVar2.f270339w = null;
        }
        k kVar = this.f147041x;
        if (kVar != null) {
            kVar.c();
        }
        this.f147041x = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void W() {
        if (!this.f147036s) {
            this.f147038u = true;
            return;
        }
        oj3.d dVar = this.f147035r;
        if (dVar != null && dVar.f320255J == 0) {
            d0(true);
        }
    }

    public final void c0(boolean z16) {
        if (z16) {
            k kVar = this.f147041x;
            this.f147039v = kVar != null ? kVar.f424308n : false;
            if (kVar != null) {
                kVar.f("onSearchVisibleChanged");
                return;
            }
            return;
        }
        if (this.f147039v) {
            k kVar2 = this.f147041x;
            if (kVar2 != null) {
                kVar2.a(false);
            }
            this.f147039v = false;
        }
    }

    public final void d0(boolean z16) {
        m2.j(this.f147032o, "requestListenBgmList loadFirstPage:" + z16, null);
        if (!z16) {
            ii3.e eVar = this.f147034q;
            if (eVar != null) {
                eVar.f270338v.obtainMessage(eVar.f270320d).sendToTarget();
                return;
            }
            return;
        }
        Y();
        ii3.e eVar2 = this.f147034q;
        if (eVar2 != null) {
            eVar2.f270338v.obtainMessage(eVar2.f270319c).sendToTarget();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [ii3.n0] */
    public final void e0(jj3.a createInfo) {
        o.g(createInfo, "createInfo");
        m2.j(this.f147032o, "setupFetchDataTask", null);
        d0 n0Var = !x8.K0(createInfo.f280422c) ? new n0(this.f147060h, createInfo.f280422c, createInfo.f280424e, createInfo.f280425f, createInfo.f280420a, 12) : new d0(this.f147060h, createInfo.f280423d, createInfo.f280420a, 12);
        this.f147034q = n0Var;
        d0 d0Var = n0Var instanceof s0 ? n0Var : null;
        if (d0Var != null) {
            d0Var.a(new e(this));
        }
        ii3.e eVar = this.f147034q;
        if (eVar != null) {
            eVar.h();
        }
        ii3.e eVar2 = this.f147034q;
        if (eVar2 != null) {
            eVar2.f270329m = 30;
        }
        if (eVar2 != null) {
            eVar2.b();
        }
    }

    @Override // pj3.c
    public void o(View itemView, bk3.g item, int i16) throws Throwable {
        o.g(itemView, "itemView");
        o.g(item, "item");
        k kVar = this.f147041x;
        if (kVar != null) {
            kVar.b(item, i16);
        }
        U(itemView, item);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        m2.j(this.f147032o, "onDestroyView: ", null);
        super.onDestroyView();
        S();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        k kVar = this.f147041x;
        if (kVar != null) {
            kVar.f("onPause");
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        k kVar = this.f147041x;
        if (kVar != null) {
            kVar.a(true);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.f(new f(this));
        }
        ArrayList arrayList = new ArrayList();
        final d dVar = new d(this);
        oj3.d dVar2 = new oj3.d(new s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment$buildRVItemConverts$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == 2) {
                    return new j();
                }
                p pVar = dVar;
                MusicPickerRecommendFeedFragment musicPickerRecommendFeedFragment = this;
                return new yj3.c(pVar, musicPickerRecommendFeedFragment, musicPickerRecommendFeedFragment.f147030m);
            }
        }, arrayList);
        this.f147035r = dVar2;
        WxRecyclerView wxRecyclerView2 = this.f147057e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(dVar2);
        }
        this.f147036s = true;
        this.f147041x = new k(getContext(), 12, this.f147057e, this.f147035r, this.f147056d, this.f147033p, this.f147031n, this.f147040w);
        if (this.f147038u) {
            oj3.d dVar3 = this.f147035r;
            if (dVar3 != null && dVar3.f320255J == 0) {
                d0(true);
            }
            this.f147038u = false;
        }
    }

    @Override // pj3.b
    public void s(View itemView, bk3.g feed, int i16) {
        o.g(itemView, "itemView");
        o.g(feed, "feed");
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            eVar.b(feed.f16837d);
        }
    }
}
