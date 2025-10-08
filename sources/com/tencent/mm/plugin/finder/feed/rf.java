package com.tencent.mm.plugin.finder.feed;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class rf extends b75.c {

    /* renamed from: b, reason: collision with root package name */
    public final int f103061b;

    /* renamed from: d, reason: collision with root package name */
    public int f103063d;

    /* renamed from: h, reason: collision with root package name */
    public ib2.f f103067h;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f103062c = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f103064e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f103065f = "";

    /* renamed from: g, reason: collision with root package name */
    public be2.a f103066g = be2.a.f14702f;

    public rf(int i16) {
        this.f103061b = i16;
    }

    @Override // b75.c
    public int a() {
        return this.f103062c.size();
    }

    @Override // b75.c
    public Object b(int i16) {
        Object obj = this.f103062c.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    @Override // b75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(int r8, java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.rf.c(int, java.lang.Object):android.view.View");
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((l92.a) this.f103062c.get(i16)).f296807b;
    }
}
