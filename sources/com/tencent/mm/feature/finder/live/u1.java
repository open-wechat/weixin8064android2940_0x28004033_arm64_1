package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import org.json.JSONObject;
import wq4.jp1;
import wq4.uz1;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class u1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v4 f63060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63061b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63062c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f63063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f63064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63065f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63066g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f63067h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f63068i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f63069j;

    public u1(v4 v4Var, String str, String str2, Context context, JSONObject jSONObject, String str3, String str4, int i16, pp2.m4 m4Var, pp2.m4 m4Var2) {
        this.f63060a = v4Var;
        this.f63061b = str;
        this.f63062c = str2;
        this.f63063d = context;
        this.f63064e = jSONObject;
        this.f63065f = str3;
        this.f63066g = str4;
        this.f63067h = i16;
        this.f63068i = m4Var;
        this.f63069j = m4Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 liveInfo;
        uz1 uz1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        jp1 liveInfo2 = finderObject != null ? finderObject.getLiveInfo() : null;
        v4 v4Var = this.f63060a;
        boolean zJe = v4Var.Je(liveInfo2, "auto");
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zJe) {
            v4 v4Var2 = this.f63060a;
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            Context context = this.f63063d;
            String extraInfo = this.f63066g;
            kotlin.jvm.internal.o.f(extraInfo, "$extraInfo");
            v4.da(v4Var2, finderObject2, context, extraInfo, this.f63067h, fVar.f66520a, fVar.f66521b, fVar.f66522c, this.f63068i, this.f63069j);
            return f0Var;
        }
        FinderObject finderObject3 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        long j16 = (finderObject3 == null || (liveInfo = finderObject3.getLiveInfo()) == null || (uz1Var = (uz1) liveInfo.getCustom(44)) == null) ? 0L : uz1Var.getLong(12);
        Context context2 = this.f63063d;
        if (j16 != 0) {
            ma5.g gVarJ = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).aa(j16).j();
            gVarJ.K(new t1(v4Var, context2));
            return gVarJ;
        }
        String str = this.f63061b;
        boolean z16 = str == null || str.length() == 0;
        String str2 = this.f63065f;
        JSONObject jSONObject = this.f63064e;
        if (!z16) {
            String str3 = this.f63062c;
            if (!(str3 == null || str3.length() == 0)) {
                v4Var.ma((FinderObject) ((wz0) fVar.f66523d).getCustom(2), context2, jSONObject, str2 != null ? str2 : "");
                return f0Var;
            }
        }
        v4Var.sa((FinderObject) ((wz0) fVar.f66523d).getCustom(2), context2, jSONObject, str2 != null ? str2 : "");
        return f0Var;
    }
}
