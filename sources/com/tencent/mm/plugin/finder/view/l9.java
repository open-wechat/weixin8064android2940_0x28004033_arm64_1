package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes2.dex */
public final class l9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedLiveNoticeView f124561d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f124562e;

    /* renamed from: f */
    public final /* synthetic */ Context f124563f;

    /* renamed from: g */
    public final /* synthetic */ String f124564g;

    /* renamed from: h */
    public final /* synthetic */ al2 f124565h;

    /* renamed from: i */
    public final /* synthetic */ Long f124566i;

    /* renamed from: m */
    public final /* synthetic */ NoticeStatusView f124567m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(FinderFeedLiveNoticeView finderFeedLiveNoticeView, rv1 rv1Var, Context context, String str, al2 al2Var, Long l16, NoticeStatusView noticeStatusView) {
        super(2);
        this.f124561d = finderFeedLiveNoticeView;
        this.f124562e = rv1Var;
        this.f124563f = context;
        this.f124564g = str;
        this.f124565h = al2Var;
        this.f124566i = l16;
        this.f124567m = noticeStatusView;
    }

    public static final void a(String str, Context context, Long l16, NoticeStatusView noticeStatusView, FinderFeedLiveNoticeView finderFeedLiveNoticeView, rv1 rv1Var, al2 al2Var, rv1 rv1Var2, int i16, String str2) throws Resources.NotFoundException {
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa qaVar = (dz0.qa) mVarC;
        String string = rv1Var2.getString(4);
        kotlin.jvm.internal.o.d(string);
        AppCompatActivity activity = (AppCompatActivity) context;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        MMActivity mMActivity = (MMActivity) context;
        String stringExtra = mMActivity.getIntent().getStringExtra("key_promotion_token");
        String stringExtra2 = mMActivity.getIntent().getStringExtra("FINDER_PRODUCT_LAST_GLOBAL_MSG_ID");
        rg0.j1.d().g(dz0.qa.wg(qaVar, str, string, i16, al2VarJ3, stringExtra, 11, l16, null, str2, null, null, stringExtra2 == null ? "" : stringExtra2, 1664, null));
        dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String string2 = rv1Var2.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar2).Ia(str, string2) == null) {
            dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            String string3 = rv1Var2.getString(4);
            if (string3 == null) {
                string3 = "";
            }
            ((f12.a1) qaVar3).da(str, string3, rv1Var2);
        } else {
            dz0.qa qaVar4 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            String string4 = rv1Var2.getString(4);
            if (string4 == null) {
                string4 = "";
            }
            rv1 rv1VarIa = ((f12.a1) qaVar4).Ia(str, string4);
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(rv1Var2.getInteger(1)));
            }
        }
        ((p62.b4) ((pp2.h7) d05.z.f207384a.a(activity).c(pp2.h7.class))).f324651d.v0(str);
        noticeStatusView.f(str, finderFeedLiveNoticeView.f123307p, new j9(rv1Var));
        e(al2Var, finderFeedLiveNoticeView, rv1Var2, i16);
        if (i16 == 1 && finderFeedLiveNoticeView.isAutoCloseAfterSubscribe) {
            kotlinx.coroutines.q2 q2Var = finderFeedLiveNoticeView.f123299e;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            finderFeedLiveNoticeView.f123299e = kotlinx.coroutines.l.d(finderFeedLiveNoticeView.f123298d, null, null, new k9(finderFeedLiveNoticeView, null), 3, null);
        }
    }

    public static final void d(rv1 rv1Var, int i16, al2 al2Var, FinderFeedLiveNoticeView finderFeedLiveNoticeView, String str, Context context, Long l16, NoticeStatusView noticeStatusView) throws Resources.NotFoundException {
        rv1Var.set(1, 1);
        lf0.g gVar = new lf0.g();
        gVar.s("source_type", Integer.valueOf(i16 == 1 ? 5 : 4));
        xu4 xu4Var = (xu4) rv1Var.getCustom(10);
        boolean z16 = false;
        gVar.s("pay_type", Integer.valueOf((xu4Var == null || !xu4Var.getBoolean(0)) ? 0 : 1));
        String string = rv1Var.getString(8);
        if (string != null) {
            if (string.length() > 0) {
                z16 = true;
            }
        }
        gVar.s("page_type", z16 ? "get_ticket" : "");
        y00.w0 w0Var = (y00.w0) bv4.n0.c(y00.w0.class);
        yc2.n4 n4Var = yc2.n4.f434174g;
        String strValueOf = String.valueOf(al2Var.getInteger(5));
        String string2 = rv1Var.getString(3);
        String str2 = string2 == null ? "" : string2;
        String string3 = gVar.toString();
        String string4 = rv1Var.getString(4);
        long j16 = finderFeedLiveNoticeView.f123306o;
        int integer = al2Var.getInteger(5);
        lf0.g gVar2 = new lf0.g();
        gVar2.o("notice_type", 1);
        String string5 = gVar2.toString();
        kotlin.jvm.internal.o.d(w0Var);
        y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, str2, string3, string4, string5, j16, integer, null, 33248, null);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        a(str, context, l16, noticeStatusView, finderFeedLiveNoticeView, rv1Var, al2Var, rv1Var, 2, v52.p3.f378610a.l(String.valueOf(al2Var.getInteger(5)), -1, null, null, gVar.toString()));
        tw4.u7.i(context, context.getString(R.string.cn8), R.raw.icons_filled_done);
    }

    public static final void e(al2 al2Var, FinderFeedLiveNoticeView finderFeedLiveNoticeView, rv1 rv1Var, int i16) {
        fk2.i0 i0Var = fk2.i0.f230361a;
        FinderItem finderItemH = cl2.k.f24702a.h(finderFeedLiveNoticeView.f123306o);
        int i17 = i16 == 1 ? 83 : 84;
        String string = rv1Var.getString(4);
        if (string == null) {
            string = "";
        }
        fk2.i0.e(i0Var, al2Var, finderItemH, i17, string, 0, 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b0  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r66, java.lang.Object r67) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.l9.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
