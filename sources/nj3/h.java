package nj3;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.p;
import fj3.u;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public abstract class h extends c {

    /* renamed from: h */
    public final String f311874h;

    /* renamed from: i */
    public l f311875i;

    /* renamed from: m */
    public p f311876m;

    /* renamed from: n */
    public final oh5.g f311877n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i16) {
        super(context, i16);
        o.g(context, "context");
        this.f311874h = "MicroMsg.MusicPickerDrawer[" + hashCode() + ']';
        this.f311877n = oh5.h.a(new g(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void back() throws Resources.NotFoundException {
        m2.j(this.f311874h, "back: ", null);
        u uVar = this.f311869f;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
    }

    public abstract MusicPickerComponentLayout c();

    public final MusicPickerComponentLayout d() {
        return (MusicPickerComponentLayout) ((n) this.f311877n).getValue();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void destroy() {
        m2.j(this.f311874h, "destroy", null);
        d().i();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public EditorAudioView.a getCallback() {
        return null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean getMuteOrigin() {
        if (((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) d().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class)) == null) {
            return false;
        }
        int i16 = a0.f146897a;
        return !r0.g(2);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public boolean getWithMusic() {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) d().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class);
        if (uVar == null) {
            return false;
        }
        int i16 = a0.f146897a;
        return uVar.g(1);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void reset() {
        m2.j(this.f311874h, "reset: ", null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setCallback(EditorAudioView.a aVar) {
        d().setBehaviorCallback(aVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setMuteOrigin(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setOnVisibleChangeCallback(l lVar) {
        this.f311875i = lVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setWithMusic(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void toggleLyrics(boolean z16) {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) d().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class);
        if (uVar != null) {
            com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.p(uVar, z16, false, false, 2, null);
            if (!z16 || uVar.g(1)) {
                return;
            }
            uVar.m();
        }
    }
}
