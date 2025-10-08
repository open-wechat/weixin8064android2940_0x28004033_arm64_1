package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class w3 {
    public static vz1.d2 a(LinkedList linkedList, long j16) {
        vz1.d2 d2Var;
        if (j16 != -1) {
            d2Var = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(j16);
            if (d2Var == null) {
                d2Var = new vz1.d2();
                d2Var.field_type = 18;
                d2Var.field_sourceType = 6;
                String strS = nt0.w1.s();
                bm0 bm0Var = new bm0();
                bm0Var.e(strS);
                bm0Var.j(strS);
                bm0Var.g(d2Var.field_sourceType);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                bm0Var.c(System.currentTimeMillis());
                d2Var.field_favProto.o(bm0Var);
                d2Var.field_fromUser = bm0Var.f395705f;
                d2Var.field_toUser = bm0Var.f395707h;
                d2Var.field_favProto.t(1);
                d2Var.field_favProto.c(127);
                d2Var.field_edittime = com.tencent.mm.sdk.platformtools.x8.i1();
                d2Var.field_updateTime = System.currentTimeMillis();
                d2Var.field_favProto.f(d2Var.field_edittime);
                d2Var.field_favProto.f410836d.c(System.currentTimeMillis());
                d2Var.field_itemStatus = 9;
                d2Var.field_localId = j16;
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().insert(d2Var);
            }
            d2Var.field_favProto.f410838f.clear();
        } else {
            d2Var = null;
        }
        if (d2Var == null) {
            d2Var = new vz1.d2();
            d2Var.field_type = 18;
            d2Var.field_sourceType = 6;
            e(d2Var);
            d2Var.field_favProto.t(1);
            d2Var.field_favProto.c(127);
        }
        d2Var.field_edittime = com.tencent.mm.sdk.platformtools.x8.i1();
        d2Var.field_updateTime = System.currentTimeMillis();
        d2Var.field_favProto.f(d2Var.field_edittime);
        d2Var.field_favProto.f410836d.c(System.currentTimeMillis());
        d2Var.field_favProto.d(linkedList);
        return d2Var;
    }

    public static boolean b(List list) throws Throwable {
        InputStream inputStreamF;
        InputStream inputStream = null;
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    inputStreamF = com.tencent.mm.vfs.w6.F(str);
                    if (inputStreamF != null) {
                        try {
                            if (com.tencent.mm.sdk.platformtools.y1.f(str)) {
                                arrayList.add(str);
                            }
                        } catch (Exception unused) {
                        } catch (Throwable th6) {
                            th = th6;
                            inputStream = inputStreamF;
                            com.tencent.mm.sdk.platformtools.x8.v1(inputStream);
                            throw th;
                        }
                    }
                } catch (Exception unused2) {
                    inputStreamF = null;
                } catch (Throwable th7) {
                    th = th7;
                }
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamF);
            }
            list = arrayList;
        }
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavPostLogic", "postImgs path null", null);
            return false;
        }
        vz1.d2 d2Var = new vz1.d2();
        d2Var.field_type = 2;
        d2Var.field_sourceType = 6;
        e(d2Var);
        for (String str2 : list) {
            zk0 zk0Var = new zk0();
            zk0Var.V = str2;
            String string = zk0Var.toString();
            com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
            zk0Var.h0(vz1.r1.d(string, 2));
            com.tencent.mm.sdk.platformtools.x.u(str2, 150, 150, Bitmap.CompressFormat.JPEG, 90, vz1.o1.U(zk0Var), true);
            zk0Var.W = vz1.o1.U(zk0Var);
            zk0Var.k0(2);
            d2Var.field_favProto.f410838f.add(zk0Var);
        }
        a0.a(d2Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10648, 2, Integer.valueOf(list.size()));
        return true;
    }

    public static boolean c(String str, LinkedList linkedList, long j16) {
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavPostLogic", "postNote null", null);
            return false;
        }
        a0.a(-1 == j16 ? a(linkedList, j16) : ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(j16));
        return true;
    }

    public static void d(FavoriteOperationEvent favoriteOperationEvent) {
        vz1.d2 d2VarV;
        tl0 tl0Var;
        Long lValueOf = Long.valueOf(favoriteOperationEvent.f51591g.f212394e);
        dl.ba baVar = favoriteOperationEvent.f51591g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavPostLogic", "postNoteLogic localId:%s voiceType:%s desc:%s", lValueOf, Integer.valueOf(baVar.f212402m), baVar.f212392c);
        int i16 = baVar.f212402m;
        boolean z16 = false;
        if (i16 == -1) {
            vz1.d2 d2VarV2 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(baVar.f212394e);
            if (d2VarV2 == null || (tl0Var = d2VarV2.field_favProto) == null || tl0Var.f410838f.size() <= 1) {
                return;
            }
            favoriteOperationEvent.f51592h.f212480i = com.tencent.mm.sdk.platformtools.x8.K0(((zk0) d2VarV2.field_favProto.f410838f.get(0)).f416107s);
            return;
        }
        if (i16 == -3 && baVar.f212394e > 0) {
            vz1.d2 d2VarV3 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(baVar.f212394e);
            if (d2VarV3 != null) {
                d2VarV3.field_itemStatus = baVar.f212396g.getIntExtra("fav_note_item_status", d2VarV3.field_itemStatus);
                d2VarV3.field_updateTime = baVar.f212396g.getLongExtra("fav_note_item_updatetime", d2VarV3.field_updateTime);
                d2VarV3.Z0(baVar.f212396g.getStringExtra("fav_note_xml"));
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarV3, gl.d4.COL_LOCALID);
                return;
            }
            return;
        }
        if (i16 == -2 && baVar.f212394e > 0) {
            vz1.d2 d2VarV4 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(baVar.f212394e);
            if (d2VarV4 != null && d2VarV4.field_itemStatus == 10 && !com.tencent.mm.sdk.platformtools.x8.K0(d2VarV4.field_xml)) {
                d2VarV4.Z0(d2VarV4.field_xml);
                tl0 tl0Var2 = d2VarV4.field_favProto;
                if (tl0Var2 != null && tl0Var2.f410838f.size() > 1) {
                    zk0 zk0Var = (zk0) d2VarV4.field_favProto.f410838f.get(0);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.f416107s) && !com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.f416111u)) {
                        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarV4, gl.d4.COL_LOCALID);
                        z16 = true;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavPostLogic", "handleRepairResult:%s", Boolean.valueOf(z16));
            if (z16) {
                return;
            }
        }
        Intent intent = new Intent();
        if (baVar.f212394e > 0 && !com.tencent.mm.sdk.platformtools.x8.K0(baVar.f212392c) && baVar.f212402m > 0 && (d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(baVar.f212394e)) != null) {
            intent.putExtra("fav_note_xml", vz1.d2.O0(d2VarV));
            intent.putExtra("fav_note_item_updatetime", d2VarV.field_updateTime);
        }
        vz1.d2 d2VarA = a(baVar.f212393d.f410838f, baVar.f212394e);
        if (com.tencent.mm.sdk.platformtools.x8.K0(baVar.f212392c)) {
            tl0 tl0Var3 = d2VarA.field_favProto;
            int i17 = tl0Var3.E;
            if (i17 != 0) {
                tl0Var3.t(i17 + 1);
            } else {
                tl0Var3.t(i17 + 2);
            }
            d2VarA.field_itemStatus = 1;
            vz1.o1.e(d2VarA);
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarA, gl.d4.COL_LOCALID);
            ((g02.g0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Fa()).I3();
            return;
        }
        String str = baVar.f212392c;
        if (baVar.f212402m > 0) {
            intent.putExtra("fav_note_item_status", d2VarA.field_itemStatus);
            baVar.f212396g = intent;
            tl0 tl0Var4 = d2VarA.field_favProto;
            tl0Var4.t(tl0Var4.E + 1);
        }
        d2VarA.field_itemStatus = 1;
        vz1.o1.e(d2VarA);
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarA, gl.d4.COL_LOCALID);
        if (baVar.f212392c.equals("fav_add_new_note")) {
            tl0 tl0Var5 = d2VarA.field_favProto;
            int i18 = tl0Var5.E;
            if (i18 != 0) {
                tl0Var5.t(i18 + 1);
            } else {
                tl0Var5.t(i18 + 2);
            }
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().update(d2VarA, gl.d4.COL_LOCALID);
            c(baVar.f212391b, baVar.f212393d.f410838f, baVar.f212394e);
        }
    }

    public static void e(vz1.d2 d2Var) {
        String strS = nt0.w1.s();
        bm0 bm0Var = new bm0();
        bm0Var.e(strS);
        bm0Var.j(strS);
        bm0Var.g(d2Var.field_sourceType);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        d2Var.field_favProto.o(bm0Var);
        d2Var.field_fromUser = bm0Var.f395705f;
        d2Var.field_toUser = bm0Var.f395707h;
    }
}
