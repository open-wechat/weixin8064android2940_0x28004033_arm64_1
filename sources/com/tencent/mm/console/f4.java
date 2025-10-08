package com.tencent.mm.console;

import android.content.Intent;
import android.view.View;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class f4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int i16;
        List<View> allViews$matrix_android_lib_release = OverlayWindowLifecycleOwner.INSTANCE.getAllViews$matrix_android_lib_release();
        ArrayList arrayList = new ArrayList(ph5.d0.q(allViews$matrix_android_lib_release, 10));
        Iterator<T> it = allViews$matrix_android_lib_release.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(vi.j0.f381932a.a((View) it.next(), 0));
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        for (String str : (String[]) array) {
        }
    }
}
