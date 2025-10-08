package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class mc implements sc {
    @Override // com.tencent.mm.ui.sc, oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        Iterator it = ((zq.c) zq.g.f(uc.class)).all().iterator();
        while (it.hasNext()) {
            if (((uc) ((zq.q) it.next()).get()).b(context, str, intent, i16, o7Var)) {
                return true;
            }
        }
        return false;
    }
}
