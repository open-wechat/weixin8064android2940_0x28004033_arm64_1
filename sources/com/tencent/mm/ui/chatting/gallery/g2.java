package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class g2 implements rj.h {

    /* renamed from: a */
    public final /* synthetic */ n2 f188943a;

    public g2(n2 n2Var) {
        this.f188943a = n2Var;
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "preRemoveCallback %s", (String) obj);
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        n2 n2Var = this.f188943a;
        if (n2Var.f189185s.indexOfKey(bitmap.hashCode()) >= 0) {
            return;
        }
        LinkedList linkedList = n2Var.f189184r;
        if (linkedList.contains(Integer.valueOf(bitmap.hashCode()))) {
            linkedList.remove(Integer.valueOf(bitmap.hashCode()));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "recycle bitmap:%s", bitmap.toString());
            bitmap.recycle();
        }
    }
}
