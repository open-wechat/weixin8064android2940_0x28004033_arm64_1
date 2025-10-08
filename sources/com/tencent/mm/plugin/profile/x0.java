package com.tencent.mm.plugin.profile;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class x0 implements pv0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f145519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f145520b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f145521c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f145522d;

    public x0(String str, AtomicInteger atomicInteger, ArrayList arrayList, di5.l lVar) {
        this.f145519a = str;
        this.f145520b = atomicInteger;
        this.f145521c = arrayList;
        this.f145522d = lVar;
    }

    @Override // pv0.g
    public void a(boolean z16, int i16) {
        StringBuilder sb6 = new StringBuilder("download ");
        sb6.append(i16);
        sb6.append(" at ");
        String str = this.f145519a;
        sb6.append(str);
        sb6.append(", succeed: ");
        sb6.append(z16);
        sb6.append(", downloading: ");
        AtomicInteger atomicInteger = this.f145520b;
        sb6.append(atomicInteger.get());
        m2.j("MicroMsg.ProfileUtilsKt", sb6.toString(), null);
        ArrayList arrayList = this.f145521c;
        if (z16) {
            arrayList.add(str);
        }
        if (atomicInteger.addAndGet(-1) <= 0) {
            m2.j("MicroMsg.ProfileUtilsKt", "onSuccess with download finished, " + arrayList, null);
            this.f145522d.invoke(arrayList);
        }
    }
}
