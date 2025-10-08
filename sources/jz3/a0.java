package jz3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import pp2.f5;
import v52.d5;
import v52.y4;
import wq4.a21;
import wq4.ay1;
import wq4.hp1;
import wq4.jp1;
import wq4.qx3;
import wq4.r50;
import wq4.s12;
import wq4.vh1;

/* loaded from: classes4.dex */
public final class a0 extends v0 implements n04.d {
    public static final /* synthetic */ int H1 = 0;
    public long A1;
    public long B1;
    public long C1;
    public y00.i0 D1;
    public boolean E1;
    public int F1;
    public boolean G1;

    /* renamed from: q1, reason: collision with root package name */
    public View f284897q1;

    /* renamed from: r1, reason: collision with root package name */
    public final oh5.g f284898r1;

    /* renamed from: s1, reason: collision with root package name */
    public final oh5.g f284899s1;

    /* renamed from: t1, reason: collision with root package name */
    public final oh5.g f284900t1;

    /* renamed from: u1, reason: collision with root package name */
    public final oh5.g f284901u1;

    /* renamed from: v1, reason: collision with root package name */
    public final oh5.g f284902v1;

    /* renamed from: w1, reason: collision with root package name */
    public final oh5.g f284903w1;

    /* renamed from: x1, reason: collision with root package name */
    public final oh5.g f284904x1;

    /* renamed from: y1, reason: collision with root package name */
    public final oh5.g f284905y1;

