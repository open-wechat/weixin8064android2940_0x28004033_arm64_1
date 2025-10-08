package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.SnsInputScrollEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI;
import com.tencent.mm.plugin.sns.ui.widget.SnsEditTipsWidget;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.mv5;
import wq4.q84;

/* loaded from: classes4.dex */
public class SnsCommentFooter extends InputPanelLinearLayout implements pm4.b {
    public static String A1;
    public int A;
    public int B;
    public String C;
    public SnsInfo D;
    public gx3.u0 E;
    public boolean F;
    public WeImageButton G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public View f157338J;
    public View K;
    public View L;
    public ImageView M;
    public View N;
    public ImageView P;
    public View Q;
    public ny3.a R;
    public final py3.d S;
    public boolean T;
    public Map U;
    public View V;
    public boolean W;

    /* renamed from: f */
    public final MMActivity f157339f;

    /* renamed from: g */
    public ImageButton f157340g;

    /* renamed from: h */
    public d55.g f157341h;

    /* renamed from: i */
    public View f157342i;

    /* renamed from: l1 */
    public boolean f157343l1;

    /* renamed from: m */
    public ImageView f157344m;

    /* renamed from: n */
    public ImageView f157345n;

    /* renamed from: o */
    public Button f157346o;

    /* renamed from: p */
    public Button f157347p;

    /* renamed from: p0 */
    public boolean f157348p0;

    /* renamed from: p1 */
    public com.tencent.mm.sdk.platformtools.r4 f157349p1;

    /* renamed from: q */
    public ChatFooterPanel f157350q;

    /* renamed from: q1 */
    public String f157351q1;

    /* renamed from: r */
    public LinearLayout f157352r;

    /* renamed from: r1 */
    public boolean f157353r1;

    /* renamed from: s */
    public SnsEditTipsWidget f157354s;

    /* renamed from: s1 */
    public String f157355s1;

    /* renamed from: t */
    public View f157356t;

    /* renamed from: t1 */
    public List f157357t1;

    /* renamed from: u */
    public mv5 f157358u;

    /* renamed from: u1 */
    public boolean f157359u1;

    /* renamed from: v */
    public int f157360v;

    /* renamed from: v1 */
    public boolean f157361v1;

    /* renamed from: w */
    public int f157362w;

    /* renamed from: w1 */
    public final TextWatcher f157363w1;

    /* renamed from: x */
    public int f157364x;

    /* renamed from: x0 */
    public boolean f157365x0;

    /* renamed from: x1 */
    public xf f157366x1;

    /* renamed from: y */
    public int f157367y;

    /* renamed from: y0 */
    public final InputMethodManager f157368y0;

    /* renamed from: y1 */
    public zf f157369y1;

    /* renamed from: z */
    public int f157370z;

    /* renamed from: z1 */
    public hy f157371z1;

    static {
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        A1 = es2.n.k(79);
    }

