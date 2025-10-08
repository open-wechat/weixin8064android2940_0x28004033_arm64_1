package com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.d64;
import wq4.er0;
import wq4.f64;

/* loaded from: classes4.dex */
public final class g implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ MusicPickerLikeBgmFragment f147102a;

    /* renamed from: b */
    public final /* synthetic */ boolean f147103b;

    public g(MusicPickerLikeBgmFragment musicPickerLikeBgmFragment, boolean z16) {
        this.f147102a = musicPickerLikeBgmFragment;
        this.f147103b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LinkedList linkedList = new LinkedList();
        LinkedList<d64> items = ((f64) fVar.f66523d).f398832f;
        kotlin.jvm.internal.o.f(items, "items");
        ArrayList arrayList = new ArrayList();
        for (d64 d64Var : items) {
            er0 er0Var = new er0();
            er0Var.f398432d = d64Var;
            er0Var.f398433e = -1;
            arrayList.add(er0Var);
        }
        linkedList.addAll(arrayList);
        MusicPickerLikeBgmFragment musicPickerLikeBgmFragment = this.f147102a;
        boolean z16 = this.f147103b;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        f64 f64Var = (f64) fVar.f66523d;
        musicPickerLikeBgmFragment.e0(z16, i16, i17, str, f64Var.f398831e, f64Var.f398830d, linkedList);
        return null;
    }
}