    /* renamed from: z1, reason: collision with root package name */
    public final oh5.g f284906z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f284898r1 = oh5.h.a(new z(this));
        this.f284899s1 = oh5.h.a(new f(this));
        this.f284900t1 = oh5.h.a(new q(this));
        this.f284901u1 = oh5.h.a(new r(this));
        this.f284902v1 = oh5.h.a(new o(this));
        this.f284903w1 = oh5.h.a(new n(this));
        this.f284904x1 = oh5.h.a(new p(this));
        this.f284905y1 = oh5.h.a(new l(this));
        this.f284906z1 = oh5.h.a(new m(this));
    }

    public static final /* synthetic */ View T(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getFinderLiveView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = a0Var.f284897q1;
        SnsMethodCalculate.markEndTimeMs("access$getFinderLiveView$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    public static final /* synthetic */ View U(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getFinderLivingUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View finderLivingUI = a0Var.getFinderLivingUI();
        SnsMethodCalculate.markEndTimeMs("access$getFinderLivingUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return finderLivingUI;
    }

    private final TextView getBansTv() {
        SnsMethodCalculate.markStartTimeMs("getBansTv", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        TextView textView = (TextView) ((oh5.n) this.f284899s1).getValue();
        SnsMethodCalculate.markEndTimeMs("getBansTv", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return textView;
    }

    private final View getFinderLiveBottomArea() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveBottomArea", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284905y1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLiveBottomArea", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    private final TextView getFinderLiveDesc() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveDesc", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        TextView textView = (TextView) ((oh5.n) this.f284906z1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLiveDesc", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return textView;
    }

    private final TextView getFinderLiveLongFeedTip() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveLongFeedTip", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        TextView textView = (TextView) ((oh5.n) this.f284903w1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLiveLongFeedTip", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return textView;
    }

    private final View getFinderLiveLongFeedUI() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveLongFeedUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284902v1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLiveLongFeedUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    private final View getFinderLivePlayerContainer() {
        SnsMethodCalculate.markStartTimeMs("getFinderLivePlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284904x1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLivePlayerContainer", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    private final View getFinderLivingUI() {
        SnsMethodCalculate.markStartTimeMs("getFinderLivingUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284900t1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLivingUI", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    private final TextView getFinderLivingUITip() {
        SnsMethodCalculate.markStartTimeMs("getFinderLivingUITip", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        TextView textView = (TextView) ((oh5.n) this.f284901u1).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderLivingUITip", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return textView;
    }

    private final ImageView getThumbImg() {
        SnsMethodCalculate.markStartTimeMs("getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        ImageView imageView = (ImageView) ((oh5.n) this.f284898r1).getValue();
        SnsMethodCalculate.markEndTimeMs("getThumbImg", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return imageView;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object E(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            java.lang.String r0 = "loadCustomItemInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r12 instanceof jz3.s
            if (r2 == 0) goto L1b
            r2 = r12
            jz3.s r2 = (jz3.s) r2
            int r3 = r2.f285104i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285104i = r3
            goto L20
        L1b:
            jz3.s r2 = new jz3.s
            r2.<init>(r11, r12)
        L20:
            java.lang.Object r12 = r2.f285102g
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285104i
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L4f
            if (r4 == r6) goto L3f
            if (r4 != r5) goto L34
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lc7
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r12
        L3f:
            java.lang.Object r4 = r2.f285101f
            wq4.s12 r4 = (wq4.s12) r4
            java.lang.Object r6 = r2.f285100e
            nz3.p r6 = (nz3.p) r6
            java.lang.Object r8 = r2.f285099d
            jz3.a0 r8 = (jz3.a0) r8
            kotlin.ResultKt.throwOnFailure(r12)
            goto L93
        L4f:
            kotlin.ResultKt.throwOnFailure(r12)
            pz3.a r12 = r11.getData()
            if (r12 == 0) goto Lcd
            nz3.p r12 = r12.k()
            if (r12 != 0) goto L60
            goto Lcd
        L60:
            com.tencent.mm.protocal.protobuf.TimeLineObject r4 = r12.m1()
            wq4.r50 r4 = r4.ContentObj
            if (r4 == 0) goto L6b
            wq4.s12 r4 = r4.f408758s
            goto L6c
        L6b:
            r4 = r7
        L6c:
            if (r4 != 0) goto L74
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        L74:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            jz3.t r9 = new jz3.t
            r9.<init>(r11, r4, r7)
            r2.f285099d = r11
            r2.f285100e = r12
            r2.f285101f = r4
            r2.f285104i = r6
            java.lang.Object r6 = kotlinx.coroutines.l.g(r8, r9, r2)
            if (r6 != r3) goto L8f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L8f:
            r8 = r11
            r10 = r6
            r6 = r12
            r12 = r10
        L93:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lc7
            r2.f285099d = r7
            r2.f285100e = r7
            r2.f285101f = r7
            r2.f285104i = r5
            r8.getClass()
            java.lang.String r12 = "checkLiveStatus"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r1)
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293214a
            jz3.i r9 = new jz3.i
            r9.<init>(r4, r8, r6, r7)
            java.lang.Object r2 = kotlinx.coroutines.l.g(r5, r9, r2)
            if (r2 != r3) goto Lbc
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r1)
            goto Lc1
        Lbc:
            oh5.f0 r2 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r1)
        Lc1:
            if (r2 != r3) goto Lc7
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        Lc7:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        Lcd:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a0.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View view = this.f284897q1;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return view;
    }

    public final boolean V(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (imageView == null) {
            w("MicroMsg.Improve.FinderLiveTimelineItem", "notice!thumb view is null!");
            SnsMethodCalculate.markEndTimeMs("checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return false;
        }
        Object tag = imageView.getTag(R.id.n8h);
        x("MicroMsg.Improve.FinderLiveTimelineItem", "checkIsImageLoaded[" + kotlin.jvm.internal.o.b(tag, str + i16) + "] last:" + tag + " current:$" + str + i16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(i16);
        boolean zB = kotlin.jvm.internal.o.b(tag, sb6.toString());
        SnsMethodCalculate.markEndTimeMs("checkIsImageLoaded", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(boolean r14, wq4.s12 r15) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a0.W(boolean, wq4.s12):void");
    }

    public final v3 X(s12 s12Var, a21 a21Var) {
        hp1 hp1Var;
        String string;
        LinkedList list;
        Object next;
        SnsMethodCalculate.markStartTimeMs("getCoverUrl", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        v3 v3Var = new v3(null, null, 3, null);
        qx3 qx3Var = a21Var != null ? (qx3) a21Var.getCustom(9) : null;
        boolean z16 = true;
        if (a21Var == null || (list = a21Var.getList(15)) == null) {
            hp1Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((hp1) next).getInteger(5) == 2) {
                    break;
                }
            }
            hp1Var = (hp1) next;
        }
        String string2 = hp1Var != null ? hp1Var.getString(0) : null;
        if (string2 == null || string2.length() == 0) {
            String string3 = qx3Var != null ? qx3Var.getString(0) : null;
            if (string3 == null || string3.length() == 0) {
                String string4 = s12Var.getString(5);
                if (string4 == null || string4.length() == 0) {
                    String string5 = s12Var.getString(11);
                    if (string5 != null && string5.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        String string6 = s12Var.getString(11);
                        v3Var.d(string6 != null ? string6 : "");
                        v3Var.c(v3Var.b());
                    }
                } else {
                    String string7 = s12Var.getString(5);
                    if (string7 == null) {
                        string7 = "";
                    }
                    v3Var.d(string7);
                    String url = v3Var.b();
                    SnsMethodCalculate.markStartTimeMs("removeParam", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItemKt");
                    kotlin.jvm.internal.o.g(url, "url");
                    Pattern patternCompile = Pattern.compile("&?token=[^&]*");
                    kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(url).replaceAll("");
                    kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                    SnsMethodCalculate.markEndTimeMs("removeParam", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItemKt");
                    v3Var.c(strReplaceAll);
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(qx3Var != null ? qx3Var.getString(0) : null);
                String string8 = qx3Var != null ? qx3Var.getString(1) : null;
                boolean z17 = x8.f182599a;
                if (string8 == null) {
                    string8 = "";
                }
                sb6.append(string8);
                v3Var.d(sb6.toString());
                string = qx3Var != null ? qx3Var.getString(0) : null;
                v3Var.c(string != null ? string : "");
            }
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hp1Var != null ? hp1Var.getString(0) : null);
            String string9 = hp1Var != null ? hp1Var.getString(1) : null;
            boolean z18 = x8.f182599a;
            if (string9 == null) {
                string9 = "";
            }
            sb7.append(string9);
            v3Var.d(sb7.toString());
            string = hp1Var != null ? hp1Var.getString(0) : null;
            v3Var.c(string != null ? string : "");
        }
        SnsMethodCalculate.markEndTimeMs("getCoverUrl", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return v3Var;
    }

    public final boolean Y(s12 s12Var, jp1 jp1Var) {
        boolean zMa;
        SnsMethodCalculate.markStartTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (jp1Var != null) {
            zMa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ia(s12Var.getString(1), jp1Var);
        } else {
            zMa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).ma(s12Var);
        }
        SnsMethodCalculate.markEndTimeMs("isLiveReplay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return zMa;
    }

    public final void Z() {
        SnsMethodCalculate.markStartTimeMs("resetThumbForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        ImageView thumbImg = getThumbImg();
        if (thumbImg != null) {
            thumbImg.setImageResource(R.color.f35333d);
        }
        ImageView thumbImg2 = getThumbImg();
        if (thumbImg2 != null) {
            thumbImg2.setTag(R.id.n8h, "");
        }
        SnsMethodCalculate.markEndTimeMs("resetThumbForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    public final void a0(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("setLoadedImageTagAndClearOther", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (imageView != null) {
            imageView.setTag(R.id.n8h, str + i16);
        }
        SnsMethodCalculate.markEndTimeMs("setLoadedImageTagAndClearOther", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public final void b0(jp1 jp1Var, v3 v3Var, int i16, s12 s12Var) throws Resources.NotFoundException, IOException {
        String str;
        String str2;
        ?? r56;
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        SnsMethodCalculate.markStartTimeMs("showEndTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        x("MicroMsg.Improve.FinderLiveTimelineItem", "showEndTag flag:" + i16);
        View finderLivingUI = getFinderLivingUI();
        if (finderLivingUI == null) {
            str = "showEndTag";
            str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem";
            r56 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            str = "showEndTag";
            str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem";
            r56 = 0;
            ie0.a.d(finderLivingUI, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showEndTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderLivingUI.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(finderLivingUI, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showEndTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View finderLiveLongFeedUI = getFinderLiveLongFeedUI();
        if (finderLiveLongFeedUI != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf((int) r56));
            Collections.reverse(arrayList2);
            ie0.a.d(finderLiveLongFeedUI, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showEndTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderLiveLongFeedUI.setVisibility(((Integer) arrayList2.get(r56)).intValue());
            ie0.a.f(finderLiveLongFeedUI, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showEndTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        W(r56, s12Var);
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).df(getFinderLiveLongFeedTip(), true, i16, s12Var);
        if ((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == 0 || vh1Var2.getInteger(r56) != 1) ? r56 : true) {
            if (!V(getThumbImg(), v3Var.a(), 1)) {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "loadImage ban");
                bv4.m mVarC = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                d5.k6((d5) mVarC, v3Var.b(), getThumbImg(), v3Var.a(), null, 8, null);
                a0(getThumbImg(), v3Var.a(), 1);
            }
            TextView bansTv = getBansTv();
            if (bansTv != null) {
                if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                    string = "";
                }
                bansTv.setText(string);
            }
            TextView bansTv2 = getBansTv();
            if (bansTv2 != 0) {
                bansTv2.setVisibility(r56);
            }
        } else {
            if (!V(getThumbImg(), v3Var.a(), r56)) {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "loadImage not ban");
                bv4.m mVarC2 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                d5.Z8((d5) mVarC2, v3Var.b(), getThumbImg(), v3Var.a(), null, 8, null);
                a0(getThumbImg(), v3Var.a(), r56);
            }
            TextView bansTv3 = getBansTv();
            if (bansTv3 != null) {
                bansTv3.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.v0, kz3.f1, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(c75.s0 r20, pz3.a r21, int r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.a0.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c0(jp1 jp1Var, s12 s12Var, v3 v3Var, int i16, a21 a21Var) throws Resources.NotFoundException, IOException {
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        SnsMethodCalculate.markStartTimeMs("showLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        x("MicroMsg.Improve.FinderLiveTimelineItem", "showLiveTag flag:" + i16);
        if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Je(jp1Var, "timelineimprove") && i16 == 4) {
            View finderLivingUI = getFinderLivingUI();
            if (finderLivingUI != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(finderLivingUI, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderLivingUI.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(finderLivingUI, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View finderLiveLongFeedUI = getFinderLiveLongFeedUI();
            if (finderLiveLongFeedUI != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(finderLiveLongFeedUI, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderLiveLongFeedUI.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(finderLiveLongFeedUI, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).df(getFinderLiveLongFeedTip(), false, i16, s12Var);
            ((w6) ((f5) bv4.n0.c(f5.class))).Ka(a21Var != null ? (jp1) a21Var.getCustom(1) : null, 37);
        } else {
            View finderLivingUI2 = getFinderLivingUI();
            if (finderLivingUI2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(finderLivingUI2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderLivingUI2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(finderLivingUI2, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View finderLiveLongFeedUI2 = getFinderLiveLongFeedUI();
            if (finderLiveLongFeedUI2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(finderLiveLongFeedUI2, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderLiveLongFeedUI2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(finderLiveLongFeedUI2, "com/tencent/mm/plugin/sns/ui/improve/item/FinderLiveImproveTimelineItem", "showLiveTag", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;Lcom/tencent/mm/protocal/protobuf/FinderLiveShareObject;Lcom/tencent/mm/plugin/sns/ui/improve/item/UrlAndToken;ILcom/tencent/mm/protocal/protobuf/FinderGetLiveInfoResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).gf(getFinderLivingUITip(), false, i16, s12Var);
        }
        if (s12Var != null) {
            W(true, s12Var);
        }
        if ((jp1Var == null || (vh1Var2 = (vh1) jp1Var.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true) {
            if (!V(getThumbImg(), v3Var.a(), 1)) {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "loadImage ban");
                bv4.m mVarC = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                d5.k6((d5) mVarC, v3Var.b(), getThumbImg(), v3Var.a(), null, 8, null);
                a0(getThumbImg(), v3Var.a(), 1);
            }
            TextView bansTv = getBansTv();
            if (bansTv != null) {
                if (jp1Var == null || (vh1Var = (vh1) jp1Var.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                    string = "";
                }
                bansTv.setText(string);
            }
            TextView bansTv2 = getBansTv();
            if (bansTv2 != null) {
                bansTv2.setVisibility(0);
            }
        } else {
            if (!V(getThumbImg(), v3Var.a(), 0)) {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "loadImage not ban");
                bv4.m mVarC2 = bv4.n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                d5.Z8((d5) mVarC2, v3Var.b(), getThumbImg(), v3Var.a(), null, 8, null);
                a0(getThumbImg(), v3Var.a(), 0);
            }
            TextView bansTv3 = getBansTv();
            if (bansTv3 != null) {
                bansTv3.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("showLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            x("MicroMsg.Improve.FinderLiveTimelineItem", "play: is in teen mode, position=" + i16);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        this.F1 = i16;
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            w("MicroMsg.Improve.FinderLiveTimelineItem", "play: sns info is null, position=" + i16);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        r50 r50Var = pVarK.m1().ContentObj;
        s12 s12Var = r50Var != null ? r50Var.f408758s : null;
        if (s12Var == null) {
            w("MicroMsg.Improve.FinderLiveTimelineItem", "play: finderLiveShareObject is null, position=" + i16);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        this.G1 = true;
        jp1 jp1VarMc = (jp1) s12Var.getCustom(24);
        if (jp1VarMc == null) {
            jp1VarMc = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).mc(ah0.v.Y(s12Var.getString(0)));
            if (jp1VarMc == null) {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "play: live info is null, liveId=" + s12Var.getString(0) + ", position=" + i16);
                SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                return;
            }
        }
        jp1 jp1Var = jp1VarMc;
        if (jp1Var.getInteger(2) != 1) {
            this.G1 = false;
            x("MicroMsg.Improve.FinderLiveTimelineItem", "play: live is end, position=" + i16);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        long j16 = jp1Var.getLong(0);
        xb5.d dVar = xb5.d.f422270e;
        Integer numXd = ((v4) x0Var).xd(j16, 2);
        if (numXd == null || (numXd.intValue() & 1) == 0) {
            if (numXd != null) {
                this.G1 = false;
                stop();
                x("MicroMsg.Improve.FinderLiveTimelineItem", "play: server ban auto play, auto_play_control_flag=" + numXd + ", position=" + i16);
            } else {
                x("MicroMsg.Improve.FinderLiveTimelineItem", "play: flag is null wait cgi back, position=" + i16);
            }
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        if (this.D1 == null) {
            y00.l0 l0Var = (y00.l0) bv4.n0.c(y00.l0.class);
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            y00.i0 i0VarDa = ((v00.q) l0Var).da((AppCompatActivity) context);
            this.D1 = i0VarDa;
            ((fg2.i0) i0VarDa).f(y00.a.f428571f, 15);
        }
        if (!this.E1) {
            this.E1 = true;
            y00.i0 i0Var = this.D1;
            if (i0Var != null) {
                ((fg2.i0) i0Var).e(null);
            }
        }
        FinderObject finderObject = new FinderObject();
        finderObject.setId(ah0.v.Y(s12Var.getString(2)));
        finderObject.setUsername(s12Var.getString(1));
        finderObject.setNickname(s12Var.getString(3));
        finderObject.setObjectNonceId(s12Var.getString(12));
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.setMediaType(9);
        LinkedList<FinderMedia> media = finderObjectDesc.getMedia();
        FinderMedia finderMedia = new FinderMedia();
        finderMedia.setMediaType(9);
        finderMedia.setThumbUrl(X(s12Var, ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).qc(jp1Var.getLong(0))).b());
        media.add(finderMedia);
        finderObject.setObjectDesc(finderObjectDesc);
        finderObject.setLiveInfo(jp1Var);
        View finderLivePlayerContainer = getFinderLivePlayerContainer();
        if (finderLivePlayerContainer != null) {
            y00.i0 i0Var2 = this.D1;
            boolean zC = i0Var2 != null ? ((fg2.i0) i0Var2).C("MicroMsg.Improve.FinderLiveTimelineItem", jp1Var.getLong(0)) : false;
            x("MicroMsg.Improve.FinderLiveTimelineItem", "play: start play live, isPlaying=" + zC + ", liveId=" + jp1Var.getLong(0) + ", position=" + i16 + ", feedId=" + s12Var.getString(2));
            if (zC) {
                SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                return;
            }
            n04.e0.d().k();
            n04.g.a().e(this);
            y00.i0 i0Var3 = this.D1;
            if (i0Var3 != null) {
                ((fg2.i0) i0Var3).F(finderObject, finderLivePlayerContainer, new v(this, jp1Var, i16, s12Var, finderObject), new x(this, jp1Var, i16, s12Var), null, true);
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    public final void d0() {
        SnsMethodCalculate.markStartTimeMs("stopAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        this.G1 = false;
        y00.i0 i0Var = this.D1;
        if (i0Var != null) {
            y yVar = new y(this);
            fg2.i0 i0Var2 = (fg2.i0) i0Var;
            i0Var2.m();
            i0Var2.K(yVar);
        }
        SnsMethodCalculate.markEndTimeMs("stopAutoPlay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        x("MicroMsg.Improve.FinderLiveTimelineItem", "onUIPause: ");
        d0();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    public final boolean e0(s12 s12Var, a21 a21Var) throws Resources.NotFoundException, IOException {
        boolean zSa;
        ay1 ay1Var;
        SnsMethodCalculate.markStartTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        v3 v3VarX = X(s12Var, a21Var);
        jp1 jp1Var = (jp1) s12Var.getCustom(24);
        SnsMethodCalculate.markStartTimeMs("isChargeLive", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        boolean zAe = jp1Var != null ? ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(jp1Var) : s12Var.getInteger(22) == 2;
        SnsMethodCalculate.markEndTimeMs("isChargeLive", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        boolean zY = Y(s12Var, (jp1) s12Var.getCustom(24));
        jp1 jp1Var2 = (jp1) s12Var.getCustom(24);
        SnsMethodCalculate.markStartTimeMs("replayAuditing", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (jp1Var2 != null) {
            zSa = ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).sa(jp1Var2);
        } else {
            zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
            long jY = ah0.v.Y(s12Var.getString(0));
            y4 y4Var = (y4) i0Var;
            y4Var.getClass();
            zSa = y4Var.sa(((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).mc(jY));
        }
        SnsMethodCalculate.markEndTimeMs("replayAuditing", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        StringBuilder sb6 = new StringBuilder("updateLiveTag, isChargeLive:");
        sb6.append(zAe);
        sb6.append(" isLiveReplay:");
        sb6.append(zY);
        sb6.append(" replayAuditing:");
        sb6.append(zSa);
        sb6.append(" getCoverUrl:");
        sb6.append(v3VarX);
        sb6.append(", finderShareObject.liveStatus=");
        sb6.append(s12Var.getInteger(13));
        sb6.append(", chargeFlat=");
        jp1 jp1Var3 = (jp1) s12Var.getCustom(24);
        sb6.append((jp1Var3 == null || (ay1Var = (ay1) jp1Var3.getCustom(28)) == null) ? null : Integer.valueOf(ay1Var.getInteger(0)));
        sb6.append(", flag=");
        jp1 jp1Var4 = (jp1) s12Var.getCustom(24);
        sb6.append(jp1Var4 != null ? Integer.valueOf(jp1Var4.getInteger(37)) : null);
        x("MicroMsg.Improve.FinderLiveTimelineItem", sb6.toString());
        if (zAe) {
            c0((jp1) s12Var.getCustom(24), s12Var, v3VarX, 2, a21Var);
            SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return true;
        }
        if (zY) {
            c0((jp1) s12Var.getCustom(24), s12Var, v3VarX, 4, a21Var);
            SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return true;
        }
        if (zSa) {
            b0((jp1) s12Var.getCustom(24), v3VarX, 3, s12Var);
            SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return true;
        }
        if (s12Var.getInteger(13) == 1) {
            c0((jp1) s12Var.getCustom(24), s12Var, v3VarX, 0, a21Var);
            SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return true;
        }
        b0((jp1) s12Var.getCustom(24), v3VarX, 0, s12Var);
        SnsMethodCalculate.markEndTimeMs("updateLiveTag", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return true;
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        View finderLivePlayerContainer = getFinderLivePlayerContainer();
        if (finderLivePlayerContainer == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return null;
        }
        int[] iArr = new int[2];
        finderLivePlayerContainer.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, finderLivePlayerContainer.getMeasuredWidth() + i16, finderLivePlayerContainer.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return rect;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return 20;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        this.f284897q1 = ad.b(getContext()).inflate(R.layout.crn, (ViewGroup) this, false);
        Pair pairI = tv0.y.i(getContext());
        Object first = pairI.first;
        kotlin.jvm.internal.o.f(first, "first");
        int iIntValue = ((Number) first).intValue();
        Object second = pairI.second;
        kotlin.jvm.internal.o.f(second, "second");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iIntValue, ((Number) second).intValue());
        View view = this.f284897q1;
        kotlin.jvm.internal.o.d(view);
        oh5.l lVar = new oh5.l(view, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        return "FinderImproveLiveTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        super.o();
        pz3.a data = getData();
        nz3.p pVarK = data != null ? data.k() : null;
        if (pVarK == null) {
            Z();
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
            return;
        }
        r50 r50Var = pVarK.m1().ContentObj;
        s12 s12Var = r50Var != null ? r50Var.f408758s : null;
        if (s12Var == null) {
            Z();
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        } else {
            if (!V(getThumbImg(), X(s12Var, null).a(), 0)) {
                Z();
            }
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        }
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        x("MicroMsg.Improve.FinderLiveTimelineItem", "pause: ");
        d0();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        x("MicroMsg.Improve.FinderLiveTimelineItem", "stop: ");
        d0();
        y00.i0 i0Var = this.D1;
        if (i0Var != null) {
            ((fg2.i0) i0Var).o();
        }
        this.E1 = false;
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
    }
}
