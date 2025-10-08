package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ya implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f188372d;

    public ya(pb pbVar, Context context) {
        this.f188372d = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Context context = this.f188372d;
        g4Var.f(0, context.getString(R.string.gce));
        g4Var.f(1, context.getString(R.string.gcd));
    }
}
