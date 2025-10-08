package com.tencent.mm.smiley;

import android.util.SparseArray;

/* loaded from: classes10.dex */
public abstract class b implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public z0 f182733a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f182734b;

    public b(int i16) {
        this.f182734b = new SparseArray(i16);
    }

    public abstract b a();

    public void b(z0 item, int i16, di5.a nodeCreator) {
        Object objInvoke;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(nodeCreator, "nodeCreator");
        if (i16 >= 0 && i16 < item.a().length) {
            int i17 = item.a()[i16];
            synchronized (this.f182734b) {
                objInvoke = (b1) this.f182734b.get(i17);
            }
            if (objInvoke == null) {
                objInvoke = nodeCreator.invoke();
                synchronized (this.f182734b) {
                    this.f182734b.put(i17, objInvoke);
                }
            }
            if (item.a().length - 1 > i16) {
                ((b) ((b1) objInvoke)).b(item, i16 + 1, nodeCreator);
            } else {
                ((b) ((b1) objInvoke)).f182733a = item;
            }
        }
    }

    public /* synthetic */ b(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 1 : i16);
    }
}
