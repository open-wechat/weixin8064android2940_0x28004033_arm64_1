package com.tencent.mm.plugin.finder.feed;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;
import wq4.kr0;

/* loaded from: classes2.dex */
public final class fm implements gj2.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final String f100886d;

    /* renamed from: e */
    public final al2 f100887e;

    /* renamed from: f */
    public pm f100888f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f100889g;

    /* renamed from: h */
    public final ArrayList f100890h;

    /* renamed from: i */
    public final ArrayList f100891i;

    /* renamed from: m */
    public boolean f100892m;

    /* renamed from: n */
    public long f100893n;

    /* renamed from: o */
    public boolean f100894o;

    /* renamed from: p */
    public boolean f100895p;

    public fm(String username, al2 currentReportObj) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(currentReportObj, "currentReportObj");
        this.f100886d = username;
        this.f100887e = currentReportObj;
        this.f100890h = new ArrayList();
        this.f100891i = new ArrayList();
        this.f100893n = SystemClock.uptimeMillis();
        this.f100894o = true;
        this.f100895p = true;
    }

    public final void c(boolean z16, int i16) {
        this.f100893n = SystemClock.uptimeMillis();
        this.f100892m = z16;
        rg0.j1.d().g(new g32.c6(this.f100886d, this.f100889g, i16, this.f100887e));
    }

    public final ArrayList e(LinkedList linkedList, int i16) {
        ArrayList arrayList = new ArrayList();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(new sf2.h4((kr0) it.next(), 2, i16));
            }
        }
        return arrayList;
    }

    @Override // gj2.a
    public void onDetach() {
        rg0.j1.d().s(6850, this);
        rg0.j1.d().s(6495, this);
        rg0.j1.d().s(4078, this);
        this.f100891i.clear();
        this.f100890h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0289  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r18, int r19, java.lang.String r20, com.tencent.mm.modelbase.n1 r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.fm.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
