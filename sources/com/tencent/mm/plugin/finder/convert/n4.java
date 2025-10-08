package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import wq4.ak2;
import wq4.td2;
import wq4.xw0;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class n4 {
    public n4(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String str, int i16, int i17, int i18) {
        String input;
        String strSubstring;
        ((xt.w) ((yt.x2) bv4.n0.c(yt.x2.class))).getClass();
        int i19 = com.tencent.mm.storage.i1.f183472b;
        if (str == null) {
            return str;
        }
        String strA = com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9);
        kotlin.jvm.internal.o.f(strA, "domainString(...)");
        boolean z16 = false;
        if (!wk5.n0.y(str, strA, false) && i17 < 0 && i16 < 0 && i18 <= 0) {
            return str;
        }
        int I = wk5.n0.I(str, "#", 0, false, 6, null);
        if (I > 0) {
            input = str.substring(0, I);
            kotlin.jvm.internal.o.f(input, "substring(...)");
            strSubstring = str.substring(I);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            input = str;
            strSubstring = "";
        }
        if (!wk5.n0.y(str, "?", false)) {
            input = input.concat("?");
            z16 = true;
        }
        if (i16 >= 0) {
            Pattern patternCompile = Pattern.compile("(scene=[\\d]*)");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            String strReplaceAll = patternCompile.matcher(input).replaceAll("");
            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
            input = strReplaceAll + "&scene=" + i16;
        }
        if (i17 >= 0) {
            Pattern patternCompile2 = Pattern.compile("(subscene=[\\d]*)");
            kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
            kotlin.jvm.internal.o.g(input, "input");
            String strReplaceAll2 = patternCompile2.matcher(input).replaceAll("");
            kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
            input = strReplaceAll2 + "&subscene=" + i17;
        }
        if (i19 > 0) {
            input = input + "&sessionid=" + i19;
        }
        if (i18 > 0) {
            input = (input + "&clicktime=" + i18) + "&enterid=" + i18;
        }
        String strT = input;
        if (z16) {
            strT = wk5.i0.t(strT, "?&", "?", false, 4, null);
        }
        return strT + strSubstring;
    }

    public final com.tencent.mm.plugin.finder.feed.ui.to b(Context context, BaseFinderFeed item) {
        View viewInflate;
        zd2 object_extend;
        zc2 zc2Var;
        zc2 zc2Var2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        zd2 object_extend2 = item.getFeedObject().getFeedObject().getObject_extend();
        if ((object_extend2 == null || (zc2Var2 = (zc2) object_extend2.getCustom(4)) == null) ? false : zc2Var2.getBoolean(9)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "getAdsTagSpan ignoreAdsTag true", null);
            return null;
        }
        FinderObject feedObject = item.getFeedObject().getFeedObject();
        oh5.g gVar = j42.i0.f276623a;
        boolean z16 = (feedObject == null || (object_extend = feedObject.getObject_extend()) == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null || !zc2Var.getBoolean(10)) ? false : true;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "getAdsTagSpan showTag true", null);
        }
        if (!j42.i0.z(item.getFeedObject().getFeedObject(), false, 1, null) && !z16) {
            return null;
        }
        if (w5.f99157w == null && (viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f44894ah1, (ViewGroup) null)) != null) {
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
            int measuredWidth = viewInflate.getMeasuredWidth();
            int measuredHeight = viewInflate.getMeasuredHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(measuredWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$Companion", "getAdsTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$Companion", "getAdsTagSpan", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            w5.f99157w = bitmapCreateBitmap;
            Bitmap bitmap = w5.f99157w;
            kotlin.jvm.internal.o.d(bitmap);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(0);
            viewInflate.draw(canvas);
        }
        Bitmap bitmap2 = w5.f99157w;
        if (bitmap2 != null) {
            return new com.tencent.mm.plugin.finder.feed.ui.to(context, bitmap2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l c(android.content.Context r26, com.tencent.mm.plugin.finder.model.BaseFinderFeed r27, com.tencent.mm.ui.widget.MMNeat7extView r28, int r29, float r30, boolean r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.n4.c(android.content.Context, com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.ui.widget.MMNeat7extView, int, float, boolean):oh5.l");
    }

    public final String d(td2 activityEvent, Context context) {
        String string;
        kotlin.jvm.internal.o.g(activityEvent, "activityEvent");
        kotlin.jvm.internal.o.g(context, "context");
        boolean zC = j42.v.c(activityEvent.getLong(5));
        if (com.tencent.mm.sdk.platformtools.x8.K0(activityEvent.getString(1))) {
            string = context.getString(R.string.cjn);
        } else {
            xw0 xw0Var = (xw0) activityEvent.getCustom(4);
            if ((xw0Var != null ? xw0Var.getString(0) : null) == null) {
                string = (!zC || com.tencent.mm.sdk.platformtools.x8.K0(activityEvent.getString(2))) ? context.getString(R.string.cjp) : context.getString(R.string.ciu, activityEvent.getString(2), "");
            } else if (!zC || com.tencent.mm.sdk.platformtools.x8.K0(activityEvent.getString(2))) {
                xw0 xw0Var2 = (xw0) activityEvent.getCustom(4);
                if (xw0Var2 == null || (string = xw0Var2.getString(0)) == null) {
                    string = "";
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                xw0 xw0Var3 = (xw0) activityEvent.getCustom(4);
                sb6.append(xw0Var3 != null ? xw0Var3.getString(0) : null);
                sb6.append(context.getString(R.string.cid, activityEvent.getString(2), ""));
                string = sb6.toString();
            }
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.text.SpannableString e(rb5.a r7, int r8, android.text.SpannableString r9, int r10, boolean r11) {
        /*
            r6 = this;
            java.lang.String r0 = "layout"
            kotlin.jvm.internal.o.g(r7, r0)
            r0 = 0
            if (r9 == 0) goto Ld
            int r1 = r9.length()
            goto Le
        Ld:
            r1 = r0
        Le:
            r2 = 1
            if (r10 >= r1) goto L36
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 0
            if (r9 == 0) goto L22
            java.lang.CharSequence r5 = r9.subSequence(r0, r10)
            java.lang.String r5 = r5.toString()
            goto L23
        L22:
            r5 = r4
        L23:
            r3.append(r5)
            r5 = 8230(0x2026, float:1.1533E-41)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "Finder.FeedCommentHeaderConvert"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r4)
            r3 = r2
            goto L37
        L36:
            r3 = r0
        L37:
            int r10 = java.lang.Math.min(r1, r10)
            if (r11 == 0) goto L4e
            int r8 = r8 - r2
            int r11 = r7.j(r8)
            int r7 = r7.b(r8)
            int r7 = r7 + r11
            if (r7 <= 0) goto L4e
            int r10 = java.lang.Math.min(r7, r10)
            goto L4f
        L4e:
            r2 = r3
        L4f:
            if (r2 == 0) goto L5f
            if (r9 == 0) goto L5f
            java.lang.CharSequence r7 = r9.subSequence(r0, r10)
            java.lang.String r8 = "null cannot be cast to non-null type android.text.SpannableString"
            kotlin.jvm.internal.o.e(r7, r8)
            android.text.SpannableString r7 = (android.text.SpannableString) r7
            goto L66
        L5f:
            android.text.SpannableString r7 = new android.text.SpannableString
            java.lang.String r8 = ""
            r7.<init>(r8)
        L66:
            android.text.SpannableStringBuilder r8 = new android.text.SpannableStringBuilder
            r8.<init>(r7)
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r9 = 2131762223(0x7f101c2f, float:1.9155517E38)
            java.lang.CharSequence r7 = r7.getText(r9)
            android.text.SpannableStringBuilder r7 = r8.append(r7)
            android.text.SpannableString r8 = new android.text.SpannableString
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.n4.e(rb5.a, int, android.text.SpannableString, int, boolean):android.text.SpannableString");
    }

    public final oh5.l f(Context context, BaseFinderFeed item, MMNeat7extView measureTv, int i16, float f16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(measureTv, "measureTv");
        int integer = item.getFeedObject().getExtReading().getInteger(3);
        int i17 = 0;
        String string = item.getFeedObject().getExtReading().getString(0);
        if (string == null || string.length() == 0) {
            string = null;
        }
        String string2 = item.getFeedObject().getExtReading().getString(1);
        String str = string2 == null || string2.length() == 0 ? null : string2;
        if (string == null || str == null) {
            return new oh5.l(-1, null);
        }
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119187q8).getValue()).p()).booleanValue()) {
            n4 n4Var = w5.f99145h;
            if (wk5.n0.y(string, "mp.weixin.qq.com/s", false)) {
                return new oh5.l(-1, null);
            }
        }
        String str2 = "  " + ((Object) TextUtils.ellipsize(str, measureTv.getPaint(), f16, TextUtils.TruncateAt.END));
        SpannableString spannableString = new SpannableString(str2);
        n4 n4Var2 = w5.f99145h;
        Drawable drawableE = com.tencent.mm.ui.gk.e(context, integer != 1 ? R.raw.icons_filled_link : R.raw.icons_filled_red_envelope_big, (n4Var2.k() || item.getIsPreview()) ? w5.f99152r : integer == 1 ? w5.f99155u : w5.f99156v);
        int i18 = w5.f99150p;
        drawableE.setBounds(0, 0, (int) (((i18 * 1.0f) * drawableE.getIntrinsicWidth()) / drawableE.getIntrinsicHeight()), i18);
        int i19 = (n4Var2.k() || item.getIsPreview()) ? w5.f99152r : i16;
        spannableString.setSpan(new y45.n(drawableE, 1), 0, 1, 17);
        com.tencent.mm.plugin.finder.view.rj rjVar = new com.tencent.mm.plugin.finder.view.rj(str, i19, w5.f99151q, false, false, new l4(context, item, string), 16, null);
        rjVar.f124940i = w5.f99147m;
        spannableString.setSpan(rjVar, 1, str2.length(), 17);
        if (integer != 0) {
            if (integer != 1) {
                if (integer == 2) {
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                    if (finderDescPanelUIC != null) {
                        finderDescPanelUIC.N3(item.getItemId(), 512);
                    }
                }
                i17 = -1;
            } else {
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDescPanelUIC finderDescPanelUIC2 = (FinderDescPanelUIC) zVar2.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                if (finderDescPanelUIC2 != null) {
                    finderDescPanelUIC2.N3(item.getItemId(), 16);
                }
                i17 = 1;
            }
        } else if (wk5.n0.y(string, "mp.weixin.qq.com/s", false)) {
            d05.z zVar3 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderDescPanelUIC finderDescPanelUIC3 = (FinderDescPanelUIC) zVar3.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
            if (finderDescPanelUIC3 != null) {
                finderDescPanelUIC3.N3(item.getItemId(), 1);
            }
        } else {
            d05.z zVar4 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderDescPanelUIC finderDescPanelUIC4 = (FinderDescPanelUIC) zVar4.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
            if (finderDescPanelUIC4 != null) {
                finderDescPanelUIC4.N3(item.getItemId(), 4);
            }
        }
        return new oh5.l(Integer.valueOf(i17), spannableString);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l g(android.content.Context r22, com.tencent.mm.plugin.finder.model.BaseFinderFeed r23, com.tencent.mm.ui.widget.MMNeat7extView r24, int r25, float r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.n4.g(android.content.Context, com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.ui.widget.MMNeat7extView, int, float):oh5.l");
    }

    public final com.tencent.mm.plugin.finder.feed.ui.to h(Context context) {
        View viewInflate;
        kotlin.jvm.internal.o.g(context, "context");
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.N9;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 1) {
            return null;
        }
        if (w5.f99158x == null && (viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.azf, (ViewGroup) null)) != null) {
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
            int measuredWidth = viewInflate.getMeasuredWidth();
            int measuredHeight = viewInflate.getMeasuredHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(measuredWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$Companion", "getShowAllCommentTagSpan", "(Landroid/content/Context;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$Companion", "getShowAllCommentTagSpan", "(Landroid/content/Context;)Lcom/tencent/mm/plugin/finder/feed/ui/VerticalAlignImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            w5.f99158x = bitmapCreateBitmap;
            Bitmap bitmap = w5.f99158x;
            kotlin.jvm.internal.o.d(bitmap);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(0);
            viewInflate.draw(canvas);
        }
        Bitmap bitmap2 = w5.f99158x;
        if (bitmap2 != null) {
            return new com.tencent.mm.plugin.finder.feed.ui.to(context, bitmap2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final oh5.l i(Context context, BaseFinderFeed item, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        byte b16 = ((object_extend != null ? object_extend.getLong(30) : 0L) & 512) == 512;
        if (!z16 && item.getFeedObject().getCreateTime() > 0) {
            if ((item.getFeedObject().getFeedObject().getObjectType() == 1) != false && i16 != 1 && i16 != 120 && b16 == false) {
                SpannableString spannableString = new SpannableString(com.tencent.mm.plugin.finder.assist.w2.k(context, item.getFeedObject().getCreateTime() * 1000));
                spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.f36080u3)), 0, spannableString.length(), 17);
                return new oh5.l(Integer.valueOf(z16 ? 1 : 0), spannableString);
            }
        }
        return new oh5.l(-1, null);
    }

    public final boolean j() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.K4).getValue()).p()).intValue() == 1;
    }

    public final boolean k() {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            return true;
        }
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        return ak2Var != null && ak2Var.getInteger(0) == 1;
    }
}
