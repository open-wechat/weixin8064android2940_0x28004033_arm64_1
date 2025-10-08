package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes2.dex */
public final class e implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ j f114287d;

    public e(j jVar) {
        this.f114287d = jVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        j jVar = this.f114287d;
        if (jVar.f114324q == 0) {
            u7.m(jVar.getContext(), jVar.getContext().getResources().getString(R.string.emv));
        } else {
            u7.m(jVar.getContext(), jVar.getContext().getResources().getString(R.string.emu));
        }
    }
}
