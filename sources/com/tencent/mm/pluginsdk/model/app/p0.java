package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import nt0.n8;

/* loaded from: classes7.dex */
public class p0 implements mp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i8 f178773a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f178774b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f178775c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178776d;

    public p0(i8 i8Var, String str, long j16, String str2) {
        this.f178773a = i8Var;
        this.f178774b = str;
        this.f178775c = j16;
        this.f178776d = str2;
    }

    @Override // mp4.d
    public void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        boolean zK0 = x8.K0(str4);
        i8 i8Var = this.f178773a;
        if (!zK0) {
            j5 j5VarMa = l5.ma();
            String str7 = this.f178774b;
            long j17 = this.f178775c;
            String str8 = this.f178776d;
            i8Var.getType();
            j5VarMa.getClass();
            n8.e().g(new x3(str7, j17, str8, str4));
            return;
        }
        i8Var.C1(5);
        ms.a.e(i8Var.getMsgId(), ms.a.c(0, 0, str, 727));
        ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        i8 i8Var2 = new i8();
        i8Var2.h1(g9.o(i8Var2.V0()));
        i8Var2.G1(i8Var2.V0());
        i8Var2.g1(str);
        i8Var2.setType(10000);
        i8Var2.C1(6);
        i8Var2.p1(0);
        ((k8) n8.b().v()).Ka(i8Var2);
    }
}
