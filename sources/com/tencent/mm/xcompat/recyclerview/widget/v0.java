package com.tencent.mm.xcompat.recyclerview.widget;

import android.database.Observable;

/* loaded from: classes3.dex */
public class v0 extends Observable {
    public void a() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).a();
        }
    }

    public void b(int i16, int i17) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((w0) ((Observable) this).mObservers.get(size)).b(i16, i17);
        }
    }
}
