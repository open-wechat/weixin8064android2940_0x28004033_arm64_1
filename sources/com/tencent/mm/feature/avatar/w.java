package com.tencent.mm.feature.avatar;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class w extends bv4.w implements rt.z, rt.c0, rt.a0 {
    public Bitmap Ba(String str, boolean z16) {
        return com.tencent.mm.modelavatar.g.b(str, z16, -1, null);
    }

    public rt.j0 Ca() {
        return b1.ma();
    }

    public p1 Fa() {
        return com.tencent.mm.pluginsdk.ui.u.c();
    }

    public void Ia(String str) {
        q0 q0VarQ0 = b1.ma().q0(str);
        if (q0VarQ0 != null && str.equals(q0VarQ0.e())) {
            q0VarQ0.f66416g = 0;
            q0VarQ0.f66418i = 64;
            b1.ma().x0(q0VarQ0);
        }
    }

    public void Ka(String str) {
        if (x8.K0(str)) {
            return;
        }
        String str2 = str + "@fb";
        q0 q0VarQ0 = b1.ma().q0(str2);
        if (q0VarQ0 != null && str2.equals(q0VarQ0.e()) && 3 == q0VarQ0.f66411b) {
            return;
        }
        if (q0VarQ0 == null) {
            q0VarQ0 = new q0();
        }
        q0VarQ0.f66410a = str2;
        q0VarQ0.f66411b = 3;
        q0VarQ0.f66414e = "http://graph.facebook.com/" + str + "/picture";
        q0VarQ0.f66413d = "http://graph.facebook.com/" + str + "/picture";
        q0VarQ0.f66415f = 1;
        q0VarQ0.f66418i = 31;
        b1.ma().x0(q0VarQ0);
    }

    public void Ma(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        String str4 = str + "@google";
        q0 q0VarQ0 = b1.ma().q0(str4);
        if (q0VarQ0 == null) {
            q0VarQ0 = new q0();
        }
        q0VarQ0.f66410a = str4;
        q0VarQ0.f66411b = 3;
        q0VarQ0.f66414e = str2 + "?access_token=" + str3;
        q0VarQ0.f66413d = str2 + "?access_token=" + str3;
        q0VarQ0.f66415f = 1;
        q0VarQ0.f66418i = 31;
        b1.ma().x0(q0VarQ0);
    }

    public boolean Na(long j16, int i16) {
        if (i16 != 3) {
            return false;
        }
        return com.tencent.mm.modelavatar.g.g(new rj.v(j16) + "@qqim");
    }

    public void aa(ImageView imageView, String str) {
        if (((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ia(str) && sa(imageView)) {
            ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).da(imageView, str);
        } else {
            com.tencent.mm.pluginsdk.ui.u.a(imageView, str);
        }
    }

    public void da(ImageView imageView, String str, boolean z16) {
        if (((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ia(str) && sa(imageView) && !z16) {
            ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).da(imageView, str);
        } else if (imageView == null) {
            m2.e("MicroMsg.AvatarDrawable", "imageView is null", null);
        } else {
            com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.1f, false);
        }
    }

    public void fa(ImageView imageView, String str) {
        com.tencent.mm.pluginsdk.ui.v vVar;
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || !(drawable instanceof com.tencent.mm.pluginsdk.ui.v)) {
            vVar = new com.tencent.mm.pluginsdk.ui.v(str, null);
            vVar.f180882f = true;
        } else {
            vVar = (com.tencent.mm.pluginsdk.ui.v) drawable;
        }
        vVar.a(str);
        imageView.setImageDrawable(vVar);
        imageView.invalidate();
        com.tencent.mm.pluginsdk.ui.u.d(imageView, str);
    }

    public void ga(ImageView imageView, String str) {
        if (!((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ia(str) || !sa(imageView)) {
            com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.5f, false);
            return;
        }
        wf1.p pVar = (wf1.p) ((rt.b0) n0.c(rt.b0.class));
        pVar.getClass();
        kotlin.jvm.internal.o.g(imageView, "imageView");
        pVar.fa(imageView, str, null, 0.5f);
    }

    public void ma(ImageView imageView, String str, float f16) {
        if (!((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ia(str) || !sa(imageView)) {
            com.tencent.mm.pluginsdk.ui.u.b(imageView, str, f16, false);
            return;
        }
        wf1.p pVar = (wf1.p) ((rt.b0) n0.c(rt.b0.class));
        pVar.getClass();
        kotlin.jvm.internal.o.g(imageView, "imageView");
        pVar.fa(imageView, str, null, f16);
    }

    public final boolean sa(ImageView imageView) {
        return (imageView == null || imageView.getScaleType() == ImageView.ScaleType.CENTER_CROP) ? false : true;
    }

    public Bitmap ya(String str, int i16, int i17, int i18) {
        if (x8.K0(str) || !j1.b().m()) {
            return null;
        }
        com.tencent.mm.modelavatar.y yVarDa = b1.da();
        yVarDa.getClass();
        Bitmap bitmapE0 = x8.K0(str) ? null : com.tencent.mm.sdk.platformtools.x.e0(yVarDa.g(str, true), i16, i17, 0.0f);
        if (bitmapE0 != null) {
            return i18 > 5 ? com.tencent.mm.sdk.platformtools.x.o0(bitmapE0, true, i18) : bitmapE0;
        }
        com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
        l0Var.a(str, new com.tencent.mm.modelavatar.f(l0Var));
        return com.tencent.mm.modelavatar.g.b(str, false, i18, null);
    }
}
