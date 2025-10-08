package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class s0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f175757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175758e;

    public s0(Context context, int i16) {
        this.f175757d = context;
        this.f175758e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Context context = this.f175757d;
        g4Var.l(1, context.getString(R.string.hr_), R.raw.bottomsheet_icon_transmit, false);
        if (z8.l()) {
            g4Var.l(2, context.getString(R.string.hra), R.raw.bottomsheet_icon_moment, false);
        }
        int i16 = this.f175758e;
        if (2 == i16 || 5 == i16) {
            return;
        }
        g4Var.l(0, context.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, false);
    }
}
