package dz0;

import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.hd0;
import wq4.wm0;

/* loaded from: classes2.dex */
public interface qa extends bv4.m {
    static /* synthetic */ void Se(qa qaVar, Context context, Intent intent, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoReplayUI");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        ((f12.a1) qaVar).Na(context, intent, z16);
    }

    static /* synthetic */ int p2(qa qaVar, Context context, qb2.k4 k4Var, String str, String str2, Intent intent, boolean z16, di5.a aVar, int i16, Object obj) {
        if (obj == null) {
            return ((f12.a1) qaVar).Ma(context, k4Var, (i16 & 4) != 0 ? "" : str, str2, (i16 & 16) != 0 ? null : intent, (i16 & 32) != 0 ? false : z16, (i16 & 64) != 0 ? null : aVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goVisitorUIWithCheck");
    }

    static qp2.j wd(qa qaVar, List units, int i16, int i17, int i18, String str, String str2, List list, hd0 hd0Var, int i19, String str3, wm0 wm0Var, Integer num, String str4, al2 al2Var, com.tencent.mm.protobuf.g gVar, int i26, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doCgiFinderBatchGetObjectAsyncLoadInfo");
        }
        int i27 = (i26 & 2) != 0 ? 0 : i16;
        int i28 = (i26 & 4) != 0 ? 0 : i17;
        int i29 = (i26 & 8) != 0 ? 0 : i18;
        String finderUserName = (i26 & 16) != 0 ? "" : str;
        String uxInfo = (i26 & 32) != 0 ? "" : str2;
        List list2 = (i26 & 64) != 0 ? null : list;
        hd0 hd0Var2 = (i26 & 128) != 0 ? null : hd0Var;
        int i36 = (i26 & 256) != 0 ? 0 : i19;
        String str5 = (i26 & 512) != 0 ? null : str3;
        wm0 wm0Var2 = (i26 & 1024) != 0 ? null : wm0Var;
        Integer num2 = (i26 & 2048) != 0 ? null : num;
        String source = (i26 & 4096) != 0 ? "" : str4;
        com.tencent.mm.protobuf.g gVar2 = (i26 & 16384) != 0 ? null : gVar;
        ((f12.a1) qaVar).getClass();
        kotlin.jvm.internal.o.g(units, "units");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        kotlin.jvm.internal.o.g(source, "source");
        return new g32.q(units, i27, i28, i29, finderUserName, uxInfo, list2, hd0Var2, i36, str5, wm0Var2, num2, source, al2Var, gVar2);
    }

    static com.tencent.mm.modelbase.n1 wg(qa qaVar, String userName, String noticeId, int i16, al2 al2Var, String str, Integer num, Long l16, Integer num2, String str2, String str3, LinkedList linkedList, String str4, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNetSceneAudienceReserveLive");
        }
        String str5 = (i17 & 16) != 0 ? "" : str;
        Integer num3 = (i17 & 32) != 0 ? -1 : num;
        Long l17 = (i17 & 64) != 0 ? -1L : l16;
        Integer num4 = (i17 & 128) != 0 ? 0 : num2;
        String str6 = (i17 & 256) != 0 ? "" : str2;
        String fromQrcode = (i17 & 512) != 0 ? "" : str3;
        LinkedList noticeTypeList = (i17 & 1024) != 0 ? new LinkedList() : linkedList;
        String gmsgId = (i17 & 2048) == 0 ? str4 : "";
        ((f12.a1) qaVar).getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(fromQrcode, "fromQrcode");
        kotlin.jvm.internal.o.g(noticeTypeList, "noticeTypeList");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        return new g32.s4(userName, noticeId, i16, al2Var, str5, num3, l17, num4, str6, fromQrcode, null, noticeTypeList, gmsgId, 1024, null);
    }

    static /* synthetic */ void ye(qa qaVar, ImageView imageView, String str, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBlurBitmap");
        }
        if ((i17 & 4) != 0) {
            i16 = 25;
        }
        ((f12.a1) qaVar).ob(imageView, str, i16);
    }
}
