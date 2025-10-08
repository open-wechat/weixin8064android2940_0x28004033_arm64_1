package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f0 implements rt.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f172822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f172823f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f172824g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f172825h;

    public f0(String str, Context context, h0 h0Var, String str2, String str3) {
        this.f172821d = str;
        this.f172822e = context;
        this.f172823f = h0Var;
        this.f172824g = str2;
        this.f172825h = str3;
    }

    @Override // rt.e0
    public void U(String str) throws NoSuchAlgorithmException {
        String str2 = this.f172821d;
        if (str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewShrotcutManager", "notifyChanged avatar(%s).", str);
            ((LinkedList) j0.f172918a).remove(this);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().n(this);
            Context context = this.f172822e;
            Bitmap bitmapF = j0.f(context, str2);
            h0 h0Var = this.f172823f;
            if (bitmapF == null || bitmapF.isRecycled()) {
                if (h0Var != null) {
                    h0Var.a(str2, false);
                    return;
                }
                return;
            }
            Intent intentC = j0.c(this.f172822e, this.f172821d, this.f172824g, this.f172825h, bitmapF, true);
            if (intentC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "intent is null", null);
                if (h0Var != null) {
                    h0Var.a(str2, false);
                    return;
                }
                return;
            }
            ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
            qi1.c.a(context, intentC, null, null, false);
            if (h0Var != null) {
                h0Var.a(str2, true);
            }
        }
    }
}
