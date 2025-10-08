package ks0;

import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import di5.l;
import kotlin.jvm.internal.o;
import lq1.v;
import os0.i;

/* loaded from: classes6.dex */
public final class c implements pj3.a {

    /* renamed from: a */
    public final /* synthetic */ e f293847a;

    public c(e eVar) {
        this.f293847a = eVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        e eVar = this.f293847a;
        l lVar = eVar.f293852d;
        if (lVar != null) {
            lVar.invoke(new i(null, Boolean.valueOf(z16), 1, null));
        }
        EditorAudioView.a aVar = eVar.f293854f;
        if (aVar != null) {
            aVar.g(z16);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void i(AudioCacheInfo audioCacheInfo, String sourceTabType, View view, boolean z16, boolean z17, Bundle bundle) {
        o.g(sourceTabType, "sourceTabType");
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(view, "bgm_panel_song_item");
        aVar.da(view, new a(audioCacheInfo, sourceTabType));
        e eVar = this.f293847a;
        aVar.Cd(view, 40, new b(eVar, "bgm_panel_song_item"));
        EditorAudioView.a aVar2 = eVar.f293854f;
        if (aVar2 != null) {
            aVar2.i(audioCacheInfo, sourceTabType, view, z16, z17, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        o(audioCacheInfo, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void n(boolean z16, AudioCacheInfo audioCacheInfo) {
        EditorAudioView.a aVar = this.f293847a.f293854f;
        if (aVar != null) {
            aVar.n(z16, audioCacheInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r7, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c r8) {
        /*
            r6 = this;
            ks0.e r0 = r6.f293847a
            java.lang.String r1 = r0.f293855g
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onAudioSelected: new:"
            r2.<init>(r3)
            r3 = 0
            if (r7 == 0) goto L12
            java.lang.String r4 = r7.C
            goto L13
        L12:
            r4 = r3
        L13:
            r2.append(r4)
            java.lang.String r4 = " cur:"
            r2.append(r4)
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r4 = r0.f293857i
            if (r4 == 0) goto L22
            java.lang.String r4 = r4.C
            goto L23
        L22:
            r4 = r3
        L23:
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            r1 = 2
            if (r7 == 0) goto L60
            java.lang.String r2 = r7.C
            int r2 = r2.length()
            if (r2 != 0) goto L3a
            r2 = 1
            goto L3b
        L3a:
            r2 = 0
        L3b:
            if (r2 == 0) goto L46
            java.lang.String r7 = r0.f293855g
            java.lang.String r8 = "onAudioSelected: mjMusicId null"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r3)
            return
        L46:
            di5.l r2 = r0.f293852d
            if (r2 == 0) goto L54
            os0.i r4 = new os0.i
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.<init>(r5, r3, r1, r3)
            r2.invoke(r4)
        L54:
            di5.p r2 = r0.f293851c
            if (r2 == 0) goto L60
            java.lang.String r4 = r7.C
            r2.invoke(r4, r8)
            oh5.f0 r8 = oh5.f0.f319900a
            goto L61
        L60:
            r8 = r3
        L61:
            if (r8 != 0) goto L78
            di5.l r8 = r0.f293852d
            if (r8 == 0) goto L71
            os0.i r2 = new os0.i
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r2.<init>(r4, r3, r1, r3)
            r8.invoke(r2)
        L71:
            java.lang.String r8 = r0.f293855g
            java.lang.String r1 = "clear music"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r1, r3)
        L78:
            if (r7 == 0) goto L7d
            java.lang.String r8 = r7.C
            goto L7e
        L7d:
            r8 = r3
        L7e:
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r1 = r0.f293857i
            if (r1 == 0) goto L84
            java.lang.String r3 = r1.C
        L84:
            boolean r8 = kotlin.jvm.internal.o.b(r8, r3)
            if (r8 != 0) goto L91
            com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView$a r8 = r0.f293854f
            if (r8 == 0) goto L91
            r8.j(r7)
        L91:
            r0.f293857i = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ks0.c.o(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c):void");
    }
}
