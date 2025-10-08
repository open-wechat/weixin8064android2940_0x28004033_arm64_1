package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class j0 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ a1 f146958d;

    public j0(a1 a1Var) {
        this.f146958d = a1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        a1 a1Var = this.f146958d;
        oj3.c cVar = a1Var.f146913y;
        if (cVar != null && cVar.H0(i16) == 1) {
            bk3.g gVar = (bk3.g) holder.f20435i;
            AudioCacheInfo audioCacheInfo = gVar.f16837d;
            audioCacheInfo.f146511w = i16;
            String strA = audioCacheInfo.a();
            m2.j(a1Var.l(), "onMusicItemClick: position: " + i16 + ", " + strA, null);
            oj3.c cVar2 = a1Var.f146913y;
            if (kotlin.jvm.internal.o.b(cVar2 != null ? cVar2.I : null, strA)) {
                pj3.e eVar = a1Var.E;
                if (eVar != null) {
                    pj3.e.c(eVar, a1Var.j(), gVar.f16837d, false, false, 8, null);
                }
            } else {
                pj3.e eVar2 = a1Var.E;
                if (eVar2 != null) {
                    eVar2.e(a1Var.j(), gVar.f16837d, true, a1Var.p());
                }
                oj3.c cVar3 = a1Var.f146913y;
                if (cVar3 != null) {
                    cVar3.M0(strA);
                }
            }
            ek3.a.a(ek3.a.f221951a, a1Var.E, a1Var.j(), gVar, view, true, false, null, 96, null);
        }
    }
}
