package jz3;

import android.content.Context;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.dx;
import wq4.mv5;

/* loaded from: classes4.dex */
public abstract class i2 extends kz3.f1 implements t3, s3, u3, e, d, i3, q3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    private final void O(String str) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return;
        }
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return;
        }
        if (!wk5.n0.y(str, pVarK.f1(), false)) {
            SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return;
        }
        s6.k(str, 2);
        int iL = L(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.Notify", "unTranslateComment, id:" + str + " position:" + iL, null);
        ImproveInteractionLayout commentView = getCommentView();
        if (commentView != null) {
            commentView.i(iL);
        }
        SnsMethodCalculate.markEndTimeMs("unTranslateComment", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
    }

    private final void P(String str) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return;
        }
        if (!kotlin.jvm.internal.o.b(pVarK.i1(), str)) {
            SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.Notify", "unTranslatePostDesc, id:" + str + '-' + pVarK.f1(), null);
        s6.k(str, 2);
        getContentText().i();
        SnsMethodCalculate.markEndTimeMs("unTranslatePostDesc", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
    }

    public final int L(String str) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("calculateCommentPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("calculateCommentPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
            return -1;
        }
        String str2 = (String) wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null).get(1);
        int i16 = 0;
        for (Object obj : pVarK.getCommentList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            mv5 mv5Var = (mv5) obj;
            int i18 = mv5Var.f405210m;
            if (kotlin.jvm.internal.o.b((i18 != 0 ? Integer.valueOf(i18) : Long.valueOf(mv5Var.f405215r)).toString(), str2)) {
                SnsMethodCalculate.markEndTimeMs("calculateCommentPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                return i16;
            }
            i16 = i17;
        }
        SnsMethodCalculate.markEndTimeMs("calculateCommentPosition", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        return -1;
    }

    public boolean M(ChangeTranslateLanguageEvent event) {
        pz3.a data;
        nz3.p pVarK;
        mv5 mv5Var;
        nz3.p pVarK2;
        nz3.p pVarK3;
        nz3.p pVarK4;
        nz3.p pVarK5;
        nz3.p pVarK6;
        nz3.p pVarK7;
        nz3.p pVarK8;
        SnsInfo snsInfoG1;
        SnsMethodCalculate.markStartTimeMs("changeTransCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("changeTranslateListener >> ");
        dl.a2 a2Var = event.f51382g;
        sb6.append(a2Var.f212272a);
        SnsInfo snsInfoG12 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.Notify", sb6.toString(), null);
        String str = a2Var.f212272a;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(str);
            if (wk5.i0.w(str, "sns_content_", false)) {
                String strR = wk5.i0.r(str, "sns_content_", "", false);
                pz3.a data2 = getData();
                if (kotlin.jvm.internal.o.b((data2 == null || (pVarK8 = data2.k()) == null || (snsInfoG1 = pVarK8.g1()) == null) ? null : snsInfoG1.getSnsId(), strR)) {
                    P(strR);
                    pz3.a data3 = getData();
                    if (data3 != null && (pVarK7 = data3.k()) != null) {
                        snsInfoG12 = pVarK7.g1();
                    }
                    s6.m(snsInfoG12);
                }
            } else if (wk5.i0.w(str, "sns_comment_", false) && (data = getData()) != null && (pVarK = data.k()) != null && wk5.n0.y(str, pVarK.f1(), false)) {
                String strR2 = wk5.i0.r(str, "sns_comment_", "", false);
                O(strR2);
                SnsMethodCalculate.markStartTimeMs("getCommentInfoByStoreId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                pz3.a data4 = getData();
                if (data4 == null || (pVarK6 = data4.k()) == null) {
                    SnsMethodCalculate.markEndTimeMs("getCommentInfoByStoreId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                } else {
                    String str2 = (String) wk5.n0.b0(strR2, new String[]{";"}, false, 0, 6, null).get(1);
                    int i16 = 0;
                    for (Object obj : pVarK6.getCommentList()) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        mv5 mv5Var2 = (mv5) obj;
                        int i18 = mv5Var2.f405210m;
                        if (kotlin.jvm.internal.o.b((i18 != 0 ? Integer.valueOf(i18) : Long.valueOf(mv5Var2.f405215r)).toString(), str2)) {
                            SnsMethodCalculate.markEndTimeMs("getCommentInfoByStoreId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                            mv5Var = mv5Var2;
                            break;
                        }
                        i16 = i17;
                    }
                    SnsMethodCalculate.markEndTimeMs("getCommentInfoByStoreId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
                }
                mv5Var = null;
                if (mv5Var != null) {
                    pz3.a data5 = getData();
                    if (((data5 == null || (pVarK5 = data5.k()) == null) ? null : pVarK5.g1()) != null) {
                        pz3.a data6 = getData();
                        SnsInfo snsInfoG13 = (data6 == null || (pVarK4 = data6.k()) == null) ? null : pVarK4.g1();
                        kotlin.jvm.internal.o.d(snsInfoG13);
                        String strT0 = pw3.x0.t0(snsInfoG13.field_snsId);
                        String str3 = mv5Var.f405208h;
                        pz3.a data7 = getData();
                        SnsInfo snsInfoG14 = (data7 == null || (pVarK3 = data7.k()) == null) ? null : pVarK3.g1();
                        kotlin.jvm.internal.o.d(snsInfoG14);
                        String str4 = snsInfoG14.field_userName;
                        pz3.a data8 = getData();
                        if (data8 != null && (pVarK2 = data8.k()) != null) {
                            snsInfoG12 = pVarK2.g1();
                        }
                        kotlin.jvm.internal.o.d(snsInfoG12);
                        s6.l(new com.tencent.mm.plugin.sns.ui.u1(null, strT0, mv5Var, null, str3, null, 1, str4, snsInfoG12.getTimeLine().Id));
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("changeTransCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        return false;
    }

    public boolean N(SnsUnTranslateEvent event) {
        SnsMethodCalculate.markStartTimeMs("unTansCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        kotlin.jvm.internal.o.g(event, "event");
        dx dxVar = event.f52189g;
        String str = dxVar.f212661b;
        int i16 = dxVar.f212660a;
        if (i16 == 1) {
            kotlin.jvm.internal.o.d(str);
            P(str);
        } else if (i16 == 2) {
            O(str);
        }
        SnsMethodCalculate.markEndTimeMs("unTansCallback", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemNotify");
        return false;
    }
}
