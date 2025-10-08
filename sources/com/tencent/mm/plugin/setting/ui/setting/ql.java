package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class ql implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f151940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sl f151941e;

    public ql(sl slVar, int i16) {
        this.f151941e = slVar;
        this.f151940d = i16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        sl slVar = this.f151941e;
        g4Var.f(0, slVar.f152017a.getString(R.string.iz6));
        if (!com.tencent.mm.ui.oj.A()) {
            g4Var.f(1, slVar.f152017a.getString(this.f151940d == 0 ? R.string.iz8 : R.string.iz7));
        }
    }
}
