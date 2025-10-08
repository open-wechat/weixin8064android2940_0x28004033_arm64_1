package com.tencent.mm.mj_template.sns.compose.widget;

import android.util.ArrayMap;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mapsdk.internal.km;
import wq4.gm6;
import wq4.ql6;
import wq4.w30;

/* loaded from: classes6.dex */
public final class i5 {
    public i5(kotlin.jvm.internal.i iVar) {
    }

    public final j5 a(String dataId) {
        kotlin.jvm.internal.o.g(dataId, "dataId");
        return (j5) j5.f65903o.get(dataId);
    }

    public final j5 b(MJTemplateInfo template, y4 creator) {
        kotlin.jvm.internal.o.g(template, "template");
        kotlin.jvm.internal.o.g(creator, "creator");
        String templateID = template.getTemplateID();
        ArrayMap arrayMap = j5.f65903o;
        if (!arrayMap.containsKey(templateID)) {
            arrayMap.put(templateID, creator.a(template));
        }
        Object obj = arrayMap.get(templateID);
        kotlin.jvm.internal.o.d(obj);
        return (j5) obj;
    }

    public final j5 c(gm6 template) {
        kotlin.jvm.internal.o.g(template, "template");
        String str = template.f400051d;
        if (str == null) {
            str = "";
        }
        w30 w30Var = template.f400054g;
        String str2 = w30Var != null ? w30Var.f413113d : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = w30Var != null ? w30Var.f413116g : null;
        String str4 = str3 == null ? "" : str3;
        ql6 ql6Var = template.f400061q;
        long j16 = ql6Var != null ? ql6Var.f408386d : 0;
        long j17 = ql6Var != null ? ql6Var.f408388f : 0;
        String str5 = template.f400066v;
        com.tencent.mm.protobuf.g gVar = template.f400065u;
        ArrayMap arrayMap = j5.f65903o;
        if (!arrayMap.containsKey(str)) {
            arrayMap.put(str, new j5(str, str2, str4, j16, j17, gVar, null, str5, null, km.f31538e, null));
        }
        Object obj = arrayMap.get(str);
        kotlin.jvm.internal.o.d(obj);
        return (j5) obj;
    }
}
