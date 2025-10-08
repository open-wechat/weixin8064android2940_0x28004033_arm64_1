package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.u54;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerLikeBgmFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerDataFragment;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class MusicPickerLikeBgmFragment extends MusicPickerDataFragment {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f147062m;

    /* renamed from: n, reason: collision with root package name */
    public final String f147063n;

    /* renamed from: o, reason: collision with root package name */
    public ii3.x f147064o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f147065p;

    /* renamed from: q, reason: collision with root package name */
    public oj3.d f147066q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f147067r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f147068s;

    /* renamed from: t, reason: collision with root package name */
    public oh5.l f147069t;

    public MusicPickerLikeBgmFragment(pj3.e eVar, boolean z16) {
        super(eVar);
        this.f147062m = z16;
        this.f147063n = "MicroMsg.MusicPickerLikeBgmFragment[" + hashCode() + ']';
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public int O() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void S() {
        super.S();
        m2.j(getF147063n(), "onDeactivate: ", null);
        oj3.d dVar = this.f147066q;
        if (dVar != null) {
            dVar.f320255J = 0;
        }
        ii3.x xVar = this.f147064o;
        if (xVar != null) {
            xVar.e();
        }
        this.f147064o = null;
        this.f147065p = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void V() {
        getF147063n();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void W() {
        getF147063n();
        if (!this.f147067r) {
            this.f147068s = true;
            return;
        }
        oj3.d dVar = this.f147066q;
        if (dVar != null && dVar.f320255J == 0) {
            f0(true);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment
    public void X(String musicId, boolean z16) {
        ArrayList<c75.c> arrayList;
        oj3.d dVar;
        kotlin.jvm.internal.o.g(musicId, "musicId");
        oj3.d dVar2 = this.f147066q;
        boolean z17 = false;
        if (dVar2 != null && dVar2.f320255J == 0) {
            z17 = true;
        }
        if (z17) {
            this.f147069t = new oh5.l(musicId, Boolean.valueOf(z16));
            return;
        }
        if (dVar2 == null || (arrayList = dVar2.H) == null) {
            return;
        }
        for (c75.c cVar : arrayList) {
            if (cVar instanceof bk3.g) {
                bk3.g gVar = (bk3.g) cVar;
                u54 u54Var = gVar.f16837d.A;
                if (kotlin.jvm.internal.o.b(u54Var != null ? u54Var.f411343d : null, musicId)) {
                    pj3.e eVar = this.f147056d;
                    if (eVar != null) {
                        pj3.e.c(eVar, O(), gVar.f16837d, true, false, 8, null);
                    }
                    if (!z16 || (dVar = this.f147066q) == null) {
                        return;
                    }
                    String musicKey = gVar.f16837d.a();
                    bk3.f fVar = bk3.f.f16835e;
                    kotlin.jvm.internal.o.g(musicKey, "musicKey");
                    int iF0 = dVar.F0(musicKey);
                    dVar.I0();
                    fVar.toString();
                    if (iF0 >= 0) {
                        Object obj = dVar.H.get(iF0);
                        bk3.g gVar2 = obj instanceof bk3.g ? (bk3.g) obj : null;
                        if (gVar2 != null) {
                            gVar2.f16839f = fVar;
                        }
                        dVar.notifyItemChanged(iF0);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public int c0() {
        return 10;
    }

    /* renamed from: d0, reason: from getter */
    public String getF147063n() {
        return this.f147063n;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0(boolean r7, int r8, int r9, java.lang.String r10, boolean r11, com.tencent.mm.protobuf.g r12, java.util.LinkedList r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment.e0(boolean, int, int, java.lang.String, boolean, com.tencent.mm.protobuf.g, java.util.LinkedList):void");
    }

    public void f0(boolean z16) {
        m2.j(getF147063n(), "requestListenBgmList loadFirstPage:" + z16, null);
        if (z16) {
            Y();
        }
        ii3.x xVar = this.f147064o;
        if (xVar != null) {
            xVar.e();
        }
        ii3.x xVar2 = new ii3.x(3, 20, this.f147065p, 0L, 0L, null, null, null, 248, null);
        ma5.g gVarJ = xVar2.j();
        gVarJ.m(this.f147060h);
        gVarJ.s(new g(this, z16));
        this.f147064o = xVar2;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        m2.j(getF147063n(), "onDestroyView: ", null);
        super.onDestroyView();
        S();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        WxRecyclerView wxRecyclerView = this.f147057e;
        if (wxRecyclerView != null) {
            wxRecyclerView.f(new e(this));
        }
        pj3.e eVar = this.f147056d;
        if (eVar != null) {
            eVar.d(O(), new f(this));
        }
        ArrayList arrayList = new ArrayList();
        final c cVar = new c(this);
        oj3.d dVar = new oj3.d(new c75.s() { // from class: com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerLikeBgmFragment$buildRVItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new bk3.j();
                }
                di5.p pVar = cVar;
                MusicPickerLikeBgmFragment musicPickerLikeBgmFragment = this;
                musicPickerLikeBgmFragment.getClass();
                return new bk3.h(pVar, new a(musicPickerLikeBgmFragment), this.f147062m);
            }
        }, arrayList);
        this.f147066q = dVar;
        dVar.f20416o = new d(this);
        WxRecyclerView wxRecyclerView2 = this.f147057e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(dVar);
        }
        this.f147067r = true;
        if (this.f147068s) {
            oj3.d dVar2 = this.f147066q;
            if (dVar2 != null && dVar2.f320255J == 0) {
                f0(true);
            }
            this.f147068s = false;
        }
    }
}
