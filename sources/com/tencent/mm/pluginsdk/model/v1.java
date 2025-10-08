package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;
import wq4.s95;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class v1 {
    public static final s95 a(String xml) {
        kotlin.jvm.internal.o.g(xml, "xml");
        String strR = wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(xml, "cdn_dataurl", "cdndataurl", false), "cdn_datakey", "cdndatakey", false), "cdn_thumburl", "cdnthumburl", false), "cdn_thumbkey", "cdnthumbkey", false), "thumbfullsize", "thumbsize", false), "fullsize", "datasize", false), "datasrcname", "sourcename", false), "datasrctime", "sourcetime", false), "stream_lowbandurl", "streamlowbandurl", false), "stream_dataurl", "streamdataurl", false), "stream_weburl", "streamweburl", false);
        ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
        return oh3.g2.A(strR);
    }

    public static final tl0 b(String recordInfo, String sourceIdPrefix, String msgTalker, long j16) {
        kotlin.jvm.internal.o.g(recordInfo, "recordInfo");
        kotlin.jvm.internal.o.g(sourceIdPrefix, "sourceIdPrefix");
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        s95 s95VarA = a(recordInfo);
        if (s95VarA == null) {
            return null;
        }
        tl0 tl0Var = new tl0();
        tl0Var.p(s95VarA.f409733d);
        tl0Var.e(s95VarA.f409734e);
        LinkedList items = s95VarA.f409735f;
        kotlin.jvm.internal.o.f(items, "items");
        int i16 = 0;
        for (Object obj : items) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            zk0 zk0Var = new zk0();
            byte[] byteArray = ((zk0) obj).toByteArray();
            if (byteArray == null) {
                zk0Var = null;
            } else {
                try {
                    zk0Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (zk0Var != null) {
                ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
                String strH = oh3.g2.H(zk0Var, msgTalker, j16, 1);
                kotlin.jvm.internal.o.f(strH, "getThumbPath(...)");
                zk0Var.W = strH;
                ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
                String strT = oh3.g2.t(zk0Var, msgTalker, j16, 1);
                kotlin.jvm.internal.o.f(strT, "getDataPath(...)");
                zk0Var.V = strT;
                zk0Var.B0(zk0Var.f416118x0 == 0);
                zk0Var.A0(zk0Var.R == 0);
                zk0Var.j0(sourceIdPrefix + '$' + i16);
                String str = zk0Var.T;
                if ((str != null ? str.length() : 0) < 16) {
                    String string = zk0Var.toString();
                    r4 r4Var = vz1.o1.f387406a;
                    String strD = vz1.r1.d(string, 14);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavRecordInfoUtil", "change dataId from:" + zk0Var.T + " to " + strD, null);
                    zk0Var.h0(strD);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavRecordInfoUtil", "add favDataItem " + zk0Var.T + " notCheckThumb:" + zk0Var.f416112u1 + " notCheckData:" + zk0Var.f416108s1 + " dataType:" + zk0Var.I + " dataSourceId:" + zk0Var.f416091l1, null);
                if (zk0Var.I == 17) {
                    String str2 = zk0Var.Q1;
                    kotlin.jvm.internal.o.f(str2, "getRecordInfo(...)");
                    String str3 = zk0Var.f416091l1;
                    kotlin.jvm.internal.o.f(str3, "getDataSourceId(...)");
                    zk0Var.f416102p2 = b(str2, str3, msgTalker, j16);
                }
                tl0Var.f410838f.add(zk0Var);
            }
            i16 = i17;
        }
        return tl0Var;
    }
}
