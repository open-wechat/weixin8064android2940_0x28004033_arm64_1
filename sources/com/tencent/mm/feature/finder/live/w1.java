package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import org.json.JSONObject;
import wq4.jp1;
import wq4.m11;
import wq4.uz1;

/* loaded from: classes9.dex */
public final class w1 implements pp2.o4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v4 f63117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63118b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63119c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f63120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f63121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63122f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63123g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f63124h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f63125i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f63126j;

    public w1(v4 v4Var, String str, String str2, Context context, JSONObject jSONObject, String str3, String str4, int i16, pp2.m4 m4Var, pp2.m4 m4Var2) {
        this.f63117a = v4Var;
        this.f63118b = str;
        this.f63119c = str2;
        this.f63120d = context;
        this.f63121e = jSONObject;
        this.f63122f = str3;
        this.f63123g = str4;
        this.f63124h = i16;
        this.f63125i = m4Var;
        this.f63126j = m4Var2;
    }

    @Override // pp2.o4
    public void a(int i16, int i17, String str, m11 resp) {
        jp1 liveInfo;
        uz1 uz1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderObject finderObject = (FinderObject) resp.getCustom(1);
        jp1 liveInfo2 = finderObject != null ? finderObject.getLiveInfo() : null;
        v4 v4Var = this.f63117a;
        if (!v4Var.Je(liveInfo2, "auto")) {
            v4 v4Var2 = this.f63117a;
            FinderObject finderObject2 = (FinderObject) resp.getCustom(1);
            Context context = this.f63120d;
            String extraInfo = this.f63123g;
            kotlin.jvm.internal.o.f(extraInfo, "$extraInfo");
            v4.da(v4Var2, finderObject2, context, extraInfo, this.f63124h, i16, i17, str, this.f63125i, this.f63126j);
            return;
        }
        FinderObject finderObject3 = (FinderObject) resp.getCustom(1);
        long j16 = (finderObject3 == null || (liveInfo = finderObject3.getLiveInfo()) == null || (uz1Var = (uz1) liveInfo.getCustom(44)) == null) ? 0L : uz1Var.getLong(12);
        Context context2 = this.f63120d;
        if (j16 != 0) {
            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).aa(j16).j().K(new v1(v4Var, context2));
            return;
        }
        String str2 = this.f63118b;
        boolean z16 = str2 == null || str2.length() == 0;
        String str3 = this.f63122f;
        JSONObject jSONObject = this.f63121e;
        if (!z16) {
            String str4 = this.f63119c;
            if (!(str4 == null || str4.length() == 0)) {
                v4Var.ma((FinderObject) resp.getCustom(1), context2, jSONObject, str3 != null ? str3 : "");
                return;
            }
        }
        v4Var.sa((FinderObject) resp.getCustom(1), context2, jSONObject, str3 != null ? str3 : "");
    }
}
