package qj2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import cm3.i;
import d05.z;
import e64.j0;
import e64.s1;
import e64.u1;
import e64.v1;
import kotlin.jvm.internal.o;
import q80.a1;
import s44.d1;
import tl3.l;
import wk5.n0;

/* loaded from: classes9.dex */
public final class f extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, String TAG) {
        super(str, TAG);
        o.g(TAG, "TAG");
    }

    @Override // qj2.d, s44.o0
    public d1 a() {
        return null;
    }

    @Override // qj2.d, s44.o0
    public boolean d(Context context, Bundle bundle) {
        j0 j0Var = this.f351847b;
        if (j0Var == null || !o.b(j0Var.f219189d, "14")) {
            return false;
        }
        String str = j0Var.f219192g;
        if (!(str == null || n0.K(str))) {
            byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
            u1 u1Var = new u1();
            u1Var.parseFrom(bArrDecode);
            s1 s1Var = u1Var.f219356f;
            if (!(s1Var != null && s1Var.f219336d == 0)) {
                String str2 = s1Var != null ? s1Var.f219337e : null;
                if (!(str2 == null || str2.length() == 0)) {
                    m mVarC = bv4.n0.c(a1.class);
                    o.f(mVarC, "getService(...)");
                    o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    String string = bundle != null ? bundle.getString("userName", "") : "";
                    o.f(string, "getClickUserName(...)");
                    i iVar = new i();
                    s1 s1Var2 = u1Var.f219356f;
                    iVar.f25290o = s1Var2 != null ? s1Var2.f219336d : 0L;
                    String str3 = s1Var2 != null ? s1Var2.f219337e : null;
                    iVar.f25291p = str3 != null ? str3 : "";
                    v1 v1Var = u1Var.f219355e;
                    iVar.f25292q = v1Var != null ? v1Var.f219360d : 0;
                    z zVar = z.f207384a;
                    if (!(activity instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((xo2.f) ((yp2.b) zVar.a((AppCompatActivity) activity).c(yp2.b.class))).B3(7, new l(1, 10, string, iVar, activity, false));
                }
            }
            return false;
        }
        return true;
    }

    @Override // qj2.d, s44.o0
    public CharSequence i() {
        return "";
    }

    @Override // qj2.d, s44.o0
    public boolean p(FrameLayout container) {
        o.g(container, "container");
        return false;
    }
}
