package r54;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.lc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class k implements h1, com.tencent.mm.modelbase.u0 {
    public TextView A;
    public ImageView B;
    public TextView C;
    public TextView D;
    public View E;
    public View F;
    public View G;
    public b64.f H;
    public EmojiStatusView I;

    /* renamed from: J */
    public TextView f342535J;
    public FlowLayout K;
    public View L;
    public TextView M;
    public View N;
    public FrameLayout P;
    public View Q;
    public View R;
    public View S;
    public s44.h0 T;
    public e64.o0 U;
    public s44.m0 V;

    /* renamed from: d */
    public final s44.f1 f342536d;

    /* renamed from: e */
    public TextView f342537e;

    /* renamed from: f */
    public Context f342538f;

    /* renamed from: g */
    public String f342539g;

    /* renamed from: h */
    public TextView f342540h;

    /* renamed from: i */
    public ImageView f342541i;

    /* renamed from: m */
    public LinearLayout f342542m;

    /* renamed from: n */
    public ImageView f342543n;

    /* renamed from: o */
    public ImageView f342544o;

    /* renamed from: p */
    public View f342545p;

    /* renamed from: q */
    public TextView f342546q;

    /* renamed from: r */
    public LinearLayout f342547r;

    /* renamed from: s */
    public LinearLayout f342548s;

    /* renamed from: t */
    public WeImageView f342549t;

    /* renamed from: u */
    public View f342550u;

    /* renamed from: v */
    public WeImageView f342551v;

    /* renamed from: w */
    public TextView f342552w;

    /* renamed from: x */
    public View f342553x;

    /* renamed from: y */
    public View f342554y;

    /* renamed from: z */
    public ImageView f342555z;

    public k(s44.f1 showParam) {
        kotlin.jvm.internal.o.g(showParam, "showParam");
        this.f342536d = showParam;
        this.f342539g = "";
    }

    public final ImageView a(ViewGroup viewGroup) {
        ImageView imageViewA;
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof ImageView) {
                return (ImageView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (imageViewA = a((ViewGroup) childAt)) != null) {
                return imageViewA;
            }
        }
        return null;
    }

    public final WeImageView b() {
        WeImageView weImageView = this.f342551v;
        if (weImageView != null) {
            return weImageView;
        }
        kotlin.jvm.internal.o.o("btnLike");
        throw null;
    }

    public final Context c() {
        Context context = this.f342538f;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0011  */
    @Override // r54.h1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public s44.h0 k() {
        /*
            r6 = this;
            b64.f r0 = r6.H
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto Lc
            e64.o0 r0 = ja0.i0.x(r0, r2, r1, r3)
            goto Ld
        Lc:
            r0 = r3
        Ld:
            s44.h0 r4 = r6.T
            if (r4 != 0) goto L13
        L11:
            r1 = r2
            goto L23
        L13:
            e64.o0 r4 = r6.U
            if (r4 == 0) goto L1f
            boolean r4 = com.tencent.mm.plugin.textstatus.ui.c.b(r4, r0)
            if (r4 != r1) goto L1f
            r4 = r1
            goto L20
        L1f:
            r4 = r2
        L20:
            if (r4 != 0) goto L23
            goto L11
        L23:
            if (r1 != 0) goto L7e
            r6.q()
            h64.z0 r1 = h64.z0.f259495a     // Catch: java.lang.Throwable -> L30
            h64.v0 r1 = new h64.v0     // Catch: java.lang.Throwable -> L30
            r1.<init>()     // Catch: java.lang.Throwable -> L30
            goto L3b
        L30:
            r1 = move-exception
            java.lang.String r4 = "customps err"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r5 = "MicroMsg.TextStatus.BaseMiniStatusLoadLogic"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r1, r4, r2)
            r1 = r3
        L3b:
            r6.T = r1
            if (r1 == 0) goto L58
            b64.f r2 = r6.H
            if (r2 == 0) goto L46
            java.lang.String r2 = r2.field_StatusID
            goto L47
        L46:
            r2 = r3
        L47:
            if (r0 == 0) goto L4e
            java.util.LinkedList r4 = n54.a.b(r0)
            goto L4f
        L4e:
            r4 = r3
        L4f:
            if (r0 == 0) goto L54
            java.util.LinkedList r5 = r0.f219266g
            goto L55
        L54:
            r5 = r3
        L55:
            r1.r(r2, r4, r5)
        L58:
            r6.U = r0
            java.lang.Class<z80.e> r0 = z80.e.class
            bv4.m r0 = bv4.n0.c(r0)
            z80.e r0 = (z80.e) r0
            android.content.Context r1 = r6.c()
            java.lang.Class<e64.p0> r2 = e64.p0.class
            y80.e r0 = (y80.e) r0
            r4 = 9
            com.tencent.mm.protobuf.f r0 = r0.ya(r1, r4, r2)
            e64.p0 r0 = (e64.p0) r0
            if (r0 == 0) goto L7e
            s44.h0 r1 = r6.T
            if (r1 == 0) goto L7c
            java.lang.String r3 = r1.h()
        L7c:
            r0.f219296q = r3
        L7e:
            s44.h0 r0 = r6.T
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r54.k.k():s44.h0");
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.D;
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context contextC = c();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(contextC, str);
        TextView textView2 = this.D;
        if (textView2 != null) {
            textView2.setText(spannableStringI);
        }
        TextView textView3 = this.D;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.f342535J;
        ViewTreeObserver viewTreeObserver = textView4 != null ? textView4.getViewTreeObserver() : null;
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b(this));
        }
    }

    public final void f() {
        if (kotlin.jvm.internal.o.b(tf1.a.a(), this.f342539g)) {
            b().setContentDescription(c().getString(R.string.jv6));
        } else {
            b().setContentDescription(kotlin.jvm.internal.o.b(b().getTag(), Boolean.TRUE) ? c().getString(R.string.jv8) : c().getString(R.string.jv7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            r3 = this;
            s44.h0 r0 = r3.k()
            android.widget.FrameLayout r1 = r3.P
            r2 = 0
            if (r1 == 0) goto L18
            r1.removeAllViews()
            if (r0 == 0) goto L18
            android.widget.FrameLayout r1 = r3.P
            boolean r0 = r0.q(r1)
            r1 = 1
            if (r0 != r1) goto L18
            goto L19
        L18:
            r1 = r2
        L19:
            if (r1 == 0) goto L3a
            android.widget.FrameLayout r0 = r3.P
            if (r0 != 0) goto L20
            goto L23
        L20:
            r0.setVisibility(r2)
        L23:
            android.widget.FrameLayout r0 = r3.P
            if (r0 == 0) goto L44
            android.widget.ImageView r0 = r3.a(r0)
            if (r0 == 0) goto L44
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            r54.f r2 = new r54.f
            r2.<init>(r0, r3)
            r1.addOnDrawListener(r2)
            goto L44
        L3a:
            android.widget.FrameLayout r0 = r3.P
            if (r0 != 0) goto L3f
            goto L44
        L3f:
            r1 = 8
            r0.setVisibility(r1)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r54.k.g():void");
    }

    public final void h(ImageView iv5, b64.f info) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(info, "info");
        if (!com.tencent.mm.plugin.textstatus.ui.c.d(info, k())) {
            iv5.setVisibility(8);
        } else {
            iv5.setVisibility(0);
            p64.f.Q(p64.i.a(), iv5, info.field_IconID, null, null, null, 28, null);
        }
    }

    public void i() {
        b().setTag(null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:336|(3:338|(1:344)(1:343)|(1:346))|347|(1:349)|350|(14:355|(1:358)|359|(1:362)|363|(1:366)|367|(1:373)(1:372)|374|(1:377)|378|(1:380)(1:381)|382|(1:384))(45:385|(0)(1:388)|389|(1:392)|393|(3:396|(1:398)|399)|395|400|(10:402|(1:405)|406|(1:409)|410|(2:412|(3:414|(1:417)|418))(2:419|(3:421|(1:424)|425))|426|(2:428|(12:430|(1:432)|433|(1:435)|436|(1:438)(1:439)|440|(1:442)(1:443)|444|(1:446)(1:447)|(1:450)|451)(1:452))|453|(2:455|(4:457|(1:459)(1:460)|461|(1:466))(1:467)))|468|(6:470|(1:473)|474|(1:477)|478|(4:480|(1:482)(1:483)|(1:485)|486))(3:487|(1:493)(1:492)|(2:495|(1:497))(2:498|(1:500)))|501|(1:507)(1:506)|(2:509|(1:512))(4:513|(1:516)|517|(1:520))|521|(3:523|(1:526)|527)(2:528|(1:531))|532|(4:534|(1:537)|538|(1:541))(2:542|(1:545))|546|(3:548|(1:551)|552)(2:553|(1:556))|557|(2:(1:561)(1:562)|563)|564|(4:567|(1:573)(1:572)|(1:575)(1:576)|577)|578|(2:581|(3:599|(1:602)|603)(4:584|(1:600)(0)|(0)|603))|604|(1:607)|608|(1:611)|612|(1:614)|615|(1:618)|619|(3:621|(1:627)(1:626)|(6:629|(1:631)|632|(1:635)|636|(1:639)))|640|(1:642)|643|(1:645)(1:646)|647|(1:654)|660|655|659)|387|389|(0)|393|(0)|395|400|(0)|468|(0)(0)|501|(2:503|507)(0)|(0)(0)|521|(0)(0)|532|(0)(0)|546|(0)(0)|557|(0)|564|(0)|578|(0)|604|(0)|608|(0)|612|(0)|615|(0)|619|(0)|640|(0)|643|(0)(0)|647|(3:649|651|654)|660|655|659) */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x062a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x062b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.BaseMiniStatusLoadLogic", r0, "handleThirdThumb Error", new java.lang.Object[0]);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0602  */
    /* JADX WARN: Type inference failed for: r11v2, types: [s44.f1] */
    /* JADX WARN: Type inference failed for: r2v104, types: [s54.u] */
    /* JADX WARN: Type inference failed for: r2v112, types: [s54.u] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    @Override // r54.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(java.lang.String r39, b64.f r40, e64.u0 r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r54.k.j(java.lang.String, b64.f, e64.u0):boolean");
    }

    @Override // r54.h1
    public void l(di5.a aVar) {
    }

    @Override // r54.h1
    public m1 m() {
        return m1.f342563d;
    }

    @Override // r54.h1
    public void n(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        Context context = contentView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f342538f = context;
        this.f342537e = (TextView) contentView.findViewById(R.id.oq8);
        this.f342540h = (TextView) contentView.findViewById(R.id.opk);
        this.f342546q = (TextView) contentView.findViewById(R.id.ooq);
        View viewFindViewById = contentView.findViewById(R.id.b0s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f342551v = (WeImageView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R.id.onw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f342552w = (TextView) viewFindViewById2;
        this.f342553x = contentView.findViewById(R.id.hx6);
        this.f342554y = contentView.findViewById(R.id.hw3);
        this.f342555z = (ImageView) contentView.findViewById(R.id.h7m);
        this.A = (TextView) contentView.findViewById(R.id.opx);
        this.f342541i = (ImageView) contentView.findViewById(R.id.ovl);
        this.f342542m = (LinearLayout) contentView.findViewById(R.id.hvn);
        this.f342543n = (ImageView) contentView.findViewById(R.id.hkk);
        this.f342544o = (ImageView) contentView.findViewById(R.id.hnr);
        this.M = (TextView) contentView.findViewById(R.id.ol_);
        this.f342545p = contentView.findViewById(R.id.hvz);
        this.f342547r = (LinearLayout) contentView.findViewById(R.id.hvr);
        this.f342548s = (LinearLayout) contentView.findViewById(R.id.hvj);
        this.f342549t = (WeImageView) contentView.findViewById(R.id.r7e);
        this.B = (ImageView) contentView.findViewById(R.id.hmy);
        this.C = (TextView) contentView.findViewById(R.id.ood);
        this.D = (TextView) contentView.findViewById(R.id.olw);
        this.E = contentView.findViewById(R.id.hxg);
        this.F = contentView.findViewById(R.id.rjs);
        this.N = contentView.findViewById(R.id.owc);
        this.G = contentView.findViewById(R.id.hwc);
        this.I = (EmojiStatusView) contentView.findViewById(R.id.det);
        this.f342535J = (TextView) contentView.findViewById(R.id.om7);
        this.f342550u = contentView.findViewById(R.id.owe);
        this.K = (FlowLayout) contentView.findViewById(R.id.g9e);
        this.L = contentView.findViewById(R.id.ow_);
        this.P = (FrameLayout) contentView.findViewById(R.id.hyd);
        this.Q = contentView.findViewById(R.id.o4w);
        this.R = contentView.findViewById(R.id.r9h);
        this.S = contentView.findViewById(R.id.r9i);
        LinearLayout linearLayout = this.f342547r;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new g(this));
        }
        View view = this.E;
        if (view != null) {
            view.setOnClickListener(new h(this));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof t54.j;
    }

    @Override // r54.h1
    public void p() {
    }

    @Override // r54.h1
    public void q() {
        s44.h0 h0Var = this.T;
        if (h0Var != null) {
            h0Var.n();
        }
        this.T = null;
        this.U = null;
    }

    public final void r(b64.f fVar, boolean z16) {
        if (fVar == null) {
            return;
        }
        Context contextC = c();
        d05.z zVar = d05.z.f207384a;
        if (!(contextC instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        HashMap map = ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) contextC).a(TextStatusCardFeedUIC.class)).f163839p;
        String field_StatusID = fVar.field_StatusID;
        kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
        map.put(field_StatusID, Boolean.valueOf(z16));
    }

    public void s() {
        b64.f fVar = this.H;
        if (fVar == null) {
            return;
        }
        if (kotlin.jvm.internal.o.b(this.f342539g, tf1.a.a())) {
            View view = this.f342553x;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.f342553x;
            if (view2 != null) {
                view2.setBackground(null);
            }
            TextView textView = this.f342552w;
            if (textView == null) {
                kotlin.jvm.internal.o.o("tvLikeNum");
                throw null;
            }
            textView.setVisibility(0);
            int i16 = fVar.field_LikeCount + fVar.field_referenceCount;
            TextView textView2 = this.f342552w;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("tvLikeNum");
                throw null;
            }
            textView2.setText(String.valueOf(i16));
            TextView textView3 = this.f342552w;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("tvLikeNum");
                throw null;
            }
            textView3.setVisibility(0);
            b().setVisibility(0);
            View view3 = this.f342553x;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.f342553x;
            if (view4 != null) {
                view4.setBackground(null);
            }
            WeImageView weImageViewB = b();
            ViewGroup.LayoutParams layoutParams = weImageViewB.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = is4.a.f(weImageViewB.getContext(), R.dimen.cz);
            }
            if (layoutParams != null) {
                layoutParams.width = is4.a.f(weImageViewB.getContext(), R.dimen.cz);
            }
            weImageViewB.setLayoutParams(layoutParams);
            b().setImageResource(R.raw.finder_outlined_like_private_status);
            b().setIconColor(is4.a.d(c(), R.color.BW_100_Alpha_0_5));
        } else {
            View view5 = this.f342553x;
            if (view5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = this.f342553x;
            if (view6 != null) {
                view6.setBackground(c().getResources().getDrawable(R.drawable.b6p));
            }
            TextView textView4 = this.f342552w;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("tvLikeNum");
                throw null;
            }
            textView4.setVisibility(8);
            boolean zU = r44.f0.f341985a.u(fVar.field_StatusID);
            StringBuilder sb6 = new StringBuilder("update like num : tag=");
            sb6.append(b().getTag());
            sb6.append(" isLike=");
            sb6.append(zU);
            sb6.append(" tvnick=");
            TextView textView5 = this.C;
            CharSequence text = textView5 != null ? textView5.getText() : null;
            if (text == null) {
                text = "";
            }
            sb6.append((Object) text);
            m2.j("MicroMsg.TextStatus.BaseMiniStatusLoadLogic", sb6.toString(), null);
            b().setTag(Boolean.valueOf(zU));
            WeImageView weImageViewB2 = b();
            ViewGroup.LayoutParams layoutParams2 = weImageViewB2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = is4.a.f(weImageViewB2.getContext(), R.dimen.cn);
            }
            if (layoutParams2 != null) {
                layoutParams2.width = is4.a.f(weImageViewB2.getContext(), R.dimen.cn);
            }
            weImageViewB2.setLayoutParams(layoutParams2);
            r(fVar, zU);
            if (zU) {
                b().setImageResource(R.raw.icon_filled_awesome_status);
                b().setIconColor(is4.a.d(c(), R.color.Red_100));
                Context contextC = c();
                d05.z zVar = d05.z.f207384a;
                if (!(contextC instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((lc) zVar.a((AppCompatActivity) contextC).a(lc.class)).B3(fVar.field_StatusID);
            } else {
                b().setImageResource(R.raw.icon_filled_awesome_status);
                b().setIconColor(is4.a.d(c(), R.color.an));
                Context contextC2 = c();
                d05.z zVar2 = d05.z.f207384a;
                if (!(contextC2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((lc) zVar2.a((AppCompatActivity) contextC2).a(lc.class)).C3(fVar.field_StatusID);
            }
        }
        f();
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(c(), 9, e64.p0.class);
        if (p0Var != null) {
            p0Var.f219289g = b().getVisibility() == 0 ? "1" : "0";
        }
    }

    public final void t(boolean z16) throws Resources.NotFoundException {
        b().setTag(Boolean.valueOf(z16));
        r(this.H, z16);
        View view = this.f342553x;
        if (view != null) {
            view.setBackground(c().getResources().getDrawable(R.drawable.b6p));
        }
        if (!z16) {
            WeImageView weImageViewB = b();
            Drawable drawable = c().getResources().getDrawable(R.raw.icon_filled_awesome_status);
            gk.f(drawable, c().getResources().getColor(R.color.an));
            weImageViewB.setImageDrawable(drawable);
            return;
        }
        WeImageView weImageViewB2 = b();
        Drawable drawable2 = c().getResources().getDrawable(R.raw.icon_filled_awesome_status);
        gk.f(drawable2, c().getResources().getColor(R.color.Red_100));
        weImageViewB2.setImageDrawable(drawable2);
        hw4.d.b(b(), hw4.g.f265509a, 2.0f, 1.0f, 0.5f, 200.0f, null, 32, null);
    }
}
