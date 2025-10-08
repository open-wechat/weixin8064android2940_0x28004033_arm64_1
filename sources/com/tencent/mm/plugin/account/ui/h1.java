package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f69573e;

    public h1(int i16, Context context) {
        this.f69572d = i16;
        this.f69573e = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = this.f69572d;
        int i17 = i16 & 1;
        Context context = this.f69573e;
        if (i17 != 0) {
            g4Var.f(1, context.getString(R.string.f48595hv2));
        }
        if ((i16 & 2) != 0) {
            g4Var.f(2, context.getString(R.string.f48596hv3));
        }
        if ((i16 & 4) != 0) {
            g4Var.f(4, context.getString(R.string.f48594hv1));
        }
        if ((i16 & 8) > 0) {
            g4Var.f(8, context.getString(R.string.l8m));
        }
    }
}
