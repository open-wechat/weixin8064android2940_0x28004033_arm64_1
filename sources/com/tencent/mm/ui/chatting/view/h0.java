package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageScheduleReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.wepicker.RemindTimePickerRemake;
import com.tencent.mm.wepicker.WePicker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import ph5.x0;

/* loaded from: classes7.dex */
public final class h0 implements l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f190347a;

    /* renamed from: b, reason: collision with root package name */
    public final String f190348b;

    /* renamed from: c, reason: collision with root package name */
    public final String f190349c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f190350d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f190351e;

    /* renamed from: f, reason: collision with root package name */
    public MMTextView f190352f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f190353g;

    /* renamed from: h, reason: collision with root package name */
    public RemindTimePickerRemake f190354h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f190355i;

    /* renamed from: j, reason: collision with root package name */
    public o3 f190356j;

    /* renamed from: k, reason: collision with root package name */
    public View f190357k;

    /* renamed from: l, reason: collision with root package name */
    public k f190358l;

    /* renamed from: m, reason: collision with root package name */
    public Calendar f190359m;

    /* renamed from: n, reason: collision with root package name */
    public final MessageScheduleReportStruct f190360n;

    /* JADX WARN: Can't wrap try/catch for region: R(9:103|(1:105)(2:106|(1:108)(2:109|(1:111)(12:113|(3:116|(15:227|122|(1:124)(1:125)|126|(1:128)(2:129|(1:131))|132|(4:135|220|136|(7:138|(1:140)(1:141)|142|(1:144)(1:145)|146|(1:148)(1:149)|150)(2:151|(5:153|(1:155)(1:156)|157|(1:159)(1:160)|161)(1:165)))|166|167|221|168|(6:170|(1:172)(1:173)|174|(1:176)(1:177)|(4:182|(1:185)|186|195)|198)(3:187|(3:189|(1:191)(1:192)|(2:194|195))|198)|(1:200)|(1:205)(1:204)|(1:207))(1:121)|114)|225|133|(0)|166|167|221|168|(0)(0)|(0)|(2:205|(0))(0))))|112|167|221|168|(0)(0)|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0471, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0472, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Remind.MMRemindDatePickerRemake", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x041e A[Catch: Exception -> 0x0471, TryCatch #1 {Exception -> 0x0471, blocks: (B:168:0x0416, B:170:0x041e, B:172:0x0425, B:174:0x042b, B:176:0x0432, B:182:0x043f, B:185:0x0447, B:186:0x0449, B:187:0x0450, B:189:0x045e, B:191:0x0464, B:194:0x046c), top: B:221:0x0416 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0450 A[Catch: Exception -> 0x0471, TryCatch #1 {Exception -> 0x0471, blocks: (B:168:0x0416, B:170:0x041e, B:172:0x0425, B:174:0x042b, B:176:0x0432, B:182:0x043f, B:185:0x0447, B:186:0x0449, B:187:0x0450, B:189:0x045e, B:191:0x0464, B:194:0x046c), top: B:221:0x0416 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0482 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x048a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h0(android.content.Context r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.view.h0.<init>(android.content.Context, java.lang.String, java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void a(boolean z16) {
        this.f190360n.f56289d = z16 ? 1L : 2L;
        ah0.v.J(null, new f0(this));
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void b(k kVar) {
        this.f190358l = kVar;
    }

    public final void c(Calendar calendar) {
        int i16 = ((calendar.get(12) + 4) / 5) * 5;
        if (i16 < 60) {
            calendar.set(12, i16);
        } else {
            calendar.add(11, 1);
            calendar.set(12, 0);
        }
    }

    public final boolean d(Calendar calendar, int i16, int i17) {
        if (1 <= i16 && i16 < 13) {
            if (1 <= i17 && i17 < 32) {
                int i18 = i16 - 1;
                if (calendar.get(2) == i18 && calendar.get(5) == i17) {
                    return false;
                }
                calendar.set(2, i18);
                calendar.set(5, i17);
                return true;
            }
        }
        return false;
    }

    public final long e(List list, WeButton weButton, int i16, int i17) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WeButton weButton2 = (WeButton) it.next();
            if (weButton2 != null) {
                weButton2.setSelected(false);
            }
        }
        weButton.setSelected(true);
        Calendar calendar = Calendar.getInstance();
        calendar.add(i17, i16);
        f(calendar);
        Object objClone = calendar.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.Calendar");
        this.f190359m = (Calendar) objClone;
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "Set quick select time: " + calendar.getTime(), null);
        return calendar.getTimeInMillis();
    }

    public final long f(Calendar calendar) {
        String string;
        String string2;
        Object objClone = calendar.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        c(calendar2);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.add(12, 6);
        if (calendar2.before(calendar3)) {
            calendar2.setTimeInMillis(calendar3.getTimeInMillis());
            c(calendar2);
        }
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "setSelectTime " + calendar.getTime() + " Adjusted time: " + calendar2.getTime(), null);
        RemindTimePickerRemake remindTimePickerRemake = this.f190354h;
        boolean z16 = false;
        if (remindTimePickerRemake != null) {
            long timeInMillis = calendar2.getTimeInMillis();
            Calendar calendar4 = remindTimePickerRemake.f200949r;
            long timeInMillis2 = timeInMillis - calendar4.getTimeInMillis();
            if (timeInMillis2 <= 360000 || timeInMillis2 >= 31536000000L) {
                kk.f("MicroMsg.RemindTimePickerRemake", "set time error", new Object[0]);
            } else {
                Iterator it = ji5.p.l(calendar4.get(1), calendar2.get(1)).iterator();
                int i16 = 0;
                while (((ji5.j) it).hasNext()) {
                    int iB = ((x0) it).b();
                    i16 += (iB % 400 == 0 || (iB % 100 != 0 && iB % 4 == 0)) ? 366 : 365;
                }
                int i17 = (i16 + calendar2.get(6)) - calendar4.get(6);
                ArrayList arrayList = remindTimePickerRemake.f200947p;
                ((WePicker) arrayList.get(0)).f1(RemindTimePickerRemake.a(remindTimePickerRemake, false, 1, null), i17);
                List list = remindTimePickerRemake.f200948q;
                list.set(0, Integer.valueOf(i17));
                int i18 = calendar2.get(11);
                if (i17 == 0) {
                    i18 -= remindTimePickerRemake.f200954w;
                }
                ((WePicker) arrayList.get(1)).f1(remindTimePickerRemake.b(), i18);
                list.set(1, Integer.valueOf(i18));
                int i19 = calendar2.get(12);
                if (i17 == 0 && i18 == 0) {
                    i19 -= remindTimePickerRemake.f200955x;
                }
                ((WePicker) arrayList.get(2)).f1(remindTimePickerRemake.c(), i19);
                list.set(2, Integer.valueOf(i19));
            }
        }
        Calendar calendar5 = Calendar.getInstance();
        boolean z17 = calendar2.get(1) == calendar5.get(1) && calendar2.get(6) == calendar5.get(6);
        Context context = this.f190347a;
        if (z17) {
            string = context.getString(R.string.lxj);
        } else {
            Calendar calendar6 = Calendar.getInstance();
            calendar6.add(6, 1);
            if (calendar2.get(1) == calendar6.get(1) && calendar2.get(6) == calendar6.get(6)) {
                string = context.getString(R.string.lxk);
            } else {
                Calendar calendar7 = Calendar.getInstance();
                calendar7.add(6, 2);
                if (calendar2.get(1) == calendar7.get(1) && calendar2.get(6) == calendar7.get(6)) {
                    z16 = true;
                }
                string = z16 ? context.getString(R.string.lxd) : context.getString(R.string.lxh, Integer.valueOf(calendar2.get(2) + 1), Integer.valueOf(calendar2.get(5)));
            }
        }
        kotlin.jvm.internal.o.d(string);
        MMTextView mMTextView = this.f190350d;
        if (mMTextView != null) {
            mMTextView.setText(string);
        }
        switch (calendar2.get(7)) {
            case 1:
                string2 = context.getString(R.string.o4k);
                break;
            case 2:
                string2 = context.getString(R.string.o4i);
                break;
            case 3:
                string2 = context.getString(R.string.o4m);
                break;
            case 4:
                string2 = context.getString(R.string.o4n);
                break;
            case 5:
                string2 = context.getString(R.string.o4l);
                break;
            case 6:
                string2 = context.getString(R.string.o4h);
                break;
            case 7:
                string2 = context.getString(R.string.o4j);
                break;
            default:
                string2 = "";
                break;
        }
        kotlin.jvm.internal.o.d(string2);
        MMTextView mMTextView2 = this.f190351e;
        if (mMTextView2 != null) {
            mMTextView2.setText(string2);
        }
        int i26 = calendar2.get(11);
        int i27 = calendar2.get(12);
        MMTextView mMTextView3 = this.f190352f;
        if (mMTextView3 != null) {
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i26), Integer.valueOf(i27)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            mMTextView3.setText(str);
        }
        return calendar2.getTimeInMillis();
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void hide() {
        o3 o3Var = this.f190356j;
        if (o3Var != null) {
            o3Var.z();
        }
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "hide", null);
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void show() {
        o3 o3Var = this.f190356j;
        if (o3Var != null) {
            o3Var.A();
        }
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "show", null);
        ah0.v.J(null, new g0(this));
    }
}
