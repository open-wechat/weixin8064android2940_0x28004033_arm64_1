package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.y;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerMaasRecommendFragment;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import ei3.k;
import java.util.List;
import jj3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qj3.d;
import uj3.a;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010J\u0016\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/finder/view/FinderRecordMusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/MusicPickerComponentLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/music/fragment/MusicPickerMaasRecommendFragment;", "getDefaultTabFragmentInstance", "", "getPageTypeArray", "", "getDefaultSelectPageTabType", "Ljj3/b;", "setupInfo", "Loh5/f0;", "setupConfig", "", "Lcom/tencent/mm/plugin/recordvideo/model/audio/AudioCacheInfo;", "audioList", "setLocalAudioList", "", "newPermission", "setMicPermission", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRecordOriginPermissionCheckListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderRecordMusicPickerComponentLayout extends MusicPickerComponentLayout {

    /* renamed from: g, reason: collision with root package name */
    public boolean f147053g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f147054h;

    /* renamed from: i, reason: collision with root package name */
    public final String f147055i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRecordMusicPickerComponentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f147055i = "MicroMsg.Finder.RecordMusicPickerComponentLayout";
    }

    private final MusicPickerMaasRecommendFragment getDefaultTabFragmentInstance() {
        return (MusicPickerMaasRecommendFragment) e(MusicPickerMaasRecommendFragment.class);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout, qj3.c
    public void f(d status, Bundle bundle) {
        p pVar;
        o.g(status, "status");
        if (status == y.f147020q && bundle != null) {
            int i16 = bundle.getInt("key_option_type");
            boolean z16 = bundle.getBoolean("key_boolean", false);
            m2.j(this.f147055i, "statusChange: type " + i16 + ", isCurrentSelect:" + z16, null);
            g gVarD = d();
            a aVar = gVarD instanceof a ? (a) gVarD : null;
            if (aVar != null && (pVar = aVar.f373435s) != null) {
                pVar.invoke(Integer.valueOf(i16), Boolean.valueOf(z16));
            }
        }
        super.f(status, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int getDefaultSelectPageTabType() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public int[] getPageTypeArray() {
        return new int[]{getDefaultSelectPageTabType(), getLikeTabType()};
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public g j() {
        return new a(this, this, getDefaultSelectPageTabType());
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout
    public void n(boolean z16, boolean z17) {
        super.n(z16, z17);
        this.f147054h = !z17;
    }

    public final void setLocalAudioList(List<AudioCacheInfo> audioList) {
        o.g(audioList, "audioList");
        MusicPickerMaasRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.n0(audioList);
        }
    }

    public final void setMicPermission(boolean z16) {
        m2.j(this.f147055i, "setMicPermission " + z16, null);
        u uVar = (u) c(u.class);
        if (uVar != null) {
            int i16 = a0.f146897a;
            uVar.t(2, z16);
        }
        if (this.f147053g || !z16) {
            return;
        }
        this.f147053g = z16;
        n(true, this.f147054h);
    }

    public final void setRecordOriginPermissionCheckListener(di5.a aVar) {
        g gVarD = d();
        a aVar2 = gVarD instanceof a ? (a) gVarD : null;
        if (aVar2 == null) {
            return;
        }
        aVar2.f373435s = new ak3.a(aVar);
    }

    public final void setupConfig(b setupInfo) {
        o.g(setupInfo, "setupInfo");
        m2.j(this.f147055i, "setupConfig: ", null);
        boolean z16 = setupInfo.f280428b;
        k kVar = setupInfo.f280429c;
        if (z16) {
            kVar.f221640d = false;
        }
        setupLyricsGroup(kVar.f221638b);
        n(kVar.f221640d, kVar.f221639c);
        u uVar = (u) c(u.class);
        if (uVar != null) {
            String strR = is4.a.r(uVar.f146916g, R.string.g0w);
            o.f(strR, "getString(...)");
            uVar.i().setText(strR);
            uVar.t(2, this.f147053g);
        }
        MusicPickerMaasRecommendFragment defaultTabFragmentInstance = getDefaultTabFragmentInstance();
        if (defaultTabFragmentInstance != null) {
            defaultTabFragmentInstance.p0(setupInfo.f280427a);
        }
    }
}
