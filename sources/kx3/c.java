package kx3;

import com.tencent.mm.autogen.mmdata.rpt.SnsRabbiot2023ExposeStruct;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.c0;
import pw3.x0;
import wq4.d06;
import wq4.mv5;
import wq4.r50;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f294494a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f294495b = new HashMap();

    public final void a(SnsInfo snsInfo, int i16, boolean z16) {
        int i17;
        int i18;
        int i19;
        d06 d06Var;
        SnsMethodCalculate.markStartTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        if (!g.f294502d.y(snsInfo.getTimeLine())) {
            SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        String strC = c(snsInfo, i16);
        HashMap map = f294495b;
        if (!map.containsKey(strC)) {
            map.put(strC, new SnsRabbiot2023ExposeStruct());
        }
        SnsRabbiot2023ExposeStruct snsRabbiot2023ExposeStruct = (SnsRabbiot2023ExposeStruct) map.get(strC);
        if (snsRabbiot2023ExposeStruct == null) {
            SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        if (timeLine == null) {
            SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        snsRabbiot2023ExposeStruct.f57777d = snsRabbiot2023ExposeStruct.b("feedID", x0.t0(snsInfo.field_snsId), true);
        snsRabbiot2023ExposeStruct.f57778e = snsRabbiot2023ExposeStruct.b("publishUin", snsInfo.getUserName(), true);
        snsRabbiot2023ExposeStruct.f57780g = g.w(timeLine, snsInfo.isAd(), z16) ? 1 : 0;
        String str = timeLine.ContentDesc;
        int i26 = 0;
        snsRabbiot2023ExposeStruct.f57781h = str != null ? str.length() : 0;
        SnsObject snsObjectE = s5.e(snsInfo);
        o.d(snsObjectE);
        SnsMethodCalculate.markStartTimeMs("calculateMyCommentCount", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        String strLb = l4.lb();
        LinkedList<mv5> linkedList = snsObjectE.CommentUserList;
        if (linkedList != null) {
            i17 = 0;
            i18 = 0;
            for (mv5 mv5Var : linkedList) {
                if (o.b(mv5Var.f405204d, strLb)) {
                    if (x8.K0(mv5Var.f405212o)) {
                        i17++;
                    } else {
                        i18++;
                    }
                }
            }
        } else {
            i17 = 0;
            i18 = 0;
        }
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        SnsMethodCalculate.markEndTimeMs("calculateMyCommentCount", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        int iIntValue = numValueOf.intValue();
        snsRabbiot2023ExposeStruct.f57784k = numValueOf2.intValue() + iIntValue;
        SnsMethodCalculate.markStartTimeMs("calculateMyLikeCount", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        String strLb2 = l4.lb();
        LinkedList<mv5> linkedList2 = snsObjectE.LikeUserList;
        if (linkedList2 == null || linkedList2.isEmpty()) {
            i19 = 0;
        } else {
            Iterator<T> it = linkedList2.iterator();
            i19 = 0;
            while (it.hasNext()) {
                if (o.b(((mv5) it.next()).f405204d, strLb2) && (i19 = i19 + 1) < 0) {
                    c0.o();
                    throw null;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("calculateMyLikeCount", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        snsRabbiot2023ExposeStruct.f57785l = i19;
        snsRabbiot2023ExposeStruct.f57783j = iIntValue;
        LinkedList<mv5> linkedList3 = snsObjectE.CommentUserList;
        snsRabbiot2023ExposeStruct.f57789p = linkedList3 != null ? linkedList3.size() : 0;
        LinkedList<mv5> linkedList4 = snsObjectE.CommentUserList;
        snsRabbiot2023ExposeStruct.f57782i = linkedList4 != null ? linkedList4.size() : 0;
        LinkedList<mv5> linkedList5 = snsObjectE.LikeUserList;
        snsRabbiot2023ExposeStruct.f57790q = linkedList5 != null ? linkedList5.size() : 0;
        r50 r50Var = timeLine.ContentObj;
        if (r50Var != null && (d06Var = r50Var.B) != null) {
            i26 = d06Var.f396948e;
        }
        snsRabbiot2023ExposeStruct.f57791r = i26;
        snsRabbiot2023ExposeStruct.f57787n++;
        snsRabbiot2023ExposeStruct.f57786m = i16;
        if (snsInfo.isAd()) {
            snsRabbiot2023ExposeStruct.f57792s = snsRabbiot2023ExposeStruct.b("aid", snsInfo.getAid(), true);
        }
        SnsMethodCalculate.markEndTimeMs("feedExpose", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
    }

    public final void b(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("feedSpringTailClick", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("feedSpringTailClick", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
            return;
        }
        String strC = c(snsInfo, i16);
        HashMap map = f294495b;
        if (!map.containsKey(strC)) {
            map.put(strC, new SnsRabbiot2023ExposeStruct());
        }
        SnsRabbiot2023ExposeStruct snsRabbiot2023ExposeStruct = (SnsRabbiot2023ExposeStruct) map.get(strC);
        if (snsRabbiot2023ExposeStruct == null) {
            SnsMethodCalculate.markEndTimeMs("feedSpringTailClick", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        } else {
            snsRabbiot2023ExposeStruct.f57788o++;
            SnsMethodCalculate.markEndTimeMs("feedSpringTailClick", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        }
    }

    public final String c(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("makeUniqueKey", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        String str = snsInfo.getLocalid() + '-' + i16;
        SnsMethodCalculate.markEndTimeMs("makeUniqueKey", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        return str;
    }
}
