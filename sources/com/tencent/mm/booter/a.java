package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.l5;

/* loaded from: classes13.dex */
public class a implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f60382a;

    public a(b bVar) {
        this.f60382a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        if (i16 == 0) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.booter.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60383d.f60382a.b();
                }
            });
        } else if (i16 == 1 || i16 == 2) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.booter.a$$b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60384d.f60382a.a();
                }
            });
        }
    }
}
