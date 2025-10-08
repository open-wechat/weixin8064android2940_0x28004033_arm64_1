package com.tencent.mm.mj_publisher.finder.movie_composing.music;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.i0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerRecommendDataFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import dz0.a7;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m00.j0;
import m00.k0;
import po0.m;
import qj3.d;
import uj3.a;
import wq4.vt2;
import xj3.k;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0014\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\b\u0010\u0015\u001a\u00020\u0014H\u0016\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/music/MovieComposingMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "", "getRecommendFeedTabType", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerRecommendDataFragment;", "fragment", "Loh5/f0;", "setTemplateId", "getRecommendDataFragment", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment;", "getRecommendFeedFragment", "", "getPageTypeArray", "getLikeTabType", "getDefaultSelectPageTabType", "getPagerDefaultSelectTabType", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "Lcom/tencent/mm/plugin/vlog/model/i0;", "getPageType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MovieComposingMusicPickerComponentLayout extends MusicPickerComponentLayout {

    /* renamed from: g */
    public final String f65098g;

    /* renamed from: h */
    public i0 f65099h;

    /* renamed from: i */
    public boolean f65100i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieComposingMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f65098g = "MicroMsg.Finder.RecordMusicPickerComponentLayout";
    }

    private final MusicPickerRecommendDataFragment getRecommendDataFragment() {
        x xVar = (x) c(x.class);
        Fragment fragmentC = xVar != null ? xVar.c(getDefaultSelectPageTabType()) : null;
        if (fragmentC instanceof MusicPickerRecommendDataFragment) {
            return (MusicPickerRecommendDataFragment) fragmentC;
        }
        return null;
    }

    private final MusicPickerRecommendFeedFragment getRecommendFeedFragment() {
        x xVar = (x) c(x.class);
        Fragment fragmentC = xVar != null ? xVar.c(getRecommendFeedTabType()) : null;
        if (fragmentC instanceof MusicPickerRecommendFeedFragment) {
            return (MusicPickerRecommendFeedFragment) fragmentC;
        }
        return null;
    }

    private final int getRecommendFeedTabType() {
        return 12;
    }

    private final void setTemplateId(MusicPickerRecommendDataFragment musicPickerRecommendDataFragment) {
        vt2 vt2Var;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || !activity.getIntent().hasExtra("KEY_SHOOT_COMPOSING_TEMPLATE_INFO")) {
            return;
        }
        byte[] byteArrayExtra = activity.getIntent().getByteArrayExtra("KEY_SHOOT_COMPOSING_TEMPLATE_INFO");
        if (byteArrayExtra != null) {
            vt2Var = new vt2();
            try {
                vt2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        } else {
            vt2Var = null;
        }
        musicPickerRecommendDataFragment.o0(vt2Var != null ? vt2Var.f412819d : null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout, qj3.c
    public void f(d status, Bundle bundle) {
        MusicPickerRecommendFeedFragment recommendFeedFragment;
        p pVar;
        o.g(status, "status");
        if (status == y.f147020q) {
            if (bundle != null) {
                int i16 = bundle.getInt("key_option_type");
                boolean z16 = bundle.getBoolean("key_boolean", false);
                m2.j(this.f65098g, "statusChange: type " + i16 + ", isCurrentSelect:" + z16, null);
                g gVarD = d();
                a aVar = gVarD instanceof a ? (a) gVarD : null;
                if (aVar != null && (pVar = aVar.f373435s) != null) {
                    pVar.invoke(Integer.valueOf(i16), Boolean.valueOf(z16));
                }
            }
        } else if (status == y.f147012f) {
            MusicPickerRecommendFeedFragment recommendFeedFragment2 = getRecommendFeedFragment();
            if (recommendFeedFragment2 != null) {
                recommendFeedFragment2.c0(true);
            }
        } else if (status == y.f147014h && (recommendFeedFragment = getRecommendFeedFragment()) != null) {
            recommendFeedFragment.c0(false);
        }
        super.f(status, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 7;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getLikeTabType() {
        return 9;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public com.tencent.mm.plugin.vlog.model.i0 getPageType() {
        return com.tencent.mm.plugin.vlog.model.i0.f165543f;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return h() ? new int[]{getRecommendFeedTabType(), getDefaultSelectPageTabType(), getLikeTabType()} : new int[]{getDefaultSelectPageTabType(), getLikeTabType()};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getPagerDefaultSelectTabType() {
        return h() ? getRecommendFeedTabType() : getDefaultSelectPageTabType();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public boolean h() {
        return ((a7) ((k0) n0.c(k0.class))).Ca(j0.f301601d);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public g j() {
        return new a(this, this, getDefaultSelectPageTabType());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public u k() {
        u uVarK = super.k();
        if (((a7) ((k0) n0.c(k0.class))).Ca(j0.f301605h)) {
            uVarK.j();
        }
        return uVarK;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a m() {
        i0 i0Var = new i0(this, this, true, null, ((a7) ((k0) n0.c(k0.class))).Ca(j0.f301602e), getPageType(), 8, null);
        g gVarD = d();
        i0Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        i0Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        this.f65099h = i0Var;
        return i0Var;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public void n(boolean z16, boolean z17) {
        super.n(z16, z17);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o() {
        /*
            r4 = this;
            com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment r0 = r4.getRecommendFeedFragment()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            xj3.k r0 = r0.f147041x
            if (r0 == 0) goto Lf
            boolean r0 = r0.f424308n
            goto L10
        Lf:
            r0 = r2
        L10:
            if (r0 != r1) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 != 0) goto L4e
            com.tencent.mm.plugin.recordvideo.ui.editor.music.component.i0 r0 = r4.f65099h
            if (r0 == 0) goto L49
            boolean r3 = r0.M
            if (r3 == 0) goto L44
            java.util.ArrayList r0 = r0.R
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L2c
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L2c
            goto L44
        L2c:
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L44
            java.lang.Object r3 = r0.next()
            com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment r3 = (com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment) r3
            boolean r3 = r3.f0()
            if (r3 == 0) goto L30
            r0 = r1
            goto L45
        L44:
            r0 = r2
        L45:
            if (r0 != r1) goto L49
            r0 = r1
            goto L4a
        L49:
            r0 = r2
        L4a:
            if (r0 == 0) goto L4d
            goto L4e
        L4d:
            r1 = r2
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout.o():boolean");
    }

    public final void p() {
        if (!h()) {
            MusicPickerRecommendDataFragment recommendDataFragment = getRecommendDataFragment();
            if (recommendDataFragment != null) {
                recommendDataFragment.k0();
                return;
            }
            return;
        }
        MusicPickerRecommendFeedFragment recommendFeedFragment = getRecommendFeedFragment();
        if (recommendFeedFragment != null) {
            if (!recommendFeedFragment.f147036s) {
                recommendFeedFragment.f147038u = true;
                return;
            }
            oj3.d dVar = recommendFeedFragment.f147035r;
            if (dVar != null && dVar.f320255J == 0) {
                recommendFeedFragment.d0(true);
            }
        }
    }

    public final void q(boolean z16) {
        MusicPickerRecommendFeedFragment recommendFeedFragment = getRecommendFeedFragment();
        if (recommendFeedFragment != null) {
            recommendFeedFragment.f147040w = z16;
            k kVar = recommendFeedFragment.f147041x;
            if (kVar != null) {
                kVar.f424302h = z16;
                if (z16) {
                    kVar.a(false);
                } else {
                    kVar.f("onDrawerVisibleChanged");
                }
            }
        }
        i0 i0Var = this.f65099h;
        if (i0Var != null && i0Var.M) {
            Iterator it = i0Var.R.iterator();
            while (it.hasNext()) {
                ((MusicPickerSearchFragment) it.next()).h0(z16);
            }
        }
        if (!z16 || this.f65100i) {
            return;
        }
        k0 k0Var = (k0) n0.c(k0.class);
        j0 j0Var = j0.f301601d;
        a7 a7Var = (a7) k0Var;
        a7Var.getClass();
        o32.g gVar = (o32.g) a7Var.f217061e.get(j0Var);
        if (gVar != null) {
            gVar.j();
        }
        j0 j0Var2 = j0.f301602e;
        Map map = a7Var.f217061e;
        o32.g gVar2 = (o32.g) map.get(j0Var2);
        if (gVar2 != null) {
            gVar2.j();
        }
        o32.g gVar3 = (o32.g) map.get(j0.f301605h);
        if (gVar3 != null) {
            gVar3.j();
        }
        this.f65100i = true;
    }

    public final void r(AudioCacheInfo info) {
        o.g(info, "info");
        MusicPickerRecommendDataFragment recommendDataFragment = getRecommendDataFragment();
        if (recommendDataFragment != null) {
            recommendDataFragment.l0(info);
        }
    }

    public final void s(b setupInfo, boolean z16) {
        o.g(setupInfo, "setupInfo");
        m2.j(this.f65098g, "setupConfig: ", null);
        boolean z17 = setupInfo.f280428b;
        ei3.k kVar = setupInfo.f280429c;
        if (z17) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        super.n(kVar.f221640d, kVar.f221639c);
        u uVar = (u) c(u.class);
        if (uVar != null) {
            String strR = is4.a.r(uVar.f146916g, R.string.lll);
            o.f(strR, "getString(...)");
            uVar.i().setText(strR);
            uVar.t(2, true);
        }
        MusicPickerRecommendDataFragment recommendDataFragment = getRecommendDataFragment();
        jj3.a aVar = setupInfo.f280427a;
        if (recommendDataFragment != null) {
            recommendDataFragment.f147080t = z16;
            recommendDataFragment.f147081u = new m(recommendDataFragment);
            recommendDataFragment.p0(aVar);
            setTemplateId(recommendDataFragment);
        }
        MusicPickerRecommendFeedFragment recommendFeedFragment = getRecommendFeedFragment();
        if (recommendFeedFragment != null) {
            recommendFeedFragment.e0(aVar);
            recommendFeedFragment.f147033p = getMusicPickerDrawer();
        }
        i0 i0Var = this.f65099h;
        if (i0Var != null) {
            nj3.d musicPickerDrawer = getMusicPickerDrawer();
            if (i0Var.M) {
                Iterator it = i0Var.R.iterator();
                while (it.hasNext()) {
                    ((MusicPickerSearchFragment) it.next()).p0(musicPickerDrawer);
                }
            }
        }
        i0 i0Var2 = this.f65099h;
        if (i0Var2 != null) {
            i0Var2.X = aVar.f280425f - aVar.f280424e;
        }
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        MusicPickerRecommendDataFragment recommendDataFragment = getRecommendDataFragment();
        if (recommendDataFragment != null) {
            recommendDataFragment.n0(audioList);
        }
    }
}
