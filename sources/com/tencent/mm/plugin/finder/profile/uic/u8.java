package com.tencent.mm.plugin.finder.profile.uic;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import gf5.jx;
import gf5.vc0;
import gf5.vy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import wq4.eb2;

/* loaded from: classes2.dex */
public final class u8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117380d;

    public u8(lb lbVar) {
        this.f117380d = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        vy from;
        vc0 vc0Var;
        String str;
        String str2;
        String str3;
        int i16;
        com.tencent.mm.protobuf.g byteString;
        rj.l lVar = n2.f117144s;
        lb lbVar = this.f117380d;
        j2 j2Var = (j2) lVar.get(lbVar.getUsername());
        eb2 eb2Var = j2Var != null ? j2Var.f116977t : null;
        if (eb2Var == null) {
            lbVar.X3().setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", "handleRadioPlayBtn not show, radio info invalid", null);
            return;
        }
        jx jxVarA = com.tencent.mm.plugin.finder.assist.b8.f96558a.a(eb2Var);
        if (jxVarA != null) {
            String strC = jxVarA.c();
            if (!(strC == null || wk5.n0.K(strC))) {
                vc0 vc0Var2 = x74.l.f421331a.i(lbVar.getContext()) ? vc0.TingScene_FinderProfilePageHalfScreen : lbVar.getFragmentMode() ? vc0.TingScene_FinderProfile : vc0.TingScene_FinderProfilePage;
                try {
                    byteString = eb2Var.getByteString(3);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", "updateRadioDataTv finder_profile_show_info_buffer parse ex " + e16.getMessage(), null);
                }
                if (com.tencent.mm.sdk.platformtools.x8.M0(byteString != null ? byteString.f181696a : null)) {
                    from = null;
                } else {
                    vy vyVar = new vy();
                    com.tencent.mm.protobuf.g byteString2 = eb2Var.getByteString(3);
                    from = vyVar.parseFrom(byteString2 != null ? byteString2.f181696a : null);
                }
                oh5.g gVar = lbVar.T;
                Object value = ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                View view = (View) value;
                String username = lbVar.getUsername();
                AppCompatActivity context = lbVar.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                int i17 = jzVar != null ? jzVar.f126830m : 0;
                boolean fragmentMode = lbVar.getFragmentMode();
                String strY3 = lbVar.Y3(from);
                kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar.xd(view, 40, 5, false);
                oh5.l[] lVarArr = new oh5.l[7];
                lVarArr[0] = new oh5.l("currscene", Integer.valueOf(vc0Var2.f245476d));
                lVarArr[1] = new oh5.l("actioncategoryid", jxVarA.c());
                lVarArr[2] = new oh5.l("actioncategorytype", Integer.valueOf(jxVarA.f241433n));
                lVarArr[3] = new oh5.l("finder_username", username);
                lVarArr[4] = new oh5.l("comment_scene", Integer.valueOf(i17));
                lVarArr[5] = new oh5.l("profile_screen_type", Integer.valueOf(fragmentMode ? 2 : 1));
                lVarArr[6] = new oh5.l("display_usernamelist", strY3);
                aVar.Xd(view, ph5.c1.j(lVarArr));
                aVar.pe(view, "tyt_radio_button_v3");
                lbVar.X3().setVisibility(0);
                ((RoundCornerLinearLayout) lbVar.X3().findViewById(R.id.qfh)).setRadius(is4.a.b(lbVar.getContext(), 6));
                com.tencent.mm.ui.ok.i(((TextView) ((oh5.n) lbVar.S).getValue()).getPaint());
                TextView textView = (TextView) lbVar.X3().findViewById(R.id.f41446rp2);
                com.tencent.mm.ui.ok.i(textView != null ? textView.getPaint() : null);
                int i18 = vc0Var2.f245476d;
                oh5.g gVar2 = lbVar.U;
                oh5.g gVar3 = lbVar.R;
                if (from == null) {
                    TextView textView2 = (TextView) ((oh5.n) gVar3).getValue();
                    if (textView2 == null) {
                        i16 = 8;
                    } else {
                        i16 = 8;
                        textView2.setVisibility(8);
                    }
                    MMNeat7extView mMNeat7extView = (MMNeat7extView) ((oh5.n) gVar2).getValue();
                    if (mMNeat7extView != null) {
                        mMNeat7extView.setVisibility(i16);
                    }
                    vc0Var = vc0Var2;
                    str = "getValue(...)";
                } else {
                    TextView textView3 = (TextView) ((oh5.n) gVar3).getValue();
                    kotlin.jvm.internal.o.f(textView3, "<get-finderProfileRadioRecommendDescTv>(...)");
                    int textSize = (int) (textView3.getTextSize() * 1.2d);
                    boolean[] zArr = from.f245636g;
                    String str4 = zArr[3] ? from.f245635f : "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    bv4.m mVarC = bv4.n0.c(pp2.w5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    SpannableString spannableStringU5 = pp2.w5.u5((pp2.w5) mVarC, str4, textSize, false, null, 0, null, 60, null);
                    Iterable iterable = from.f245634e;
                    if (iterable == null) {
                        iterable = ph5.p0.f327427d;
                    }
                    vc0Var = vc0Var2;
                    String str5 = "getService(...)";
                    ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((jx) it.next()).f());
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "updateRadioRecommendDescTextView recommendDesc: %s, categorySize: %d", str4, Integer.valueOf(arrayList.size()));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) spannableStringU5);
                    spannableStringBuilder.append((CharSequence) new SpannableString(TextUtils.join("\u3001", arrayList)));
                    String strY32 = lbVar.Y3(from);
                    Objects.toString(textView3);
                    kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    aVar2.xd(textView3, 32, 5, false);
                    aVar2.Xd(textView3, ph5.c1.j(new oh5.l("currscene", Integer.valueOf(i18)), new oh5.l("actioncategoryid", jxVarA.c()), new oh5.l("actioncategorytype", Integer.valueOf(jxVarA.f241433n)), new oh5.l("display_usernamelist", strY32)));
                    aVar2.pe(textView3, "tyt_radio_v3_rec_bar");
                    if (spannableStringBuilder.length() == 0) {
                        textView3.setVisibility(8);
                        str = "getValue(...)";
                        str2 = str5;
                    } else {
                        textView3.setVisibility(0);
                        int iMax = Integer.max(spannableStringU5.length(), 0);
                        int size = arrayList.size();
                        int length = iMax;
                        int i19 = 0;
                        while (i19 < size) {
                            String str6 = (String) arrayList.get(i19);
                            int i26 = size;
                            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                            ib ibVar = new ib(from, i19, lbVar, textView3, i18, jxVarA);
                            int length2 = str6.length() + length;
                            spannableStringBuilder2.setSpan(ibVar, length, length2, 33);
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(lbVar.getContext().getColor(R.color.Link_100)), length, length2, 33);
                            length += str6.length() + 1;
                            i19++;
                            spannableStringBuilder = spannableStringBuilder2;
                            size = i26;
                            i18 = i18;
                            str5 = str5;
                            arrayList = arrayList;
                        }
                        str = "getValue(...)";
                        str2 = str5;
                        textView3.setText(spannableStringBuilder);
                        textView3.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    MMNeat7extView mMNeat7extView2 = (MMNeat7extView) ((oh5.n) gVar2).getValue();
                    if (mMNeat7extView2 != null) {
                        String str7 = zArr[1] ? from.f245633d : "";
                        if (str7 == null || wk5.n0.K(str7)) {
                            str3 = "";
                        } else {
                            String str8 = zArr[1] ? from.f245633d : "";
                            kotlin.jvm.internal.o.f(str8, "getCountWording(...)");
                            str3 = str8;
                        }
                        if (!wk5.n0.K(str3)) {
                            mMNeat7extView2.setVisibility(0);
                            bv4.m mVarC2 = bv4.n0.c(pp2.w5.class);
                            kotlin.jvm.internal.o.f(mVarC2, str2);
                            mMNeat7extView2.b(pp2.w5.u5((pp2.w5) mVarC2, str3, (int) (mMNeat7extView2.getTextSize() * 1.2d), false, null, 0, null, 60, null));
                        } else {
                            mMNeat7extView2.setVisibility(8);
                        }
                    }
                }
                Object value2 = ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(value2, str);
                ((View) value2).setOnClickListener(new t8(jxVarA, lbVar, vc0Var));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", "handleRadioPlayBtn not show, categoryItem invalid", null);
        lbVar.X3().setVisibility(8);
    }
}
