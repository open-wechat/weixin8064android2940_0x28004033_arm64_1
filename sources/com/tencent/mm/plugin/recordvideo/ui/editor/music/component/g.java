package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.i34;

/* loaded from: classes12.dex */
public class g extends b {

    /* renamed from: h, reason: collision with root package name */
    public final int f146943h;

    /* renamed from: i, reason: collision with root package name */
    public final String f146944i;

    /* renamed from: m, reason: collision with root package name */
    public final ck3.a f146945m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f146946n;

    /* renamed from: o, reason: collision with root package name */
    public EditorAudioView.a f146947o;

    /* renamed from: p, reason: collision with root package name */
    public final f f146948p;

    /* renamed from: q, reason: collision with root package name */
    public final e f146949q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ViewGroup parent, z status, int i16) {
        super(parent, status);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f146943h = i16;
        this.f146944i = "MicroMsg.MusicCallbackComponent";
        this.f146945m = new ck3.a(0, null, 3, null);
        this.f146946n = new LinkedHashMap();
        this.f146948p = new f(this, status);
        this.f146949q = new e(this);
    }

    public static void i(g gVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        EditorAudioView.a aVar;
        ArrayList<ii3.h> arrayList;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onToggleLyricsCallback");
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        gVar.getClass();
        StringBuilder sb6 = new StringBuilder("onToggleLyricsCallback: ");
        sb6.append(z16);
        sb6.append(", currentMusicKey:");
        ck3.a aVar2 = gVar.f146945m;
        AudioCacheInfo audioCacheInfo = aVar2.f24599b;
        sb6.append(audioCacheInfo != null ? audioCacheInfo.a() : null);
        m2.j(gVar.f146944i, sb6.toString(), null);
        EditorAudioView.a aVar3 = gVar.f146947o;
        if (aVar3 != null) {
            AudioCacheInfo audioCacheInfo2 = aVar2.f24599b;
            ArrayList arrayList2 = new ArrayList();
            if (audioCacheInfo2 != null && (arrayList = audioCacheInfo2.f146498g) != null) {
                for (ii3.h hVar : arrayList) {
                    i34 i34Var = new i34();
                    i34Var.f401311d = hVar.f270351a;
                    i34Var.f401312e = hVar.f270352b;
                    arrayList2.add(i34Var);
                }
            }
            aVar3.d(z16, arrayList2);
        }
        if (z17 && (aVar = gVar.f146947o) != null) {
            aVar.toggleLyrics(z16);
        }
        if (z16 && z18) {
            gVar.g(aVar2.f24599b, aVar2.f24598a);
        }
    }

    public final List c(AudioCacheInfo audioCacheInfo, int i16) {
        boolean z16 = true;
        List listK = ph5.c0.k(Integer.valueOf(i16));
        int i17 = this.f146943h;
        if (i16 != i17) {
            listK.add(Integer.valueOf(i17));
        } else {
            Integer numValueOf = audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146504p) : null;
            if (numValueOf != null && numValueOf.intValue() == 10) {
                listK.add(2);
            } else if (numValueOf != null && numValueOf.intValue() == 11) {
                listK.add(3);
            } else if (numValueOf != null && numValueOf.intValue() == 12) {
                listK.add(9);
            } else {
                if ((numValueOf == null || numValueOf.intValue() != 13) && (numValueOf == null || numValueOf.intValue() != 14)) {
                    z16 = false;
                }
                if (z16) {
                    listK.add(10);
                }
            }
        }
        return listK;
    }

    public boolean d(int i16) {
        return false;
    }

    public final void e(AudioCacheInfo audioCacheInfo, int i16) {
        String strA;
        if (audioCacheInfo == null || (strA = audioCacheInfo.a()) == null) {
            return;
        }
        Iterator it = c(audioCacheInfo, i16).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            pj3.f fVar = (pj3.f) ((LinkedHashMap) this.f146946n).get(Integer.valueOf(iIntValue));
            if (fVar != null) {
                fVar.c(iIntValue, strA);
            }
        }
    }

    public final void g(AudioCacheInfo audioCacheInfo, int i16) {
        String strA;
        if (audioCacheInfo == null || (strA = audioCacheInfo.a()) == null) {
            return;
        }
        Iterator it = c(audioCacheInfo, i16).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            pj3.f fVar = (pj3.f) ((LinkedHashMap) this.f146946n).get(Integer.valueOf(iIntValue));
            if (fVar != null) {
                fVar.b(iIntValue, strA);
            }
        }
    }

    public void h(AudioCacheInfo audioCacheInfo, boolean z16) {
        AudioCacheInfo audioCacheInfo2;
        String strA;
        AudioCacheInfo audioCacheInfo3;
        String strA2;
        ck3.a aVar = this.f146945m;
        AudioCacheInfo audioCacheInfo4 = aVar.f24599b;
        String strA3 = audioCacheInfo != null ? audioCacheInfo.a() : null;
        AudioCacheInfo audioCacheInfo5 = aVar.f24599b;
        kotlin.jvm.internal.o.b(strA3, audioCacheInfo5 != null ? audioCacheInfo5.a() : null);
        EditorAudioView.a aVar2 = this.f146947o;
        if (aVar2 != null) {
            aVar2.j(audioCacheInfo);
        }
        int i16 = aVar.f24598a;
        Map map = this.f146946n;
        if (audioCacheInfo == null && (audioCacheInfo3 = aVar.f24599b) != null && audioCacheInfo3 != null && (strA2 = audioCacheInfo3.a()) != null) {
            Iterator it = c(audioCacheInfo3, i16).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                pj3.f fVar = (pj3.f) ((LinkedHashMap) map).get(Integer.valueOf(iIntValue));
                if (fVar != null) {
                    fVar.f(iIntValue, strA2);
                }
            }
        }
        if (audioCacheInfo != null) {
            AudioCacheInfo audioCacheInfo6 = aVar.f24599b;
            if (kotlin.jvm.internal.o.b(audioCacheInfo6 != null ? audioCacheInfo6.a() : null, audioCacheInfo.a())) {
                g(aVar.f24599b, i16);
            }
        }
        if (!z16 || audioCacheInfo != null || (audioCacheInfo2 = aVar.f24599b) == null || (strA = audioCacheInfo2.a()) == null) {
            return;
        }
        Iterator it5 = c(audioCacheInfo2, i16).iterator();
        while (it5.hasNext()) {
            int iIntValue2 = ((Number) it5.next()).intValue();
            pj3.f fVar2 = (pj3.f) ((LinkedHashMap) map).get(Integer.valueOf(iIntValue2));
            if (fVar2 != null) {
                fVar2.d(iIntValue2, strA);
            }
        }
    }

    public pj3.e j() {
        return this.f146948p;
    }

    public final void l(AudioCacheInfo audioCacheInfo) {
        boolean z16 = false;
        if (audioCacheInfo != null && audioCacheInfo.f146506r) {
            ArrayList arrayList = audioCacheInfo.f146498g;
            if (arrayList != null && (arrayList.isEmpty() ^ true)) {
                z16 = true;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_boolean", z16);
        this.f337608d.f(y.f147019p, bundle);
    }

    public void m(int i16, AudioCacheInfo audioCacheInfo, boolean z16) {
        ck3.a aVar = this.f146945m;
        AudioCacheInfo audioCacheInfo2 = aVar.f24599b;
        if (!kotlin.jvm.internal.o.b(audioCacheInfo2 != null ? audioCacheInfo2.a() : null, audioCacheInfo != null ? audioCacheInfo.a() : null)) {
            e(aVar.f24599b, aVar.f24598a);
        }
        int i17 = this.f146943h;
        if (i16 != i17 && !d(i16)) {
            pj3.f fVar = (pj3.f) ((LinkedHashMap) this.f146946n).get(Integer.valueOf(i17));
            if (fVar != null) {
                fVar.a(i16, audioCacheInfo, z16, true, i17, true);
            }
        }
        n(i16, audioCacheInfo);
        h(aVar.f24599b, false);
        l(audioCacheInfo);
    }

    public final void n(int i16, AudioCacheInfo audioCacheInfo) {
        StringBuilder sb6 = new StringBuilder("updateCurrentSelectDataOnAudioSelect\u300c");
        sb6.append(audioCacheInfo != null ? audioCacheInfo.f146508t : null);
        sb6.append("\u300d, ");
        sb6.append(audioCacheInfo != null ? audioCacheInfo.a() : null);
        m2.j(this.f146944i, sb6.toString(), null);
        ck3.a aVar = this.f146945m;
        aVar.f24599b = audioCacheInfo;
        aVar.f24598a = i16;
    }
}
