package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class zz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final zz f120779d = new zz();

    public zz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(600, "snap \u654f\u611f\u5ea6", null);
        aVar.a("TIMELINE_SNAP_THRESHOLD", ph5.c0.i(1, 300, 600, 1200, 2400, 4800, 6000), ph5.c0.i("1", "300", "600", "1200", "2400", "4800", "6000"));
        return aVar;
    }
}
