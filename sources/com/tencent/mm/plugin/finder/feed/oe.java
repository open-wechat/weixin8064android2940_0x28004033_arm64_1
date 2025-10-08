package com.tencent.mm.plugin.finder.feed;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import wq4.h40;
import wq4.la4;

/* loaded from: classes9.dex */
public final class oe extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f102783d;

    /* renamed from: e */
    public final /* synthetic */ ze f102784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(boolean z16, ze zeVar) {
        super(1);
        this.f102783d = z16;
        this.f102784e = zeVar;
    }

    public static final void a(ze zeVar, String str, boolean z16) {
        String string;
        String string2;
        HashMap map = new HashMap();
        h40 h40Var = zeVar.T;
        String str2 = "";
        if (h40Var == null || (string = h40Var.getString(0)) == null) {
            string = "";
        }
        map.put("activityId", string);
        map.put("is_fast_share", "1");
        map.put("share_type", "1");
        map.put("share_wx_username", str);
        h40 h40Var2 = zeVar.T;
        if (h40Var2 != null && (string2 = h40Var2.getString(21)) != null) {
            str2 = string2;
        }
        map.put("resource_id", str2);
        map.put("enter_sence", zeVar.P);
        map.put("share_content_type", z16 ? "2" : "1");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Q1, map, zeVar.Z, zeVar.f105402p0, null, null, false, 112, null);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        la4 la4Var;
        la4 la4Var2;
        la4 la4Var3;
        la4 la4Var4;
        String str = (String) obj;
        if (str != null) {
            boolean z16 = this.f102783d;
            String string = null;
            bitmapS0 = null;
            Bitmap bitmapS0 = null;
            string = null;
            ze zeVar = this.f102784e;
            if (z16) {
                zeVar.S3();
                String str2 = zeVar.V;
                if (str2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(com.tencent.mm.sdk.platformtools.x.e0(str2, 140, 140, is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a)), Exif.fromFile(str2).getOrientationInDegree() >= 0 ? r4 : 0);
                }
                ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).ma(zeVar.getActivity(), str, bitmapS0, zeVar.getActivity().getString(R.string.ya), 3, new ke(str, zeVar, z16)).show();
            } else {
                String strL3 = zeVar.L3("1");
                com.tencent.mm.sdk.platformtools.m2.j(zeVar.f105391d, "#prepareQuickShareMenu finally share url = ".concat(strL3), null);
                rn0.q qVar = new rn0.q();
                h40 h40Var = zeVar.T;
                qVar.f347423f = (h40Var == null || (la4Var4 = (la4) h40Var.getCustom(25)) == null) ? null : la4Var4.getString(0);
                h40 h40Var2 = zeVar.T;
                qVar.f347427g = (h40Var2 == null || (la4Var3 = (la4) h40Var2.getCustom(25)) == null) ? null : la4Var3.getString(1);
                qVar.f347431h = "view";
                qVar.f347435i = 5;
                qVar.f347439j = strL3;
                h40 h40Var3 = zeVar.T;
                qVar.f347499y = (h40Var3 == null || (la4Var2 = (la4) h40Var3.getCustom(25)) == null) ? null : la4Var2.getString(3);
                qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
                AppCompatActivity activity = zeVar.getActivity();
                h40 h40Var4 = zeVar.T;
                if (h40Var4 != null && (la4Var = (la4) h40Var4.getCustom(25)) != null) {
                    string = la4Var.getString(0);
                }
                ((xp4.j1) o1Var).sa(activity, str, string, new le(str, qVar, zeVar, z16), me.f101503a, ne.f102705d);
            }
            ze.D3(zeVar);
        }
        return oh5.f0.f319900a;
    }
}
