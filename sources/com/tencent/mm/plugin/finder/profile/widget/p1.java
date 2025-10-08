package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wq4.nv1;
import wq4.yp0;
import yc2.n4;

/* loaded from: classes2.dex */
public final class p1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f117797a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f117798b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f117799c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f117800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f117801e;

    public p1(s1 s1Var, String str, int i16, boolean z16, boolean z17) {
        this.f117797a = s1Var;
        this.f117798b = str;
        this.f117799c = i16;
        this.f117800d = z16;
        this.f117801e = z17;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            s1 s1Var = this.f117797a;
            rj.l lVar = s1Var.f117852e;
            String str = this.f117798b;
            com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) lVar.get(str);
            if (j2Var != null) {
                j2Var.C = (nv1) ((yp0) fVar.f66523d).getCustom(1);
            }
            AppCompatActivity activity = s1Var.f117849b;
            boolean z16 = this.f117801e;
            boolean z17 = this.f117800d;
            int i16 = this.f117799c;
            if (i16 == 1) {
                s1Var.n(str, z17, z16);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.m(context, context.getString(R.string.f47258nf4));
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                n4 n4Var = n4.f434173f;
                String str2 = this.f117798b;
                kotlin.jvm.internal.o.g(activity, "activity");
                String strValueOf = String.valueOf(((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notice_type", 2);
                y00.w0.f4((y00.w0) mVarC, n4Var, str2, 0L, 0, strValueOf, null, null, null, null, null, null, null, jSONObject.toString(), 0L, 0, null, 61408, null);
            } else if (i16 == 2) {
                s1Var.n(str, z17, z16);
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.h(context2, context2.getString(R.string.cn8));
                bv4.m mVarC2 = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                n4 n4Var2 = n4.f434174g;
                String str3 = this.f117798b;
                kotlin.jvm.internal.o.g(activity, "activity");
                String strValueOf2 = String.valueOf(((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("notice_type", 2);
                y00.w0.f4((y00.w0) mVarC2, n4Var2, str3, 0L, 0, strValueOf2, null, null, null, null, null, null, null, jSONObject2.toString(), 0L, 0, null, 61408, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
