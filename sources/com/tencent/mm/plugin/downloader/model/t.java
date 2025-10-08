package com.tencent.mm.plugin.downloader.model;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t implements Iterator {

    /* renamed from: d */
    public int f91786d = 0;

    public t(u uVar, s sVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f91786d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f91786d;
        this.f91786d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.game.model.silent_download.m.INSTANCE;
        }
        if (i16 == 1) {
            return av2.h0.INSTANCE;
        }
        if (i16 == 2) {
            return com.tencent.mm.plugin.appbrand.jsapi.appdownload.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
