package r54;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.StatusLikeUIChangeEvent;
import com.tencent.mm.autogen.mmdata.rpt.LuckyMoneyNewYearReportStruct;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.textstatus.ui.cb;
import com.tencent.mm.plugin.textstatus.ui.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.wj;
import com.tencent.rtmp.TXLiveConstants;
import dl.vx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import p64.b2;
import s44.r1;
import tw4.g4;

/* loaded from: classes10.dex */
public class e1 implements h1, com.tencent.mm.modelbase.u0 {
    public View A;
    public ImageView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public ImageView F;
    public View G;
    public TextView H;
    public TextView I;

    /* renamed from: J */
    public View f342485J;
    public FrameLayout K;
    public View L;
    public ViewGroup M;
    public View N;
    public View P;
    public b64.f Q;
    public r3 R;
    public EmojiStatusView S;
    public ViewGroup T;
    public FlowLayout U;
    public View V;
    public TextView W;
    public boolean X;
    public View Y;
    public TextView Z;

    /* renamed from: d */
    public final s44.f1 f342486d;

    /* renamed from: e */
    public TextView f342487e;

    /* renamed from: f */
    public Context f342488f;

    /* renamed from: g */
    public LongTextView f342489g;

    /* renamed from: h */
    public String f342490h;

    /* renamed from: i */
    public TextView f342491i;

    /* renamed from: l1 */
    public n1 f342492l1;

    /* renamed from: m */
    public ImageView f342493m;

    /* renamed from: n */
    public ImageView f342494n;

    /* renamed from: o */
    public ImageView f342495o;

    /* renamed from: p */
    public View f342496p;

    /* renamed from: p0 */
    public View f342497p0;

    /* renamed from: p1 */
    public s44.h0 f342498p1;

    /* renamed from: q */
    public TextView f342499q;

    /* renamed from: q1 */
    public e64.o0 f342500q1;

    /* renamed from: r */
    public LinearLayout f342501r;

    /* renamed from: r1 */
    public di5.a f342502r1;

    /* renamed from: s */
    public LinearLayout f342503s;

    /* renamed from: s1 */
    public s44.m0 f342504s1;

    /* renamed from: t */
    public ImageView f342505t;

    /* renamed from: t1 */
    public p64.s f342506t1;

    /* renamed from: u */
    public TextView f342507u;

    /* renamed from: u1 */
    public s44.m0 f342508u1;

    /* renamed from: v */
    public View f342509v;

    /* renamed from: w */
    public ImageView f342510w;

    /* renamed from: x */
    public ImageView f342511x;

    /* renamed from: x0 */
    public View f342512x0;

    /* renamed from: y */
    public View f342513y;

    /* renamed from: y0 */
    public View f342514y0;

    /* renamed from: z */
    public View f342515z;

    public e1(s44.f1 showParam) {
        kotlin.jvm.internal.o.g(showParam, "showParam");
        this.f342486d = showParam;
        this.f342490h = "";
        this.f342506t1 = p64.a1.f325296a.a();
    }

    public final void E() {
        if (kotlin.jvm.internal.o.b(tf1.a.a(), this.f342490h)) {
            r().setContentDescription(s().getString(R.string.jv6));
        } else {
            r().setContentDescription(kotlin.jvm.internal.o.b(r().getTag(), Boolean.TRUE) ? s().getString(R.string.jv8) : s().getString(R.string.jv7));
        }
    }

