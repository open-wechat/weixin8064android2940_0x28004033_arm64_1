package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165220d;

    public h(j jVar, d dVar) {
        this.f165220d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f165220d.f165231h = w6.O(String.format("%s/%s", o1.f(1).l(), "app.html"), 0, -1);
    }
}
