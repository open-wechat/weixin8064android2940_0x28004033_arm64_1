package com.tencent.liteav.videobase.utils;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList<Runnable> f28322a = new LinkedList<>();

    public final void a() {
        LinkedList linkedList;
        synchronized (this.f28322a) {
            if (this.f28322a.isEmpty()) {
                linkedList = null;
            } else {
                linkedList = new LinkedList(this.f28322a);
                this.f28322a.clear();
            }
        }
        while (linkedList != null && !linkedList.isEmpty()) {
            ((Runnable) linkedList.removeFirst()).run();
        }
    }
}
