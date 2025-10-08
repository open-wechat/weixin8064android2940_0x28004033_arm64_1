package com.tencent.mm.plugin.recordvideo.ui.editor.music;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.BaseMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ea.i;
import fi3.b;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nj3.e;
import oh5.l;
import oh5.n;
import ph5.c0;
import qj3.d;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/BaseMusicPickerComponentLayout;", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "getLikeTabType", "Lcom/tencent/mm/plugin/vlog/model/i0;", "getPageType", "getPagerDefaultSelectTabType", "", "enable", "Loh5/f0;", "setPlayFirstSongOnRecommendFinish", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$a;", "callback", "setBehaviorCallback", "shouldShow", "setupLyricsGroup", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class MusicPickerComponentLayout extends BaseMusicPickerComponentLayout {

    /* renamed from: f */
    public final String f146895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146895f = "MicroMsg.MusicPickerComponentLayout";
        View.inflate(context, R.layout.dhk, this);
        b();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.base.AbsMusicPickerAutoRegisterComponentLayout, qj3.b
    public void b() {
        j();
        k();
        m();
        new d1(this, this, getPageTypeArray(), getPagerDefaultSelectTabType(), h());
        l();
        super.b();
    }

    public final g d() {
        return (g) c(g.class);
    }

    public final Fragment e(Class fragmentClass) {
        o.g(fragmentClass, "fragmentClass");
        x xVar = (x) c(x.class);
        Fragment fragmentC = xVar != null ? xVar.c(getDefaultSelectPageTabType()) : null;
        if (fragmentClass.isInstance(fragmentC)) {
            return (Fragment) fragmentClass.cast(fragmentC);
        }
        return null;
    }

    public void f(d status, Bundle bundle) {
        g gVarD;
        String string;
        EditorAudioView.a aVar;
        EditorAudioView.a aVar2;
        ViewPager viewPagerD;
        i iVarK;
        o.g(status, "status");
        if (status == y.f147010d) {
            if (bundle != null) {
                int i16 = bundle.getInt("key_page_to_select");
                d1 d1Var = (d1) c(d1.class);
                if (d1Var != null) {
                    m2.j(d1Var.f146933n, "selectTabByPosition position = " + i16, null);
                    TabLayout tabLayout = d1Var.f146934o;
                    if (tabLayout == null || (iVarK = tabLayout.k(i16)) == null || iVarK.a()) {
                        return;
                    }
                    iVarK.b();
                    return;
                }
                return;
            }
            return;
        }
        if (status == y.f147011e) {
            if (bundle != null) {
                int i17 = bundle.getInt("key_tab_to_select");
                x xVar = (x) c(x.class);
                if (xVar == null || (viewPagerD = xVar.d()) == null) {
                    return;
                }
                viewPagerD.setCurrentItem(i17);
                return;
            }
            return;
        }
        if (status == y.f147012f) {
            View viewFindViewById = findViewById(R.id.pz5);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/base/IComponentStatusEnum;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/base/IComponentStatusEnum;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g gVarD2 = d();
            if (gVarD2 == null || (aVar2 = gVarD2.f146947o) == null) {
                return;
            }
            aVar2.l();
            return;
        }
        if (status == y.f147013g) {
            if (bundle == null || (string = bundle.getString("key_string_1")) == null) {
                string = "";
            }
            g gVarD3 = d();
            if (gVarD3 == null || (aVar = gVarD3.f146947o) == null) {
                return;
            }
            aVar.f(string);
            return;
        }
        if (status == y.f147014h) {
            View viewFindViewById2 = findViewById(R.id.pz5);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/base/IComponentStatusEnum;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/component/base/IComponentStatusEnum;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        y yVar = y.f147015i;
        String str = this.f146895f;
        if (status == yVar) {
            if (bundle != null) {
                boolean z16 = bundle.getBoolean("key_boolean", false);
                g gVarD4 = d();
                if (gVarD4 != null) {
                    AudioCacheInfo audioCacheInfo = z16 ? gVarD4.f146945m.f24599b : null;
                    EditorAudioView.a aVar3 = gVarD4.f146947o;
                    if (aVar3 != null) {
                        aVar3.n(z16, audioCacheInfo);
                    }
                    gVarD4.h(audioCacheInfo, audioCacheInfo == null);
                }
                m2.j(str, "statusChange: mute music " + z16, null);
                return;
            }
            return;
        }
        if (status == y.f147016m) {
            if (bundle != null) {
                boolean z17 = bundle.getBoolean("key_boolean", false);
                m2.j(str, "statusChange: mute origin " + z17, null);
                g gVarD5 = d();
                if (gVarD5 != null) {
                    m2.j(gVarD5.f146944i, "onToggleWithOriginCallback: on:" + z17, null);
                    boolean z18 = z17 ^ true;
                    EditorAudioView.a aVar4 = gVarD5.f146947o;
                    if (aVar4 != null) {
                        aVar4.g(z18);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (status == y.f147017n) {
            if (bundle != null) {
                boolean z19 = bundle.getBoolean("key_boolean", false);
                boolean z26 = bundle.getBoolean("KEY_FROM_CLICK", false);
                g gVarD6 = d();
                if (gVarD6 != null) {
                    g.i(gVarD6, z19, z26, false, 4, null);
                }
                m2.j(str, "statusChange: lyrics " + z19, null);
                return;
            }
            return;
        }
        if (status == y.f147018o) {
            if (bundle != null) {
                boolean z27 = bundle.getBoolean("key_boolean", false);
                u uVar = (u) c(u.class);
                if (uVar != null) {
                    uVar.r(z27);
                    return;
                }
                return;
            }
            return;
        }
        if (status != y.f147019p || bundle == null) {
            return;
        }
        boolean z28 = bundle.getBoolean("key_boolean", false);
        u uVar2 = (u) c(u.class);
        if (uVar2 != null) {
            uVar2.r(true);
            if (uVar2.f146992y) {
                View viewD = uVar2.d();
                int i18 = z28 ? 0 : 4;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList3.add(Integer.valueOf(i18));
                Collections.reverse(arrayList3);
                a.d(viewD, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "refreshStatusOnAudioSelected", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewD.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(viewD, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "refreshStatusOnAudioSelected", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (!uVar2.g(3) || (gVarD = d()) == null) {
                return;
            }
            g.i(gVarD, z28, false, false, 4, null);
        }
    }

    public boolean g() {
        return this instanceof MovieComposingMusicPickerComponentLayout;
    }

    public abstract int getDefaultSelectPageTabType();

    public int getLikeTabType() {
        return 2;
    }

    public i0 getPageType() {
        return i0.f165541d;
    }

    public abstract int[] getPageTypeArray();

    public int getPagerDefaultSelectTabType() {
        return getDefaultSelectPageTabType();
    }

    public boolean h() {
        return false;
    }

    public final void i() {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a aVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a) c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a.class);
        if (aVar != null) {
            a1 a1Var = (a1) aVar;
            a1Var.n();
            a1Var.G.dead();
        }
        x xVar = (x) c(x.class);
        if (xVar != null) {
            Iterator it = xVar.f147005o.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                ((MusicPickerDataFragment) ((l) next).f319908e).S();
                i16 = i17;
            }
        }
    }

    public g j() {
        return new g(this, this, getDefaultSelectPageTabType());
    }

    public u k() {
        return new u(this, this, nk.c(getContext()));
    }

    public x l() {
        return new x(this, this, getPageTypeArray(), getPagerDefaultSelectTabType(), new e(this));
    }

    public com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a m() {
        a1 a1Var = new a1(this, this, false);
        g gVarD = d();
        a1Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        a1Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        return a1Var;
    }

    public void n(boolean z16, boolean z17) {
        u uVar = (u) c(u.class);
        if (uVar != null) {
            boolean z18 = !z17;
            uVar.y(2, z18);
            if (!z16) {
                View viewH = uVar.h();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupMuteOrigin", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewH, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupMuteOrigin", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View viewH2 = uVar.h();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(viewH2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupMuteOrigin", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewH2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupMuteOrigin", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oh5.g gVar = uVar.f146981n;
            if (z17) {
                uVar.n((WeImageView) ((n) gVar).getValue(), false);
                uVar.l(uVar.h(), R.id.nk, R.string.ge);
            } else {
                uVar.n((WeImageView) ((n) gVar).getValue(), true);
                uVar.l(uVar.h(), R.id.nk, R.string.gf);
            }
            uVar.w(uVar.h(), uVar.i().getText().toString(), z18);
        }
    }

    public final void setBehaviorCallback(EditorAudioView.a aVar) {
        g gVarD = d();
        if (gVarD == null) {
            return;
        }
        gVarD.f146947o = aVar;
    }

    public void setPlayFirstSongOnRecommendFinish(boolean z16) {
    }

    public final void setupLyricsGroup(boolean z16) {
        u uVar = (u) c(u.class);
        if (uVar != null) {
            boolean z17 = z16 && ((fi3.a) b.f229606b.a()).f229602f;
            uVar.f146992y = z17;
            if (z17) {
                View viewD = uVar.d();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupLyricsGroup", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewD, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupLyricsGroup", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View viewD2 = uVar.d();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewD2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupLyricsGroup", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewD2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent", "setupLyricsGroup", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
