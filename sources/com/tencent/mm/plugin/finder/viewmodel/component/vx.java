package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class vx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f128137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f128138e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx(t21.h hVar, qy qyVar) {
        super(0);
        this.f128137d = hVar;
        this.f128138e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        t21.c cVar;
        t21.h hVar = this.f128137d;
        if (hVar != null && hVar.f360317a != null) {
            qy qyVar = this.f128138e;
            if (qyVar.H != 3) {
                ArrayList arrayListF3 = qyVar.F3();
                t21.h hVar2 = this.f128137d;
                synchronized (arrayListF3) {
                    int i17 = 0;
                    i16 = -1;
                    for (Object obj : arrayListF3) {
                        int i18 = i17 + 1;
                        String str = null;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        qw qwVar = (qw) obj;
                        t21.c cVar2 = hVar2.f360317a;
                        String str2 = cVar2 != null ? cVar2.f360311i : null;
                        t21.h hVar3 = qwVar.f127536a;
                        if (hVar3 != null && (cVar = hVar3.f360317a) != null) {
                            str = cVar.f360311i;
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.D0(str2, str)) {
                            i16 = i17;
                        }
                        i17 = i18;
                    }
                }
                if (i16 != -1 && i16 > 0 && i16 < this.f128138e.F3().size()) {
                    this.f128138e.F3().remove(i16);
                    this.f128138e.E3().notifyItemRemoved(i16);
                }
                if (this.f128138e.F3().isEmpty()) {
                    this.f128138e.L3(1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
