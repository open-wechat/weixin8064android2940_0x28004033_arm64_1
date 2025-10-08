package qw4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import dl.f00;
import h21.b5;
import h21.m3;
import java.util.LinkedList;
import nt0.n8;
import vt0.s0;
import wq4.p56;

/* loaded from: classes7.dex */
public abstract class c0 {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(str);
        if (b5VarDa != null && b5VarDa.D0() != null) {
            return b5VarDa.field_appId;
        }
        m2.e("MicroMsg.AppBrandServiceHelper", "attr is null or getAppInfo return null", null);
        return null;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(str);
        if (b5VarDa != null && b5VarDa.D0() != null) {
            return b5VarDa.D0().f258300m;
        }
        m2.e("MicroMsg.AppBrandServiceHelper", "attr is null or getAppInfo return null", null);
        return null;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(str);
        if (b5VarDa != null) {
            return b5VarDa.field_nickname;
        }
        m2.e("MicroMsg.AppBrandServiceHelper", "attr is null or getAppInfo return null", null);
        return null;
    }

    public static void d(Context context, String str, boolean z16) {
        UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
        f00 f00Var = updateWxaOptionsEvent.f52268g;
        f00Var.f212766a = str;
        f00Var.f212767b = z16 ? 2 : 1;
        f00Var.f212768c = 2;
        updateWxaOptionsEvent.e();
        LinkedList linkedList = new LinkedList();
        p56 p56Var = new p56();
        p56Var.f407133f = str;
        p56Var.f407132e = z16 ? 1 : 0;
        p56Var.f407131d = 3;
        linkedList.add(p56Var);
        n8.e().a(1176, new a0(context, str, z16));
        ((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).getClass();
        n8.e().g(new s0(linkedList));
    }
}
