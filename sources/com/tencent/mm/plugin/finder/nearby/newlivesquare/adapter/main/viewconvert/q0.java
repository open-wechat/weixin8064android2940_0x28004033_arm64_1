package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import nt0.kc;
import wq4.al2;
import wq4.rv1;
import wq4.y22;

/* loaded from: classes2.dex */
public class q0 extends c75.r {

    /* renamed from: e */
    public final boolean f114947e;

    public q0(boolean z16) {
        this.f114947e = z16;
    }

    @Override // c75.r
    public int e() {
        return this.f114947e ? R.layout.dv3 : R.layout.c6p;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        oh5.l lVar;
        String string;
        oh5.l lVar2;
        String nickname;
        rv1 rv1Var;
        ug2.l item = (ug2.l) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lf0.g gVar = new lf0.g();
        y22 y22Var = item.f372859d;
        gVar.s("Noticeid", (y22Var == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null) ? null : rv1Var.getString(4));
        String string2 = gVar.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String str = "";
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            boolean z17 = activity instanceof AppCompatActivity;
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a(appCompatActivity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadImgNoticeConvert", "optionIconReport: true", null);
            ((qh2.w) c1VarA).C3("", al2VarJ3.getString(1), "main_page_notice_card", string2);
        }
        TextView textView = (TextView) holder.n(R.id.hlq);
        boolean z18 = this.f114947e;
        if (textView != null) {
            FinderContact finderContact = (FinderContact) y22Var.getCustom(1);
            if (finderContact != null && (nickname = finderContact.getNickname()) != null) {
                str = nickname;
            }
            textView.setText(str);
            if (!z18) {
                oj.o0(textView.getPaint(), 0.8f);
            }
        }
        ImageView imageView = (ImageView) holder.n(R.id.hlp);
        if (imageView != null) {
            FinderContact finderContact2 = (FinderContact) y22Var.getCustom(1);
            String headUrl = finderContact2 != null ? finderContact2.getHeadUrl() : null;
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.a().c(new oe2.w(headUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319030i));
        }
        if (z18) {
            TextView textView2 = (TextView) holder.n(R.id.rqu);
            if (textView2 == null) {
                return;
            }
            String string3 = item.f372861f.getString(8);
            if (string3 == null || string3.length() == 0) {
                string3 = context.getResources().getString(R.string.e1t);
            }
            textView2.setText(string3);
            return;
        }
        long integer = (((rv1) y22Var.getCustom(0)) != null ? r1.getInteger(0) : 0) * 1000;
        rv1 rv1Var2 = (rv1) y22Var.getCustom(0);
        if (rv1Var2 != null && rv1Var2.getInteger(20) == 1) {
            string = context.getResources().getString(R.string.mq_, DateFormat.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fc2), integer));
        } else {
            md2.j4 j4Var = md2.j4.f304079a;
            String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fc4);
            Boolean bool = Boolean.FALSE;
            if (string4 == null || string4.length() == 0) {
                string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fc2);
            }
            String str2 = string4;
            kotlin.jvm.internal.o.d(str2);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = Calendar.getInstance();
            Date date = new Date(integer);
            ((Calendar) h0Var.f292782d).setTime(date);
            int i18 = ((Calendar) h0Var.f292782d).get(6);
            Calendar calendar = Calendar.getInstance();
            Date date2 = new Date(kc.c());
            calendar.setTime(date2);
            int i19 = i18 - calendar.get(6);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "[getFinderLiveNoticeTips] dayDiff:" + i19 + ", bookTime:" + date + ", todayTime:" + date2, null);
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            h0Var2.f292782d = com.tencent.mm.plugin.finder.assist.w2.p(com.tencent.mm.sdk.platformtools.a3.f181960a, integer).toString();
            if (!com.tencent.mm.sdk.platformtools.k2.j()) {
                int i26 = ((Calendar) h0Var.f292782d).get(1);
                int i27 = ((Calendar) h0Var.f292782d).get(2) + 1;
                int i28 = ((Calendar) h0Var.f292782d).get(5);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i26);
                sb6.append('.');
                sb6.append(i27);
                sb6.append('.');
                sb6.append(i28);
                lVar = new oh5.l(sb6.toString(), h0Var2.f292782d);
            } else if (kotlin.jvm.internal.o.b(bool, bool)) {
                if (i19 == -1) {
                    lVar2 = new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fdi), h0Var2.f292782d);
                } else if (i19 == 0) {
                    lVar2 = new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fd_), h0Var2.f292782d);
                } else if (i19 == 1) {
                    lVar2 = new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fda), h0Var2.f292782d);
                } else if (i19 != 2) {
                    lVar = md2.j4.u(h0Var, false, str2, integer, h0Var2, bool);
                } else {
                    lVar2 = new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dc3), h0Var2.f292782d);
                }
                lVar = lVar2;
            } else {
                lVar = md2.j4.u(h0Var, false, str2, integer, h0Var2, bool);
            }
            lVar.toString();
            string = ((String) lVar.f319907d) + ' ' + ((String) lVar.f319908e);
        }
        kotlin.jvm.internal.o.d(string);
        TextView textView3 = (TextView) holder.n(R.id.hlo);
        if (textView3 != null) {
            textView3.setText(string);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        TextView textView;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!this.f114947e || (textView = (TextView) holder.n(R.id.rqu)) == null) {
            return;
        }
        sj.a(textView);
    }
}
