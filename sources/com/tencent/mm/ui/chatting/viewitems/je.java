package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class je implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191572d;

    public je(ge geVar, nx4.c cVar) {
        this.f191572d = cVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        nx4.c cVar = this.f191572d;
        g4Var.d(291, cVar.q().getColor(R.color.f36314a31), cVar.q().getString(R.string.f46841b40));
    }
}
