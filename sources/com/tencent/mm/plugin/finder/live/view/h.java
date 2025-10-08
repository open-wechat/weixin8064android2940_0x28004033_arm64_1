package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Rect;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f109979a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f109980b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f109981c;

    public h(LinkedHashMap micUserMap, Rect playViewRect, LinkedList dataList) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        kotlin.jvm.internal.o.g(playViewRect, "playViewRect");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f109979a = micUserMap;
        this.f109980b = playViewRect;
        this.f109981c = dataList;
    }
}
