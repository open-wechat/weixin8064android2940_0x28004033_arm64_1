package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class f1 implements pj3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f146941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f146942b;

    public f1(g1 g1Var, z zVar) {
        this.f146941a = g1Var;
        this.f146942b = zVar;
    }

    @Override // pj3.e
    public void d(int i16, pj3.f fVar) {
        this.f146941a.f146946n.put(Integer.valueOf(i16), fVar);
    }

    @Override // pj3.e
    public void e(int i16, AudioCacheInfo audioCacheInfo, boolean z16, boolean z17) {
        g1 g1Var = this.f146941a;
        if (z16) {
            if (audioCacheInfo != null) {
                g1Var.m(i16, audioCacheInfo, z17);
                return;
            }
            return;
        }
        m2.j(g1Var.f146950r, "onSelectMusic: false, same=" + kotlin.jvm.internal.o.b(g1Var.f146945m.f24599b, audioCacheInfo), null);
        if (audioCacheInfo == null || !kotlin.jvm.internal.o.b(g1Var.f146945m.f24599b, audioCacheInfo)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_boolean", true);
        this.f146942b.f(y.f147018o, bundle);
    }

    @Override // pj3.e
    public void g(AudioCacheInfo audioCacheInfo, int i16, View view, boolean z16, boolean z17, Bundle bundle) {
        g1 g1Var = this.f146941a;
        String str = g1Var.f146950r;
        EditorAudioView.a aVar = g1Var.f146947o;
        if (aVar != null) {
            aVar.i(audioCacheInfo, String.valueOf(i16), view, z17, z16, bundle);
        }
    }
}
