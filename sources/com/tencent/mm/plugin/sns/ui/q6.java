package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;

/* loaded from: classes4.dex */
public class q6 implements sy3.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f160332b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nn5.i f160333c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f160334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f160335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i24 f160336f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f160337g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f160338h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f160339i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f160340j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ PInt f160341k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f160342l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f160343m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f160344n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i6 f160345o;

    public q6(i6 i6Var, int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) {
        this.f160345o = i6Var;
        this.f160331a = i16;
        this.f160332b = i17;
        this.f160333c = iVar;
        this.f160334d = str;
        this.f160335e = list;
        this.f160336f = i24Var;
        this.f160337g = linkedList;
        this.f160338h = i18;
        this.f160339i = z16;
        this.f160340j = list2;
        this.f160341k = pInt;
        this.f160342l = str2;
        this.f160343m = i19;
        this.f160344n = i26;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "uploadFinish"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$6"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "commit >> %b, %d"
            java.lang.String r4 = "MicroMsg.SightWidget"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            r2 = 0
            com.tencent.mm.plugin.sns.ui.i6 r3 = r12.f160345o
            if (r13 == 0) goto Lb6
            java.lang.String r13 = "sns_table_"
            long r4 = (long) r14
            java.lang.String r13 = com.tencent.mm.plugin.sns.storage.r2.j(r13, r4)
            pq3.g3 r4 = pq3.g3.f329942a
            java.lang.String r5 = "access$1500"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.NewSightWidget"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            wq4.i24 r7 = r3.f158758g0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            com.tencent.mm.ui.MMActivity r5 = r3.f159994d
            android.content.Intent r8 = r5.getIntent()
            java.lang.String r9 = "access$1600"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r6)
            boolean r10 = r3.f158782u
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r6)
            r9 = 1
            if (r10 == 0) goto L5e
            java.lang.String r10 = "access$1700"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r6)
            java.lang.String r11 = r3.f158777q
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r6)
            java.lang.String r10 = "wxa5e0de08d96cc09d"
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L5e
            r10 = r9
            goto L5f
        L5e:
            r10 = r2
        L5f:
            r4.n(r13, r7, r8, r10)
            com.tencent.mm.autogen.events.SightSendResultEvent r13 = new com.tencent.mm.autogen.events.SightSendResultEvent
            r13.<init>()
            dl.ru r4 = r13.f52125g
            r4.f214020a = r2
            r4.f214021b = r9
            r13.e()
            java.lang.String r13 = "access$1800"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r6)
            tv0.w r4 = r3.f158773o
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r6)
            if (r4 == 0) goto L94
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r6)
            tv0.w r4 = r3.f158773o
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r6)
            r4.a(r14)
            com.tencent.mm.plugin.sns.statistics.s0 r14 = com.tencent.mm.plugin.sns.statistics.q0.f155239b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r6)
            tv0.w r3 = r3.f158773o
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r6)
            r14.c(r3)
        L94:
            com.tencent.mm.plugin.sns.ui.e8 r13 = com.tencent.mm.plugin.sns.model.l4.cb()
            r13.a()
            android.content.Intent r13 = new android.content.Intent
            r13.<init>()
            android.content.Intent r14 = r5.getIntent()
            java.lang.String r3 = "is_spring"
            boolean r14 = r14.getBooleanExtra(r3, r2)
            r13.putExtra(r3, r14)
            r14 = -1
            r5.setResult(r14, r13)
            r5.finish()
            goto Lc8
        Lb6:
            r13 = 0
            java.lang.String r14 = "fake video commit is error"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r14, r13)
            com.tencent.mm.ui.MMActivity r13 = r3.f159994d
            r14 = 2131775325(0x7f104f5d, float:1.918209E38)
            android.widget.Toast r13 = tw4.u7.makeText(r13, r14, r2)
            r13.show()
        Lc8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.q6.a(boolean, int):void");
    }

    public void b(int i16, sr4.a aVar, String str) {
        String str2;
        String str3;
        SnsMethodCalculate.markStartTimeMs("workFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget$6");
        i6 i6Var = this.f160345o;
        if (!TextUtils.equals(str, i6.o(i6Var)) || TextUtils.isEmpty(str)) {
            str2 = "workFinish";
            str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$6";
        } else {
            MMActivity mMActivity = i6Var.f159994d;
            if (aVar == null) {
                i6.p(i6Var, false);
                tw4.u7.makeText(mMActivity, R.string.iil, 0).show();
                i6.q(i6Var);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "commit >> handleBackgroundVideo getRemuxVideoWork >> isError: %s", str);
                str2 = "workFinish";
                str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$6";
            } else if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "commit >> handleBackgroundVideo getRemuxVideoWork >> isSuccess workTagId: %s", str);
                i6Var.Y = null;
                i6.p(i6Var, false);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                i6Var.v();
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                str2 = "workFinish";
                str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$6";
                this.f160345o.c(this.f160331a, this.f160332b, this.f160333c, this.f160334d, this.f160335e, this.f160336f, this.f160337g, this.f160338h, this.f160339i, this.f160340j, this.f160341k, this.f160342l, this.f160343m, this.f160344n);
            } else {
                str2 = "workFinish";
                str3 = "com.tencent.mm.plugin.sns.ui.NewSightWidget$6";
                if (i16 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "commit >> handleBackgroundVideo getRemuxVideoWork >> isFailed workTagId: %s", str);
                    i6.p(i6Var, false);
                    tw4.u7.makeText(mMActivity, R.string.iil, 0).show();
                    i6.q(i6Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }
}
