package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class jl extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.axx;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String headUrl;
        String nickname;
        FinderAuthInfo authInfo;
        String str;
        String string;
        String str2;
        sf2.o2 item = (sf2.o2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("bind view ");
        qd2.a aVar = qd2.a.f335566a;
        FinderObject finderObject = item.f355502n;
        sb6.append(aVar.x(finderObject, i16));
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePurchaseListConvert", sb6.toString(), null);
        View viewN = holder.n(R.id.lyb);
        String strR1 = item.R1();
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (viewN != null) {
            p1Var.f().c(new oe2.z3(strR1, f40.f119622f), (MMRoundCornerImageView) viewN, p1Var.h(oe2.o1.f319025d));
        }
        fj0.d dVarA = p1Var.a();
        b32.g gVar = b32.h.f11556a;
        b32.s1 s1VarB = gVar.b(finderObject.getUsername());
        if (s1VarB != null) {
            headUrl = s1VarB.I0();
        } else {
            FinderContact contact = finderObject.getContact();
            headUrl = contact != null ? contact.getHeadUrl() : null;
            if (headUrl == null) {
                headUrl = "";
            }
        }
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        View viewN2 = holder.n(R.id.lyf);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        TextView textView = (TextView) holder.n(R.id.lyz);
        b32.s1 s1VarB2 = gVar.b(finderObject.getUsername());
        if (s1VarB2 != null) {
            nickname = s1VarB2.J0();
        } else {
            FinderContact contact2 = finderObject.getContact();
            nickname = contact2 != null ? contact2.getNickname() : null;
            if (nickname == null) {
                nickname = "";
            }
        }
        textView.setText(nickname);
        View viewN3 = holder.n(R.id.lye);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        ImageView imageView = (ImageView) viewN3;
        b32.s1 s1VarB3 = gVar.b(finderObject.getUsername());
        if (s1VarB3 == null || (authInfo = s1VarB3.field_authInfo) == null) {
            FinderContact contact3 = finderObject.getContact();
            authInfo = contact3 != null ? contact3.getAuthInfo() : null;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1.f11555a.b(imageView, authInfo, 0);
        View viewN4 = holder.n(R.id.lys);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        TextView textView2 = (TextView) viewN4;
        jp1 liveInfo = finderObject.getLiveInfo();
        String string2 = liveInfo != null ? liveInfo.getString(49) : null;
        if (string2 == null) {
            string2 = "";
        }
        textView2.setText(string2);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        String description = objectDesc != null ? objectDesc.getDescription() : null;
        if (description == null) {
            description = "";
        }
        if (description.length() == 0) {
            ((TextView) holder.n(R.id.lyd)).setVisibility(8);
            ((TextView) holder.n(R.id.lyd)).setText("");
        } else {
            ((TextView) holder.n(R.id.lyd)).setVisibility(0);
            ((TextView) holder.n(R.id.lyd)).setText(description);
        }
        jp1 liveInfo2 = finderObject.getLiveInfo();
        if (liveInfo2 != null) {
            int integer = liveInfo2.getInteger(4);
            TextView textView3 = (TextView) holder.n(R.id.lyj);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            long j16 = integer * 1000;
            Map map = com.tencent.mm.plugin.finder.assist.w2.f97150a;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            if (j16 >= 3600000) {
                long timeInMillis = gregorianCalendar.getTimeInMillis();
                HashMap map2 = com.tencent.mm.plugin.finder.assist.w2.f97151b;
                boolean zContainsKey = map2.containsKey(Long.valueOf(j16));
                HashMap map3 = com.tencent.mm.plugin.finder.assist.w2.f97152c;
                if (zContainsKey) {
                    if (timeInMillis - ((Long) map2.get(Long.valueOf(j16))).longValue() < 60000) {
                        str2 = map3.containsKey(Long.valueOf(j16)) ? (String) map3.get(Long.valueOf(j16)) : "";
                    } else {
                        map2.remove(Long.valueOf(j16));
                    }
                }
                long j17 = timeInMillis - j16;
                str = "getView(...)";
                long j18 = j17 / 3600000;
                if (j18 == 0) {
                    int i18 = (int) (j17 / 60000);
                    String string3 = context.getResources().getString(R.string.f87, Integer.valueOf(i18 >= 1 ? i18 : 1));
                    map3.put(Long.valueOf(j16), string3);
                    map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                    str2 = string3;
                } else {
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
                    long timeInMillis2 = j16 - gregorianCalendar2.getTimeInMillis();
                    if (timeInMillis2 < 0 || timeInMillis2 >= 86400000) {
                        long timeInMillis3 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
                        if (timeInMillis3 <= 0 || timeInMillis3 >= 86400000) {
                            long timeInMillis4 = j16 - (gregorianCalendar2.getTimeInMillis() - 172800000);
                            if (timeInMillis4 < 0 || timeInMillis4 >= 86400000) {
                                GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
                                gregorianCalendar3.setTimeInMillis(j16);
                                if (gregorianCalendar.get(1) == gregorianCalendar3.get(1)) {
                                    string = "" + ((Object) DateFormat.format(context.getString(R.string.f47985fc5, " "), j16));
                                    map3.put(Long.valueOf(j16), string);
                                    map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                                } else {
                                    string = "" + ((Object) DateFormat.format(context.getString(R.string.fcl), j16));
                                    map3.put(Long.valueOf(j16), string);
                                    map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                                }
                            } else {
                                string = context.getString(R.string.f47990fd2) + " " + qp4.m1.d(context.getString(R.string.fcv), j16 / 1000);
                                map3.put(Long.valueOf(j16), string);
                                map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                            }
                        } else {
                            string = context.getString(R.string.fdi) + " " + qp4.m1.d(context.getString(R.string.fcv), j16 / 1000);
                            map3.put(Long.valueOf(j16), string);
                            map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                        }
                    } else {
                        int i19 = (int) j18;
                        string = context.getResources().getString(R.string.f86, Integer.valueOf(i19 < 1 ? 1 : i19));
                        map3.put(Long.valueOf(j16), string);
                        map2.put(Long.valueOf(j16), Long.valueOf(timeInMillis));
                    }
                    str2 = string;
                }
                textView3.setText(str2);
                f0Var = oh5.f0.f319900a;
            }
            str = "getView(...)";
            textView3.setText(str2);
            f0Var = oh5.f0.f319900a;
        } else {
            str = "getView(...)";
        }
        if (f0Var == null) {
            ((TextView) holder.n(R.id.lyj)).setText("");
        }
        View viewN5 = holder.n(R.id.lyz);
        String str3 = str;
        kotlin.jvm.internal.o.f(viewN5, str3);
        TextView textView4 = (TextView) viewN5;
        View viewN6 = holder.n(R.id.lye);
        kotlin.jvm.internal.o.f(viewN6, str3);
        View viewN7 = holder.n(R.id.lys);
        kotlin.jvm.internal.o.f(viewN7, str3);
        textView4.getViewTreeObserver().addOnPreDrawListener(new il(textView4, viewN6, this, (TextView) viewN7));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.ui.oj.o0(((TextView) holder.n(R.id.lyz)).getPaint(), 0.8f);
    }
}
