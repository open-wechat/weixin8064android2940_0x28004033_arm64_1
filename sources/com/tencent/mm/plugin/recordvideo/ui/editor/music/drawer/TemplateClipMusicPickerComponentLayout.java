package com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.j1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerTemplateClipRecommendFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ks0.c;
import ks0.f;
import os0.l;
import ph5.d0;
import pj3.a;
import pj3.e;
import qj3.d;
import xs0.b2;
import xs0.n0;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/drawer/TemplateClipMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerTemplateClipRecommendFragment;", "getDefaultTabFragmentInstance", "", "Lcom/tencent/maas/model/MJMusicInfo;", "musicList", "Loh5/f0;", "setLocalMJMusicInfoList", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class TemplateClipMusicPickerComponentLayout extends MusicPickerComponentLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateClipMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout, qj3.c
    public void f(d status, Bundle bundle) {
        f fVar;
        o.g(status, "status");
        super.f(status, bundle);
        if (status != y.f147021r || bundle == null) {
            return;
        }
        String string = bundle.getString("key_string_1", "");
        g gVarD = d();
        g1 g1Var = gVarD instanceof g1 ? (g1) gVarD : null;
        if (g1Var != null) {
            EditorAudioView.a aVar = g1Var.f146947o;
            a aVar2 = aVar instanceof a ? (a) aVar : null;
            if (aVar2 == null || (fVar = ((c) aVar2).f293847a.f293853e) == null) {
                return;
            }
            b2 b2Var = ((n0) fVar).f427416a;
            b2Var.t4(b2Var.b4().a(), string);
            Activity context = b2Var.getContext();
            o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((MaasSdkUIC) ((l) zVar.a((AppCompatActivity) context).c(l.class))).f65683m.f322081g = "";
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 5;
    }

    public MusicPickerTemplateClipRecommendFragment getDefaultTabFragmentInstance() {
        return (MusicPickerTemplateClipRecommendFragment) e(MusicPickerTemplateClipRecommendFragment.class);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return new int[]{5};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public g j() {
        return new g1(this, this, getDefaultSelectPageTabType());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a m() {
        j1 j1Var = new j1(this, this);
        g gVarD = d();
        j1Var.E = gVarD != null ? gVarD.j() : null;
        g gVarD2 = d();
        j1Var.F = gVarD2 != null ? gVarD2.f146949q : null;
        return j1Var;
    }

    public AudioCacheInfo o(MJMusicInfo it) {
        o.g(it, "it");
        AudioCacheInfo audioCacheInfoB = AudioCacheInfo.f146494J.b(it, 1);
        audioCacheInfoB.f146504p = 3;
        audioCacheInfoB.f146507s = true;
        return audioCacheInfoB;
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        bk3.g gVarG0;
        o.g(audioList, "audioList");
        MusicPickerTemplateClipRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            String str = "setLocalAudioList: size=" + audioList.size();
            String str2 = defaultTabFragmentInstance.f147093n;
            m2.j(str2, str, null);
            oj3.f fVar = defaultTabFragmentInstance.f147094o;
            if (fVar != null) {
                fVar.N0(audioList);
            }
            oj3.f fVar2 = defaultTabFragmentInstance.f147094o;
            AudioCacheInfo audioCacheInfo = (fVar2 == null || (gVarG0 = fVar2.G0()) == null) ? null : gVarG0.f16837d;
            if (audioCacheInfo != null) {
                String strA = audioCacheInfo.a();
                StringBuilder sb6 = new StringBuilder("tryPlayCurrentFirstAudio: now ");
                sb6.append(strA);
                sb6.append(' ');
                sb6.append(audioCacheInfo.f146508t);
                sb6.append(", old ");
                oj3.f fVar3 = defaultTabFragmentInstance.f147094o;
                sb6.append(fVar3 != null ? fVar3.I : null);
                m2.j(str2, sb6.toString(), null);
                audioCacheInfo.I = true;
                oj3.f fVar4 = defaultTabFragmentInstance.f147094o;
                if (o.b(strA, fVar4 != null ? fVar4.I : null)) {
                    oj3.f fVar5 = defaultTabFragmentInstance.f147094o;
                    if (fVar5 != null) {
                        fVar5.D0();
                    }
                } else {
                    oj3.f fVar6 = defaultTabFragmentInstance.f147094o;
                    if (fVar6 != null) {
                        fVar6.M0(audioCacheInfo.a());
                    }
                    e eVar = defaultTabFragmentInstance.f147056d;
                    if (eVar != null) {
                        e.c(eVar, 5, audioCacheInfo, true, false, 8, null);
                    }
                }
                WxRecyclerView wxRecyclerView = defaultTabFragmentInstance.f147057e;
                if (wxRecyclerView != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerTemplateClipRecommendFragment", "tryPlayCurrentFirstAudio", "()V", "Undefined", "scrollToPosition", "(I)V");
                    wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerTemplateClipRecommendFragment", "tryPlayCurrentFirstAudio", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
            }
        }
    }

    public final void setLocalMJMusicInfoList(List<? extends MJMusicInfo> musicList) {
        o.g(musicList, "musicList");
        ArrayList arrayList = new ArrayList(d0.q(musicList, 10));
        Iterator<T> it = musicList.iterator();
        while (it.hasNext()) {
            arrayList.add(o((MJMusicInfo) it.next()));
        }
        setLocalAudioList(arrayList);
    }
}
