package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class g1 extends g {

    /* renamed from: r */
    public final String f146950r;

    /* renamed from: s */
    public final ck3.b f146951s;

    /* renamed from: t */
    public final e1 f146952t;

    /* renamed from: u */
    public final f1 f146953u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(ViewGroup parent, z status, int i16) {
        super(parent, status, i16);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f146950r = "MicroMsg.TemplateClipMusicCallbackComponent";
        this.f146951s = new ck3.b(0, null, 3, null);
        this.f146952t = new e1(this);
        this.f146953u = new f1(this, status);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g
    public void h(AudioCacheInfo audioCacheInfo, boolean z16) {
        AudioCacheInfo audioCacheInfo2;
        ck3.a aVar = this.f146945m;
        AudioCacheInfo audioCacheInfo3 = aVar.f24599b;
        String strA = audioCacheInfo != null ? audioCacheInfo.a() : null;
        AudioCacheInfo audioCacheInfo4 = aVar.f24599b;
        kotlin.jvm.internal.o.b(strA, audioCacheInfo4 != null ? audioCacheInfo4.a() : null);
        EditorAudioView.a aVar2 = this.f146947o;
        pj3.a aVar3 = aVar2 instanceof pj3.a ? (pj3.a) aVar2 : null;
        if (aVar3 != null) {
            ((ks0.c) aVar3).o(audioCacheInfo, this.f146952t);
        }
        int i16 = aVar.f24598a;
        if (audioCacheInfo == null && (audioCacheInfo2 = aVar.f24599b) != null) {
            e(audioCacheInfo2, i16);
        }
        if (audioCacheInfo != null) {
            AudioCacheInfo audioCacheInfo5 = aVar.f24599b;
            if (kotlin.jvm.internal.o.b(audioCacheInfo5 != null ? audioCacheInfo5.a() : null, audioCacheInfo.a())) {
                g(aVar.f24599b, i16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g
    public pj3.e j() {
        return this.f146953u;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g
    public void m(int i16, AudioCacheInfo audioCacheInfo, boolean z16) {
        StringBuilder sb6 = new StringBuilder("setCurrentSelectedAudio: loading ");
        ck3.b bVar = this.f146951s;
        AudioCacheInfo audioCacheInfo2 = bVar.f24601b;
        sb6.append(audioCacheInfo2 != null ? audioCacheInfo2.a() : null);
        sb6.append(", new ");
        sb6.append(audioCacheInfo != null ? audioCacheInfo.a() : null);
        m2.j(this.f146950r, sb6.toString(), null);
        AudioCacheInfo audioCacheInfo3 = bVar.f24601b;
        if (!kotlin.jvm.internal.o.b(audioCacheInfo3 != null ? audioCacheInfo3.a() : null, audioCacheInfo != null ? audioCacheInfo.a() : null)) {
            e(bVar.f24601b, bVar.f24600a);
            bVar.f24601b = audioCacheInfo;
            bVar.f24600a = i16;
        }
        EditorAudioView.a aVar = this.f146947o;
        pj3.a aVar2 = aVar instanceof pj3.a ? (pj3.a) aVar : null;
        if (aVar2 != null) {
            ((ks0.c) aVar2).o(audioCacheInfo, this.f146952t);
        }
    }
}
