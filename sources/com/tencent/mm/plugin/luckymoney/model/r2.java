package com.tencent.mm.plugin.luckymoney.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoManager;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.qg;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Set;
import wq4.em3;
import wq4.fm3;
import wq4.ha5;
import wq4.la5;
import wq4.r16;

@cv4.b
/* loaded from: classes10.dex */
public class r2 extends bv4.w implements i13.f {

    /* renamed from: d */
    public static final ma5.i f136855d = new ma5.i(new v1());

    public static void aa(r2 r2Var, ImageView imageView, String str, int i16, int i17, long j16) {
        r2Var.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19232, Integer.valueOf(imageView == null ? 2 : 1), Integer.valueOf(i16), Integer.valueOf(i17 + 1), Long.valueOf(SystemClock.elapsedRealtime() - j16), str);
    }

    public static void sb(Runnable runnable) {
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            runnable.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    public final Bitmap Ba(r6 r6Var, String str, int i16, int i17) {
        boolean zM = r6Var.m();
        boolean zX = r6Var.x();
        if (zM && zX) {
            return com.tencent.mm.sdk.platformtools.x.e0(r6Var.o(), i17, i16, 0.0f);
        }
        return null;
    }

    public void Ca(ImageView imageView, int i16, int i17, em3 em3Var, boolean z16, int i18, com.tencent.mm.sdk.platformtools.q3 q3Var) throws Throwable {
        if (imageView == null || em3Var == null || em3Var.f398299g == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        imageView.setTag(R.id.j1c, em3Var.f398299g.f399168e);
        imageView.setTag(R.id.j19, Integer.valueOf(em3Var.f398297e));
        ma(em3Var, i18, new p1(this, i16, i17, z16, imageView, jElapsedRealtime, q3Var), 0, 0);
    }

    public void Db(em3 em3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "trigger load envelope resources", null);
        if (em3Var == null || em3Var.f398299g == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        fm3 fm3Var = em3Var.f398299g;
        if (!x8.K0(fm3Var.f399168e) && !x8.K0(fm3Var.f399171h)) {
            Pa(fm3Var.f399168e, fm3Var.f399171h, em3Var.f398298f, new n2(this, jElapsedRealtime));
        }
        if (!x8.K0(fm3Var.f399170g) && !x8.K0(fm3Var.f399173m)) {
            Pa(fm3Var.f399170g, fm3Var.f399173m, em3Var.f398298f, new o2(this, jElapsedRealtime));
        }
        if (!x8.K0(fm3Var.f399167d) && !x8.K0(fm3Var.f399174n)) {
            Ka(fm3Var.f399167d, fm3Var.f399174n, em3Var.f398298f);
        }
        if (!x8.K0(fm3Var.K)) {
            String str = fm3Var.K;
            Ka(str, str, em3Var.f398298f);
        }
        if (!x8.K0(fm3Var.f399169f) && !x8.K0(fm3Var.f399172i)) {
            Pa(fm3Var.f399169f, fm3Var.f399172i, em3Var.f398298f, new p2(this, jElapsedRealtime));
        }
        if (!x8.K0(fm3Var.f399177q) && !x8.K0(fm3Var.f399178r)) {
            Ka(fm3Var.f399177q, fm3Var.f399178r, em3Var.f398298f);
        }
        if (!x8.K0(fm3Var.f399175o) && !x8.K0(fm3Var.f399176p)) {
            Ka(fm3Var.f399175o, fm3Var.f399176p, em3Var.f398298f);
        }
        kotlinx.coroutines.x0 x0VarB = com.tencent.mm.wallet_core.model.z1.f200684a.b();
        if (!x8.K0(fm3Var.f399182v)) {
            d3 d3Var = d3.f136561a;
            if (x8.K0(d3Var.d(em3Var.f398297e, 3))) {
                String str2 = fm3Var.f399182v;
                d3Var.a(str2, d3Var.c(str2, d3.f136564d), x0VarB, null);
            }
        }
        if (!x8.K0(fm3Var.f399183w)) {
            d3 d3Var2 = d3.f136561a;
            if (x8.K0(d3Var2.d(em3Var.f398297e, 0))) {
                String str3 = fm3Var.f399183w;
                d3Var2.a(str3, d3Var2.c(str3, d3.f136563c), x0VarB, null);
            }
        }
        if (!x8.K0(fm3Var.f399184x)) {
            d3 d3Var3 = d3.f136561a;
            if (x8.K0(d3Var3.d(em3Var.f398297e, 1))) {
                String str4 = fm3Var.f399184x;
                d3Var3.a(str4, d3Var3.c(str4, d3.f136565e), x0VarB, null);
            }
        }
        if (!x8.K0(fm3Var.f399185y)) {
            d3 d3Var4 = d3.f136561a;
            if (x8.K0(d3Var4.d(em3Var.f398297e, 2))) {
                String str5 = fm3Var.f399185y;
                d3Var4.a(str5, d3Var4.c(str5, d3.f136566f), x0VarB, null);
            }
        }
        if (!x8.K0(fm3Var.A)) {
            String str6 = fm3Var.A;
            Ka(str6, com.tencent.mm.sdk.platformtools.z2.a(str6), em3Var.f398298f);
        }
        if (!x8.K0(fm3Var.E)) {
            if (!x8.K0(fm3Var.H)) {
                fm3Var.E = fm3Var.H;
            }
            d3 d3Var5 = d3.f136561a;
            if (x8.K0(d3Var5.d(em3Var.f398297e, 9))) {
                String str7 = fm3Var.E;
                d3Var5.a(str7, d3Var5.c(str7, d3.f136567g), x0VarB, null);
            }
        }
        if (!x8.K0(fm3Var.F)) {
            if (!x8.K0(fm3Var.I)) {
                fm3Var.F = fm3Var.I;
            }
            d3 d3Var6 = d3.f136561a;
            if (x8.K0(d3Var6.d(em3Var.f398297e, 10))) {
                String str8 = fm3Var.F;
                d3Var6.a(str8, d3Var6.c(str8, d3.f136568h), x0VarB, null);
            }
        }
        if (x8.K0(fm3Var.G)) {
            return;
        }
        if (!x8.K0(fm3Var.f399166J)) {
            fm3Var.G = fm3Var.f399166J;
        }
        d3 d3Var7 = d3.f136561a;
        if (x8.K0(d3Var7.d(em3Var.f398297e, 11))) {
            String str9 = fm3Var.G;
            d3Var7.a(str9, d3Var7.c(str9, d3.f136569i), x0VarB, null);
        }
    }

    public void Fa(ImageView imageView, em3 em3Var, i13.e eVar, int i16, int i17, int i18) throws Throwable {
        if (imageView == null || em3Var == null || em3Var.f398299g == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        imageView.setTag(R.id.j1c, em3Var.f398299g.f399169f);
        imageView.setTag(R.id.j19, Integer.valueOf(em3Var.f398297e));
        ma(em3Var, 1, new j1(this, eVar, i16, i17, i18, imageView, jElapsedRealtime), i16, i17);
    }

    public void Hb(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "trigger laod envelope after receive: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 1);
        if (z16) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().s(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, true);
        }
        rg0.j1.d().g(new k5(0, "v1.0", 1));
        if (z17) {
            com.tencent.mm.sdk.platformtools.x3.h(new i2(this));
        }
    }

    public void Ia(ImageView imageView, em3 em3Var, i13.e eVar, int i16, int i17) throws Throwable {
        if (imageView == null || em3Var == null || em3Var.f398299g == null) {
            return;
        }
        imageView.setTag(R.id.j1c, em3Var.f398299g.f399175o);
        imageView.setTag(R.id.j19, Integer.valueOf(em3Var.f398297e));
        ma(em3Var, 7, new m1(this, eVar, i16, i17, imageView), i16, i17);
    }

    public void Jb(rn0.j jVar, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "do trigger load red packet story: %s, %s", jVar.f347320k, Boolean.valueOf(jVar.f347324o));
        Ka(jVar.f347322m, jVar.f347323n, jVar.f347320k);
        if (x8.K0(jVar.f347320k) || !jVar.f347324o) {
            return;
        }
        f23.a aVar = new f23.a();
        aVar.field_packet_id = jVar.f347320k;
        boolean z16 = j13.m.ma().Ba().get(aVar, new String[0]);
        if (System.currentTimeMillis() - aVar.field_update_time > 86400000) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "need refetch story data", null);
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "trigger load red packet story resource: %s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        e23.b bVar = new e23.b();
        bVar.f200528c = new e23.a(jVar.f347320k, false, str);
        bVar.d(new j2(this), true, 50L);
    }

    public final void Ka(String str, String str2, String str3) {
        Na(str, str2, str3, 0, 0, false, false, 0, null);
    }

    public final void Ma(String str, String str2, String str3, int i16, int i17, boolean z16, q2 q2Var) {
        Na(str, str2, str3, 0, 0, z16, false, 0, q2Var);
    }

    public final void Na(String str, String str2, String str3, int i16, int i17, boolean z16, boolean z17, int i18, q2 q2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "load image: %s, %s,width :%s , height :%s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17));
        if (x8.K0(str)) {
            if (q2Var != null) {
                q2Var.a(null, 0, str);
                return;
            }
            return;
        }
        vu0.a aVar = (vu0.a) f136855d.a();
        if (i17 <= 0) {
            i17 = is4.a.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        if (i16 <= 0) {
            i16 = is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = j13.m.ma().Ca();
        fVar.f417289j = i16;
        fVar.f417290k = i17;
        fVar.f417299t = z16;
        fVar.f417292m = z17;
        fVar.f417293n = i18;
        fVar.f417281b = true;
        aVar.i(str, null, fVar.a(), new b1(this, str3, str2, q2Var));
    }

    public final void Pa(String str, String str2, String str3, q2 q2Var) {
        Na(str, str2, str3, 0, 0, false, false, 0, q2Var);
    }

    public void Ra(ImageView imageView, String str, String str2, String str3, int i16, int i17, com.tencent.mm.sdk.platformtools.w1 w1Var) {
        if (imageView == null || x8.K0(str)) {
            return;
        }
        imageView.setTag(R.id.j1c, str);
        Ma(str, str2, str3, i17, i16, true, new e2(this, imageView, w1Var));
    }

    public void Sa(ImageView imageView, String str, String str2, String str3, int i16, int i17, boolean z16, int i18, i13.e eVar, int i19, int i26, int i27) {
        Bitmap bitmapBa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "load story view", null);
        if (imageView == null || x8.K0(str)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        imageView.setTag(R.id.j1c, str);
        imageView.setTag(R.id.j19, Integer.valueOf(i19));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "subTypeID\uff1a%s\uff0cenvelopeType\uff1a%s,index:%s", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
        if (i19 > 0) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_lucky_money_envelope_load_local_photo_res_config, true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[static luckymoney resource] use local\uff1aLuckyMoneyEnvelopeLocalPhotoRes - subTypeID\uff1a%s\uff0cenvelopeType\uff1a%s,index:%s ", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[getStoryBitmapBySubtype] subtypeID: %s, envelopeType: %s, index\uff1a%s", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
                if (i26 == 4) {
                    bitmapBa = Ba(new r6(t3.f(i19), "detail_image_" + i27 + ".png"), "", i16, i17);
                } else if (i26 == 5) {
                    bitmapBa = Ba(new r6(t3.f(i19), "detail_video_thumb_" + i27 + ".png"), "", i16, i17);
                } else if (i26 == 2) {
                    bitmapBa = Ba(new r6(t3.b(i19), "detail.png"), "", i16, i17);
                } else {
                    String str4 = t3.f136910d;
                    ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(58);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyEnvelopeLogic", "[getStoryBitmapBySubtype] can't find subtype res: %s", Integer.valueOf(i19));
                    bitmapBa = null;
                }
                if (bitmapBa == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[getStoryBitmapBySubtype] bitmap == null", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 5);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[getStoryBitmapBySubtype] success", null);
                }
                if (bitmapBa != null) {
                    sb(new f2(this, bitmapBa, i19, str, eVar, imageView, jElapsedRealtime));
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[static luckymoney resource] use net\uff1aLuckyMoneyEnvelopeLocalPhotoRes - subTypeID\uff1a%s\uff0cenvelopeType\uff1a%s,index:%s ", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
        Na(str, str2, str3, i17, i16, false, z16, i18, new h2(this, eVar, imageView, jElapsedRealtime));
    }

    public void Ta(ImageView imageView, em3 em3Var, int i16, int i17, i13.e eVar) throws Throwable {
        if (imageView == null || em3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[loadThumbView] iv == null || hbEnvelopSource == null", null);
            if (eVar != null) {
                eVar.onComplete(false);
                return;
            }
            return;
        }
        fm3 fm3Var = em3Var.f398299g;
        if (fm3Var != null && !x8.K0(fm3Var.K)) {
            imageView.setTag(R.id.j1c, em3Var.f398299g.K);
            ma(em3Var, 12, new g1(this, eVar, i16, i17, imageView), i16, i17);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "hbEnvelopSource.sourceObject == null || thumbImageUrl is null", null);
            if (eVar != null) {
                eVar.onComplete(false);
            }
        }
    }

    public boolean cb(String str, String str2, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[needUpdateCoverInfoDetail] status_flag: %s, packet_id : %s, pay_msg_id (sendid): %s", Integer.valueOf(i16), str2, str);
        return (i16 & 4) != 0;
    }

    public ha5 da(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[checkCoverInfoXmlAvailable] coverInfoBase64 is null", null);
            return null;
        }
        ha5 ha5Var = new ha5();
        try {
            ha5Var.parseFrom(Base64.decode(str, 0));
            if (x8.K0(ha5Var.f400676p)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[checkCoverInfoXmlAvailable] coverInfoDetail.packet_id is null", null);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[checkCoverInfoXmlAvailable] success", null);
            return ha5Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[checkCoverInfoXmlAvailable] parse failed \uff1a %s ", e16.getMessage());
            return null;
        }
    }

    public void fa(em3 em3Var, int i16, q2 q2Var, int i17, int i18) throws Resources.NotFoundException {
        fm3 fm3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "get bitmap by url: %s", Integer.valueOf(i16));
        if (em3Var == null || (fm3Var = em3Var.f398299g) == null) {
            return;
        }
        if (i16 != 0) {
            if (i16 == 1) {
                int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX);
                int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 480);
                if (i17 <= 0 || i18 <= 0) {
                    Ma(fm3Var.f399169f, fm3Var.f399172i, em3Var.f398298f, iB, iB2, false, q2Var);
                    return;
                } else {
                    Na(fm3Var.f399169f, fm3Var.f399172i, em3Var.f398298f, i17, i18, false, false, 0, q2Var);
                    return;
                }
            }
            if (i16 == 2) {
                Pa(fm3Var.f399170g, fm3Var.f399173m, em3Var.f398298f, q2Var);
                return;
            }
            if (i16 == 3) {
                int dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a4y);
                Ma(fm3Var.f399167d, fm3Var.f399174n, em3Var.f398298f, (int) (dimensionPixelSize / 0.2194f), dimensionPixelSize, false, q2Var);
                return;
            }
            if (i16 == 6) {
                Pa(fm3Var.f399177q, fm3Var.f399178r, em3Var.f398298f, q2Var);
                return;
            }
            if (i16 == 7) {
                int iB3 = (int) (is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX) * 1.1f);
                int i19 = (int) (iB3 * 1.72f);
                if (i17 <= 0 || i18 <= 0) {
                    Ma(fm3Var.f399175o, fm3Var.f399176p, em3Var.f398298f, iB3, i19, false, q2Var);
                    return;
                } else {
                    Na(fm3Var.f399175o, fm3Var.f399176p, em3Var.f398298f, i17, i18, false, false, 0, q2Var);
                    return;
                }
            }
            if (i16 != 8) {
                if (i16 != 12) {
                    return;
                }
                int iB4 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 68);
                int i26 = (int) (iB4 / 0.5965f);
                if (i17 <= 0 || i18 <= 0) {
                    String str = fm3Var.K;
                    Ma(str, str, em3Var.f398298f, iB4, i26, false, q2Var);
                    return;
                } else {
                    String str2 = fm3Var.K;
                    Ma(str2, str2, em3Var.f398298f, i17, i18, false, q2Var);
                    return;
                }
            }
        }
        Pa(fm3Var.f399168e, fm3Var.f399171h, em3Var.f398298f, q2Var);
    }

    public final Bitmap ga(r6 r6Var, String str) throws Throwable {
        boolean zM = r6Var.m();
        boolean zX = r6Var.x();
        String strQ = w6.q(r6Var.t());
        if (x8.K0(strQ)) {
            return null;
        }
        boolean zEquals = strQ.equals(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "get from file: %s, %s, %s", Boolean.valueOf(zM), Boolean.valueOf(zX), Boolean.valueOf(zEquals));
        if (zM && zX && zEquals) {
            return com.tencent.mm.sdk.platformtools.x.F(r6Var.o(), null);
        }
        if (!zEquals) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 3);
        }
        if (!zM) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 4);
        }
        return null;
    }

    public void hb(la5 la5Var, boolean z16) {
        if (la5Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "do preload red packet: %s", la5Var.f403900q);
        if (!x8.K0(la5Var.f403891e)) {
            Ka(la5Var.f403891e, la5Var.f403892f, la5Var.f403900q);
        }
        LinkedList linkedList = la5Var.f403895i;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            r16 r16Var = (r16) linkedList.get(i16);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (r16Var.f408645d == 1) {
                Pa(r16Var.f408646e, r16Var.f408647f, la5Var.f403900q, new k2(this, jElapsedRealtime));
            } else {
                Pa(r16Var.f408650i, r16Var.f408651m, la5Var.f403900q, new l2(this, jElapsedRealtime));
                if (z16 && (com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) || com.tencent.mm.sdk.platformtools.w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a))) {
                    String str = r16Var.f408646e;
                    Set set = EnvelopeStoryVideoManager.f137112o;
                    String str2 = "MMVideo_" + str.hashCode();
                    String strA = EnvelopeStoryVideoManager.a(r16Var.f408646e);
                    boolean z17 = EnvelopeStoryVideoManager.b().getInt(str2, 0) == 1;
                    boolean zK = w6.k(strA);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "do story video preload: %s, %s", Boolean.valueOf(z17), Boolean.valueOf(zK));
                    if (!zK && !z17) {
                        if (EnvelopeStoryVideoManager.c(la5Var.G, t3.l(la5Var.G, i16))) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[static luckymoney resource] has local video\uff0cdo not preload", null);
                            return;
                        }
                        EnvelopeStoryVideoManager.g(str2, strA, r16Var.f408646e, r16Var.f408647f, true, null, new m2(this));
                    }
                }
            }
        }
    }

    public float lb(int i16, em3 em3Var, View view, View view2, kotlinx.coroutines.x0 x0Var, int i17, int i18, View view3, int i19) {
        int iB;
        float f16;
        int iB2;
        if (view == null || view2 == null || !(view2 instanceof ListScrollPAGView)) {
            return 0.0f;
        }
        ListScrollPAGView listScrollPAGView = (ListScrollPAGView) view2;
        if (i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[renderEnvelopeCoverAtmosphereDynamic] coverWidth == 0, fix it", null);
            iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX);
        } else {
            iB = i17;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ((r2) ((i13.f) bv4.n0.c(i13.f.class))).getClass();
        float f17 = iB * 1.6399f;
        int iRound = Math.round(f17);
        int iRound2 = Math.round(f17 * 1.2608f);
        layoutParams.width = iRound;
        layoutParams.height = iRound2;
        view.setLayoutParams(layoutParams);
        float height = i18;
        if (height == 0.0f) {
            HashMap map = z4.f137047a;
            if (iRound2 == 0 || view3 == null) {
                height = 0.0f;
            } else {
                int[] iArr = new int[2];
                view3.getLocationOnScreen(iArr);
                height = ((iArr[1] + view3.getHeight()) - iRound2) - i19;
            }
            if (height == 0.0f) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[renderEnvelopeCoverAtmosphereDynamic] atmosphereDynamicCoverY == 0, fix it", null);
                int i26 = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a).f196355b;
                if (view3 != null) {
                    f16 = i26 * 0.5f;
                    iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 48);
                } else {
                    f16 = i26 * 0.5f;
                    iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 64);
                }
                height = (f16 + iB2) - iRound2;
            }
        }
        float f18 = height;
        view.setY(f18);
        d3.f136561a.b(em3Var, i16, x0Var, new a2(this, System.currentTimeMillis(), view2, view, i16, listScrollPAGView, em3Var));
        return f18;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ma(wq4.em3 r9, int r10, com.tencent.mm.plugin.luckymoney.model.q2 r11, int r12, int r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.r2.ma(wq4.em3, int, com.tencent.mm.plugin.luckymoney.model.q2, int, int):void");
    }

    public String ob(String str, String str2, String str3, String str4) {
        if (x8.K0(str) || x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[replaceBetweenTags] Util.isNullOrNil(originalString) || Util.isNullOrNil(replaceContent), return originalString", null);
            return str;
        }
        try {
            int iIndexOf = str.indexOf(str2);
            int iIndexOf2 = str.indexOf(str3);
            if (iIndexOf != -1 && iIndexOf2 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[replaceBetweenTags] contain tag\uff0c replace success", null);
                return new StringBuilder(str).replace(iIndexOf + str2.length(), iIndexOf2, str4).toString();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[replaceBetweenTags] find failed : %s", th6.getMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[replaceBetweenTags] failed, return originalString", null);
        return str;
    }

    public boolean sa() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_check_coverinfo_bubble_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[getOpenDoCheckCoverInfoUpdateBubbleSwitch] svrOpen is : %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public void vb(ViewGroup viewGroup, View view, boolean z16) {
        if (viewGroup == null || view == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[setAllParentsNotClip] rootView == null || targetView == null", null);
            return;
        }
        while (view != null && view != viewGroup) {
            view = (View) view.getParent();
            if (view instanceof ViewGroup) {
                try {
                    ((ViewGroup) view).setClipChildren(false);
                    ((ViewGroup) view).setClipToPadding(false);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[setAllParentsNotClip] while targetView error \uff1a%s", th6.toString());
                }
            }
        }
        try {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[setAllParentsNotClip] while rootView error \uff1a%s", th7.toString());
        }
        if (!z16 || viewGroup.getParent() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[setAllParentsNotClip] rootView.getParent() == null || !needClipRootParent,return", null);
        } else {
            ((ViewGroup) viewGroup.getParent()).setClipToPadding(false);
            ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
        }
    }

    public boolean ya() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_check_coverinfo_order_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[getOpenDoCheckCoverInfoUpdatePlaceOrderSwitch] svrOpen is : %s", Boolean.valueOf(zNa));
        return zNa;
    }
}
