package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class e1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f146938a;

    public e1(g1 g1Var) {
        this.f146938a = g1Var;
    }

    public void a(jk3.i newMode, String mjMusicId) {
        String strA;
        kotlin.jvm.internal.o.g(newMode, "newMode");
        kotlin.jvm.internal.o.g(mjMusicId, "mjMusicId");
        g1 g1Var = this.f146938a;
        AudioCacheInfo audioCacheInfo = g1Var.f146951s.f24601b;
        String str = audioCacheInfo != null ? audioCacheInfo.C : null;
        if (x8.K0(str) || !kotlin.jvm.internal.o.b(str, mjMusicId)) {
            m2.e(g1Var.f146950r, "onMusicSwitchModeUpdate: failed id not match loading " + str + ", " + mjMusicId, null);
            return;
        }
        String str2 = g1Var.f146950r;
        newMode.toString();
        ck3.b bVar = g1Var.f146951s;
        int i16 = bVar.f24600a;
        AudioCacheInfo audioCacheInfo2 = bVar.f24601b;
        if (newMode instanceof jk3.g) {
            jk3.g gVar = (jk3.g) newMode;
            g1Var.getClass();
            if (audioCacheInfo2 == null || (strA = audioCacheInfo2.a()) == null) {
                return;
            }
            Iterator it = g1Var.c(audioCacheInfo2, i16).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                pj3.f fVar = (pj3.f) ((LinkedHashMap) g1Var.f146946n).get(Integer.valueOf(iIntValue));
                if (fVar != null) {
                    fVar.e(iIntValue, strA, gVar);
                }
            }
            return;
        }
        if (newMode instanceof jk3.h) {
            ck3.a aVar = g1Var.f146945m;
            g1Var.e(aVar.f24599b, aVar.f24598a);
            ck3.b bVar2 = g1Var.f146951s;
            g1Var.g(bVar2.f24601b, bVar2.f24600a);
            ck3.b bVar3 = g1Var.f146951s;
            g1Var.n(bVar3.f24600a, bVar3.f24601b);
            ck3.b bVar4 = g1Var.f146951s;
            bVar4.f24600a = -1;
            bVar4.f24601b = null;
            g1Var.l(g1Var.f146945m.f24599b);
        }
    }
}
