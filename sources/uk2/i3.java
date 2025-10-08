package uk2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import dz0.p7;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import md2.j4;
import md2.k4;
import nt0.kc;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import org.json.JSONObject;
import pp2.f5;
import sf2.j5;
import v52.d5;
import wq4.an2;
import wq4.ao1;
import wq4.bt3;
import wq4.bt5;
import wq4.cu2;
import wq4.cw2;
import wq4.dn2;
import wq4.en2;
import wq4.gu2;
import wq4.jn2;
import wq4.ks5;
import wq4.mb0;
import wq4.mw3;
import wq4.nk3;
import wq4.os5;
import wq4.rh0;
import wq4.t12;
import wq4.un3;
import wq4.w62;
import wq4.wx0;
import wq4.x12;
import wq4.xx0;
import wq4.ym2;
import wq4.yw3;
import wq4.zk2;
import zd2.c6;
import zd2.s5;
import zd2.u5;
import zd2.v5;
import zd2.w5;

/* loaded from: classes3.dex */
public final class i3 {

    /* renamed from: a */
    public static final i3 f373753a = new i3();

    /* renamed from: b */
    public static final oh5.g f373754b;

    /* renamed from: c */
    public static final oh5.g f373755c;

    /* renamed from: d */
    public static final oh5.g f373756d;

    /* renamed from: e */
    public static final oh5.g f373757e;

    /* renamed from: f */
    public static final oh5.g f373758f;

    /* renamed from: g */
    public static final oh5.g f373759g;

    /* renamed from: h */
    public static final com.tencent.mm.sdk.platformtools.u2 f373760h;

