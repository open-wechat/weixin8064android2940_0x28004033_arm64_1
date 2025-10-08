package com.tencent.mm.plugin.ball.service;

import android.util.SparseArray;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes13.dex */
public class h0 implements ji1.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f87741b;

    public h0(s sVar, BallInfo ballInfo) {
        this.f87741b = sVar;
        this.f87740a = ballInfo;
    }

    @Override // ji1.l0
    public void a() {
        SparseArray sparseArray = this.f87741b.f87806e;
        Set set = (Set) sparseArray.get(this.f87740a.f87634d);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ji1.i0) it.next()).a();
            }
        }
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it5 = set2.iterator();
            while (it5.hasNext()) {
                ((ji1.i0) it5.next()).a();
            }
        }
    }

    @Override // ji1.l0
    public void b() {
        s.D0(this.f87741b, this.f87740a, false);
    }

    @Override // ji1.l0
    public void d() {
        s.D0(this.f87741b, this.f87740a, true);
    }
}
