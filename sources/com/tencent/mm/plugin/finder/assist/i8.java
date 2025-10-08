package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import wq4.q04;

/* loaded from: classes2.dex */
public final class i8 {

    /* renamed from: a */
    public static final i8 f96776a = new i8();

    public static void f(i8 i8Var, Context context, TextView descTv, String logTag, String allText, ArrayList h5urlList, ArrayList linkTextList, Intent intent, int i16, Object obj) {
        Intent intent2 = (i16 & 64) != 0 ? null : intent;
        i8Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(logTag, "logTag");
        kotlin.jvm.internal.o.g(allText, "allText");
        kotlin.jvm.internal.o.g(h5urlList, "h5urlList");
        kotlin.jvm.internal.o.g(linkTextList, "linkTextList");
        SpannableString spannableString = new SpannableString(allText);
        int i17 = 0;
        for (Object obj2 : linkTextList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str = (String) obj2;
            int I = wk5.n0.I(allText, str, 0, false, 6, null);
            int length = str.length() + I;
            if (I >= 0 && length <= allText.length()) {
                Object obj3 = h5urlList.get(i17);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                spannableString.setSpan(new rj((String) obj3, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.vo), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2), false, false, new g8(logTag, intent2, context), 24, null), I, length, 17);
            }
            i17 = i18;
        }
        descTv.setText(spannableString);
        descTv.setOnTouchListener(new h8(spannableString, descTv));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(androidx.appcompat.app.AppCompatActivity r25, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.i8.a(androidx.appcompat.app.AppCompatActivity, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader):void");
    }

    public final Map b(AppCompatActivity context, String str, int i16, int i17) {
        oh5.l[] lVarArr = new oh5.l[4];
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        lVarArr[1] = new oh5.l("feed_id", str);
        lVarArr[2] = new oh5.l("describe_trigger_type", Integer.valueOf(i16));
        lVarArr[3] = new oh5.l("share_sns_button_type", Integer.valueOf(i17));
        Map mapK = ph5.c1.k(lVarArr);
        if (i17 > 0) {
            mapK.put("share_sns_button_type", Integer.valueOf(i17));
        }
        return mapK;
    }

    public final void c(View view, int i16, Map map) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "share_to_sns_describe");
        aVar.ae(view, i16, 25496);
        aVar.Xd(view, map);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUIUtil", "[initReport] policy=" + i16, null);
    }

    public void d(Object obj, ImageView imageView) {
        if (obj == null || imageView == null || !(obj instanceof FinderObject)) {
            return;
        }
        FinderItem finderItemA = FinderItem.Companion.a((FinderObject) obj, 1);
        q04 q04Var = finderItemA.isLiveFeed() ? (q04) ph5.n0.X(finderItemA.getLiveMediaList()) : (q04) ph5.n0.X(finderItemA.getMediaList());
        if (q04Var == null) {
            return;
        }
        int integer = q04Var.getInteger(2);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (integer == 4) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16))) {
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.C));
                return;
            } else {
                p1Var.e().c(new oe2.a4(q04Var, f40.f119622f, null, 4, null), imageView, p1Var.h(oe2.o1.C));
                return;
            }
        }
        if (q04Var.getInteger(2) != 9) {
            p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView, p1Var.h(oe2.o1.C));
            return;
        }
        String string = q04Var.getString(16);
        if (string == null) {
            string = "";
        }
        String string2 = q04Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        String strConcat = string.concat(string2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strConcat)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string3 = q04Var.getString(19);
            sb6.append(string3 != null ? string3 : "");
            strConcat = sb6.toString();
        }
        p1Var.e().c(new oe2.z3(strConcat, f40.f119621e), imageView, p1Var.h(oe2.o1.C));
    }

    public final void e(Context context, TextView descTv, String logTag) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(logTag, "logTag");
        String string = context.getString(R.string.crw);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ArrayList arrayList = new ArrayList();
        String str = String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?lang=%s&t=weixin_agreement&s=video", Arrays.copyOf(new Object[]{com.tencent.mm.sdk.platformtools.k2.f(context)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        arrayList.add(str);
        String str2 = String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?t=finder_privacy", Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        arrayList.add(str2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(context.getString(R.string.crk));
        arrayList2.add(context.getString(R.string.crs));
        SpannableString spannableString = new SpannableString(string);
        Iterator it = arrayList2.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str3 = (String) next;
            int I = wk5.n0.I(string, str3, 0, false, 6, null);
            int length = str3.length() + I;
            if (I >= 0 && length <= string.length()) {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                spannableString.setSpan(new rj((String) obj, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.vo), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2), false, false, new f8(logTag, context), 24, null), I, length, 17);
            }
            i16 = i17;
        }
        descTv.setText(spannableString);
        descTv.setOnTouchListener(new h8(spannableString, descTv));
    }
}
