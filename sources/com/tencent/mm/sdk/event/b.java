package com.tencent.mm.sdk.event;

import androidx.lifecycle.c1;
import androidx.lifecycle.y;

/* loaded from: classes9.dex */
public abstract class b extends c1 {

    /* renamed from: d */
    public final at4.g f181879d = new a();

    public final void A3(y lifecycleOwner, String threadTag, at4.a observer) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(threadTag, "threadTag");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f181879d.observe(lifecycleOwner, threadTag, observer);
    }

    public final void B3(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f181879d.notify(data);
    }
}
