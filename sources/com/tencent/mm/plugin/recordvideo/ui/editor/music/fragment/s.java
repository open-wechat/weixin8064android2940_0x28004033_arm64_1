package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;

/* loaded from: classes12.dex */
public final class s implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerSearchFragment f147113d;

    public s(MusicPickerSearchFragment musicPickerSearchFragment) {
        this.f147113d = musicPickerSearchFragment;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f147113d.j0(view, i16, holder);
    }
}