    private final void X(b64.f fVar, boolean z16) {
        if (fVar == null) {
            return;
        }
        Context contextS = s();
        d05.z zVar = d05.z.f207384a;
        if (!(contextS instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        HashMap map = ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) contextS).a(TextStatusCardFeedUIC.class)).f163839p;
        String field_StatusID = fVar.field_StatusID;
        kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
        map.put(field_StatusID, Boolean.valueOf(z16));
    }

    private final void Z(boolean z16) throws Resources.NotFoundException {
        r().setTag(Boolean.valueOf(z16));
        X(this.Q, z16);
        View view = this.f342513y;
        if (view != null) {
            view.setBackground(s().getResources().getDrawable(R.drawable.b6p));
        }
        if (!z16) {
            ImageView imageViewR = r();
            Drawable drawable = s().getResources().getDrawable(R.raw.icon_filled_awesome_status);
            gk.f(drawable, s().getResources().getColor(R.color.an));
            imageViewR.setImageDrawable(drawable);
            return;
        }
        ImageView imageViewR2 = r();
        Drawable drawable2 = s().getResources().getDrawable(R.raw.icon_filled_awesome_status);
        gk.f(drawable2, s().getResources().getColor(R.color.Red_100));
        imageViewR2.setImageDrawable(drawable2);
        hw4.d.b(r(), hw4.g.f265509a, 2.0f, 1.0f, 0.5f, 200.0f, null, 32, null);
    }

    public static final void b(e1 e1Var, int i16) {
        e1Var.getClass();
        StringBuilder sb6 = new StringBuilder("addWeakSceneEndListener: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(e1Var.f342492l1 != null);
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
        if (e1Var.f342492l1 == null) {
            e1Var.f342492l1 = new n1(e1Var);
        }
        s1 s1VarD = rg0.j1.d();
        n1 n1Var = e1Var.f342492l1;
        kotlin.jvm.internal.o.d(n1Var);
        s1VarD.a(i16, n1Var);
    }

    public void A(String str) {
        TextView tvLongText;
        TextView tvLongText2;
        LongTextView longTextView = this.f342489g;
        if (longTextView != null) {
            longTextView.setVisibility(0);
            ViewGroup rootView = longTextView.getRootView();
            if (rootView != null) {
                rootView.setVisibility(0);
            }
        }
        if (TextUtils.isEmpty(str)) {
            LongTextView longTextView2 = this.f342489g;
            TextView tvLongText3 = longTextView2 != null ? longTextView2.getTvLongText() : null;
            if (tvLongText3 != null) {
                tvLongText3.setText("");
            }
            LongTextView longTextView3 = this.f342489g;
            if (longTextView3 != null && (tvLongText = longTextView3.getTvLongText()) != null) {
                tvLongText.setTextSize(0, 0.0f);
            }
            P(0);
            return;
        }
        LongTextView longTextView4 = this.f342489g;
        if (longTextView4 != null) {
            if (longTextView4 != null) {
                longTextView4.setVisibility(0);
                ViewGroup rootView2 = longTextView4.getRootView();
                if (rootView2 != null) {
                    rootView2.setVisibility(0);
                }
            }
            longTextView4.setMaxLineCount(G() ? 1 : 3);
            LongTextView longTextView5 = this.f342489g;
            Object parent = longTextView5 != null ? longTextView5.getParent() : null;
            longTextView4.setSceneRoot(parent instanceof ViewGroup ? (ViewGroup) parent : null);
            if (str == null) {
                str = "";
            }
            longTextView4.setTextContent(str);
            longTextView4.setViewExposedListener(new d0(this, longTextView4));
        }
        LongTextView longTextView6 = this.f342489g;
        if (longTextView6 != null) {
            longTextView6.setOnCollapseListener(new e0(this));
        }
        LongTextView longTextView7 = this.f342489g;
        if (longTextView7 != null) {
            longTextView7.setOnExpandListener(new f0(this));
        }
        LongTextView longTextView8 = this.f342489g;
        if (longTextView8 != null) {
            longTextView8.setSuffixOnClickListener(new g0(this));
        }
        LongTextView longTextView9 = this.f342489g;
        if (longTextView9 == null || (tvLongText2 = longTextView9.getTvLongText()) == null) {
            return;
        }
        tvLongText2.setTextSize(0, s().getResources().getDimensionPixelSize(R.dimen.abz));
    }

    public void B() {
        EmojiStatusView emojiStatusView = this.S;
        if (emojiStatusView != null) {
            emojiStatusView.setVisibility(8);
        }
        b64.f fVar = this.Q;
        if (fVar != null) {
            e64.z zVarE0 = fVar.E0();
            String str = zVarE0.f219395d;
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.k0) ((v5) bv4.n0.c(v5.class))).fa(zVarE0.f219395d);
            if (iEmojiInfoFa == null) {
                iEmojiInfoFa = o54.a.a(zVarE0);
            }
            EmojiStatusView emojiStatusView2 = this.S;
            if (emojiStatusView2 != null) {
                emojiStatusView2.setEmojiInfo(iEmojiInfoFa);
            }
            EmojiStatusView emojiStatusView3 = this.S;
            if (emojiStatusView3 == null) {
                return;
            }
            emojiStatusView3.setVisibility(0);
        }
    }

    public void D() {
        K();
    }

    public final boolean F() {
        s44.h0 h0VarK = k();
        if (h0VarK != null ? h0VarK.l() : true) {
            TextView textView = this.Z;
            CharSequence text = textView != null ? textView.getText() : null;
            if (!(text == null || wk5.n0.K(text))) {
                return true;
            }
        }
        return false;
    }

    public boolean G() {
        b64.f fVar = this.Q;
        if (fVar != null) {
            String str = fVar.E0().f219395d;
            if (!(str == null || wk5.n0.K(str))) {
                return true;
            }
        }
        return false;
    }

    public final void H(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (view.getVisibility() == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "hide", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "hide", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void I() {
        J(8);
    }

    public final void J(int i16) {
        EmojiStatusView emojiStatusView = this.S;
        if (emojiStatusView != null) {
            H(emojiStatusView, i16);
        }
        TextView textView = this.f342499q;
        if (textView != null) {
            H(textView, i16);
        }
        LinearLayout linearLayout = this.f342501r;
        if (linearLayout != null) {
            H(linearLayout, i16);
        }
        View view = this.f342509v;
        if (view != null) {
            H(view, i16);
        }
        TextView textView2 = this.Z;
        if (textView2 != null) {
            H(textView2, i16);
        }
    }

    public boolean K() {
        return false;
    }

    public final boolean L(e64.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        String strD = n54.a.d(o0Var);
        return !(strD == null || wk5.n0.K(strD));
    }

    public final void M(ImageView iv5, b64.f info) {
        boolean zD;
        Object next;
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(info, "info");
        s44.f1 f1Var = this.f342486d;
        if (f1Var.f351826g == 9) {
            Iterator it = r44.f0.f341985a.H().n(p64.f1.a()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((b64.f) next).field_StatusID, info.field_StatusID)) {
                        break;
                    }
                }
            }
            b64.f fVar = (b64.f) next;
            int i16 = f1Var.f351826g;
            zD = fVar != null ? com.tencent.mm.plugin.textstatus.ui.c.d(info, k()) : com.tencent.mm.plugin.textstatus.ui.c.c(info, k());
        } else {
            zD = com.tencent.mm.plugin.textstatus.ui.c.d(info, k());
        }
        p64.f0.f325331a.l(info.field_StatusID);
        if (!zD) {
            iv5.setVisibility(8);
        } else {
            iv5.setVisibility(0);
            p64.f.Q(p64.i.a(), iv5, info.field_IconID, null, null, null, 28, null);
        }
    }

    public void N() {
        r().setTag(null);
    }

    public final void O(int i16) {
        StringBuilder sb6 = new StringBuilder("removeWeakSceneEndListener: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(this.f342492l1 != null);
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
        n1 n1Var = this.f342492l1;
        if (n1Var != null) {
            rg0.j1.d().s(i16, n1Var);
        }
        this.f342492l1 = null;
    }

    public final void P(int i16) {
        f64.o.g(f64.o.f226133a, s(), 87L, null, null, 0L, 0L, 0L, 0L, Integer.valueOf(i16 <= (G() ? 1 : 3) ? 2 : 1), null, 0L, 1788, null);
    }

    public void Q() {
        com.tencent.mm.plugin.textstatus.ui.e0 e0Var;
        if (this.f342486d.f351826g == 8) {
            x(true);
        }
        WeakReference weakReference = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).f268621d;
        if (weakReference != null && (e0Var = (com.tencent.mm.plugin.textstatus.ui.e0) weakReference.get()) != null) {
            e0Var.dismiss();
        }
        Intent intent = new Intent();
        b64.f fVar = this.Q;
        intent.putExtra("key_username", fVar != null ? fVar.field_UserName : null);
        intent.putExtra("key_way", 8);
        intent.putExtra("pay_channel", 11);
        oq4.l.j(s(), "luckymoney", ".ui.LuckyMoneyNewYearSendUIV2", intent, null);
        f64.o.g(f64.o.f226133a, s(), 45L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        LuckyMoneyNewYearReportStruct luckyMoneyNewYearReportStruct = new LuckyMoneyNewYearReportStruct();
        luckyMoneyNewYearReportStruct.f55871e = 1L;
        luckyMoneyNewYearReportStruct.f55870d = 18L;
        luckyMoneyNewYearReportStruct.k();
    }

    public boolean R(boolean z16, boolean z17) throws JSONException, Resources.NotFoundException {
        boolean z18;
        b64.f fVar = this.Q;
        if (fVar == null || kotlin.jvm.internal.o.b(tf1.a.a(), this.f342490h)) {
            return false;
        }
        Object tag = r().getTag();
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if ((bool != null ? bool.booleanValue() : false) == z16) {
            return false;
        }
        s44.f1 f1Var = this.f342486d;
        f64.o oVar = f64.o.f226133a;
        if (z16) {
            Z(true);
            String field_TopicId = fVar.field_TopicId;
            kotlin.jvm.internal.o.f(field_TopicId, "field_TopicId");
            String field_StatusID = fVar.field_StatusID;
            kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
            rg0.j1.d().g(new t54.j(field_TopicId, field_StatusID, this.f342490h, 0, 1));
            if (z17) {
                StatusLikeUIChangeEvent statusLikeUIChangeEvent = new StatusLikeUIChangeEvent();
                vx vxVar = statusLikeUIChangeEvent.f52207g;
                vxVar.f214414a = true;
                vxVar.f214415b = fVar.field_UserName;
                vxVar.f214416c = fVar.field_StatusID;
                statusLikeUIChangeEvent.e();
                f64.o.g(oVar, s(), 15L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
                z18 = true;
            } else {
                z18 = true;
                f64.o.g(oVar, s(), 13L, "1", fVar, 0L, 0L, 0L, 0L, null, null, f1Var.f351826g, 1008, null);
            }
        } else {
            String field_TopicId2 = fVar.field_TopicId;
            kotlin.jvm.internal.o.f(field_TopicId2, "field_TopicId");
            String field_StatusID2 = fVar.field_StatusID;
            kotlin.jvm.internal.o.f(field_StatusID2, "field_StatusID");
            rg0.j1.d().g(new t54.j(field_TopicId2, field_StatusID2, this.f342490h, 1, 1));
            Z(false);
            f64.o.g(oVar, s(), 12L, null, fVar, 0L, 0L, 0L, 0L, null, null, f1Var.f351826g, 1012, null);
            z18 = true;
        }
        if (z16) {
            r().performHapticFeedback(0, 3);
        }
        return z18;
    }

    public final void S(boolean z16) {
        if (!z16) {
            View view = this.L;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ViewGroup viewGroup = this.M;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view2 = this.N;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.L;
        if (view3 instanceof ViewStub) {
            kotlin.jvm.internal.o.e(view3, "null cannot be cast to non-null type android.view.ViewStub");
            View viewInflate = ((ViewStub) view3).inflate();
            this.L = viewInflate;
            if (this.N != null && viewInflate != null) {
                wj.d(viewInflate, nk.c(s()) + is4.a.b(s(), 30));
            }
        }
        View view4 = this.L;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup2 = this.M;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        View view5 = this.N;
        if (view5 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "showErrorImpl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void T(Context context, b64.f fVar) {
        kotlin.jvm.internal.o.g(context, "context");
        String str = fVar != null ? fVar.field_UserName : null;
        if (str == null ? false : kotlin.jvm.internal.o.b(str, tf1.a.a())) {
            LayoutInflater.from(context);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            g4 g4Var = new g4(context);
            new g4(context);
            s0 s0Var = new s0(context, fVar);
            u0 u0Var = new u0(this, context, fVar);
            i1Var.A = new v0(context, fVar, this);
            w0 w0Var = w0.f342605d;
            i1Var.f198453d = w0Var;
            g4Var.clear();
            g4 g4Var2 = new g4(context);
            s0Var.onCreateMMMenu(g4Var2);
            if (g4Var2.z()) {
                m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                return;
            }
            i1Var.f198461i = s0Var;
            i1Var.f198469q = u0Var;
            i1Var.f198453d = w0Var;
            i1Var.E = null;
            i1Var.u();
        }
    }

    public boolean U() {
        return true;
    }

    public final void V() {
        View view = this.f342509v;
        if (view != null) {
            view.post(new d1(this));
        }
    }

    public void W() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i16;
        if (!r1.i()) {
            View view = this.f342515z;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        b64.f fVar = this.Q;
        if (fVar == null) {
            return;
        }
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", "updateCommentBtn: " + kotlin.jvm.internal.o.b(this.f342490h, tf1.a.a()), null);
        if (!kotlin.jvm.internal.o.b(this.f342490h, tf1.a.a())) {
            View view2 = this.f342515z;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView = this.f342511x;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view3 = this.f342515z;
            if (view3 != null) {
                view3.setBackground(s().getResources().getDrawable(R.drawable.b6p));
            }
            TextView textView = this.E;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView2 = this.f342511x;
            if (imageView2 != null) {
                Drawable drawable = s().getResources().getDrawable(R.raw.icon_commment_status);
                gk.f(drawable, s().getResources().getColor(R.color.an));
                imageView2.setImageDrawable(drawable);
            }
            View view4 = this.f342515z;
            if (view4 != null) {
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.c9));
                    View view5 = this.f342515z;
                    if (view5 == null) {
                        return;
                    }
                    view5.setLayoutParams(marginLayoutParams);
                    return;
                }
                return;
            }
            return;
        }
        s44.f1 f1Var = this.f342486d;
        if (f1Var.k(262144)) {
            i16 = fVar.field_CommentCount;
        } else {
            j54.a aVarH = r44.f0.f341985a.H();
            String field_StatusID = fVar.field_StatusID;
            kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
            b64.f fVarR = aVarH.r(field_StatusID);
            i16 = fVarR != null ? fVarR.field_CommentCount : 0;
        }
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", "updateCommentBtn: commentNum:" + i16 + " isShowHistoryCommentCount\uff1a" + f1Var.k(262144) + " info.field_CommentCount:" + fVar.field_CommentCount, null);
        TextView textView2 = this.E;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i16));
        }
        TextView textView3 = this.E;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        ImageView imageView3 = this.f342511x;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        View view6 = this.f342515z;
        if (view6 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateCommentBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = this.f342515z;
        if (view7 != null) {
            view7.setBackground(null);
        }
        View view8 = this.f342515z;
        if (view8 != null) {
            ViewGroup.LayoutParams layoutParams2 = view8.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bn));
                View view9 = this.f342515z;
                if (view9 != null) {
                    view9.setLayoutParams(marginLayoutParams2);
                }
            }
            ImageView imageView4 = this.f342511x;
            Object layoutParams3 = imageView4 != null ? imageView4.getLayoutParams() : null;
            marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bn));
                marginLayoutParams.setMarginEnd(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl));
                ImageView imageView5 = this.f342511x;
                if (imageView5 != null) {
                    imageView5.setLayoutParams(marginLayoutParams);
                }
            }
        }
        ImageView imageView6 = this.f342511x;
        if (imageView6 != null) {
            Drawable drawable2 = s().getResources().getDrawable(R.raw.icons_outlined_comment);
            gk.f(drawable2, s().getResources().getColor(R.color.an));
            imageView6.setImageDrawable(drawable2);
        }
    }

    public void Y() {
        LinearLayout.LayoutParams layoutParams;
        b64.f fVar = this.Q;
        if (fVar == null) {
            return;
        }
        m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", "updateLikeNum: " + kotlin.jvm.internal.o.b(this.f342490h, tf1.a.a()), null);
        if (kotlin.jvm.internal.o.b(this.f342490h, tf1.a.a())) {
            View view = this.f342513y;
            if (view != null) {
                view.setBackground(null);
            }
            if (this.f342486d.f351828i) {
                r44.f0.f341985a.k();
            }
            w().setText(String.valueOf(fVar.field_LikeCount + fVar.field_referenceCount));
            w().setVisibility(0);
            r().setVisibility(0);
            View view2 = this.f342513y;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f342513y;
            if (view3 != null) {
                view3.setBackground(null);
            }
            ImageView imageViewR = r();
            Drawable drawable = s().getResources().getDrawable(R.raw.finder_outlined_like_private_status);
            gk.f(drawable, s().getResources().getColor(R.color.an));
            imageViewR.setImageDrawable(drawable);
            ViewGroup.LayoutParams layoutParams2 = r().getLayoutParams();
            layoutParams = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams != null) {
                layoutParams.setMarginEnd(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl));
                r().setLayoutParams(layoutParams);
            }
        } else {
            View view4 = this.f342513y;
            if (view4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic", "updateLikeNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.f342513y;
            if (view5 != null) {
                view5.setBackground(s().getResources().getDrawable(R.drawable.b6p));
            }
            boolean zU = r44.f0.f341985a.u(fVar.field_StatusID);
            w().setText(s().getString(R.string.jw5));
            w().setVisibility(8);
            StringBuilder sb6 = new StringBuilder("update like num : tag=");
            sb6.append(r().getTag());
            sb6.append(" isLike=");
            sb6.append(zU);
            sb6.append(" tvnick=");
            TextView textView = this.H;
            CharSequence text = textView != null ? textView.getText() : null;
            if (text == null) {
                text = "";
            }
            sb6.append((Object) text);
            m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
            r().setTag(Boolean.valueOf(zU));
            X(fVar, zU);
            if (zU) {
                ImageView imageViewR2 = r();
                Drawable drawable2 = s().getResources().getDrawable(R.raw.icon_filled_awesome_status);
                gk.f(drawable2, s().getResources().getColor(R.color.Red_100));
                imageViewR2.setImageDrawable(drawable2);
            } else {
                ImageView imageViewR3 = r();
                Drawable drawable3 = s().getResources().getDrawable(R.raw.icon_filled_awesome_status);
                gk.f(drawable3, s().getResources().getColor(R.color.an));
                imageViewR3.setImageDrawable(drawable3);
            }
            ViewGroup.LayoutParams layoutParams3 = r().getLayoutParams();
            layoutParams = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.setMarginEnd(a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bn));
                r().setLayoutParams(layoutParams);
            }
        }
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
        if (p0Var != null) {
            p0Var.f219289g = r().getVisibility() == 0 ? "1" : "0";
        }
        E();
    }

    public void f() {
        b64.f fVar = this.Q;
        if (fVar != null) {
            s44.m0 m0Var = this.f342504s1;
            if (m0Var != null) {
                m0Var.a(4, null);
            }
            e64.o0 o0VarX = ja0.i0.x(fVar, false, 1, null);
            String str = this.f342490h;
            Bundle bundle = new Bundle();
            bundle.putString("userName", str);
            bundle.putInt("STATUS_EXPOSED_SCENE", this.f342486d.f351826g);
            Context contextS = s();
            n54.a.d(o0VarX);
            s44.h0 h0VarK = k();
            if (h0VarK != null) {
                h0VarK.d(contextS, bundle);
            }
            f64.o.g(f64.o.f226133a, s(), 23L, null, this.Q, 0L, 0L, 0L, 0L, null, null, r2.f351826g, 1012, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x07e5  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.view.View$OnClickListener, java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v5, types: [s44.f1] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v46, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v62, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v64, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v70, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r1v78, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r37v0, types: [r54.e1] */
    @Override // r54.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(java.lang.String r38, b64.f r39, e64.u0 r40) {
        /*
            Method dump skipped, instructions count: 2058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r54.e1.j(java.lang.String, b64.f, e64.u0):boolean");
    }

    @Override // r54.h1
    public void l(di5.a aVar) {
        this.f342502r1 = aVar;
    }

    @Override // r54.h1
    public m1 m() {
        int i16 = this.f342486d.f351826g;
        if (i16 != 4 && i16 != 5) {
            return m1.f342563d;
        }
        Context contextS = s();
        d05.z zVar = d05.z.f207384a;
        if (!(contextS instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        TextStatusCardFeedUIC textStatusCardFeedUIC = (TextStatusCardFeedUIC) zVar.a((AppCompatActivity) contextS).a(TextStatusCardFeedUIC.class);
        return textStatusCardFeedUIC != null ? textStatusCardFeedUIC.f163844u : false ? m1.f342564e : m1.f342565f;
    }

    @Override // r54.h1
    public void n(View contentView) {
        View view;
        kotlin.jvm.internal.o.g(contentView, "contentView");
        Context context = contentView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f342488f = context;
        this.f342487e = (TextView) contentView.findViewById(R.id.oq8);
        this.f342491i = (TextView) contentView.findViewById(R.id.opk);
        this.f342489g = (LongTextView) contentView.findViewById(R.id.om7);
        this.f342499q = (TextView) contentView.findViewById(R.id.ooq);
        View viewFindViewById = contentView.findViewById(R.id.b0s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f342510w = (ImageView) viewFindViewById;
        this.f342511x = (ImageView) contentView.findViewById(R.id.b07);
        this.f342513y = contentView.findViewById(R.id.hx6);
        this.f342515z = contentView.findViewById(R.id.hw3);
        this.A = contentView.findViewById(R.id.hy7);
        this.B = (ImageView) contentView.findViewById(R.id.h7m);
        this.C = (TextView) contentView.findViewById(R.id.opx);
        View viewFindViewById2 = contentView.findViewById(R.id.onw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.D = (TextView) viewFindViewById2;
        this.E = (TextView) contentView.findViewById(R.id.olu);
        this.f342493m = (ImageView) contentView.findViewById(R.id.ovl);
        this.f342494n = (ImageView) contentView.findViewById(R.id.hkk);
        this.f342495o = (ImageView) contentView.findViewById(R.id.hnr);
        TextView textView = (TextView) contentView.findViewById(R.id.ol_);
        this.Z = textView;
        if (textView != null) {
            t05.c.f360109a.b(textView, 1);
        }
        this.f342496p = contentView.findViewById(R.id.hvz);
        this.f342501r = (LinearLayout) contentView.findViewById(R.id.hvr);
        this.f342503s = (LinearLayout) contentView.findViewById(R.id.hvj);
        this.f342505t = (ImageView) contentView.findViewById(R.id.hko);
        this.f342507u = (TextView) contentView.findViewById(R.id.ol8);
        this.F = (ImageView) contentView.findViewById(R.id.hmy);
        this.G = contentView.findViewById(R.id.r5x);
        this.H = (TextView) contentView.findViewById(R.id.ood);
        this.f342485J = contentView.findViewById(R.id.hxh);
        this.I = (TextView) contentView.findViewById(R.id.oof);
        this.K = (FrameLayout) contentView.findViewById(R.id.hvs);
        this.M = (ViewGroup) contentView.findViewById(R.id.rvr);
        this.L = contentView.findViewById(R.id.rjs);
        this.N = contentView.findViewById(R.id.hvp);
        this.f342497p0 = contentView.findViewById(R.id.owc);
        this.P = contentView.findViewById(R.id.hwc);
        this.S = (EmojiStatusView) contentView.findViewById(R.id.det);
        this.f342509v = contentView.findViewById(R.id.owe);
        this.U = (FlowLayout) contentView.findViewById(R.id.g9e);
        this.V = contentView.findViewById(R.id.ow_);
        this.Y = contentView.findViewById(R.id.jc7);
        LinearLayout linearLayout = this.f342501r;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new l0(this));
        }
        View view2 = this.f342485J;
        if (view2 != null) {
            view2.setOnClickListener(new m0(this));
        }
        this.T = (ViewGroup) contentView.findViewById(R.id.hx9);
        TextView textView2 = (TextView) contentView.findViewById(R.id.oo0);
        oj.p0(textView2 != null ? textView2.getPaint() : null);
        ViewGroup viewGroup = this.T;
        if (viewGroup != null) {
            viewGroup.setBackground(new l64.a(0.5f, is4.a.d(a3.f181960a, R.color.BW_100_Alpha_0_2)));
        }
        this.f342512x0 = contentView.findViewById(R.id.r9h);
        this.f342514y0 = contentView.findViewById(R.id.r9i);
        if ((vs4.c.a() || v9.f182561c) && (view = this.A) != null) {
            view.setOnLongClickListener(new n0(this));
        }
        this.W = (TextView) contentView.findViewById(R.id.s9e);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        boolean z17 = true;
        int i18 = 0;
        if (n1Var instanceof t54.b) {
            ((t54.b) n1Var).getClass();
            O(5293);
            if (i16 != 0 || i17 != 0) {
                tw4.e1.r(s(), s().getString(R.string.jv3), "");
                z17 = false;
            }
            s44.m0 m0Var = this.f342508u1;
            if (m0Var != null) {
                m0Var.a(0, Boolean.valueOf(z17));
            }
        } else if (n1Var instanceof t54.a) {
            t54.a aVar = (t54.a) n1Var;
            aVar.getClass();
            O(5967);
            if (i16 == 0 && i17 == 0) {
                z16 = true;
            } else {
                String str2 = aVar.f361596d;
                b64.f fVar = this.Q;
                if (kotlin.jvm.internal.o.b(str2, fVar != null ? fVar.field_StatusID : null)) {
                    tw4.e1.r(s(), s().getString(R.string.jv3), "");
                }
                z16 = false;
            }
            StringBuilder sb6 = new StringBuilder("onSceneEnd: DeleteSelfHistory isSucc=");
            sb6.append(z16);
            sb6.append(", statusid=");
            sb6.append(aVar.f361596d);
            sb6.append(", page=");
            s44.f1 f1Var = this.f342486d;
            sb6.append(f1Var.f351826g);
            sb6.append(", netscene=");
            sb6.append(aVar.f361597e);
            m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
            if (z16) {
                int i19 = f1Var.f351826g;
                if (i19 == 9) {
                    int i26 = aVar.f361597e;
                    if (i26 == 2) {
                        Context contextS = s();
                        d05.z zVar = d05.z.f207384a;
                        if (!(contextS instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((cb) zVar.a((AppCompatActivity) contextS).a(cb.class)).C3(aVar.f361596d);
                        t54.d0 d0Var = t54.e0.f361620c;
                        String statusId = aVar.f361596d;
                        kotlin.jvm.internal.o.g(statusId, "statusId");
                        m2.j("MicroMsg.TopicSelfItemHelper", "deleteCacheWithStatusId >> ".concat(statusId), null);
                        d0Var.a(statusId);
                        m2.j("MicroMsg.TopicSelfItemHelper", "deleteHistoryTopicCacheWithStatusId >> ".concat(statusId), null);
                        int size = t54.e0.f361622e.size();
                        while (true) {
                            if (i18 >= size) {
                                break;
                            }
                            LinkedList linkedList = t54.e0.f361622e;
                            if (kotlin.jvm.internal.o.b(((b64.f) linkedList.get(i18)).field_StatusID, statusId)) {
                                linkedList.remove(i18);
                                break;
                            }
                            i18++;
                        }
                    } else if (i26 == 1) {
                        int iE = kc.e();
                        Context contextS2 = s();
                        d05.z zVar2 = d05.z.f207384a;
                        if (!(contextS2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        cb cbVar = (cb) zVar2.a((AppCompatActivity) contextS2).a(cb.class);
                        String statusId2 = aVar.f361596d;
                        cbVar.getClass();
                        kotlin.jvm.internal.o.g(statusId2, "statusId");
                        Activity context = cbVar.getContext();
                        kotlin.jvm.internal.o.g(context, "context");
                        d05.z zVar3 = d05.z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        t1 t1VarB3 = ((TextStatusCardFeedUIC) zVar3.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class)).B3();
                        if (t1VarB3 != null) {
                            t1VarB3.e(statusId2, iE);
                        }
                        t54.d0 d0Var2 = t54.e0.f361620c;
                        String statusId3 = aVar.f361596d;
                        kotlin.jvm.internal.o.g(statusId3, "statusId");
                        m2.j("MicroMsg.TopicSelfItemHelper", "markHistoryTopicCacheExpired " + statusId3 + ", " + iE, null);
                        int size2 = t54.e0.f361622e.size();
                        while (true) {
                            if (i18 >= size2) {
                                break;
                            }
                            LinkedList linkedList2 = t54.e0.f361622e;
                            if (kotlin.jvm.internal.o.b(((b64.f) linkedList2.get(i18)).field_StatusID, statusId3)) {
                                ((b64.f) linkedList2.get(i18)).field_ExpireTime = iE;
                                break;
                            }
                            i18++;
                        }
                    }
                } else if (i19 == 8) {
                    Context contextS3 = s();
                    d05.z zVar4 = d05.z.f207384a;
                    if (!(contextS3 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((cb) zVar4.a((AppCompatActivity) contextS3).a(cb.class)).C3(aVar.f361596d);
                }
            }
        }
        r3 r3Var = this.R;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // r54.h1
    public void p() {
    }

    @Override // r54.h1
    public void q() {
        s44.h0 h0Var = this.f342498p1;
        if (h0Var != null) {
            h0Var.n();
        }
        this.f342498p1 = null;
        this.f342500q1 = null;
    }

    public final ImageView r() {
        ImageView imageView = this.f342510w;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("btnLike");
        throw null;
    }

    public final Context s() {
        Context context = this.f342488f;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0011  */
    @Override // r54.h1
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public s44.h0 k() {
        /*
            r6 = this;
            b64.f r0 = r6.Q
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto Lc
            e64.o0 r0 = ja0.i0.x(r0, r2, r1, r3)
            goto Ld
        Lc:
            r0 = r3
        Ld:
            s44.h0 r4 = r6.f342498p1
            if (r4 != 0) goto L13
        L11:
            r1 = r2
            goto L23
        L13:
            e64.o0 r4 = r6.f342500q1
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
            java.lang.String r5 = "MicroMsg.TextStatus.BaseStatusLoadLogic"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r1, r4, r2)
            r1 = r3
        L3b:
            r6.f342498p1 = r1
            if (r1 == 0) goto L58
            b64.f r2 = r6.Q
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
            r6.f342500q1 = r0
            java.lang.Class<z80.e> r0 = z80.e.class
            bv4.m r0 = bv4.n0.c(r0)
            z80.e r0 = (z80.e) r0
            android.content.Context r1 = r6.s()
            java.lang.Class<e64.p0> r2 = e64.p0.class
            y80.e r0 = (y80.e) r0
            r4 = 9
            com.tencent.mm.protobuf.f r0 = r0.ya(r1, r4, r2)
            e64.p0 r0 = (e64.p0) r0
            if (r0 == 0) goto L7e
            s44.h0 r1 = r6.f342498p1
            if (r1 == 0) goto L7c
            java.lang.String r3 = r1.h()
        L7c:
            r0.f219296q = r3
        L7e:
            s44.h0 r0 = r6.f342498p1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r54.e1.k():s44.h0");
    }

    public long u(int i16) {
        if (i16 != 6) {
            return 0L;
        }
        View view = this.V;
        if (view != null && view.getVisibility() == 0) {
            return 1L;
        }
        View view2 = this.f342497p0;
        return view2 != null && view2.getVisibility() == 0 ? 1L : 2L;
    }

    public final s44.d1 v(boolean z16) {
        s44.d1 d1Var = new s44.d1();
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
        if (p0Var != null) {
            d1Var.f218984h = p0Var.f219286d;
        }
        m1 m1VarM = m();
        boolean z17 = this.Q != null;
        long j16 = 3;
        if (m1VarM == m1.f342563d) {
            if (z16) {
                j16 = 24;
            } else if (z17) {
                j16 = 23;
            }
        } else if (z16) {
            j16 = 6;
        } else if (z17) {
            j16 = 4;
        }
        d1Var.f218985i = j16;
        try {
            f64.c cVar = new f64.c();
            b64.f fVar = this.Q;
            String str = fVar != null ? fVar.field_StatusID : null;
            if (str == null) {
                str = "";
            }
            cVar.m(str);
            int i16 = this.f342486d.f351826g;
            int i17 = 5;
            if (i16 != 5) {
                i17 = 8;
                if (i16 != 8) {
                    i17 = -1;
                }
            }
            cVar.k(i17);
            d1Var.D = cVar.toJson().toString();
        } catch (Exception e16) {
            m2.n("MicroMsg.TextStatus.BaseStatusLoadLogic", e16, "Error", new Object[0]);
        }
        return d1Var;
    }

    public final TextView w() {
        TextView textView = this.D;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("tvLikeNum");
        throw null;
    }

    public final void x(boolean z16) {
        Intent intent = new Intent();
        b64.f fVar = this.Q;
        intent.putExtra("Chat_User", fVar != null ? fVar.field_UserName : null);
        intent.putExtra("Chat_Mode", 1);
        intent.putExtra("finish_direct", z16);
        oq4.l.j(s(), "luckymoney", "com.tencent.mm.ui.chatting.ChattingUI", intent, null);
    }

    public void y(b64.f info) {
        TextView textView;
        TextView textView2;
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = false;
        e64.o0 o0VarX = ja0.i0.x(info, false, 1, null);
        if (L(o0VarX)) {
            StringBuilder sb6 = new StringBuilder("[handleBrand] ");
            String strC = n54.a.c(o0VarX);
            sb6.append(strC == null || wk5.n0.K(strC));
            sb6.append(',');
            sb6.append(n54.a.e(o0VarX));
            m2.j("MicroMsg.TextStatus.BaseStatusLoadLogic", sb6.toString(), null);
            LinearLayout linearLayout = this.f342501r;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView3 = this.f342507u;
            if (textView3 != null) {
                textView3.setText(n54.a.e(o0VarX));
            }
            s44.h0 h0VarK = k();
            FrameLayout frameLayout = this.K;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            if (h0VarK != null && h0VarK.p(this.K)) {
                FrameLayout frameLayout2 = this.K;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                ImageView imageView = this.f342505t;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                FrameLayout frameLayout3 = this.K;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                String strC2 = n54.a.c(o0VarX);
                if (strC2 == null || wk5.n0.K(strC2)) {
                    ImageView imageView2 = this.f342505t;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                } else {
                    ImageView imageView3 = this.f342505t;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                        vu0.a.b().g(n54.a.c(o0VarX), imageView3);
                        imageView3.setOutlineProvider(new b2(0.5f));
                        imageView3.setClipToOutline(true);
                    }
                }
            }
        } else {
            LinearLayout linearLayout2 = this.f342501r;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        LinearLayout linearLayout3 = this.f342501r;
        if ((linearLayout3 != null && linearLayout3.getVisibility() == 0) && (textView2 = this.f342499q) != null) {
            textView2.getVisibility();
        }
        LinearLayout linearLayout4 = this.f342501r;
        if (linearLayout4 != null && linearLayout4.getVisibility() == 0) {
            z16 = true;
        }
        if (z16 || (textView = this.f342499q) == null) {
            return;
        }
        textView.getVisibility();
    }

    public void z() {
        s44.h0 h0VarK = k();
        TextView textView = this.Z;
        if (textView != null) {
            textView.setText(h0VarK != null ? h0VarK.i() : null);
        }
        TextView textView2 = this.Z;
        if (textView2 == null) {
            return;
        }
        CharSequence text = textView2 != null ? textView2.getText() : null;
        textView2.setVisibility(text == null || wk5.n0.K(text) ? 8 : 0);
    }
}
