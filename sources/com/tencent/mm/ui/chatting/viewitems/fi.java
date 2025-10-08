package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class fi implements xp4.k0 {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f191031a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f191032b;

    /* renamed from: c */
    public final /* synthetic */ rn0.q0 f191033c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191034d;

    /* renamed from: e */
    public final /* synthetic */ int f191035e;

    /* renamed from: f */
    public final /* synthetic */ yh f191036f;

    public fi(yh yhVar, WeakReference weakReference, WeakReference weakReference2, rn0.q0 q0Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f191036f = yhVar;
        this.f191031a = weakReference;
        this.f191032b = weakReference2;
        this.f191033c = q0Var;
        this.f191034d = i8Var;
        this.f191035e = i16;
    }

    @Override // xp4.p3
    public void onFinish() {
        WeakReference weakReference = this.f191031a;
        if (weakReference.get() != null) {
            WeakReference weakReference2 = this.f191032b;
            if (weakReference2.get() != null) {
                this.f191036f.n0((ph) weakReference.get(), (nh) weakReference2.get(), this.f191033c, this.f191034d, this.f191035e, true);
            }
        }
    }

    @Override // xp4.p3
    public void onStart() {
    }
}
