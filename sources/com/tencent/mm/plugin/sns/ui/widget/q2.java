package com.tencent.mm.plugin.sns.ui.widget;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import wq4.mv5;

/* loaded from: classes4.dex */
public abstract class q2 {
    public static void a(LinkedList linkedList) {
        boolean zG;
        SnsMethodCalculate.markStartTimeMs("adjustAdFirstBossCommentPosition", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "adjustAdFirstBossCommentPosition, size=" + linkedList.size(), null);
            int i16 = 0;
            while (true) {
                if (i16 >= linkedList.size()) {
                    break;
                }
                mv5 mv5Var = (mv5) linkedList.get(i16);
                SnsMethodCalculate.markStartTimeMs("isAdBossFirstComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                if (mv5Var == null) {
                    SnsMethodCalculate.markEndTimeMs("isAdBossFirstComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                    zG = false;
                } else {
                    zG = g(mv5Var.f405217t, 32);
                    SnsMethodCalculate.markEndTimeMs("isAdBossFirstComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                }
                if (!zG) {
                    i16++;
                } else if (i16 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "adjustAdFirstBossCommentPosition, swap pos=" + i16, null);
                    linkedList.remove(i16);
                    linkedList.add(0, mv5Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 157);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "adjustAdFirstBossCommentPosition, normal pos=" + i16, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 156);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsCommentUtil", "adjustAdFirstBossCommentPosition, exp=" + e16.toString(), null);
            pw3.p.c("adjustAdFirstBossCommentPosition", e16);
        }
        SnsMethodCalculate.markEndTimeMs("adjustAdFirstBossCommentPosition", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
    }

    public static CharSequence b(SpannableStringBuilder spannableStringBuilder) {
        SpannableStringBuilder spannableStringBuilder2;
        com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr;
        String strE;
        SnsMethodCalculate.markStartTimeMs("compressLinkContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        if (spannableStringBuilder instanceof xg0.d) {
            xg0.d dVar = new xg0.d(spannableStringBuilder);
            dVar.f423324d = ((xg0.d) spannableStringBuilder).f423324d;
            spannableStringBuilder2 = dVar;
        } else {
            spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        }
        if (!x8.J0(spannableStringBuilder) && (x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), com.tencent.mm.pluginsdk.ui.span.x0.class)) != null && x0VarArr.length > 0) {
            for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : x0VarArr) {
                if (x0Var.getType() == 1 && (strE = x0Var.getHrefInfo().e()) != null && strE.length() > j4.f() && spannableStringBuilder2.toString().contains(strE)) {
                    String str = strE.substring(0, j4.f()) + "...";
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new com.tencent.mm.pluginsdk.ui.span.x0(2, x0Var.getHrefInfo()), 0, str.length(), 33);
                    int iIndexOf = spannableStringBuilder2.toString().indexOf(strE);
                    spannableStringBuilder2.replace(iIndexOf, strE.length() + iIndexOf, (CharSequence) spannableString);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("compressLinkContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return spannableStringBuilder2;
    }

    public static String c(ADXml aDXml, String str) {
        SnsMethodCalculate.markStartTimeMs("getAdBossCommentNickName", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        if (aDXml != null) {
            if (aDXml.usePreferedInfo) {
                str = aDXml.preferNickName;
            } else if (x8.K0(str) && !x8.K0(aDXml.nickname)) {
                str = aDXml.nickname;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAdBossCommentNickName", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return str;
    }

    public static String d(mv5 mv5Var) {
        String strL2;
        SnsMethodCalculate.markStartTimeMs("getCommentNickName", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        com.tencent.mm.storage.d3 d3VarF0 = ((o3) l4.Ta()).f0(mv5Var.f405204d);
        if (d3VarF0 != null) {
            strL2 = d3VarF0.l2();
        } else {
            String str = mv5Var.f405205e;
            strL2 = str != null ? str : mv5Var.f405204d;
        }
        SnsMethodCalculate.markEndTimeMs("getCommentNickName", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return strL2;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence e(android.content.Context r45, wq4.mv5 r46, com.tencent.mm.plugin.sns.ui.q1 r47, int r48, java.lang.String r49, int r50, boolean r51, boolean r52, final com.tencent.mm.plugin.sns.storage.SnsInfo r53) {
        /*
            Method dump skipped, instructions count: 1988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.q2.e(android.content.Context, wq4.mv5, com.tencent.mm.plugin.sns.ui.q1, int, java.lang.String, int, boolean, boolean, com.tencent.mm.plugin.sns.storage.SnsInfo):java.lang.CharSequence");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int f(wq4.uu5 r10, wq4.uu5 r11) {
        /*
            java.lang.String r0 = "getMsgRelevanceType"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "isMessageRelatedToMe"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            r3 = 1
            r4 = 0
            if (r10 == 0) goto L30
            int r5 = r10.f411970h
            java.lang.String r6 = "isMentionedMySelf"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r1)
            r7 = 4
            if (r5 != r7) goto L1e
            r5 = r3
            goto L1f
        L1e:
            r5 = r4
        L1f:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L30
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L83
        L30:
            if (r11 == 0) goto L74
            java.lang.String r11 = r11.f411966d
            java.lang.String r5 = "isCurUserName"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            if (r11 == 0) goto L6a
            boolean r6 = r11.isEmpty()
            if (r6 == 0) goto L42
            goto L6a
        L42:
            java.lang.String r6 = nt0.w1.s()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isCurUserName currentUserName: "
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r8 = " fromUsrName: "
            r7.append(r8)
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            r8 = 0
            java.lang.String r9 = "SnsCommentUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r7, r8)
            boolean r11 = r11.equals(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            goto L6e
        L6a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            r11 = r4
        L6e:
            if (r11 == 0) goto L74
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L83
        L74:
            if (r10 == 0) goto L85
            int r10 = r10.f411980u
            r11 = 131072(0x20000, float:1.83671E-40)
            boolean r10 = g(r10, r11)
            if (r10 == 0) goto L85
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L83:
            r4 = r3
            goto L88
        L85:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L88:
            if (r4 == 0) goto L8e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L8e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            r10 = 2
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.q2.f(wq4.uu5, wq4.uu5):int");
    }

    public static boolean g(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("hasCommentFlag", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        boolean z16 = (i16 & i17) == i17;
        SnsMethodCalculate.markEndTimeMs("hasCommentFlag", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return z16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        r9.remove(r5);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 158);
        com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "hideAdFirstBossComment, del comment, idx=" + r5, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(java.util.LinkedList r9) {
        /*
            java.lang.String r0 = "SnsCommentUtil"
            java.lang.String r1 = "hideAdFirstBossComment, size="
            java.lang.String r2 = "hideAdFirstBossComment"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r5.<init>(r1)     // Catch: java.lang.Exception -> L6a
            int r1 = r9.size()     // Catch: java.lang.Exception -> L6a
            r5.append(r1)     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L6a
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Exception -> L6a
            r1 = 0
            r5 = r1
        L21:
            int r6 = r9.size()     // Catch: java.lang.Exception -> L6a
            if (r5 >= r6) goto L83
            java.lang.Object r6 = r9.get(r5)     // Catch: java.lang.Exception -> L6a
            wq4.mv5 r6 = (wq4.mv5) r6     // Catch: java.lang.Exception -> L6a
            java.lang.String r7 = "isAdBossFirstComment"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r3)     // Catch: java.lang.Exception -> L6a
            if (r6 != 0) goto L39
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r3)     // Catch: java.lang.Exception -> L6a
            r6 = r1
            goto L44
        L39:
            int r6 = r6.f405217t     // Catch: java.lang.Exception -> L6a
            r8 = 32
            boolean r6 = g(r6, r8)     // Catch: java.lang.Exception -> L6a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r3)     // Catch: java.lang.Exception -> L6a
        L44:
            if (r6 == 0) goto L67
            r9.remove(r5)     // Catch: java.lang.Exception -> L6a
            com.tencent.mm.plugin.report.service.g0 r9 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Exception -> L6a
            r1 = 1612(0x64c, float:2.259E-42)
            r6 = 158(0x9e, float:2.21E-43)
            r9.y(r1, r6)     // Catch: java.lang.Exception -> L6a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r9.<init>()     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = "hideAdFirstBossComment, del comment, idx="
            r9.append(r1)     // Catch: java.lang.Exception -> L6a
            r9.append(r5)     // Catch: java.lang.Exception -> L6a
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L6a
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r4)     // Catch: java.lang.Exception -> L6a
            goto L83
        L67:
            int r5 = r5 + 1
            goto L21
        L6a:
            r9 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "hideAdFirstBossComment, exp="
            r1.<init>(r5)
            java.lang.String r5 = r9.toString()
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
            pw3.p.c(r2, r9)
        L83:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.q2.h(java.util.LinkedList):void");
    }

    public static boolean i(SnsInfo snsInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("isAdBossComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        boolean z16 = snsInfo != null && snsInfo.isAd() && str != null && str.equals(snsInfo.getUserName());
        SnsMethodCalculate.markEndTimeMs("isAdBossComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return z16;
    }

    public static boolean j(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("isDeletedComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        boolean z16 = mv5Var != null && mv5Var.f405216s > 0;
        SnsMethodCalculate.markEndTimeMs("isDeletedComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return z16;
    }

    public static synchronized void k(AdSnsInfo adSnsInfo, LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("preHandleAdComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        if (linkedList != null && linkedList.size() != 0) {
            StringBuilder sb6 = new StringBuilder("preHandleAdComment, snsId=");
            sb6.append(adSnsInfo == null ? "" : pw3.x0.t0(adSnsInfo.field_snsId));
            com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", sb6.toString(), null);
            SnsMethodCalculate.markStartTimeMs("isHideAdFirstBossComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            SnsMethodCalculate.markStartTimeMs("isExpEnableHideAdFirstComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            boolean z16 = true;
            boolean z17 = pw3.l0.l0(iw1.c0.clicfg_ad_enable_hide_first_boss_comment, 1) == 1;
            SnsMethodCalculate.markEndTimeMs("isExpEnableHideAdFirstComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            boolean z18 = z17 && adSnsInfo != null && adSnsInfo.getAdXml().dynamicCommonConfig.f357972b;
            SnsMethodCalculate.markEndTimeMs("isHideAdFirstBossComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            if (z18) {
                h(linkedList);
                SnsMethodCalculate.markEndTimeMs("preHandleAdComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("isExpEnableAdjustPosition", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            if (pw3.l0.l0(iw1.c0.clicfg_ad_enable_adjust_first_boss_comment_pos, 1) != 1) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isExpEnableAdjustPosition", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            if (z16) {
                a(linkedList);
            }
            SnsMethodCalculate.markEndTimeMs("preHandleAdComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("preHandleAdComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
    }

    public static boolean l(ImageView imageView, SnsInfo snsInfo, String str) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("trySetAdBossCommentAvater", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        boolean z16 = false;
        if (snsInfo != null && i(snsInfo, str) && (adXml = snsInfo.getAdXml()) != null && adXml.usePreferedInfo && !TextUtils.isEmpty(adXml.preferAvatar)) {
            String str2 = adXml.preferAvatar;
            imageView.setTag(R.id.nae, str2);
            com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "trySetAdBossCommentAvater, isSet=true", null);
            String strL = mx3.t0.l("adId", str2);
            if (w6.k(strL)) {
                if (qu3.c2.d()) {
                    qu3.c2.c(imageView, strL, 1);
                } else {
                    try {
                        Bitmap bitmapC = mt3.m1.f306743c.c(strL);
                        if (bitmapC != null) {
                            imageView.setImageBitmap(bitmapC);
                            com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "trySetAdBossCommentAvater use local cache, url=" + str2, null);
                        }
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("SnsCommentUtil", "trySetAdBossCommentAvater decode exp=" + th6.toString(), null);
                    }
                }
            } else if (qu3.c2.d()) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "detail: download use avatar with cdn, but the statement should not reach!", null);
                qu3.c2.a(imageView, str2, 1);
            } else {
                mx3.t0.a(str2, false, 41, 0, new s2(str2, imageView));
            }
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("trySetAdBossCommentAvater", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil");
        return z16;
    }
}
