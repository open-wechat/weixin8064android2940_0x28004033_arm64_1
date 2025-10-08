package com.tencent.mm.plugin.finder.service;

import g32.n6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.e54;
import wq4.eq0;
import wq4.h54;
import wq4.l54;

/* loaded from: classes2.dex */
public final class z0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f118827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.u f118828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f118829f;

    public z0(String str, di5.u uVar, a1 a1Var) {
        this.f118827d = str;
        this.f118828e = uVar;
        this.f118829f = a1Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        byte[] bArr;
        byte[] byteArray;
        rg0.j1.d().s(8460, this);
        if (i16 == 0 && i17 == 0 && (n1Var instanceof n6)) {
            n6 n6Var = (n6) n1Var;
            if (kotlin.jvm.internal.o.b(n6Var.f235597g, this.f118827d)) {
                di5.u uVar = this.f118828e;
                LinkedList linkedListQ = n6Var.Q();
                this.f118829f.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedListQ) {
                    if (obj instanceof nj2.c) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    nj2.c cVar = (nj2.c) it.next();
                    l54 l54Var = cVar.f311859d;
                    String str2 = l54Var.f403773s;
                    String str3 = l54Var.f403775u;
                    int i18 = l54Var.f403776v;
                    int i19 = l54Var.f403762e;
                    String str4 = l54Var.f403761d;
                    e54 e54Var = cVar.f311860e;
                    String str5 = e54Var != null ? e54Var.f397934d : null;
                    String str6 = l54Var.f403769o;
                    h54 h54Var = l54Var.B;
                    String str7 = h54Var != null ? h54Var.f400543d : null;
                    byte[] byteArray2 = l54Var.toByteArray();
                    kotlin.jvm.internal.o.f(byteArray2, "toByteArray(...)");
                    if (e54Var != null) {
                        byteArray = e54Var.toByteArray();
                        bArr = byteArray2;
                    } else {
                        bArr = byteArray2;
                        byteArray = null;
                    }
                    arrayList2.add(new com.tencent.mm.plugin.finder.feed.model.c(str2, str3, i18, i19, str4, str5, str6, str7, bArr, byteArray));
                }
                com.tencent.mm.modelbase.o oVar = n6Var.f235599i;
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                Integer numValueOf = Integer.valueOf(((eq0) fVar).f398388h);
                Boolean boolValueOf = Boolean.valueOf(n6Var.T());
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                e54 e54Var2 = ((eq0) fVar2).f398390m;
                Integer numValueOf2 = e54Var2 != null ? Integer.valueOf(e54Var2.f397941n) : null;
                com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                com.tencent.mm.protobuf.g gVar = ((eq0) fVar3).f398387g;
                com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                e54 e54Var3 = ((eq0) fVar4).f398390m;
                uVar.K(arrayList2, numValueOf, boolValueOf, numValueOf2, gVar, e54Var3 != null ? e54Var3.toByteArray() : null, n6Var.R());
            }
        }
    }
}
