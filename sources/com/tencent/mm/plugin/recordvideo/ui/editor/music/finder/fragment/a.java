package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.gr0;

/* loaded from: classes4.dex */
public final class a implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerLikeBgmFinderCgiFragment f147045a;

    /* renamed from: b */
    public final /* synthetic */ boolean f147046b;

    public a(MusicPickerLikeBgmFinderCgiFragment musicPickerLikeBgmFinderCgiFragment, boolean z16) {
        this.f147045a = musicPickerLikeBgmFinderCgiFragment;
        this.f147046b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        MusicPickerLikeBgmFinderCgiFragment musicPickerLikeBgmFinderCgiFragment = this.f147045a;
        boolean z16 = this.f147046b;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        gr0 gr0Var = (gr0) fVar.f66523d;
        boolean z17 = gr0Var.f400206e;
        com.tencent.mm.protobuf.g gVar = gr0Var.f400205d;
        LinkedList items = gr0Var.f400207f;
        o.f(items, "items");
        musicPickerLikeBgmFinderCgiFragment.e0(z16, i16, i17, str, z17, gVar, items);
        return null;
    }
}
