package com.tencent.mm.plugin.finder.extension.reddot;

import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.kr2;
import wq4.lk2;
import wq4.nk2;

/* loaded from: classes2.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public static final o2 f99957a = new o2();

    public final lf0.g a(kr2 showInfo, String tipsID) {
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(tipsID, "tipsID");
        lf0.g gVar = new lf0.g();
        gVar.o("show_type", showInfo.f403372d);
        gVar.o("count", showInfo.f403373e);
        gVar.h(FFmpegMetadataRetriever.METADATA_KEY_TITLE, showInfo.f403374f);
        gVar.h("icon_url", showInfo.f403375g);
        gVar.h(ConstantsKinda.INTENT_LITEAPP_PATH, showInfo.f403377i);
        gVar.o("clear_type", showInfo.f403376h);
        gVar.h("parent", showInfo.f403378m);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(tipsID)) {
            gVar.h("tips_id", tipsID);
        }
        return gVar;
    }

    public final String b(HashSet paths, String str) {
        Iterator it;
        Object[] objArr;
        oh5.f0 f0Var;
        String businessType = str;
        kotlin.jvm.internal.o.g(paths, "paths");
        kotlin.jvm.internal.o.g(businessType, "businessType");
        int i16 = 0;
        int i17 = 1;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.G2).getValue()).p()).intValue() == 1;
        lf0.g gVar = new lf0.g();
        pp2.z8 z8VarKe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke();
        o2 o2Var = f99957a;
        int i18 = 3;
        int i19 = 2;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            kr2 kr2Var = new kr2();
            kr2Var.f403377i = "h5_creator_auth";
            kr2Var.f403378m = "";
            kr2Var.f403376h = 1;
            kr2Var.f403373e = 0;
            kr2Var.f403374f = "";
            kr2Var.f403375g = "";
            kr2Var.f403372d = 1;
            arrayList.add(kr2Var);
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403377i = "h5_creator_guide";
            kr2Var2.f403378m = "";
            kr2Var2.f403376h = 1;
            kr2Var2.f403373e = 3;
            kr2Var2.f403374f = "";
            kr2Var2.f403375g = "";
            kr2Var2.f403372d = 2;
            arrayList.add(kr2Var2);
            kr2 kr2Var3 = new kr2();
            kr2Var3.f403377i = "h5_creator_original";
            kr2Var3.f403378m = "";
            kr2Var3.f403376h = 1;
            kr2Var3.f403373e = 0;
            kr2Var3.f403374f = "\u6d4b\u8bd5";
            kr2Var3.f403375g = "";
            kr2Var3.f403372d = 3;
            arrayList.add(kr2Var3);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                kr2 kr2Var4 = (kr2) it5.next();
                String str2 = kr2Var4.f403377i;
                if (str2 == null) {
                    str2 = "";
                }
                gVar.h(str2, o2Var.a(kr2Var4, ""));
            }
        } else {
            Iterator it6 = paths.iterator();
            while (it6.hasNext()) {
                String str3 = (String) it6.next();
                kotlin.jvm.internal.o.d(str3);
                if (((com.tencent.mm.sdk.platformtools.x8.D1(businessType, i16) == i19 && kotlin.jvm.internal.o.b(str3, "NewLife.Entrance")) ? i17 : i16) != 0) {
                    String str4 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LONG_VIDEO_REDOT_INFO_STRING_SYNC, null);
                    if (str4 != null) {
                        lk2 lk2Var = new lk2();
                        byte[] bytes = str4.getBytes(wk5.c.f393262c);
                        String str5 = "getBytes(...)";
                        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                        lk2Var.parseFrom(bytes);
                        ra raVar = new ra();
                        raVar.y0(lk2Var);
                        LinkedList linkedList = lk2Var.f404137g;
                        if (linkedList != null) {
                            Iterator it7 = linkedList.iterator();
                            while (it7.hasNext()) {
                                kr2 kr2Var5 = (kr2) it7.next();
                                String str6 = kr2Var5.f403377i;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                int i26 = raVar.field_businessType;
                                nk2 nk2Var = raVar.N;
                                String strT = ah0.v.t(nk2Var.getLong(i18));
                                String string = nk2Var.getString(8);
                                Iterator it8 = it6;
                                com.tencent.mm.protobuf.g byteString = nk2Var.getByteString(7);
                                byte[] bArrG = byteString != null ? byteString.g() : null;
                                if (bArrG == null) {
                                    bArrG = "".getBytes(wk5.c.f393260a);
                                    kotlin.jvm.internal.o.f(bArrG, str5);
                                }
                                String strEncodeToString = Base64.encodeToString(bArrG, 2);
                                String field_tips_uuid = raVar.field_tips_uuid;
                                String str7 = str5;
                                kotlin.jvm.internal.o.f(field_tips_uuid, "field_tips_uuid");
                                int i27 = raVar.field_ctrInfo.f404135e;
                                ra raVar2 = raVar;
                                lf0.g gVar2 = new lf0.g();
                                Iterator it9 = it7;
                                gVar2.o("business_type", i26);
                                gVar2.o("clear_type", kr2Var5.f403376h);
                                gVar2.o("count", kr2Var5.f403373e);
                                gVar2.h("icon_url", kr2Var5.f403375g);
                                gVar2.h("objectId", strT);
                                if (string == null) {
                                    string = "";
                                }
                                gVar2.h("objectNonceId", string);
                                gVar2.h(ConstantsKinda.INTENT_LITEAPP_PATH, kr2Var5.f403377i);
                                gVar2.o("show_type", kr2Var5.f403372d);
                                if (strEncodeToString == null) {
                                    strEncodeToString = "";
                                }
                                gVar2.h("tab_tips_by_pass_info", strEncodeToString);
                                gVar2.h("tips_uuid", field_tips_uuid);
                                gVar2.h(FFmpegMetadataRetriever.METADATA_KEY_TITLE, kr2Var5.f403374f);
                                gVar2.h("parent", kr2Var5.f403378m);
                                gVar2.o("type", i27);
                                gVar.h(str6, gVar2);
                                it6 = it8;
                                str5 = str7;
                                raVar = raVar2;
                                it7 = it9;
                                i18 = 3;
                            }
                        }
                        it = it6;
                        objArr = null;
                        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", "insertLongVideoRedDot " + ah0.b0.g(lk2Var), null);
                        f0Var = oh5.f0.f319900a;
                    } else {
                        it = it6;
                        objArr = null;
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", "insertLongVideoRedDot but long video cache reddot is empty!", objArr);
                    }
                } else {
                    it = it6;
                    kr2 kr2VarG0 = z8VarKe.G0(str3);
                    if (kr2VarG0 != null) {
                        gVar.h(str3, o2Var.a(kr2VarG0, ""));
                    }
                }
                businessType = str;
                it6 = it;
                i16 = 0;
                i17 = 1;
                i18 = 3;
                i19 = 2;
            }
        }
        String string2 = gVar.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public final ra c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LONG_VIDEO_REDOT_INFO_STRING_SYNC, null);
        if (str != null) {
            ra raVar = new ra();
            lk2 lk2Var = new lk2();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            lk2Var.parseFrom(bytes);
            raVar.y0(lk2Var);
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", oa.b.SOURCE + source + " getLongVideoReddot suc " + raVar + '!', null);
            if (raVar.field_tips_uuid == null || raVar.field_tipsId == null || raVar.N.getLong(3) == 0) {
                raVar = null;
            }
            if (raVar != null) {
                return raVar;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", oa.b.SOURCE + source + " getLongVideoReddot but long video cache reddot is empty!", null);
        return null;
    }

    public final void d(String source, ra raVar) {
        kotlin.jvm.internal.o.g(source, "source");
        ra raVarC = c(source);
        if (raVarC != null) {
            if (kotlin.jvm.internal.o.b(raVarC.field_tipsId, raVar != null ? raVar.field_tipsId : null)) {
                e(source, "NewLife.Entrance", "2");
            }
        }
    }

    public final void e(String source, String path, String businessType) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(businessType, "businessType");
        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotConverter", oa.b.SOURCE + source + " removeLongVideoRedDot path:" + path + ",businessType:" + businessType, null);
        boolean z16 = false;
        if (com.tencent.mm.sdk.platformtools.x8.D1(businessType, 0) == 2 && kotlin.jvm.internal.o.b(path, "NewLife.Entrance")) {
            z16 = true;
        }
        if (z16) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LONG_VIDEO_REDOT_INFO_STRING_SYNC, "");
        }
    }
}
