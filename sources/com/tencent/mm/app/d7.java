package com.tencent.mm.app;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.j9;
import nt0.jd;

/* loaded from: classes8.dex */
public abstract class d7 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f50705a;

    public static void a(Context context) {
        z6 z6Var = new z6();
        String strR = jd.r("funcs_title");
        if (strR.equals("funcs_title")) {
            strR = null;
        }
        String strR2 = jd.r("funcs_content");
        if (strR2.equals("funcs_content")) {
            strR2 = null;
        }
        String strR3 = jd.r("funcs_url");
        String str = strR3.equals("funcs_url") ? null : strR3;
        if (strR == null) {
            strR = context.getString(R.string.f46754ap1);
        }
        z6Var.f182100a = strR;
        if (strR2 == null) {
            strR2 = context.getString(R.string.aoy);
        }
        z6Var.f182101b = strR2;
        z6Var.f182102c = context.getString(R.string.f46753ap0);
        z6Var.f182104e = new b7(z6Var);
        z6Var.f182106g = new a7(z6Var);
        if (!TextUtils.isEmpty(str)) {
            z6Var.f182103d = context.getString(R.string.aoz);
            z6Var.f182105f = new c7(str, context, z6Var);
        }
        j9.f182305c = z6Var;
    }
}
