package com.tencent.mm.plugin.finder.view;

import android.animation.ObjectAnimator;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes3.dex */
public final class mi {

    /* renamed from: a */
    public ObjectAnimator f124642a;

    /* renamed from: b */
    public li f124643b;

    /* renamed from: c */
    public ObjectAnimator f124644c;

    /* renamed from: d */
    public li f124645d;

    public final void a(String tag, String msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j(tag.concat("(Debug)"), msg, null);
        }
    }
}
