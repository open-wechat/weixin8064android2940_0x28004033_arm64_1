package com.tencent.mm.mj_publisher.finder.shoot_composing;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.i0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerRecommendFeedFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import dz0.a7;
import java.util.Iterator;
import java.util.List;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m00.j0;
import m00.k0;
import ph5.z;
import qj3.d;
import uj3.a;
import xj3.k;
import xq0.t3;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\b\u0010\u0012\u001a\u00020\u0011H\u0016\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "", "getRecommendFeedTabType", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerMaasRecommendFragment;", "getMusicPickerMaasRecommendFragment", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment;", "getRecommendFeedFragment", "", "getPageTypeArray", "getLikeTabType", "getDefaultSelectPageTabType", "getPagerDefaultSelectTabType", "", "templateId", "Loh5/f0;", "setTemplateId", "Lcom/tencent/mm/plugin/vlog/model/i0;", "getPageType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ShootComposingMusicPickerComponentLayout extends MusicPickerComponentLayout {

    /* renamed from: i */
    public static final /* synthetic */ int f65452i = 0;

    /* renamed from: g */
    public final String f65453g;

    /* renamed from: h */
    public i0 f65454h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootComposingMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f65453g = "MicroMsg.Finder.RecordMusicPickerComponentLayout";
    }

    private final MusicPickerMaasRecommendFragment getMusicPickerMaasRecommendFragment() {
        x xVar = (x) c(x.class);
        Fragment fragmentC = xVar != null ? xVar.c(getDefaultSelectPageTabType()) : null;
        if (fragmentC instanceof MusicPickerMaasRecommendFragment) {
            return (MusicPickerMaasRecommendFragment) fragmentC;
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

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout, qj3.c
    public void f(d status, Bundle bundle) {
        MusicPickerRecommendFeedFragment recommendFeedFragment;
        p pVar;
        o.g(status, "status");
        if (status == y.f147020q) {
            if (bundle != null) {
                int i16 = bundle.getInt("key_option_type");
                boolean z16 = bundle.getBoolean("key_boolean", false);
                m2.j(this.f65453g, "statusChange: type " + i16 + ", isCurrentSelect:" + z16, null);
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
    public boolean g() {
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getLikeTabType() {
        return 9;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public com.tencent.mm.plugin.vlog.model.i0 getPageType() {
        return com.tencent.mm.plugin.vlog.model.i0.f165542e;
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
        return ((a7) ((k0) n0.c(k0.class))).Ca(j0.f301603f);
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
        i0 i0Var = new i0(this, this, true, null, h(), getPageType(), 8, null);
        g gVarD = d();
        i0Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        i0Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        this.f65454h = i0Var;
        return i0Var;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public void n(boolean z16, boolean z17) {
        super.n(z16, z17);
    }

    public final void o() {
        MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment = getMusicPickerMaasRecommendFragment();
        if (musicPickerMaasRecommendFragment != null) {
            musicPickerMaasRecommendFragment.k0();
            musicPickerMaasRecommendFragment.f147081u = new t3(musicPickerMaasRecommendFragment, this);
        }
    }

    public final void p(boolean z16) {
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
    }

    public final void q(int i16, String musicId, boolean z16) throws Resources.NotFoundException {
        MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment;
        o.g(musicId, "musicId");
        if (getDefaultSelectPageTabType() != i16 && (musicPickerMaasRecommendFragment = getMusicPickerMaasRecommendFragment()) != null) {
            musicPickerMaasRecommendFragment.f147080t = false;
        }
        x xVar = (x) c(x.class);
        if (xVar != null) {
            int iR = z.R(xVar.f147001h, i16);
            ViewPager viewPagerD = xVar.d();
            if (viewPagerD != null) {
                viewPagerD.setCurrentItem(iR);
            }
        }
        x xVar2 = (x) c(x.class);
        Fragment fragmentC = xVar2 != null ? xVar2.c(i16) : null;
        MusicPickerDataFragment musicPickerDataFragment = fragmentC instanceof MusicPickerDataFragment ? (MusicPickerDataFragment) fragmentC : null;
        if (musicPickerDataFragment != null) {
            musicPickerDataFragment.X(musicId, z16);
        }
    }

    public final void r(List audioList, boolean z16, boolean z17) {
        o.g(audioList, "audioList");
        MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment = getMusicPickerMaasRecommendFragment();
        if (musicPickerMaasRecommendFragment != null) {
            musicPickerMaasRecommendFragment.f147071w = z16;
            musicPickerMaasRecommendFragment.f147072x = z17;
            musicPickerMaasRecommendFragment.n0(audioList);
        }
    }

    public final void s(b setupInfo, boolean z16) {
        o.g(setupInfo, "setupInfo");
        m2.j(this.f65453g, "setupConfig: ", null);
        boolean z17 = setupInfo.f280428b;
        ei3.k kVar = setupInfo.f280429c;
        if (z17) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        super.n(kVar.f221640d, kVar.f221639c);
        u uVar = (u) c(u.class);
        if (uVar != null) {
            String strR = is4.a.r(uVar.f146916g, R.string.g0w);
            o.f(strR, "getString(...)");
            uVar.i().setText(strR);
        }
        MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment = getMusicPickerMaasRecommendFragment();
        jj3.a aVar = setupInfo.f280427a;
        if (musicPickerMaasRecommendFragment != null) {
            musicPickerMaasRecommendFragment.f147080t = z16;
            musicPickerMaasRecommendFragment.p0(aVar);
            musicPickerMaasRecommendFragment.f147071w = false;
        }
        MusicPickerRecommendFeedFragment recommendFeedFragment = getRecommendFeedFragment();
        if (recommendFeedFragment != null) {
            recommendFeedFragment.e0(aVar);
            recommendFeedFragment.f147033p = getMusicPickerDrawer();
        }
        i0 i0Var = this.f65454h;
        if (i0Var != null) {
            i0Var.X = aVar.f280425f - aVar.f280424e;
        }
        if (i0Var != null) {
            nj3.d musicPickerDrawer = getMusicPickerDrawer();
            if (i0Var.M) {
                Iterator it = i0Var.R.iterator();
                while (it.hasNext()) {
                    ((MusicPickerSearchFragment) it.next()).p0(musicPickerDrawer);
                }
            }
        }
    }

    public final void setTemplateId(String str) {
        MusicPickerMaasRecommendFragment musicPickerMaasRecommendFragment = getMusicPickerMaasRecommendFragment();
        if (musicPickerMaasRecommendFragment != null) {
            musicPickerMaasRecommendFragment.o0(str);
        }
    }
}
