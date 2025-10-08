package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wq4.nv1;
import wq4.yp0;
import yc2.n4;

/* loaded from: classes3.dex */
public final class k3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f117749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f117750b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n3 f117751c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f117752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f117753e;

    public k3(b4 b4Var, int i16, n3 n3Var, w2 w2Var, int i17) {
        this.f117749a = b4Var;
        this.f117750b = i16;
        this.f117751c = n3Var;
        this.f117752d = w2Var;
        this.f117753e = i17;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            this.f117749a.f117646s = (nv1) ((yp0) fVar.f66523d).getCustom(1);
            int i16 = this.f117753e;
            w2 w2Var = this.f117752d;
            n3 n3Var = this.f117751c;
            int i17 = this.f117750b;
            if (i17 == 1) {
                n3Var.x(w2Var, i16);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.m(context, context.getString(R.string.f47257nf3));
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y00.w0 w0Var = (y00.w0) mVarC;
                n4 n4Var = n4.f434173f;
                String str = n3Var.f117774d;
                Context context2 = n3Var.f117776f;
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).f126830m);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notice_type", 2);
                y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, null, null, null, jSONObject.toString(), 0L, 0, null, 61408, null);
            } else if (i17 == 2) {
                n3Var.x(w2Var, i16);
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.h(context3, context3.getString(R.string.cn8));
                bv4.m mVarC2 = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                y00.w0 w0Var2 = (y00.w0) mVarC2;
                n4 n4Var2 = n4.f434174g;
                String str2 = n3Var.f117774d;
                Context context4 = n3Var.f117776f;
                kotlin.jvm.internal.o.g(context4, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context4 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strValueOf2 = String.valueOf(((jz) zVar2.a((AppCompatActivity) context4).a(jz.class)).f126830m);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("notice_type", 2);
                y00.w0.f4(w0Var2, n4Var2, str2, 0L, 0, strValueOf2, null, null, null, null, null, null, null, jSONObject2.toString(), 0L, 0, null, 61408, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
