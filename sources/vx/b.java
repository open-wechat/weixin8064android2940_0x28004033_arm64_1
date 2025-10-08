package vx;

import android.content.Intent;
import bv4.n0;
import di5.l;
import vr.q1;

/* loaded from: classes10.dex */
public final class b implements bz.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f387050a;

    public b(l lVar) {
        this.f387050a = lVar;
    }

    @Override // bz.d
    public boolean a(int i16, int i17, Intent intent) {
        if (4360 != i16) {
            return false;
        }
        if (-1 != i17) {
            return true;
        }
        ((m01.b) ((q1) n0.c(q1.class))).aa(new a(this.f387050a));
        return true;
    }
}
