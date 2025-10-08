package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.util.Pair;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f175966d;

    public f4(ArrayList arrayList) {
        this.f175966d = arrayList;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        ArrayList arrayList = this.f175966d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            g4Var.f(i16, (CharSequence) ((Pair) arrayList.get(i16)).second);
        }
    }
}
