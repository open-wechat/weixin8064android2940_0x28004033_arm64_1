package com.tencent.mm.pluginsdk.ui.span;

import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class e0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f180736d;

    public e0(String[] strArr) {
        this.f180736d = strArr;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        while (true) {
            String[] strArr = this.f180736d;
            if (i16 >= strArr.length) {
                return;
            }
            g4Var.f(i16, strArr[i16]);
            i16++;
        }
    }
}
