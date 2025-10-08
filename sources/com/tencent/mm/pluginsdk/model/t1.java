package com.tencent.mm.pluginsdk.model;

import java.util.LinkedList;
import wq4.s95;
import wq4.tl0;
import wq4.zk0;

@cv4.b
/* loaded from: classes7.dex */
public final class t1 extends bv4.w implements vz1.u3 {
    public String aa(String title, String desc, tl0 protoItem, int i16) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(protoItem, "protoItem");
        ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
        String strN = oh3.g2.N(title, desc, "", protoItem, protoItem.f410838f);
        kotlin.jvm.internal.o.f(strN, "toRecordInfo(...)");
        return i16 != 35 ? wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(strN, "cdndataurl", "cdn_dataurl", false), "cdndatakey", "cdn_datakey", false), "cdnthumburl", "cdn_thumburl", false), "cdnthumbkey", "cdn_thumbkey", false), "datasize", "fullsize", false), "thumbsize", "thumbfullsize", false), "sourcename", "datasrcname", false), "sourcetime", "datasrctime", false), "streamlowbandurl", "stream_lowbandurl", false), "streamdataurl", "stream_dataurl", false), "streamweburl", "stream_weburl", false) : strN;
    }

    public tl0 da(String recordInfo) {
        kotlin.jvm.internal.o.g(recordInfo, "recordInfo");
        s95 s95VarA = v1.a(recordInfo);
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
            tl0Var.f410838f.add((zk0) obj);
            i16 = i17;
        }
        return tl0Var;
    }
}