    static {
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "initMemoryTrim", null);
        rh.i.f345935c.c(new s2());
        f373754b = oh5.h.a(z2.f373906d);
        f373755c = oh5.h.a(a3.f373605d);
        f373756d = oh5.h.a(v2.f373874d);
        f373757e = oh5.h.a(y2.f373898d);
        f373758f = oh5.h.a(w2.f373881d);
        f373759g = oh5.h.a(x2.f373889d);
        f373760h = new com.tencent.mm.sdk.platformtools.u2(5);
    }

    public static final void a(i3 i3Var, String str) {
        i3Var.getClass();
        try {
            com.tencent.mm.sdk.platformtools.u2 u2Var = f373760h;
            int size = u2Var.size();
            k4.f304092a.M2("ShoppingUtil", str + " cache Size:" + size);
            if (size > 0) {
                u2Var.c(-1);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "ShoppingUtil-memoryTrim");
        }
    }

    public static final void q(kotlin.jvm.internal.c0 c0Var, Continuation continuation, ImageSpan imageSpan) {
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        continuation.resumeWith(Result.m311constructorimpl(imageSpan));
    }

    public final boolean B(cu2 data) {
        kotlin.jvm.internal.o.g(data, "data");
        mw3 mw3VarC = qd2.a.f335566a.c(data);
        return mw3VarC != null && mw3VarC.getInteger(0) > 0;
    }

    public final String C(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() != 9) {
            return str;
        }
        char cCharAt = str.charAt(0);
        String strSubstring = str.substring(1, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(3, 5);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(5, 7);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(7, 9);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D(android.widget.TextView r22, java.lang.String r23, android.view.View r24, android.widget.TextView r25, java.lang.String r26, android.widget.TextView r27, java.lang.String r28, android.view.View r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.i3.D(android.widget.TextView, java.lang.String, android.view.View, android.widget.TextView, java.lang.String, android.widget.TextView, java.lang.String, android.view.View, boolean):boolean");
    }

    public final int b(String tag, Context context, TextView couponTv, ViewGroup promoteGroup, String wording, int i16, vb5.u config) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(couponTv, "couponTv");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(config, "config");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "addCouponLabel " + wording + " space:" + i16, null);
        if ((wording.length() == 0) || i16 <= 0) {
            return 0;
        }
        couponTv.setTextColor(is4.a.d(context, R.color.ae5));
        couponTv.setBackgroundResource(R.drawable.coo);
        couponTv.setText(wording);
        couponTv.setTextSize(0, config.f380893a);
        couponTv.setMaxLines(1);
        couponTv.setEllipsize(TextUtils.TruncateAt.END);
        couponTv.setGravity(17);
        int i17 = config.f380895c;
        couponTv.setPadding(i17, 0, i17, 0);
        float desiredWidth = Layout.getDesiredWidth(couponTv.getText().toString(), couponTv.getPaint());
        if (i16 >= couponTv.getPaddingLeft() + desiredWidth + couponTv.getPaddingRight() + s()) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, f373753a.s(), 0);
            promoteGroup.addView(couponTv, layoutParams);
            return ((int) desiredWidth) + layoutParams.leftMargin + layoutParams.rightMargin + couponTv.getPaddingLeft() + couponTv.getPaddingRight();
        }
        com.tencent.mm.sdk.platformtools.m2.e(tag, "couponWidth:" + desiredWidth + "(padding:" + couponTv.getPaddingLeft() + '-' + couponTv.getPaddingRight() + ",marginRight:" + s() + "), space:" + i16 + ", no space for coupon!", null);
        return 0;
    }

    public final int c(String tag, Context context, TextView descWordTv, ViewGroup promoteGroup, String wording, int i16, vb5.u config) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(descWordTv, "descWordTv");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(config, "config");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "addDescWord " + wording + ",space:" + i16, null);
        if ((wording.length() == 0) || i16 <= 0) {
            return 0;
        }
        descWordTv.setTextColor(is4.a.d(context, R.color.pz));
        descWordTv.setText(wording);
        descWordTv.setTextSize(0, config.f380893a);
        descWordTv.setMaxLines(1);
        descWordTv.setEllipsize(TextUtils.TruncateAt.END);
        descWordTv.setGravity(17);
        float desiredWidth = Layout.getDesiredWidth(descWordTv.getText().toString(), descWordTv.getPaint());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, f373753a.s(), 0);
        promoteGroup.addView(descWordTv, layoutParams);
        return ((int) desiredWidth) + layoutParams.leftMargin + layoutParams.rightMargin;
    }

    public final int d(Context context, ViewGroup promoteGroup, mb0 info, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(info, "info");
        int iA = s65.x.a(context, 9.0f);
        if (iA <= i16) {
            View view = new View(context);
            view.setTag("dividing_line");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(s65.x.a(context, 1.0f), s65.x.a(context, 8.0f));
            layoutParams.setMargins(0, 0, f373753a.t(), 0);
            layoutParams.gravity = 17;
            Integer numR = r(oj.C() ? info.getString(1) : info.getString(0));
            view.setBackgroundColor(numR != null ? numR.intValue() : context.getColor(R.color.UN_BW_0_Alpha_0_1));
            promoteGroup.addView(view, layoutParams);
        }
        return iA;
    }

    public final int e(String tag, Context context, TextView friendBuyTv, ViewGroup promoteGroup, String wording, int i16, vb5.u config) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(friendBuyTv, "friendBuyTv");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(config, "config");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "addFriendBuyWord " + wording + ",space:" + i16, null);
        if ((wording.length() == 0) || i16 <= 0) {
            return 0;
        }
        friendBuyTv.setTextColor(is4.a.d(context, R.color.a7));
        friendBuyTv.setBackgroundResource(R.drawable.a8m);
        friendBuyTv.setText(wording);
        friendBuyTv.setTextSize(0, config.f380893a);
        friendBuyTv.setGravity(17);
        friendBuyTv.setMaxLines(1);
        friendBuyTv.setEllipsize(TextUtils.TruncateAt.END);
        friendBuyTv.setPadding(is4.a.f(context, R.dimen.xh), is4.a.f(context, R.dimen.xe), is4.a.f(context, R.dimen.xh), is4.a.f(context, R.dimen.xe));
        float desiredWidth = Layout.getDesiredWidth(friendBuyTv.getText().toString(), friendBuyTv.getPaint());
        float f16 = i16;
        float paddingLeft = friendBuyTv.getPaddingLeft() + desiredWidth + friendBuyTv.getPaddingRight();
        oh5.g gVar = f373758f;
        if (f16 >= paddingLeft + ((Number) ((oh5.n) gVar).getValue()).intValue()) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, ((Number) ((oh5.n) gVar).getValue()).intValue(), 0);
            promoteGroup.addView(friendBuyTv, layoutParams);
            return ((int) desiredWidth) + layoutParams.leftMargin + layoutParams.rightMargin + friendBuyTv.getPaddingLeft() + friendBuyTv.getPaddingRight();
        }
        com.tencent.mm.sdk.platformtools.m2.e(tag, "friendBuyWidth:" + desiredWidth + "(padding:" + friendBuyTv.getPaddingLeft() + '-' + friendBuyTv.getPaddingRight() + ",marginRight:" + ((Number) ((oh5.n) gVar).getValue()).intValue() + "), space:" + i16 + ", no space for friendBuy!", null);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.lang.String r20, android.content.Context r21, android.widget.TextView r22, android.view.ViewGroup r23, wq4.nk3 r24, int r25, vb5.u r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.i3.f(java.lang.String, android.content.Context, android.widget.TextView, android.view.ViewGroup, wq4.nk3, int, vb5.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int g(Context context, bt5 info, ViewGroup promoteGroup, int i16, vb5.u config) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(config, "config");
        long j16 = info.getLong(3);
        long j17 = info.getLong(2);
        boolean z16 = true;
        boolean z17 = info.getInteger(4) == 1;
        String string = info.getString(5);
        String string2 = info.getString(1);
        if (string2 == null) {
            string2 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "add img " + string2 + ", width = " + j16 + ", height = " + j17 + ", hasFrame = " + z17 + ", frameColor = " + string, null);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        float f16 = j17 > 0 ? j16 / j17 : 0.0f;
        int i17 = config.f380894b;
        int i18 = (int) (i17 * f16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i18, i17);
        layoutParams.setMargins(0, 0, f373753a.t(), 0);
        if (z17) {
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            int color = z16 ? context.getColor(R.color.pv) : j4.f304079a.N(string);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(is4.a.a(context, 3.0f));
            gradientDrawable.setStroke(is4.a.a(context, 0.5f), color);
            imageView.setBackgroundDrawable(gradientDrawable);
        }
        new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(((p7) ((d5) bv4.n0.c(d5.class))).aa(string2, f40.f119622f)).c(imageView);
        int i19 = i18 + layoutParams.rightMargin;
        if (i19 <= i16) {
            promoteGroup.addView(imageView, layoutParams);
        }
        return i19;
    }

    public final Object h(String str, Context context, ViewGroup viewGroup, bt3 bt3Var, int i16, vb5.u uVar, Continuation continuation) {
        String string = bt3Var.getString(0);
        if (string == null) {
            string = "";
        }
        String string2 = bt3Var.getString(2);
        String str2 = string2 != null ? string2 : "";
        com.tencent.mm.sdk.platformtools.m2.j(str, "addJumpDescWord " + string + ",space:" + i16, null);
        if ((string.length() == 0) || i16 <= 0) {
            return new Integer(0);
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dda, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.cut);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.h6y);
        if (str2.length() > 0) {
            imageView.setVisibility(0);
            new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(((p7) ((d5) bv4.n0.c(d5.class))).aa(str2, f40.f119622f)).c(imageView);
        } else {
            imageView.setVisibility(8);
        }
        textView.setText(string);
        textView.setTextSize(0, uVar.f380893a);
        int paddingTop = viewInflate.getPaddingTop();
        int paddingBottom = viewInflate.getPaddingBottom();
        int i17 = uVar.f380895c;
        viewInflate.setPadding(i17, paddingTop, i17, paddingBottom);
        viewInflate.setOnClickListener(new u2(viewInflate, bt3Var));
        viewInflate.measure(0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, f373753a.t(), 0);
        int measuredWidth = viewInflate.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        if (measuredWidth <= i16) {
            viewGroup.addView(viewInflate, layoutParams);
        }
        return new Integer(measuredWidth);
    }

    public final int i(String tag, Context context, TextView recommendWordTv, ViewGroup promoteGroup, String wording, int i16, vb5.u config) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recommendWordTv, "recommendWordTv");
        kotlin.jvm.internal.o.g(promoteGroup, "promoteGroup");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(config, "config");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "addRecommendWord " + wording + ",space:" + i16, null);
        if ((wording.length() == 0) || i16 <= 0) {
            return 0;
        }
        recommendWordTv.setTextColor(is4.a.d(context, R.color.a7));
        recommendWordTv.setText(wording);
        recommendWordTv.setTextSize(0, config.f380893a);
        recommendWordTv.setMaxLines(1);
        recommendWordTv.setEllipsize(TextUtils.TruncateAt.END);
        recommendWordTv.setGravity(17);
        float desiredWidth = Layout.getDesiredWidth(recommendWordTv.getText().toString(), recommendWordTv.getPaint());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, ((Number) ((oh5.n) f373757e).getValue()).intValue(), 0);
        promoteGroup.addView(recommendWordTv, layoutParams);
        return ((int) desiredWidth) + layoutParams.leftMargin + layoutParams.rightMargin;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(org.json.JSONObject r9, java.util.List r10) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r10 == 0) goto L7f
            java.util.Iterator r10 = r10.iterator()
        L10:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L7f
            java.lang.Object r1 = r10.next()
            wq4.at5 r1 = (wq4.at5) r1
            r2 = 0
            java.util.LinkedList r1 = r1.getList(r2)
            java.lang.String r3 = "getShow_box_items(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            java.util.Iterator r1 = r1.iterator()
        L2a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L10
            java.lang.Object r3 = r1.next()
            wq4.zs5 r3 = (wq4.zs5) r3
            int r4 = r3.getInteger(r2)
            r5 = 6
            if (r4 != r5) goto L2a
            wq4.nk3 r4 = new wq4.nk3
            r4.<init>()
            r5 = 1
            com.tencent.mm.protobuf.g r3 = r3.getByteString(r5)
            r6 = 0
            if (r3 == 0) goto L4f
            byte[] r3 = r3.g()
            goto L50
        L4f:
            r3 = r6
        L50:
            if (r3 != 0) goto L54
        L52:
            r4 = r6
            goto L65
        L54:
            r4.parseFrom(r3)     // Catch: java.lang.Exception -> L58
            goto L65
        L58:
            r3 = move-exception
            java.lang.String r4 = ""
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r7 = "safeParser"
            com.tencent.mm.sdk.platformtools.m2.m(r7, r4, r3)
            goto L52
        L65:
            if (r4 == 0) goto L2a
            r3 = 2
            int r3 = r4.getInteger(r3)
            int r4 = r0.length()
            if (r4 <= 0) goto L73
            goto L74
        L73:
            r5 = r2
        L74:
            if (r5 == 0) goto L7b
            java.lang.String r4 = ","
            r0.append(r4)
        L7b:
            r0.append(r3)
            goto L2a
        L7f:
            java.lang.String r10 = "show_guarantee_types"
            java.lang.String r0 = r0.toString()
            r9.put(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.i3.j(org.json.JSONObject, java.util.List):void");
    }

    public final void k(JSONObject json, List list) {
        kotlin.jvm.internal.o.g(json, "json");
        StringBuilder sb6 = new StringBuilder();
        if (list != null) {
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sb6.append(((nk3) obj).getInteger(2));
                if (i16 < list.size() - 1) {
                    sb6.append(",");
                }
                i16 = i17;
            }
        }
        json.put("show_guarantee_types", sb6.toString());
    }

    public final ImageSpan l(Context context, Bitmap bitmap, int i16) {
        int width;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        try {
            width = (int) ((i16 * bitmap.getWidth()) / bitmap.getHeight());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ShoppingUtil", "buildImageSpan " + e16.getMessage(), null);
            width = i16 * 2;
        }
        bitmapDrawable.setBounds(0, 0, width, i16);
        return new y45.n(bitmapDrawable, 1);
    }

    public final boolean m(int i16, cu2 data, un3 un3Var) {
        kotlin.jvm.internal.o.g(data, "data");
        return un3Var != null && ((Boolean) ((oh5.n) f373754b).getValue()).booleanValue() && data.getInteger(30) >= un3Var.getInteger(0) && i16 < data.getInteger(30) && f373753a.y("shop_ec_hot_sell", un3Var.getString(3));
    }

    public final JSONObject n(String animUrl, cu2 cu2Var) {
        kotlin.jvm.internal.o.g(animUrl, "animUrl");
        if (cu2Var != null) {
            JSONObject jSONObjectO = o(cu2Var);
            jSONObjectO.put("animat_url", animUrl);
            return jSONObjectO;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("animat_url", animUrl);
        return jSONObject;
    }

    public final JSONObject o(cu2 data) {
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("seckill", f373753a.B(data) ? 1 : 0);
        jSONObject.put("extra_report_json", data.getString(51));
        cw2 cw2VarG = qd2.a.f335566a.g(data);
        if (cw2VarG != null) {
            jSONObject.put("buyer", cw2VarG.getInteger(1));
        }
        return jSONObject;
    }

    public final Object p(Context context, String str, int i16, boolean z16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        Bitmap bitmap = (Bitmap) f373760h.get(str);
        if (!z16 || bitmap == null) {
            if (j4.f304079a.E()) {
                com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "genImageSpan load:" + str + '!', null);
            }
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(str, f40.f119621e), p1Var.h(oe2.o1.f319037s));
            c3 c3Var = new c3(context, i16, str, c0Var, nVar);
            cVarB.getClass();
            cVarB.f247285d = c3Var;
            cVarB.f();
        } else {
            if (j4.f304079a.E()) {
                com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "genImageSpan reuse span:" + str + '!', null);
            }
            q(c0Var, nVar, f373753a.l(context, bitmap, i16));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final Integer r(String str) {
        try {
            return Integer.valueOf(Color.parseColor(C(str)));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ShoppingUtil", th6, "", new Object[0]);
            return null;
        }
    }

    public final int s() {
        return ((Number) ((oh5.n) f373756d).getValue()).intValue();
    }

    public final int t() {
        return ((Number) ((oh5.n) f373759g).getValue()).intValue();
    }

    public final String u(String resourceDirName, String str) {
        kotlin.jvm.internal.o.g(resourceDirName, "resourceDirName");
        if (str == null || str.length() == 0) {
            return "";
        }
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        String strB = com.tencent.mm.sdk.platformtools.z2.b(str.getBytes());
        pa paVar = (pa) bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.d(strB);
        String strFa = ((dz0.d2) paVar).Fa(resourceDirName, strB);
        com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "getEcResourcePath resourceDirName:" + resourceDirName + ", url:" + str + ", md5Str:" + strB + ", path:" + strFa, null);
        return strFa;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(long r11, long r13, int r15, java.lang.String r16, kotlin.coroutines.Continuation r17) {
        /*
            r10 = this;
            r0 = r17
            boolean r1 = r0 instanceof uk2.d3
            if (r1 == 0) goto L16
            r1 = r0
            uk2.d3 r1 = (uk2.d3) r1
            int r2 = r1.f373650f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f373650f = r2
            r2 = r10
            goto L1c
        L16:
            uk2.d3 r1 = new uk2.d3
            r2 = r10
            r1.<init>(r10, r0)
        L1c:
            java.lang.Object r0 = r1.f373648d
            uh5.a r3 = uh5.a.f373049d
            int r4 = r1.f373650f
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: ch0.j -> L2b
            goto L86
        L2b:
            r0 = move-exception
            goto L89
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.throwOnFailure(r0)
            wq4.q52 r0 = new wq4.q52
            r0.<init>()
            r4 = 0
            java.lang.Long r6 = java.lang.Long.valueOf(r11)
            r0.set(r4, r6)
            java.lang.Long r4 = java.lang.Long.valueOf(r13)
            r0.set(r5, r4)
            r4 = 2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r15)
            r0.set(r4, r6)
            r4 = 3
            r6 = r16
            r0.set(r4, r6)
            java.lang.String r4 = "/cgi-bin/mmbiz-bin/finderliveecgetliveconfig"
            r6 = 7668(0x1df4, float:1.0745E-41)
            i62.k0 r7 = new i62.k0     // Catch: ch0.j -> L2b
            wq4.qi1 r8 = new wq4.qi1     // Catch: ch0.j -> L2b
            r8.<init>()     // Catch: ch0.j -> L2b
            r9 = 0
            r11 = r7
            r12 = r4
            r13 = r6
            r14 = r8
            r15 = r0
            r16 = r9
            r11.<init>(r12, r13, r14, r15, r16)     // Catch: ch0.j -> L2b
            r8 = 0
            r0 = 0
            r4 = 3
            r6 = 0
            r1.f373650f = r5     // Catch: ch0.j -> L2b
            r11 = r7
            r12 = r8
            r14 = r0
            r15 = r1
            r16 = r4
            r17 = r6
            java.lang.Object r0 = ch0.h.a(r11, r12, r14, r15, r16, r17)     // Catch: ch0.j -> L2b
            if (r0 != r3) goto L86
            return r3
        L86:
            wq4.s52 r0 = (wq4.s52) r0     // Catch: ch0.j -> L2b
            goto Lbe
        L89:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getEcResponse:"
            r1.<init>(r3)
            java.lang.String r3 = r0.getLocalizedMessage()
            r1.append(r3)
            r3 = 44
            r1.append(r3)
            int r4 = r0.f23798f
            r1.append(r4)
            r4 = 45
            r1.append(r4)
            int r4 = r0.f23797e
            r1.append(r4)
            r1.append(r3)
            java.lang.String r0 = r0.f23799g
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "ShoppingUtil"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r3)
            r0 = r3
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.i3.v(long, long, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String w(boolean z16, qd2.m0 item, rh0 rh0Var) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(item, "item");
        int i16 = item.H;
        boolean z17 = rh0Var != null;
        if (z16) {
            k4 k4Var = k4.f304092a;
            if ((i16 == 0 || i16 == 9999999 || i16 == 10000000) || z17) {
                cu2 data = item.f335606v;
                kotlin.jvm.internal.o.g(data, "data");
                mw3 mw3VarC = qd2.a.f335566a.c(data);
                Integer numValueOf = ((mw3VarC != null ? mw3VarC.getLong(1) : 0L) <= kc.c() || mw3VarC == null) ? null : Integer.valueOf(mw3VarC.getInteger(3));
                StringBuilder sb6 = new StringBuilder();
                sb6.append(item.f335608x);
                sb6.append('-');
                sb6.append(item.f335607w);
                sb6.append(" discountStock:");
                sb6.append(numValueOf);
                sb6.append(",isExclusiveStock:");
                sb6.append(z17);
                sb6.append(",exclusive stock:");
                sb6.append(rh0Var != null ? Integer.valueOf(rh0Var.getInteger(3)) : null);
                sb6.append(",stock:");
                sb6.append(item.f335610z);
                com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", sb6.toString(), null);
                if (numValueOf != null && numValueOf.intValue() > 0) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eem, numValueOf);
                } else if (z17) {
                    Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                    Object[] objArr = new Object[1];
                    objArr[0] = Integer.valueOf(rh0Var != null ? rh0Var.getInteger(3) : 0);
                    string = resources.getString(R.string.edz, objArr);
                } else {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eem, Integer.valueOf(item.f335610z));
                }
                kotlin.jvm.internal.o.d(string);
                return string;
            }
        }
        return "";
    }

    public final boolean x(String str, tb2.e buContext, ao1 resp) {
        String str2;
        Class<zd2.x0> cls;
        Class<zd2.v0> cls2;
        int i16;
        Object[] objArr;
        Class<zd2.x0> cls3;
        Class<zd2.v0> cls4;
        yw3 yw3Var;
        Object[] objArr2;
        String string;
        List arrayList;
        LinkedList<ym2> list;
        gu2 gu2Var;
        String str3;
        Class<zd2.x0> cls5;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(resp, "resp");
        Class<zd2.x0> cls6 = zd2.x0.class;
        String str4 = "ShoppingUtil";
        if (resp.getLong(6) != ((zd2.x0) buContext.a(cls6)).f444317q.getLong(0)) {
            com.tencent.mm.sdk.platformtools.m2.j("ShoppingUtil", "handleShopShellResp invalid live resp,liveId:" + resp.getLong(6) + ",current liveId:" + ((zd2.x0) buContext.a(cls6)).f444317q.getLong(0), null);
            return false;
        }
        c6 c6Var = (c6) buContext.a(c6.class);
        qd2.a aVar = qd2.a.f335566a;
        Class<zd2.v0> cls7 = zd2.v0.class;
        if (str == null) {
            c6Var.f443664u = 0;
            c6Var.f443652o.f15864a.clear();
            c6Var.f443646g = true;
            resp.getInteger(41);
            resp.getByteString(40);
            c6Var.f443664u = resp.getInteger(10);
            ao1 ao1Var = c6Var.f443651n;
            if (ao1Var == null) {
                c6Var.O3(resp);
                LinkedList<x12> list2 = resp.getList(1);
                kotlin.jvm.internal.o.f(list2, "getItem_list(...)");
                for (x12 x12Var : list2) {
                    kotlin.jvm.internal.o.d(x12Var);
                    j5 j5VarZ = aVar.z(x12Var);
                    if (j5VarZ != null) {
                        c6Var.f443652o.f15864a.add(j5VarZ);
                        if (j5VarZ instanceof qd2.h0) {
                            HashMap map = ((zd2.v0) c6Var.business(cls7)).f444131c5;
                            qd2.h0 h0Var = (qd2.h0) j5VarZ;
                            Long lValueOf = Long.valueOf(h0Var.f335587w);
                            String str5 = h0Var.E;
                            if (str5 == null) {
                                str5 = "";
                            }
                            map.put(lValueOf, str5);
                            StringBuilder sb6 = new StringBuilder("uxinfo\uff1aadd adItem uxInfo, id:");
                            str3 = str4;
                            cls5 = cls6;
                            sb6.append(h0Var.f335587w);
                            sb6.append(", info:");
                            sb6.append(h0Var.E);
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb6.toString(), null);
                        } else {
                            str3 = str4;
                            cls5 = cls6;
                        }
                        str4 = str3;
                        cls6 = cls5;
                    }
                }
                str2 = str4;
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "first mergeProductShelf, size:" + c6Var.f443652o.f15864a.size(), null);
                cls = cls6;
                cls2 = cls7;
            } else {
                str2 = "ShoppingUtil";
                Class<zd2.x0> cls8 = cls6;
                ao1Var.set(2, (gu2) resp.getCustom(2));
                ao1 ao1Var2 = c6Var.f443651n;
                if (ao1Var2 != null) {
                    ao1Var2.set(4, (gu2) resp.getCustom(4));
                }
                ao1 ao1Var3 = c6Var.f443651n;
                if (ao1Var3 != null) {
                    ao1Var3.set(5, (w62) resp.getCustom(5));
                }
                ao1 ao1Var4 = c6Var.f443651n;
                if (ao1Var4 != null) {
                    ao1Var4.set(7, (gu2) resp.getCustom(7));
                }
                ao1 ao1Var5 = c6Var.f443651n;
                if (ao1Var5 != null) {
                    ao1Var5.set(11, (t12) resp.getCustom(11));
                }
                LinkedList linkedList = new LinkedList();
                LinkedList<x12> list3 = resp.getList(1);
                kotlin.jvm.internal.o.f(list3, "getItem_list(...)");
                for (x12 x12Var2 : list3) {
                    kotlin.jvm.internal.o.d(x12Var2);
                    j5 j5VarZ2 = aVar.z(x12Var2);
                    if (j5VarZ2 instanceof qd2.m0) {
                        if (c6Var.f443652o.d(new u5(j5VarZ2)) == -1) {
                            linkedList.add(j5VarZ2);
                        }
                        cls3 = cls8;
                        cls4 = cls7;
                    } else if (j5VarZ2 instanceof qd2.h0) {
                        int iD = c6Var.f443652o.d(new v5(j5VarZ2));
                        if (iD == -1) {
                            linkedList.add(j5VarZ2);
                            qd2.h0 h0Var2 = (qd2.h0) j5VarZ2;
                            cls3 = cls8;
                            cls4 = cls7;
                            ((zd2.v0) c6Var.business(cls7)).f444131c5.put(Long.valueOf(h0Var2.f335587w), h0Var2.E);
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "uxinfo\uff1aadd adItem uxInfo, id:" + h0Var2.f335587w + ", info:" + h0Var2.E, null);
                            StringBuilder sb7 = new StringBuilder("add adItem, index:");
                            sb7.append((c6Var.f443652o.f15864a.size() + linkedList.size()) - 1);
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb7.toString(), null);
                        } else {
                            cls3 = cls8;
                            cls4 = cls7;
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "add adItem, exist:" + iD, null);
                        }
                    } else {
                        cls3 = cls8;
                        cls4 = cls7;
                        if (j5VarZ2 instanceof qd2.k0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "add couponItem: " + j5VarZ2, null);
                            linkedList.add(j5VarZ2);
                        } else if (j5VarZ2 instanceof qd2.i0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "add bulkBuyItem: " + j5VarZ2, null);
                            linkedList.add(j5VarZ2);
                        }
                    }
                    cls7 = cls4;
                    cls8 = cls3;
                }
                cls = cls8;
                cls2 = cls7;
                bh0.a aVar2 = c6Var.f443652o;
                w5 w5Var = w5.f444300d;
                aVar2.getClass();
                List list4 = aVar2.f15864a;
                kotlin.jvm.internal.o.f(list4, "list");
                ah0.v.F(list4, w5Var);
                c6Var.f443652o.f15864a.addAll(linkedList);
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "continue mergeProductShelf, size:" + c6Var.f443652o.f15864a.size(), null);
            }
            if (!c6Var.f443652o.f15864a.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "mergeProducts, anchorProductsOnSale!", objArr);
            }
            c6Var.F3(c6Var.f443652o);
            zk2 zk2Var = (zk2) resp.getCustom(12);
            StringBuilder sb8 = new StringBuilder("switch:");
            sb8.append(zk2Var != null ? Integer.valueOf(zk2Var.getInteger(0)) : null);
            sb8.append(", type:");
            sb8.append(zk2Var != null ? Integer.valueOf(zk2Var.getInteger(1)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb8.toString(), null);
            c6Var.D = zk2Var;
            en2 en2Var = (en2) resp.getCustom(32);
            StringBuilder sb9 = new StringBuilder("askForPromoteSetting = ");
            sb9.append(en2Var != null ? Integer.valueOf(en2Var.getInteger(0)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb9.toString(), null);
            c6Var.E = en2Var;
            c6Var.F = resp.getLong(13);
            resp.getString(15);
            an2 an2Var = (an2) resp.getCustom(18);
            if (an2Var != null) {
                yw3Var = new yw3();
                yw3Var.set(0, an2Var.getString(0));
                yw3Var.set(1, an2Var.getString(1));
                yw3Var.set(2, an2Var.getString(2));
                yw3Var.set(3, an2Var.getString(3));
            } else {
                yw3Var = null;
            }
            c6Var.H = yw3Var;
            c6Var.I = (os5) resp.getCustom(16);
            wx0 wx0Var = (wx0) resp.getCustom(19);
            c6Var.Z = wx0Var;
            StringBuilder sb10 = new StringBuilder("set flash sale record config: enabled = ");
            sb10.append(wx0Var != null ? Integer.valueOf(wx0Var.getInteger(0)) : null);
            sb10.append(", path = ");
            sb10.append((wx0Var == null || (gu2Var = (gu2) wx0Var.getCustom(1)) == null) ? null : gu2Var.getString(1));
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb10.toString(), null);
            xx0 xx0Var = (xx0) resp.getCustom(25);
            c6Var.X = xx0Var;
            StringBuilder sb11 = new StringBuilder("get flashSaleSwitchSetting: switch = ");
            sb11.append(xx0Var != null ? Integer.valueOf(xx0Var.getInteger(0)) : null);
            sb11.append(", first open = ");
            sb11.append(xx0Var != null ? Integer.valueOf(xx0Var.getInteger(1)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb11.toString(), null);
            gu2 gu2Var2 = (gu2) resp.getCustom(20);
            c6Var.f443654p0 = gu2Var2;
            StringBuilder sb12 = new StringBuilder("set cart jump info, appId = ");
            sb12.append(gu2Var2 != null ? gu2Var2.getString(0) : null);
            sb12.append(", path = ");
            sb12.append(gu2Var2 != null ? gu2Var2.getString(1) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb12.toString(), null);
            c6Var.f443671x0 = (jn2) resp.getCustom(21);
            StringBuilder sb13 = new StringBuilder("set shelf order setting, asc flag = ");
            jn2 jn2Var = c6Var.f443671x0;
            sb13.append(jn2Var != null ? Integer.valueOf(jn2Var.getInteger(0)) : null);
            sb13.append(", insert flag = ");
            jn2 jn2Var2 = c6Var.f443671x0;
            sb13.append(jn2Var2 != null ? Integer.valueOf(jn2Var2.getInteger(1)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb13.toString(), null);
            c6Var.f443674y0 = (ks5) resp.getCustom(22);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "set shopVIPInfo " + c6Var.f443674y0, null);
            LinkedList list5 = resp.getList(24);
            c6Var.f443659r1 = list5;
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "set productFilterLabels " + list5, null);
            int integer = resp.getInteger(30);
            c6Var.f443661s1 = integer;
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "set enableAnchorPrehot " + integer, null);
            StringBuilder sb14 = new StringBuilder("handleShopShellResp licenseLiteApp:");
            yw3 yw3Var2 = c6Var.H;
            sb14.append(yw3Var2 != null ? yw3Var2.getString(0) : null);
            sb14.append(",productList:");
            List listB = c6Var.f443652o.b(e3.f373660d);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listB, 10));
            Iterator it = ((ArrayList) listB).iterator();
            while (it.hasNext()) {
                j5 j5Var = (j5) it.next();
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
                arrayList2.add(((qd2.m0) j5Var).f335606v);
            }
            if (arrayList2.isEmpty()) {
                string = "";
                objArr2 = null;
            } else {
                StringBuilder sb15 = new StringBuilder();
                Iterator it5 = arrayList2.iterator();
                int i17 = 0;
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    cu2 cu2Var = (cu2) next;
                    StringBuilder sb16 = new StringBuilder("[\u7b2c");
                    sb16.append(i17);
                    sb16.append("\u4e2a,");
                    sb16.append(cu2Var.getString(1));
                    sb16.append('-');
                    sb16.append(cu2Var.getLong(0));
                    sb16.append(",price:");
                    sb16.append(cu2Var.getInteger(5));
                    sb16.append('-');
                    sb16.append(cu2Var.getInteger(4));
                    sb16.append(",showBox:");
                    s5 s5Var = c6.f443643y1;
                    LinkedList list6 = cu2Var.getList(29);
                    kotlin.jvm.internal.o.f(list6, "getShow_box_items(...)");
                    sb16.append(s5Var.a(list6));
                    sb16.append(',');
                    sb16.append(cu2Var.getInteger(10));
                    sb16.append(']');
                    sb15.append(sb16.toString());
                    i17 = i18;
                }
                objArr2 = null;
                string = sb15.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            }
            sb14.append(string);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb14.toString(), objArr2);
            dn2 dn2Var = (dn2) resp.getCustom(31);
            if (dn2Var == null || (list = dn2Var.getList(0)) == null) {
                arrayList = new ArrayList();
            } else {
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
                for (ym2 ym2Var : list) {
                    kotlin.jvm.internal.o.d(ym2Var);
                    arrayList3.add(new qd2.k0(ym2Var));
                }
                arrayList = ph5.n0.T0(arrayList3);
            }
            c6Var.f443658r = arrayList;
            dn2 dn2Var2 = (dn2) resp.getCustom(31);
            String string2 = dn2Var2 != null ? dn2Var2.getString(1) : null;
            if (string2 == null) {
                string2 = "";
            }
            c6Var.f443660s = string2;
            c6Var.N = resp;
        } else {
            str2 = "ShoppingUtil";
            cls = cls6;
            cls2 = cls7;
            LinkedList linkedList2 = c6Var.f443656q;
            linkedList2.clear();
            LinkedList<x12> list7 = resp.getList(1);
            kotlin.jvm.internal.o.f(list7, "getItem_list(...)");
            for (x12 x12Var3 : list7) {
                kotlin.jvm.internal.o.d(x12Var3);
                j5 j5VarZ3 = aVar.z(x12Var3);
                if (j5VarZ3 != null && (j5VarZ3 instanceof qd2.m0)) {
                    linkedList2.add(j5VarZ3);
                }
            }
            c6Var.C = str;
        }
        gu2 gu2Var3 = (gu2) resp.getCustom(7);
        String string3 = gu2Var3 != null ? gu2Var3.getString(0) : null;
        gu2 gu2Var4 = (gu2) resp.getCustom(7);
        String string4 = gu2Var4 != null ? gu2Var4.getString(1) : null;
        if (string3 == null || string4 == null) {
            i16 = 0;
        } else {
            i16 = 0;
            ((m5) bv4.n0.c(m5.class)).l4("", string3, string4, 0);
        }
        gu2 gu2Var5 = (gu2) resp.getCustom(20);
        String string5 = gu2Var5 != null ? gu2Var5.getString(i16) : null;
        gu2 gu2Var6 = (gu2) resp.getCustom(20);
        String string6 = gu2Var6 != null ? gu2Var6.getString(1) : null;
        if (string5 != null && string6 != null) {
            ((m5) bv4.n0.c(m5.class)).l4("", string5, string6, 0);
        }
        zd2.x0 x0Var = (zd2.x0) buContext.a(cls);
        com.tencent.mm.protobuf.g byteString = resp.getByteString(3);
        x0Var.W3(byteString != null ? byteString.f181696a : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "handleShopShellResp mergeProducts, resp list size:" + resp.getList(1).size(), null);
        String string7 = resp.getString(8);
        if (string7 != null) {
            ((zd2.v0) buContext.a(cls2)).z6(string7);
        }
        return true;
    }

    public final boolean y(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        z7 z7VarA = z7.a(u(str, str2));
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public final void z(String source, kotlinx.coroutines.x0 scope, TextView text, List list, String str, boolean z16, boolean z17, boolean z18, boolean z19, int i16, int i17, Float f16, di5.a aVar) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(str, "str");
        if (!(list == null || list.isEmpty())) {
            kotlinx.coroutines.l.d(scope, null, null, new h3(list, source, scope, z17, i17, z18, aVar, f16, text, i16, z19, str, z16, null), 3, null);
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        text.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
    }
}
