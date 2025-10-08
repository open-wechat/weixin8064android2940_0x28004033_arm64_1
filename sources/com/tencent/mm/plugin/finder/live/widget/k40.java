package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k40 extends zk2.r6 implements e72.j {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f112295d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112296e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f112297f;

    public k40(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112295d = root;
        this.f112296e = basePlugin;
        this.f112297f = oh5.h.a(new j40(this));
        root.setOnClickListener(new i40(this));
        root.setVisibility(8);
    }

    @Override // e72.h, e72.o
    public void c() {
        this.f112295d.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icon_filled_voice_entrance), Integer.valueOf(R.string.f47572m02));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f112295d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f112295d.performClick();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    @Override // e72.h, e72.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g() {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r7.f112296e
            java.lang.Class<zd2.x0> r1 = zd2.x0.class
            androidx.lifecycle.c1 r0 = r0.P0(r1)
            zd2.x0 r0 = (zd2.x0) r0
            boolean r0 = r0.S3()
            r1 = 0
            if (r0 == 0) goto L6e
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r7.f112296e
            java.lang.Class<zd2.x0> r2 = zd2.x0.class
            androidx.lifecycle.c1 r0 = r0.P0(r2)
            zd2.x0 r0 = (zd2.x0) r0
            java.util.LinkedList r0 = r0.F
            if (r0 != 0) goto L33
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r7.f112296e
            java.lang.Class<zd2.l1> r2 = zd2.l1.class
            androidx.lifecycle.c1 r0 = r0.P0(r2)
            zd2.l1 r0 = (zd2.l1) r0
            kotlinx.coroutines.flow.i2 r0 = r0.f443906h
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            java.util.LinkedList r0 = (java.util.LinkedList) r0
        L33:
            r2 = 1
            if (r0 == 0) goto L6a
            monitor-enter(r0)
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L67
        L3b:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r4 == 0) goto L55
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L67
            r5 = r4
            wq4.gu1 r5 = (wq4.gu1) r5     // Catch: java.lang.Throwable -> L67
            int r5 = r5.getInteger(r1)     // Catch: java.lang.Throwable -> L67
            r6 = 2
            if (r5 != r6) goto L51
            r5 = r2
            goto L52
        L51:
            r5 = r1
        L52:
            if (r5 == 0) goto L3b
            goto L56
        L55:
            r4 = 0
        L56:
            monitor-exit(r0)
            wq4.gu1 r4 = (wq4.gu1) r4
            if (r4 == 0) goto L6a
            r0 = 3
            int r0 = r4.getInteger(r0)
            r3 = 8
            boolean r0 = ah0.v.y(r0, r3)
            goto L6b
        L67:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L6a:
            r0 = r1
        L6b:
            if (r0 == 0) goto L6e
            r1 = r2
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.k40.g():boolean");
    }

    @Override // zk2.r6
    public View i() {
        return this.f112295d.findViewById(R.id.qxt);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f112295d.findViewById(R.id.qs_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 18;
    }
}
