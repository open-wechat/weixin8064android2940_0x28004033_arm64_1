package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.a04;
import wq4.ky0;
import wq4.mx3;
import wq4.zd2;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class tp implements pp2.ta {

    /* renamed from: f, reason: collision with root package name */
    public static final qp f125102f = new qp(null);

    /* renamed from: a, reason: collision with root package name */
    public final Context f125103a;

    /* renamed from: b, reason: collision with root package name */
    public final String f125104b;

    /* renamed from: c, reason: collision with root package name */
    public final int f125105c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f125106d;

    /* renamed from: e, reason: collision with root package name */
    public final long f125107e;

    public tp(Context context, String str, int i16, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f125103a = context;
        this.f125104b = str;
        this.f125105c = i16;
        this.f125106d = z16;
        this.f125107e = j16;
    }

    public final String b(int i16, long j16) {
        Intent intent;
        String stringExtra;
        lf0.g gVar = new lf0.g();
        Context context = this.f125103a;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (intent = mMActivity.getIntent()) != null && (stringExtra = intent.getStringExtra("key_extra_info")) != null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("LiveLogoAssistant", "getChnlExtra origin chnl_extra:".concat(stringExtra), null);
                gVar = new lf0.g(wk5.i0.r(stringExtra, ";", ",", false));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("LiveLogoAssistant", th6, "", new Object[0]);
            }
        }
        try {
            String strA = sf2.m2.f355463f.a().a(j16);
            if (strA.length() > 0) {
                gVar.h("feed_ad_report_info", strA);
            }
            gVar.o("icon_type", i16);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiveLogoAssistant", e16, "", new Object[0]);
            return "";
        }
    }

    public void c(boolean z16, boolean z17, FinderObject finderObject, int i16) {
        zd2 object_extend;
        ky0 ky0Var;
        String str = this.f125104b;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveLogoAssistant", "[LiveLogoAssistant]click live icon but username is empty!", null);
            return;
        }
        Context context = this.f125103a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int i17 = ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).f126830m;
        Intent intent = new Intent();
        intent.putExtra("key_enter_live_param_visitor_enter_scene", 5);
        int i18 = xb5.z.f422320a;
        intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 2);
        long j16 = this.f125107e;
        intent.putExtra("KEY_ENTER_LIVE_PARAM_FROM_OBJECT_ID", j16);
        intent.putExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", z17);
        String strB = b(i16, j16);
        intent.putExtra("key_chnl_extra", strB);
        com.tencent.mm.sdk.platformtools.m2.j("LiveLogoAssistant", "set fromObjectId:" + ah0.v.t(j16) + ", chnlExtra:" + strB, null);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.valueOf(z16));
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(i17));
        zg0Var.set(6, mx3Var);
        a04 a04Var = new a04();
        a04Var.set(2, finderObject != null ? finderObject.getSessionBuffer() : null);
        a04Var.set(3, (finderObject == null || (object_extend = finderObject.getObject_extend()) == null || (ky0Var = (ky0) object_extend.getCustom(7)) == null) ? null : ky0Var.getString(0));
        com.tencent.mm.sdk.platformtools.m2.j("LiveLogoAssistant", "fromObjectId:" + ah0.v.t(j16) + ", jumperSessionBuffer:" + a04Var.getString(2), null);
        StringBuilder sb6 = new StringBuilder("finderForwardSource:");
        sb6.append(a04Var.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j("LiveLogoAssistant", sb6.toString(), null);
        zg0Var.set(7, a04Var);
        ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ga(this.f125103a, intent, this.f125104b, null, zg0Var, new rp(this, intent, i17, finderObject, strB));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r40, com.tencent.mm.protocal.protobuf.FinderObject r41, int r42, boolean r43, long r44, java.lang.String r46) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.tp.d(java.lang.String, com.tencent.mm.protocal.protobuf.FinderObject, int, boolean, long, java.lang.String):void");
    }

    public /* synthetic */ tp(Context context, String str, int i16, boolean z16, long j16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, str, i16, z16, (i17 & 16) != 0 ? 0L : j16);
    }
}