    public SnsCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157358u = null;
        this.f157360v = 0;
        this.f157362w = 0;
        this.f157364x = -1;
        this.f157367y = -1;
        this.f157370z = 0;
        this.A = 0;
        this.B = 0;
        com.tencent.mm.sdk.platformtools.d2.j(getContext());
        this.F = false;
        this.H = false;
        this.I = false;
        this.R = new ny3.a();
        this.S = new py3.d();
        this.T = false;
        this.U = new HashMap();
        this.W = false;
        this.f157348p0 = true;
        this.f157365x0 = false;
        this.f157343l1 = false;
        this.f157351q1 = "";
        this.f157355s1 = "";
        this.f157359u1 = false;
        this.f157361v1 = true;
        this.f157363w1 = new rf(this);
        this.f157339f = (MMActivity) context;
        this.E = gx3.u0.f256913j.b();
        this.f157368y0 = (InputMethodManager) context.getSystemService("input_method");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void E(android.content.Context r19, java.lang.Object r20, boolean r21, java.lang.String r22, int r23, java.lang.String r24, long r25) {
        /*
            r0 = r19
            r1 = r20
            java.lang.String r2 = "reportInputMenu"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsCommentFooter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            boolean r4 = r1 instanceof com.tencent.mm.plugin.sns.storage.SnsInfo
            if (r4 != 0) goto L14
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        L14:
            com.tencent.mm.plugin.sns.storage.SnsInfo r1 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r1
            r4 = 3
            r5 = 2
            if (r21 == 0) goto L1c
            r8 = r4
            goto L1d
        L1c:
            r8 = r5
        L1d:
            boolean r6 = r0 instanceof com.tencent.mm.plugin.sns.ui.SnsTimeLineUI
            r7 = 1
            if (r6 == 0) goto L24
        L22:
            r9 = r7
            goto L2f
        L24:
            boolean r6 = r0 instanceof com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI
            if (r6 == 0) goto L2a
            r9 = r4
            goto L2f
        L2a:
            boolean r0 = r0 instanceof com.tencent.mm.plugin.sns.ui.SnsCommentUI
            if (r0 == 0) goto L22
            r9 = r5
        L2f:
            java.lang.String r10 = r1.field_userName
            long r11 = r1.field_snsId
            java.lang.String r11 = pw3.x0.t0(r11)
            boolean r0 = r1.isAd()
            if (r0 == 0) goto L3f
            r12 = r5
            goto L48
        L3f:
            boolean r0 = r1.isWxWork()
            if (r0 == 0) goto L47
            r12 = r4
            goto L48
        L47:
            r12 = r7
        L48:
            java.lang.Class<tb0.t0> r0 = tb0.t0.class
            bv4.m r0 = bv4.n0.c(r0)
            tb0.t0 r0 = (tb0.t0) r0
            r7 = 0
            java.lang.String r13 = java.lang.String.valueOf(r22)
            java.lang.String r14 = com.tencent.mm.plugin.sns.ui.SnsCommentFooter.A1
            r6 = r0
            sb0.y1 r6 = (sb0.y1) r6
            r15 = r23
            r16 = r24
            r17 = r25
            r6.aa(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.E(android.content.Context, java.lang.Object, boolean, java.lang.String, int, java.lang.String, long):void");
    }

    public static /* synthetic */ oh5.f0 b(SnsCommentFooter snsCommentFooter, String str, String str2) {
        snsCommentFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$getEmoticonThumbImageTask$7", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        String currentEmojiMd5 = snsCommentFooter.getCurrentEmojiMd5();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "emoticon load success md5: %s currentMd5: %s", str, currentEmojiMd5);
        if (currentEmojiMd5.equals(str)) {
            ImageView imageView = snsCommentFooter.P;
            py3.d dVar = snsCommentFooter.S;
            dVar.b(imageView, str2);
            snsCommentFooter.R.h(dVar.a(str2));
        }
        SnsMethodCalculate.markEndTimeMs("lambda$getEmoticonThumbImageTask$7", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return null;
    }

    public static /* synthetic */ oh5.f0 c(SnsCommentFooter snsCommentFooter, String str) {
        snsCommentFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$getEmoticonThumbImageTask$8", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "emoticon load failed md5: %s currentMd5: %s", str, snsCommentFooter.getCurrentEmojiMd5());
        SnsMethodCalculate.markEndTimeMs("lambda$getEmoticonThumbImageTask$8", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return null;
    }

    public static /* synthetic */ void d(SnsCommentFooter snsCommentFooter, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        snsCommentFooter.k(z16);
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public static /* synthetic */ MMActivity e(SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        MMActivity mMActivity = snsCommentFooter.f157339f;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return mMActivity;
    }

    public static boolean f(SnsCommentFooter snsCommentFooter) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        snsCommentFooter.getClass();
        SnsMethodCalculate.markStartTimeMs("isInReply", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        mv5 mv5Var = snsCommentFooter.f157358u;
        if (mv5Var == null || com.tencent.mm.sdk.platformtools.x8.K0(mv5Var.f405204d)) {
            SnsMethodCalculate.markEndTimeMs("isInReply", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            z16 = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("isInReply", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return z16;
    }

    public static /* synthetic */ ny3.a g(SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        ny3.a aVar = snsCommentFooter.R;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return aVar;
    }

    private String getCurrentEmojiMd5() {
        SnsMethodCalculate.markStartTimeMs("getCurrentEmojiMd5", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.R.a() != 1 || this.R.b() == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentEmojiMd5", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return "";
        }
        String md52 = this.R.b().getMd5();
        SnsMethodCalculate.markEndTimeMs("getCurrentEmojiMd5", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return md52;
    }

    private long getImeSupportFileAbility() {
        SnsMethodCalculate.markStartTimeMs("getImeSupportFileAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("getImeSupportFileAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return 7L;
    }

    private long getImeSupportIdentityAbility() {
        SnsMethodCalculate.markStartTimeMs("getImeSupportIdentityAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("getImeSupportIdentityAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return 7L;
    }

    private int getSmilePanelHeight() {
        SnsMethodCalculate.markStartTimeMs("getSmilePanelHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int iMax = (this.H && this.W) ? Math.max(vj.y9.a(getContext()), this.f157370z) : this.f157370z;
        SnsMethodCalculate.markEndTimeMs("getSmilePanelHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return iMax;
    }

    private String getSmileyInitTab() {
        SnsMethodCalculate.markStartTimeMs("getSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f157349p1;
        if (r4Var != null) {
            String strT = r4Var.t("smiley_panel_tab", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "getSmileyInitTab >> cacheTab: %s", strT);
            if (!TextUtils.isEmpty(strT)) {
                SnsMethodCalculate.markEndTimeMs("getSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                return strT;
            }
        }
        Iterator it = bq.t.g().a().iterator();
        while (it.hasNext()) {
            if (!ru1.m.l((EmojiInfo) it.next())) {
                SnsMethodCalculate.markEndTimeMs("getSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                return "custom";
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return "smiley";
    }

    private long getWxKeyboardAbility() {
        SnsMethodCalculate.markStartTimeMs("getWxKeyboardAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("getWxKeyboardAbility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return 33L;
    }

    public static /* synthetic */ d55.g h(SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        d55.g gVar = snsCommentFooter.f157341h;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return gVar;
    }

    public static /* synthetic */ String i(SnsCommentFooter snsCommentFooter) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        String str = snsCommentFooter.C;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j(com.tencent.mm.plugin.sns.ui.SnsCommentFooter r10) {
        /*
            java.lang.String r0 = "access$900"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentFooter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r10.getClass()
            java.lang.String r2 = "checkBtnEnable"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            d55.g r3 = r10.f157341h
            android.text.Editable r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.trim()
            int r3 = r3.length()
            r4 = 1
            r5 = 0
            if (r3 <= 0) goto L27
            r3 = r4
            goto L28
        L27:
            r3 = r5
        L28:
            ny3.a r6 = r10.R
            r6.getClass()
            java.lang.String r7 = "isImageComment"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            int r6 = r6.f315497e
            r9 = 2
            if (r6 != r9) goto L3c
            r6 = r4
            goto L3d
        L3c:
            r6 = r5
        L3d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            if (r6 != 0) goto L5b
            ny3.a r10 = r10.R
            r10.getClass()
            java.lang.String r6 = "isEmoticonComment"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r8)
            int r10 = r10.f315497e
            if (r10 != r4) goto L52
            r10 = r4
            goto L53
        L52:
            r10 = r5
        L53:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r8)
            if (r10 == 0) goto L59
            goto L5b
        L59:
            r10 = r5
            goto L5c
        L5b:
            r10 = r4
        L5c:
            if (r3 != 0) goto L62
            if (r10 == 0) goto L61
            goto L62
        L61:
            r4 = r5
        L62:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.j(com.tencent.mm.plugin.sns.ui.SnsCommentFooter):boolean");
    }

    public void A() {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("refreshAtBtnColor", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "refreshAtBtnColor", null);
        SnsInfo snsInfo = this.D;
        if (snsInfo != null && snsInfo.isFireworkCheerAd() && (this.f157344m instanceof WeImageView) && (bool = (Boolean) iv3.e4.f272785d.c(bv3.d0.c(this.D))) != null && bool.booleanValue()) {
            ((WeImageView) this.f157344m).setIconColor(iv3.d4.V.b(this.D));
            ((WeImageView) this.f157344m).setEnableColorFilter(true);
        } else {
            ((WeImageView) this.f157344m).setEnableColorFilter(false);
        }
        SnsMethodCalculate.markEndTimeMs("refreshAtBtnColor", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void B() {
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("refreshBottomPanelHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int smilePanelHeight = getSmilePanelHeight();
        if (smilePanelHeight <= 0) {
            smilePanelHeight = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "refreshBottomPanelHeight: %s", Integer.valueOf(smilePanelHeight));
        ChatFooterPanel chatFooterPanel = this.f157350q;
        if (chatFooterPanel != null && (layoutParams = chatFooterPanel.getLayoutParams()) != null) {
            this.A = smilePanelHeight;
            layoutParams.height = smilePanelHeight;
            this.f157350q.setLayoutParams(layoutParams);
            SnsMethodCalculate.markStartTimeMs("changeRootDy", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            int i16 = this.A;
            int i17 = i16 - this.f157370z;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "changeRootDy >> smileyPanelHeight: %d mKeyboardHeight: %d", Integer.valueOf(i16), Integer.valueOf(this.f157370z));
            if (i17 > 0) {
                this.B = i17;
                Q(false);
            } else {
                F(false);
                this.B = 0;
            }
            SnsMethodCalculate.markEndTimeMs("changeRootDy", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        SnsMethodCalculate.markEndTimeMs("refreshBottomPanelHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void C() {
        SnsMethodCalculate.markStartTimeMs("refreshPostContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "refreshPostContentView currentContentType: %d", Integer.valueOf(this.R.a()));
        int iA = this.R.a();
        if (iA != 0) {
            py3.d dVar = this.S;
            if (iA == 1) {
                View view = this.f157338J;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.N;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.L;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsMethodCalculate.markStartTimeMs("loadEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                IEmojiInfo iEmojiInfoB = this.R.b();
                if (iEmojiInfoB != null) {
                    String strAa = ((com.tencent.mm.feature.emoji.b4) ((com.tencent.mm.feature.emoji.api.s6) bv4.n0.c(com.tencent.mm.feature.emoji.api.s6.class))).aa(iEmojiInfoB);
                    if (com.tencent.mm.vfs.w6.k(strAa)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "load emoji is exist: %s", iEmojiInfoB.getMd5());
                        dVar.b(this.P, strAa);
                        this.R.h(dVar.a(strAa));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "load emoji is no exist to loadMd5: %s", iEmojiInfoB.getMd5());
                        SnsMethodCalculate.markStartTimeMs("getEmoticonThumbImageTask", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        com.tencent.mm.feature.emoji.api.a aVar = new com.tencent.mm.feature.emoji.api.a();
                        String md52 = iEmojiInfoB.getMd5();
                        kotlin.jvm.internal.o.g(md52, "<set-?>");
                        aVar.f62239a = md52;
                        aVar.f62240b = iEmojiInfoB;
                        aVar.f62241c = new di5.p() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$f
                            @Override // di5.p
                            public final Object invoke(Object obj, Object obj2) {
                                SnsCommentFooter.b(this.f157377d, (String) obj, (String) obj2);
                                return null;
                            }
                        };
                        aVar.f62242d = new di5.l() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$g
                            @Override // di5.l
                            public final Object invoke(Object obj) {
                                SnsCommentFooter.c(this.f157378d, (String) obj);
                                return null;
                            }
                        };
                        SnsMethodCalculate.markEndTimeMs("getEmoticonThumbImageTask", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        com.tencent.mm.feature.emoji.b4 b4Var = (com.tencent.mm.feature.emoji.b4) ((com.tencent.mm.feature.emoji.api.s6) bv4.n0.c(com.tencent.mm.feature.emoji.api.s6.class));
                        b4Var.getClass();
                        qq.j jVar = b4Var.f62380d;
                        jVar.getClass();
                        ah0.v.V(new qq.h(jVar, aVar));
                    }
                }
                SnsMethodCalculate.markEndTimeMs("loadEmoji", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                this.M.setImageDrawable(null);
            } else if (iA == 2) {
                View view4 = this.f157338J;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = this.N;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.L;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                dVar.b(this.M, this.R.c());
            }
        } else {
            View view7 = this.f157338J;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "refreshPostContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.P.setImageDrawable(null);
            this.M.setImageDrawable(null);
        }
        SnsMethodCalculate.markEndTimeMs("refreshPostContentView", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    @Override // com.tencent.mm.ui.widget.InputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onInputPanelChange", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markStartTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        boolean z17 = this.F;
        SnsMethodCalculate.markEndTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (z17) {
            SnsMethodCalculate.markEndTimeMs("onInputPanelChange", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        super.C2(z16, i16);
        T(z16, i16);
        SnsMethodCalculate.markEndTimeMs("onInputPanelChange", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void D(int i16) {
        SnsMethodCalculate.markStartTimeMs("replaceCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157360v = i16;
        SnsMethodCalculate.markEndTimeMs("replaceCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void F(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("resetTransY", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.f157348p0) {
            int translationY = (int) getTranslationY();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "resetTransY >> transY: %d, currentTransY: %d", Integer.valueOf(this.B), Integer.valueOf(translationY));
            if (this.B != 0 && translationY != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "resetTransY >> needAni: %b", Boolean.valueOf(z16));
                if (z16) {
                    animate().translationY(0.0f).setDuration(200L).start();
                    if (this.V != null) {
                        SnsInputScrollEvent snsInputScrollEvent = new SnsInputScrollEvent();
                        View view = this.V;
                        dl.yv yvVar = snsInputScrollEvent.f52158g;
                        yvVar.f214683a = view;
                        yvVar.f214684b = this;
                        snsInputScrollEvent.e();
                    }
                } else {
                    setTranslationY(0.0f);
                }
            }
        } else if (this.B != 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i16 = marginLayoutParams.bottomMargin;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "transToDy >> transY: %d, bottomMargin: %d", Integer.valueOf(this.B), Integer.valueOf(i16));
            if (i16 != 0) {
                marginLayoutParams.bottomMargin = 0;
                setLayoutParams(marginLayoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetTransY", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void G(int i16, Intent intent) throws Resources.NotFoundException {
        ArrayList<String> stringArrayListExtra;
        SnsMethodCalculate.markStartTimeMs("selectImageActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "selectImageActivityResult >> resultCode: %d", Integer.valueOf(i16));
        if (i16 == -1 && (stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List")) != null && !stringArrayListExtra.isEmpty()) {
            z(stringArrayListExtra.get(0));
        }
        SnsMethodCalculate.markEndTimeMs("selectImageActivityResult", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("sendETListen", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        d55.g gVar = this.f157341h;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentFooter", "send edittext is null", null);
            SnsMethodCalculate.markEndTimeMs("sendETListen", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        } else {
            TextWatcher textWatcher = this.f157363w1;
            gVar.removeTextChangedListener(textWatcher);
            this.f157341h.addTextChangedListener(textWatcher);
            SnsMethodCalculate.markEndTimeMs("sendETListen", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
    }

    public void I() {
        SnsMethodCalculate.markStartTimeMs("setDefaultEmojiPanelConfig", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157350q.setShowSearch(false);
        this.f157350q.c();
        this.f157350q.p(false, false);
        this.f157350q.o(false, false);
        this.f157350q.setShowStore(false);
        this.f157350q.setCallback(null);
        this.f157351q1 = "";
        SnsMethodCalculate.markEndTimeMs("setDefaultEmojiPanelConfig", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(java.util.List r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "setText"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentFooter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r6.f157355s1 = r8
            r6.f157357t1 = r7
            d55.g r2 = r6.f157341h
            if (r2 == 0) goto L88
            ny3.a r2 = new ny3.a
            r2.<init>()
            r6.R = r2
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            java.lang.String r3 = ""
            if (r2 != 0) goto L48
            java.util.Iterator r2 = r7.iterator()
        L23:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r2.next()
            com.tencent.mm.plugin.sns.ui.t1 r4 = (com.tencent.mm.plugin.sns.ui.t1) r4
            java.lang.String r5 = r4.f160631a
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L23
            r7.remove(r4)
            ny3.a r8 = r4.f160632b
            java.lang.String r8 = r8.d()
            if (r8 != 0) goto L43
            r8 = r3
        L43:
            ny3.a r2 = r4.f160632b
            r6.R = r2
            goto L49
        L48:
            r8 = r3
        L49:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r2 != 0) goto L5a
            d55.g r2 = r6.f157341h
            r2.setText(r3)
            d55.g r2 = r6.f157341h
            r2.m(r8)
            goto L5f
        L5a:
            d55.g r8 = r6.f157341h
            r8.setText(r3)
        L5f:
            r6.C()
            ny3.a r8 = r6.R
            boolean r8 = r8.f()
            if (r8 == 0) goto L77
            android.widget.Button r8 = r6.f157347p
            r2 = 0
            r8.setVisibility(r2)
            android.widget.Button r8 = r6.f157346o
            r2 = 8
            r8.setVisibility(r2)
        L77:
            boolean r8 = r6.f157359u1
            if (r8 != 0) goto L85
            d55.g r8 = r6.f157341h
            com.tencent.mm.plugin.sns.ui.sf r2 = new com.tencent.mm.plugin.sns.ui.sf
            r2.<init>(r6, r7)
            r8.addTextChangedListener(r2)
        L85:
            r7 = 1
            r6.f157359u1 = r7
        L88:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.J(java.util.List, java.lang.String):void");
    }

    public void K(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showAtBtn", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.f157344m != null) {
            if (z16) {
                View view = this.f157342i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f157344m.setVisibility(0);
                A();
                if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsAdAtFriendRedDot", 0) == 1 && rg0.j1.u().d().o(com.tencent.mm.storage.y2.NEW_BANDAGE_SNS_AD_COMMENT_AT_RED_DOT_BOOLEAN_SYNC, true)) {
                    this.f157345n.setVisibility(0);
                } else {
                    this.f157345n.setVisibility(8);
                }
            } else {
                View view2 = this.f157342i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "showAtBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f157344m.setVisibility(8);
                this.f157345n.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("showAtBtn", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void L() {
        SnsMethodCalculate.markStartTimeMs("showInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "showInput: ", null);
        ((InputMethodManager) this.f157339f.getSystemService("input_method")).showSoftInput(this.f157341h.view(), 0);
        SnsMethodCalculate.markEndTimeMs("showInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M() {
        /*
            r9 = this;
            java.lang.String r0 = "showSmileyPanel"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsCommentFooter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r2 = r9.f157350q
            r2.i()
            android.content.Context r2 = r9.getContext()
            boolean r2 = com.tencent.mm.sdk.platformtools.d2.j(r2)
            r3 = 1
            java.lang.String r4 = "MicroMsg.SnsCommentFooter"
            if (r2 == 0) goto L5f
            java.lang.String r2 = "isShowKeyboard"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            android.content.Context r5 = r9.getContext()
            int r5 = com.tencent.mm.ui.oj.j(r5)
            int r6 = r9.f157367y
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = r9.f157364x
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7, r8}
            java.lang.String r7 = "is show key board %d, %d, %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r6)
            int r6 = r9.f157367y
            if (r6 <= 0) goto L4c
            int r7 = r9.f157364x
            int r7 = r7 - r5
            if (r6 >= r7) goto L4c
            r5 = r3
            goto L4d
        L4c:
            r5 = 0
        L4d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r5 == 0) goto L5f
            y45.w r2 = r9.getInputPanelHelper()
            com.tencent.mm.plugin.sns.ui.pf r3 = new com.tencent.mm.plugin.sns.ui.pf
            r3.<init>(r9)
            r2.e(r3)
            goto L6f
        L5f:
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            r9.m(r3)
            com.tencent.mm.plugin.sns.ui.zf r2 = r9.f157369y1
            if (r2 == 0) goto L6f
            com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$33 r2 = (com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI.AnonymousClass33) r2
            r2.a()
        L6f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.M():void");
    }

    public void N(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.f157350q == null) {
            SnsMethodCalculate.markEndTimeMs("showState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        this.f157353r1 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "showState " + z16, null);
        if (z16) {
            if (this.f157362w == 0) {
                this.f157341h.j();
                L();
                m(false);
            } else {
                this.f157341h.j();
                q();
                M();
            }
            SnsMethodCalculate.markEndTimeMs("showState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        n(false, false);
        this.f157341h.clearFocus();
        l();
        this.f157340g.setImageResource(R.raw.icons_outlined_emoji);
        q();
        requestLayout();
        O();
        SnsMethodCalculate.markEndTimeMs("showState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void O() {
        SnsMethodCalculate.markStartTimeMs("smileyPanelPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        ChatFooterPanel chatFooterPanel = this.f157350q;
        if (chatFooterPanel == null) {
            SnsMethodCalculate.markEndTimeMs("smileyPanelPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        if (this.f157343l1) {
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().a();
            SnsMethodCalculate.markStartTimeMs("setSmileyInitTabToCache", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            if (this.f157349p1 != null && !this.f157351q1.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "setSmileyInitTabToCache >> currentTab: %s", this.f157351q1);
                this.f157349p1.A("smiley_panel_tab", this.f157351q1);
            }
            SnsMethodCalculate.markEndTimeMs("setSmileyInitTabToCache", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        } else {
            chatFooterPanel.h();
        }
        SnsMethodCalculate.markEndTimeMs("smileyPanelPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void P() {
        SnsMethodCalculate.markStartTimeMs("switchToEditState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "switchToEditState currentState: %d", Integer.valueOf(this.f157362w));
        Q(true);
        if (!t()) {
            s();
        }
        this.f157341h.j();
        L();
        setToSendTextColor(true);
        this.f157340g.setImageResource(R.raw.icons_outlined_emoji);
        this.f157340g.setContentDescription(getContext().getString(R.string.axk));
        if (!t()) {
            this.f157362w = 0;
        }
        SnsMethodCalculate.markEndTimeMs("switchToEditState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void Q(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("transToDy", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.f157348p0) {
            int translationY = (int) getTranslationY();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "transToDy >> transY: %d, currentTransY: %d isTransing: %b", Integer.valueOf(this.B), Integer.valueOf(translationY), Boolean.valueOf(this.f157365x0));
            int i16 = this.B;
            if (i16 != 0 && ((translationY == 0 || translationY != i16) && !this.f157365x0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "transToDy >> needAni: %b", Boolean.valueOf(z16));
                if (z16) {
                    this.f157365x0 = true;
                    animate().translationY(this.B).setDuration(200L).setListener(new Cif(this)).start();
                    if (this.V != null) {
                        SnsInputScrollEvent snsInputScrollEvent = new SnsInputScrollEvent();
                        View view = this.V;
                        dl.yv yvVar = snsInputScrollEvent.f52158g;
                        yvVar.f214683a = view;
                        yvVar.f214684b = this;
                        snsInputScrollEvent.e();
                    }
                } else {
                    setTranslationY(this.B);
                }
            }
        } else if (this.B != 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i17 = marginLayoutParams.bottomMargin;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "transToDy >> transY: %d, bottomMargin: %d", Integer.valueOf(this.B), Integer.valueOf(i17));
            if (marginLayoutParams.bottomMargin == 0 || Math.abs(i17) != this.B) {
                marginLayoutParams.bottomMargin = -this.B;
                setLayoutParams(marginLayoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("transToDy", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void R(int i16) {
        SnsMethodCalculate.markStartTimeMs("unsetCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157360v = (~i16) & this.f157360v;
        SnsMethodCalculate.markEndTimeMs("unsetCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void S() {
        List list;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("updateCommentCache", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "update commentkey:" + this.f157355s1, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f157355s1) && (list = this.f157357t1) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                t1 t1Var = (t1) it.next();
                if (this.f157355s1.equals(t1Var.f160631a)) {
                    t1Var.f160632b.i(this.f157341h.getText().toString());
                    t1Var.f160633c = this.f157360v;
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                t1 t1Var2 = new t1();
                t1Var2.f160631a = this.f157355s1;
                this.R.i(this.f157341h.getText().toString());
                t1Var2.f160632b = this.R;
                t1Var2.f160633c = this.f157360v;
                this.f157357t1.add(t1Var2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateCommentCache", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(boolean r25, int r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.T(boolean, int):void");
    }

    public String getCommentAtPrefix() {
        SnsMethodCalculate.markStartTimeMs("getCommentAtPrefix", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        String str = this.C;
        SnsMethodCalculate.markEndTimeMs("getCommentAtPrefix", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return str;
    }

    public int getCommentFlag() {
        SnsMethodCalculate.markStartTimeMs("getCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int i16 = this.f157360v;
        SnsMethodCalculate.markEndTimeMs("getCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return i16;
    }

    public mv5 getCommentInfo() {
        SnsMethodCalculate.markStartTimeMs("getCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        mv5 mv5Var = this.f157358u;
        if (mv5Var != null) {
            SnsMethodCalculate.markEndTimeMs("getCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return mv5Var;
        }
        mv5 mv5Var2 = new mv5();
        SnsMethodCalculate.markEndTimeMs("getCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return mv5Var2;
    }

    public int getCurrBottom() {
        SnsMethodCalculate.markStartTimeMs("getCurrBottom", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        int i16 = this.f157367y;
        SnsMethodCalculate.markEndTimeMs("getCurrBottom", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return i16;
    }

    public final void k(boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("canSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.d1);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.d6);
        animationLoadAnimation.setDuration(150L);
        animationLoadAnimation2.setDuration(150L);
        Button button = this.f157346o;
        if (button == null || this.f157347p == null) {
            SnsMethodCalculate.markEndTimeMs("canSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        if (z16) {
            if (button.getVisibility() == 8 || this.f157346o.getVisibility() == 4) {
                SnsMethodCalculate.markEndTimeMs("canSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                return;
            }
            this.f157347p.startAnimation(animationLoadAnimation);
            this.f157347p.setVisibility(0);
            this.f157346o.startAnimation(animationLoadAnimation2);
            this.f157346o.setVisibility(8);
        } else {
            if (button.getVisibility() == 0 || this.f157346o.getVisibility() == 0) {
                SnsMethodCalculate.markEndTimeMs("canSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                return;
            }
            this.f157346o.startAnimation(animationLoadAnimation);
            this.f157346o.setVisibility(0);
            this.f157347p.startAnimation(animationLoadAnimation2);
            this.f157347p.setVisibility(8);
        }
        this.f157347p.getParent().requestLayout();
        SnsMethodCalculate.markEndTimeMs("canSend", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void l() {
        SnsMethodCalculate.markStartTimeMs("changeSmileyPanelGone", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157350q.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("changeSmileyPanelGone", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void m(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("changeSmileyPanelVisibility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        ChatFooterPanel chatFooterPanel = this.f157350q;
        if (chatFooterPanel != null) {
            if (z16) {
                chatFooterPanel.setVisibility(0);
            } else {
                SnsMethodCalculate.markStartTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                boolean z17 = this.F;
                SnsMethodCalculate.markEndTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                if (!z17) {
                    l();
                } else if (this.f157350q.getVisibility() == 8) {
                    this.f157350q.setVisibility(4);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "changeSmileyPanelVisibility: to %d", Integer.valueOf(this.f157350q.getVisibility()));
        }
        SnsMethodCalculate.markEndTimeMs("changeSmileyPanelVisibility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void n(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("checkReadyInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (this.f157341h == null) {
            SnsMethodCalculate.markEndTimeMs("checkReadyInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        if (!z16 && !z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "checkReadyInput: reset input", null);
            if (!(this.f157339f.getResources().getConfiguration().orientation == 2) && this.f157341h.view().hasFocus()) {
                p(false);
            }
            this.E = gx3.u0.f256913j.b();
        }
        SnsMethodCalculate.markEndTimeMs("checkReadyInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("clearComment", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157341h.setText("");
        this.f157341h.setHint("");
        this.f157358u = null;
        this.f157360v = 0;
        this.f157362w = 0;
        this.R = new ny3.a();
        C();
        SnsMethodCalculate.markEndTimeMs("clearComment", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        super.onConfigurationChanged(configuration);
        if (this.f157350q != null) {
            B();
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.f157364x;
        if (i26 < i19) {
            i26 = i19;
        }
        this.f157364x = i26;
        this.f157367y = i19;
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void p(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("focusEdt", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "focusEdt: %s, %s", Boolean.valueOf(z16), this.f157341h);
        d55.g gVar = this.f157341h;
        if (gVar == null) {
            SnsMethodCalculate.markEndTimeMs("focusEdt", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        if (z16) {
            gVar.j();
        } else {
            gVar.clearFocus();
        }
        SnsMethodCalculate.markEndTimeMs("focusEdt", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void q() {
        SnsMethodCalculate.markStartTimeMs("hideInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "hideInput: ", null);
        this.f157339f.hideVKB();
        SnsMethodCalculate.markEndTimeMs("hideInput", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void r() {
        SnsMethodCalculate.markStartTimeMs("hidePanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$h
            @Override // java.lang.Runnable
            public final void run() {
                String str = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157379d;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$hidePanel$2", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                if (!snsCommentFooter.u()) {
                    snsCommentFooter.f157350q.setVisibility(4);
                }
                snsCommentFooter.q();
                snsCommentFooter.p(false);
                SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                if (snsCommentFooter.f157350q != null) {
                    snsCommentFooter.O();
                }
                snsCommentFooter.f157341h.onPause();
                SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                snsCommentFooter.f157362w = 2;
                SnsMethodCalculate.markEndTimeMs("lambda$hidePanel$2", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 200L, false);
        SnsMethodCalculate.markEndTimeMs("hidePanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void s() {
        SnsMethodCalculate.markStartTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        O();
        if (com.tencent.mm.sdk.platformtools.d2.j(getContext())) {
            getInputPanelHelper().f(new qf(this));
        } else {
            m(false);
        }
        SnsMethodCalculate.markEndTimeMs("hideSmileyPanel", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setAfterEditAction(Runnable runnable) throws Resources.NotFoundException {
        String strSa;
        SnsMethodCalculate.markStartTimeMs("setAfterEditAction", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        MMActivity mMActivity = this.f157339f;
        ViewGroup viewGroup = (ViewGroup) View.inflate(mMActivity, R.layout.cr5, this);
        this.f157356t = viewGroup.findViewById(R.id.r2z);
        this.f157342i = viewGroup.findViewById(R.id.sc2);
        this.f157344m = (ImageView) viewGroup.findViewById(R.id.ow);
        this.f157345n = (ImageView) viewGroup.findViewById(R.id.ox);
        this.f157346o = (Button) viewGroup.findViewById(R.id.pa);
        this.f157347p = (Button) viewGroup.findViewById(R.id.p4);
        this.f157354s = (SnsEditTipsWidget) viewGroup.findViewById(R.id.pd);
        d55.g gVar = (d55.g) viewGroup.findViewById(R.id.p0);
        this.f157341h = gVar;
        gVar.b(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ka());
        this.f157346o.setContentDescription(mMActivity.getString(R.string.j9u));
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("isSnsEmojiPanelCustomTab", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_emoji_panel_tab_custom, false);
        SnsMethodCalculate.markEndTimeMs("isSnsEmojiPanelCustomTab", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        this.f157343l1 = zNa;
        this.f157349p1 = com.tencent.mm.sdk.platformtools.r4.E("sns_comment_footer", rg0.j1.b().h(), 1);
        SnsMethodCalculate.markStartTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157341h.a(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ia(), com.tencent.mm.sdk.platformtools.k2.f(mMActivity), new jf(this), null);
        this.f157341h.addTextChangedListener(new kf(this));
        SnsMethodCalculate.markEndTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        k(false);
        this.f157346o.setTextSize(0, is4.a.f(mMActivity, R.dimen.iy) * is4.a.m(mMActivity));
        this.f157347p.setTextSize(0, is4.a.f(mMActivity, R.dimen.iy) * is4.a.m(mMActivity));
        this.f157344m.setOnClickListener(new tf(this));
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.p9);
        this.f157340g = imageButton;
        imageButton.setOnClickListener(new uf(this));
        WeImageButton weImageButton = (WeImageButton) viewGroup.findViewById(R.id.t9t);
        this.G = weImageButton;
        weImageButton.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157372d;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$init$0", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsCommentFooter, array);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "sendImgBtn onClick", null);
                SnsMethodCalculate.markStartTimeMs("goAlbumUI", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                snsCommentFooter.r();
                Intent intent = new Intent();
                intent.putExtra("max_select_count", 1);
                intent.putExtra("query_source_type", 4);
                intent.putExtra("query_media_type", 1);
                intent.putExtra("show_header_view", false);
                intent.addFlags(67108864);
                oq4.l.n(snsCommentFooter.f157339f, "gallery", ".ui.GalleryEntryUI", intent, 26);
                SnsMethodCalculate.markEndTimeMs("goAlbumUI", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                ie0.a.h(snsCommentFooter, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$init$0", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        });
        com.tencent.mm.plugin.sns.ui.widget.o2 o2Var = com.tencent.mm.plugin.sns.ui.widget.o2.f161372a;
        ImageButton view = this.f157340g;
        boolean z16 = this.T;
        SnsMethodCalculate.markStartTimeMs("getCommonViewParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(view, "view");
        HashMap map = new HashMap();
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (o2Var.b(context) == 3) {
            strSa = z16 ? ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa() : pw3.x0.f331600d;
            kotlin.jvm.internal.o.d(strSa);
        } else {
            strSa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
            kotlin.jvm.internal.o.d(strSa);
        }
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        map.put("sns_scene", Integer.valueOf(o2Var.b(context2)));
        map.put("sessionid_sns", strSa);
        SnsMethodCalculate.markEndTimeMs("getCommonViewParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        this.U = map;
        o2Var.d(this.f157340g, "sns_cmt_emo", map);
        o2Var.d(this.G, "sns_cmt_album", this.U);
        SnsMethodCalculate.markStartTimeMs("initPostContentLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157338J = viewGroup.findViewById(R.id.tww);
        this.K = viewGroup.findViewById(R.id.twv);
        this.Q = viewGroup.findViewById(R.id.twq);
        this.N = viewGroup.findViewById(R.id.twr);
        this.L = viewGroup.findViewById(R.id.twt);
        this.M = (ImageView) viewGroup.findViewById(R.id.twu);
        this.P = (ImageView) viewGroup.findViewById(R.id.tws);
        this.f157338J.setOnClickListener(new SnsCommentFooter$$i());
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                String str = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157380d;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$initPostContentLayout$4", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsCommentFooter, array);
                ny3.a aVar = snsCommentFooter.R;
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("isImageComment", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
                boolean z17 = aVar.f315497e == 2;
                SnsMethodCalculate.markEndTimeMs("isImageComment", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
                if (z17 && snsCommentFooter.R.c() != null && snsCommentFooter.R.c().contains("cmt_temp_")) {
                    com.tencent.mm.vfs.w6.h(snsCommentFooter.R.c());
                }
                snsCommentFooter.R.g(0);
                ny3.a aVar2 = snsCommentFooter.R;
                aVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("resetMediaContent", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
                aVar2.f315493a = null;
                aVar2.f315495c = null;
                aVar2.f315494b = new Size(0, 0);
                SnsMethodCalculate.markEndTimeMs("resetMediaContent", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
                snsCommentFooter.C();
                if (snsCommentFooter.f157341h.getText().toString().trim().isEmpty()) {
                    snsCommentFooter.k(false);
                }
                snsCommentFooter.S();
                ie0.a.h(snsCommentFooter, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$initPostContentLayout$4", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157381d;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$initPostContentLayout$5", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsCommentFooter, array);
                if (snsCommentFooter.R.a() == 1 && snsCommentFooter.R.b() != null) {
                    IEmojiInfo iEmojiInfoB = snsCommentFooter.R.b();
                    int[] iArr = new int[2];
                    if (com.tencent.mm.ui.oj.y()) {
                        snsCommentFooter.P.getLocationOnScreen(iArr);
                    } else {
                        snsCommentFooter.P.getLocationInWindow(iArr);
                    }
                    Intent intent = new Intent();
                    intent.putExtra("IntentKeyEmojiMd5", iEmojiInfoB.getMd5());
                    intent.putExtra("IntentKeyIEmojiInfo", iEmojiInfoB);
                    int i16 = iArr[0];
                    int i17 = iArr[1];
                    intent.putExtra("IntentKeyThumbLocation", new Rect(i16, i17, snsCommentFooter.P.getWidth() + i16, snsCommentFooter.P.getHeight() + i17));
                    intent.setClass(snsCommentFooter.f157339f, SnsCommentEmoticonDetailUI.class);
                    MMActivity mMActivity2 = snsCommentFooter.f157339f;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(mMActivity2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "lambda$initPostContentLayout$5", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    mMActivity2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(mMActivity2, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "lambda$initPostContentLayout$5", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    snsCommentFooter.r();
                }
                ie0.a.h(snsCommentFooter, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$initPostContentLayout$5", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        });
        this.M.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157373d;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$initPostContentLayout$6", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                ArrayList arrayList = new ArrayList();
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", snsCommentFooter, array);
                int[] iArr = new int[2];
                if (com.tencent.mm.ui.oj.y()) {
                    snsCommentFooter.M.getLocationOnScreen(iArr);
                } else {
                    snsCommentFooter.M.getLocationInWindow(iArr);
                }
                q84 q84Var = new q84();
                q84Var.f408099d = "sns_cmt_local_" + snsCommentFooter.R.c();
                String strC = snsCommentFooter.R.c();
                q84Var.f408102g = strC;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "click image path: %s", strC);
                new mh(snsCommentFooter.f157339f).b(q84Var, nt0.w1.s(), 0, -1L, iArr, snsCommentFooter.M.getWidth(), snsCommentFooter.M.getHeight());
                snsCommentFooter.r();
                ie0.a.h(snsCommentFooter, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$initPostContentLayout$6", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        });
        o2Var.c(this.K, "sns_cmt_bub", this.U);
        o2Var.c(this.Q, "sns_cmt_bub_x", this.U);
        SnsMethodCalculate.markEndTimeMs("initPostContentLayout", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157341h.setHint(mMActivity.getString(R.string.jgp));
        this.f157341h.setOnTouchListener(new vf(this));
        this.f157341h.d(new k55.j() { // from class: com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$c
            @Override // k55.j
            public final boolean a(String str, Bundle bundle) throws Throwable {
                String str2 = SnsCommentFooter.A1;
                SnsCommentFooter snsCommentFooter = this.f157374a;
                snsCommentFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                boolean zC = false;
                try {
                    SnsMethodCalculate.markStartTimeMs("canRevivedIMECommand", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                    fz3.d dVar2 = fz3.d.f234378a;
                    SnsMethodCalculate.markStartTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                    SnsMethodCalculate.markEndTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                    InputMethodManager inputMethodManager = snsCommentFooter.f157368y0;
                    inputMethodManager.isActive();
                    SnsMethodCalculate.markStartTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                    SnsMethodCalculate.markEndTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
                    boolean z17 = fz3.d.f234383f && snsCommentFooter.H && snsCommentFooter.I && inputMethodManager.isActive();
                    SnsMethodCalculate.markEndTimeMs("canRevivedIMECommand", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                    if (z17) {
                        zC = pm4.k.f328938a.c((View) snsCommentFooter.f157341h.getRealEditText(), snsCommentFooter, str, bundle);
                        SnsMethodCalculate.markEndTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCommentFooter", e16, null, new Object[0]);
                    SnsMethodCalculate.markEndTimeMs("lambda$init$1", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                }
                return zC;
            }
        });
        if (com.tencent.mm.pluginsdk.ui.chat.t5.a() == null) {
            this.f157350q = new com.tencent.mm.pluginsdk.ui.chat.e5(mMActivity);
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        } else {
            ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
            this.f157350q = chatFooterPanelAa;
            chatFooterPanelAa.setEntranceScene(105);
            this.f157350q.setSearchSource(6501);
            my3.a aVar = my3.a.f307780a;
            SnsMethodCalculate.markStartTimeMs("canSendEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            aVar.c();
            boolean z17 = my3.a.f307781b;
            SnsMethodCalculate.markEndTimeMs("canSendEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            if (z17) {
                this.f157350q.setShowSearch(true);
            }
            this.f157350q.setVisibility(8);
            this.f157352r = (LinearLayout) findViewById(R.id.m7g);
            int iG = com.tencent.mm.sdk.platformtools.d2.g(getContext());
            this.f157370z = iG;
            this.A = iG;
            this.f157352r.addView(this.f157350q, -1, iG);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "init: height %s, addView, Gone smileyPanel", Integer.valueOf(this.f157370z));
            if ((mMActivity.getWindow().getDecorView().getSystemUiVisibility() & 512) != 0) {
                int iC = is4.a.c(mMActivity, com.tencent.mm.ui.nk.c(mMActivity));
                LinearLayout linearLayout = this.f157352r;
                linearLayout.setPadding(linearLayout.getPaddingLeft(), this.f157352r.getPaddingTop(), this.f157352r.getPaddingRight(), this.f157352r.getPaddingBottom() + iC);
            }
            this.f157350q.i();
            this.f157350q.setOnTextOperationListener(new wf(this));
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        }
        SnsMethodCalculate.markEndTimeMs("setAfterEditAction", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setAnitiomAdjust(hy hyVar) {
        SnsMethodCalculate.markStartTimeMs("setAnitiomAdjust", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157371z1 = hyVar;
        SnsMethodCalculate.markEndTimeMs("setAnitiomAdjust", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setCommentAtPrefix(String str) {
        SnsMethodCalculate.markStartTimeMs("setCommentAtPrefix", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "setCommentAtPrefix: %s", str);
        this.C = str;
        SnsMethodCalculate.markEndTimeMs("setCommentAtPrefix", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setCommentFlag(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157360v = i16 | this.f157360v;
        SnsMethodCalculate.markEndTimeMs("setCommentFlag", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setCommentHint(String str) {
        SnsMethodCalculate.markStartTimeMs("setCommentHint", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f157341h.setHint("");
        } else if (com.tencent.mm.plugin.sns.ui.widget.q2.g(this.f157360v, 1)) {
            d55.g gVar = this.f157341h;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            StringBuilder sb6 = new StringBuilder();
            MMActivity mMActivity = this.f157339f;
            sb6.append(mMActivity.getString(R.string.j69));
            sb6.append(str);
            sb6.append(mMActivity.getString(R.string.j8z, Float.valueOf(this.f157341h.getTextSize())));
            String string = sb6.toString();
            float textSize = this.f157341h.getTextSize();
            ((w90.e) xVar).getClass();
            gVar.setHint(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
        } else {
            d55.g gVar2 = this.f157341h;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = getContext();
            float textSize2 = this.f157341h.getTextSize();
            ((w90.e) xVar2).getClass();
            gVar2.setHint(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize2));
        }
        SnsMethodCalculate.markEndTimeMs("setCommentHint", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setCommentInfo(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("setCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157358u = mv5Var;
        SnsMethodCalculate.markEndTimeMs("setCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setEnlargeEmoticonSmileyHeight(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnlargeEmoticonSmileyHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.W = z16;
        SnsMethodCalculate.markEndTimeMs("setEnlargeEmoticonSmileyHeight", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setFeedEmojiCommentEnable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFeedEmojiCommentEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "setFeedEmojiCommentEnable:%s", Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("setFeedEmojiCommentEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setIsFromMsgUIToDetailUI(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsFromMsgUIToDetailUI", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.T = z16;
        SnsMethodCalculate.markEndTimeMs("setIsFromMsgUIToDetailUI", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setModeClick(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setModeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        SnsMethodCalculate.markEndTimeMs("setModeClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setOnCommentSendImp(yf yfVar) {
        SnsMethodCalculate.markStartTimeMs("setOnCommentSendImp", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157347p.setOnClickListener(new nf(this, yfVar));
        SnsMethodCalculate.markEndTimeMs("setOnCommentSendImp", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setOnEditTouchListener(xf xfVar) {
        SnsMethodCalculate.markStartTimeMs("setOnEditTouchListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157366x1 = xfVar;
        SnsMethodCalculate.markEndTimeMs("setOnEditTouchListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setOnSmileyShowListener(zf zfVar) {
        SnsMethodCalculate.markStartTimeMs("setOnSmileyShowListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157369y1 = zfVar;
        SnsMethodCalculate.markEndTimeMs("setOnSmileyShowListener", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setOutsideScrollView(View view) {
        SnsMethodCalculate.markStartTimeMs("setOutsideScrollView", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.V = view;
        SnsMethodCalculate.markEndTimeMs("setOutsideScrollView", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setSnsInfo(SnsInfo snsInfo) {
        SnsInfo snsInfo2;
        SnsInfo snsInfo3;
        SnsMethodCalculate.markStartTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.D = snsInfo;
        SnsMethodCalculate.markStartTimeMs("refreshUIStyle", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        WeImageButton weImageButton = (WeImageButton) this.f157340g;
        MMActivity mMActivity = this.f157339f;
        if (weImageButton != null) {
            weImageButton.setIconColor(is4.a.d(mMActivity, R.color.abw));
        }
        View view = this.f157356t;
        if (view != null) {
            view.setBackgroundColor(is4.a.d(mMActivity, R.color.BW_97));
        }
        d55.g gVar = this.f157341h;
        if (gVar != null && Build.VERSION.SDK_INT >= 29) {
            gVar.setTextCursorDrawable(is4.a.i(mMActivity, R.drawable.afr));
        }
        this.f157365x0 = false;
        SnsMethodCalculate.markEndTimeMs("refreshUIStyle", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (snsInfo != null) {
            String strT0 = pw3.x0.t0(snsInfo.field_snsId);
            com.tencent.mm.plugin.sns.ui.widget.o2 o2Var = com.tencent.mm.plugin.sns.ui.widget.o2.f161372a;
            o2Var.l(this.f157340g, "sns_feed_id", strT0);
            o2Var.l(this.G, "sns_feed_id", strT0);
            o2Var.l(this.K, "sns_feed_id", strT0);
            o2Var.l(this.Q, "sns_feed_id", strT0);
            ((HashMap) this.U).put("sns_feed_id", strT0);
            SnsMethodCalculate.markStartTimeMs("checkEmoticonAndImageEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            my3.a aVar = my3.a.f307780a;
            SnsMethodCalculate.markStartTimeMs("canSendEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            aVar.c();
            boolean z16 = my3.a.f307781b;
            SnsMethodCalculate.markEndTimeMs("canSendEmoticon", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            this.H = (!z16 || (snsInfo3 = this.D) == null || snsInfo3.isAd()) ? false : true;
            SnsMethodCalculate.markStartTimeMs("canSendCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            boolean z17 = my3.a.f307783d;
            SnsMethodCalculate.markEndTimeMs("canSendCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            this.I = (!z17 || (snsInfo2 = this.D) == null || snsInfo2.isAd()) ? false : true;
            SnsMethodCalculate.markStartTimeMs("changeEmoticonAndImageEntrance", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            if (this.I) {
                this.G.setVisibility(0);
            } else {
                this.G.setVisibility(8);
            }
            SnsMethodCalculate.markStartTimeMs("initEmoticonConfig", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            if (this.H) {
                SnsMethodCalculate.markStartTimeMs("setSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                if (this.f157343l1 && this.f157350q != null) {
                    String smileyInitTab = getSmileyInitTab();
                    this.f157351q1 = smileyInitTab;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "setSmileyInitTab >> currentTab: %s", smileyInitTab);
                    this.f157350q.setInitSelectTab(this.f157351q1);
                    this.f157350q.setOnEmojiSelectTabChangeListener(new SnsCommentFooter$$e(this));
                }
                SnsMethodCalculate.markEndTimeMs("setSmileyInitTab", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                this.f157350q.p(true, false);
                this.f157350q.setShowSearch(true);
                this.f157350q.setShowGame(false);
                this.f157350q.setShowStore(true);
                this.f157350q.setCallback(new lf(this));
            } else {
                I();
            }
            SnsMethodCalculate.markEndTimeMs("initEmoticonConfig", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markEndTimeMs("changeEmoticonAndImageEntrance", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markEndTimeMs("checkEmoticonAndImageEnable", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            SnsMethodCalculate.markStartTimeMs("changeSmileyPanelParams", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            int smilePanelHeight = getSmilePanelHeight();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "changeSmileyPanelParams >> panelTargetHeight: %d smileyPanelHeight: %d", Integer.valueOf(smilePanelHeight), Integer.valueOf(this.A));
            if (this.A != smilePanelHeight) {
                B();
            } else if (this.B != 0) {
                Q(false);
            }
            SnsMethodCalculate.markEndTimeMs("changeSmileyPanelParams", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            fz3.d dVar = fz3.d.f234378a;
            SnsMethodCalculate.markStartTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            SnsMethodCalculate.markEndTimeMs("isSnsCommentSupportImeEmoji", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            if (!fz3.d.f234383f || snsInfo.isAd()) {
                Bundle inputExtras = this.f157341h.getInputExtras(true);
                inputExtras.putBoolean("if_support_wx_emoji", false);
                inputExtras.putBoolean("if_support_new_wxkb", false);
                inputExtras.putInt("wechat_scene", 6);
            } else {
                Bundle inputExtras2 = this.f157341h.getInputExtras(true);
                inputExtras2.putBoolean("if_support_wx_emoji", true);
                inputExtras2.putBoolean("if_support_new_wxkb", true);
                inputExtras2.putInt("wechat_scene", 6);
                inputExtras2.putLong("if_support_file_ability", getImeSupportFileAbility());
                inputExtras2.putLong("if_support_identity_ability", getImeSupportIdentityAbility());
                inputExtras2.putLong("wechat_support_ability", getWxKeyboardAbility());
            }
        } else {
            I();
        }
        SnsMethodCalculate.markEndTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setText(String str) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        d55.g gVar = this.f157341h;
        if (gVar != null) {
            gVar.setText("");
            this.f157341h.m(str);
        }
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setToSendTextColor(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setToSendTextColor", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "setToSendTextColor: enable=%b", Boolean.valueOf(z16));
        d55.g gVar = this.f157341h;
        if (gVar == null) {
            SnsMethodCalculate.markEndTimeMs("setToSendTextColor", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            return;
        }
        if (z16) {
            gVar.setTextColor(getResources().getColor(R.color.yi));
        } else {
            gVar.setTextColor(getResources().getColor(R.color.t_));
            p(false);
        }
        SnsMethodCalculate.markEndTimeMs("setToSendTextColor", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void setUseTransAniToLargeFooter(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setUseTransAniToLargeFooter", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157348p0 = z16;
        SnsMethodCalculate.markEndTimeMs("setUseTransAniToLargeFooter", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        this.f157362w = 0;
        boolean z16 = i16 == 0;
        N(z16);
        if (!z16) {
            this.V = null;
        }
        super.setVisibility(i16);
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public boolean t() {
        SnsMethodCalculate.markStartTimeMs("isInPendingState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        boolean z16 = this.f157362w == 2;
        SnsMethodCalculate.markEndTimeMs("isInPendingState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return z16;
    }

    public boolean u() {
        SnsMethodCalculate.markStartTimeMs("isInSmileState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        boolean z16 = this.f157362w == 1;
        SnsMethodCalculate.markEndTimeMs("isInSmileState", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return z16;
    }

    public boolean v() {
        SnsMethodCalculate.markStartTimeMs("isReplyingContentEmpty", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        boolean z16 = (this.f157341h.getText() == null || com.tencent.mm.sdk.platformtools.x8.K0(this.f157341h.getText().toString())) && this.R.e();
        SnsMethodCalculate.markEndTimeMs("isReplyingContentEmpty", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        return z16;
    }

    public void w() {
        SnsMethodCalculate.markStartTimeMs("onDestory", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onDestory: ", null);
        this.f157371z1 = null;
        if (this.f157350q != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "commentfooter release", null);
            this.f157350q.l();
            this.f157350q.a();
        }
        d55.g gVar = this.f157341h;
        if (gVar != null) {
            gVar.destroy();
        }
        py3.d dVar = this.S;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCmtFooterImageLoader", "destroy", null);
        kotlinx.coroutines.q2 q2Var = dVar.f331869a;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.y0.e(dVar.f331870b, null, 1, null);
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        SnsMethodCalculate.markEndTimeMs("onDestory", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public void x() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onResume state: %d", Integer.valueOf(this.f157362w));
        if (this.f157362w == 2) {
            postDelayed(new SnsCommentFooter$$d(this), 200L);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    public final void y(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onSelectEmoticon", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "onSelectEmoticon >> mdt: %s", iEmojiInfo.getMd5());
        boolean zE = this.R.e();
        this.R.g(1);
        ny3.a aVar = this.R;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setEmoji", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        aVar.f315493a = iEmojiInfo;
        SnsMethodCalculate.markEndTimeMs("setEmoji", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        this.R.h(new Size(0, 0));
        ny3.a aVar2 = this.R;
        aVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        aVar2.f315495c = null;
        SnsMethodCalculate.markEndTimeMs("setImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
        com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.k(this.K, this.Q, this.R, zE);
        C();
        k(true);
        S();
        rd5.u0 u0Var = rd5.t0.f344539d;
        SnsCommentFooter$$d snsCommentFooter$$d = new SnsCommentFooter$$d(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(snsCommentFooter$$d, 200L, false);
        SnsMethodCalculate.markEndTimeMs("onSelectEmoticon", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(java.lang.String r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsCommentFooter.z(java.lang.String):void");
    }
}
