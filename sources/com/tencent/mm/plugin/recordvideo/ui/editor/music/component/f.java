package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class f implements pj3.e {

    /* renamed from: a */
    public final /* synthetic */ g f146939a;

    /* renamed from: b */
    public final /* synthetic */ z f146940b;

    public f(g gVar, z zVar) {
        this.f146939a = gVar;
        this.f146940b = zVar;
    }

    @Override // pj3.e
    public void a() {
        g gVar = this.f146939a;
        EditorAudioView.a aVar = gVar.f146947o;
        if (aVar != null) {
            aVar.a();
        }
        ck3.a aVar2 = gVar.f146945m;
        AudioCacheInfo audioCacheInfo = aVar2.f24599b;
        if (audioCacheInfo == null) {
            return;
        }
        int i16 = aVar2.f24598a;
        String strA = audioCacheInfo.a();
        Iterator it = gVar.c(audioCacheInfo, i16).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            pj3.f fVar = (pj3.f) ((LinkedHashMap) gVar.f146946n).get(Integer.valueOf(iIntValue));
            if (fVar != null) {
                fVar.f(iIntValue, strA);
            }
        }
    }

    @Override // pj3.e
    public void b(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        EditorAudioView.a aVar = this.f146939a.f146947o;
        if (aVar != null) {
            aVar.b(info);
        }
    }

    @Override // pj3.e
    public void d(int i16, pj3.f fVar) {
        this.f146939a.f146946n.put(Integer.valueOf(i16), fVar);
    }

    @Override // pj3.e
    public void e(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17) {
        g gVar = this.f146939a;
        if (z16) {
            if (audioCacheInfo != null) {
                gVar.m(i16, audioCacheInfo, z17);
                return;
            }
            return;
        }
        String str = gVar.f146944i;
        StringBuilder sb6 = new StringBuilder("onSelectMusic: false, same=");
        ck3.a aVar = gVar.f146945m;
        sb6.append(kotlin.jvm.internal.o.b(aVar.f24599b, audioCacheInfo));
        m2.j(str, sb6.toString(), null);
        if (audioCacheInfo == null || !kotlin.jvm.internal.o.b(aVar.f24599b, audioCacheInfo)) {
            return;
        }
        gVar.h(null, false);
        gVar.h(aVar.f24599b, false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_boolean", true);
        this.f146940b.f(y.f147018o, bundle);
    }

    @Override // pj3.e
    public void f() {
        g gVar = this.f146939a;
        EditorAudioView.a aVar = gVar.f146947o;
        if (aVar != null) {
            aVar.n(false, null);
        }
        gVar.h(null, true);
    }

    @Override // pj3.e
    public void g(AudioCacheInfo audioCacheInfo, int i16, View view, boolean z16, boolean z17, Bundle bundle) {
        String str;
        if (audioCacheInfo == null || audioCacheInfo.f146504p <= 0) {
            return;
        }
        switch (i16) {
            case 1:
            case 4:
            case 7:
            case 8:
                str = "recommend";
                break;
            case 2:
            case 9:
                str = "like";
                break;
            case 3:
            case 10:
                str = oa.a.SEARCH;
                break;
            case 5:
            case 6:
            default:
                str = "";
                break;
        }
        String str2 = str;
        EditorAudioView.a aVar = this.f146939a.f146947o;
        if (aVar != null) {
            aVar.i(audioCacheInfo, str2, view, z17, z16, bundle);
        }
    }
}
