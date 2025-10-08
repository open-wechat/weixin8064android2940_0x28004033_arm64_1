package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.util.SparseArray;

/* loaded from: classes10.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SparseArray f181063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mn0.h f181064e;

    public a4(i4 i4Var, SparseArray sparseArray, mn0.h hVar) {
        this.f181063d = sparseArray;
        this.f181064e = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "begin do recycled", null);
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f181063d;
            if (i16 >= sparseArray.size()) {
                sparseArray.clear();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "clear drawable cache", null);
                this.f181064e.clear();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "end do recycled", null);
                return;
            }
            Bitmap bitmap = (Bitmap) sparseArray.valueAt(i16);
            if (bitmap != null) {
                bitmap.toString();
                bitmap.recycle();
            }
            i16++;
        }
    }
}
