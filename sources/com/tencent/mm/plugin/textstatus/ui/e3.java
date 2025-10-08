package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class e3 implements s44.n0, s44.p0, View.OnClickListener {
    public b64.f A;
    public final FrameLayout B;
    public final r54.h1 C;
    public final View D;
    public final View E;
    public final ViewGroup F;
    public final TextView G;
    public final TextView H;
    public final ViewGroup I;

    /* renamed from: J */
    public final View f163921J;
    public final View K;
    public final View L;
    public MMTPEffectVideoLayout M;
    public final FrameLayout N;
    public final FrameLayout P;
    public final View Q;
    public final TextView R;
    public final View S;
    public final View T;
    public final View U;
    public final View V;
    public final View W;
    public final View X;
    public final oc Y;
    public boolean Z;

    /* renamed from: d */
    public final s44.f1 f163922d;

    /* renamed from: e */
    public final String f163923e;

    /* renamed from: f */
    public final oh5.g f163924f;

    /* renamed from: g */
    public final oh5.g f163925g;

    /* renamed from: h */
    public final oh5.g f163926h;

    /* renamed from: i */
    public final float f163927i;

    /* renamed from: l1 */
    public String f163928l1;

    /* renamed from: m */
    public final View f163929m;

    /* renamed from: n */
    public final Context f163930n;

    /* renamed from: o */
    public final LongTextView f163931o;

    /* renamed from: p */
    public String f163932p;

    /* renamed from: p0 */
    public final View.OnAttachStateChangeListener f163933p0;

    /* renamed from: p1 */
    public long f163934p1;

    /* renamed from: q */
    public String f163935q;

    /* renamed from: q1 */
    public final s44.m0 f163936q1;

    /* renamed from: r */
    public final View f163937r;

    /* renamed from: r1 */
    public e64.o0 f163938r1;

    /* renamed from: s */
    public final ImageView f163939s;

    /* renamed from: s1 */
    public y45.r f163940s1;

    /* renamed from: t */
    public final View f163941t;

    /* renamed from: t1 */
    public final a3 f163942t1;

    /* renamed from: u */
    public final View f163943u;

    /* renamed from: u1 */
    public s44.m0 f163944u1;

    /* renamed from: v */
    public final View f163945v;

    /* renamed from: v1 */
    public ho4.j0 f163946v1;

    /* renamed from: w */
    public final ImageView f163947w;

    /* renamed from: x */
    public final ImageView f163948x;

    /* renamed from: x0 */
    public s44.e1 f163949x0;

    /* renamed from: y */
    public final View f163950y;

    /* renamed from: y0 */
    public String f163951y0;

    /* renamed from: z */
    public final TextView f163952z;

    public e3(Context context, s44.f1 showParam) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(showParam, "showParam");
        this.f163922d = showParam;
        this.f163923e = "MicroMsg.TextStatus.StatusCardView@" + hashCode();
        this.f163924f = oh5.h.a(w2.f164412d);
        this.f163925g = oh5.h.a(x2.f164431d);
        this.f163926h = oh5.h.a(new y2(this));
        this.f163927i = 1.7777778f;
        boolean z16 = false;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cyp, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f163929m = viewInflate;
        this.f163930n = context;
        this.f163935q = "";
        oc ocVar = new oc(s());
        this.Y = ocVar;
        v2 v2Var = new v2(this);
        this.f163933p0 = v2Var;
        this.f163949x0 = s44.e1.NONE;
        r54.e1 e1Var = new r54.e1(showParam);
        this.C = e1Var;
        e1Var.n(viewInflate);
        e1Var.f342502r1 = new r2(this);
        e1Var.f342508u1 = new s2();
        TextView textView = (TextView) viewInflate.findViewById(R.id.opk);
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(context, R.dimen.b3));
        }
        this.f163931o = (LongTextView) viewInflate.findViewById(R.id.om7);
        this.f163947w = (ImageView) viewInflate.findViewById(R.id.b0s);
        this.f163948x = (ImageView) viewInflate.findViewById(R.id.h7m);
        View viewFindViewById = viewInflate.findViewById(R.id.onw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.ope);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        this.f163937r = viewInflate.findViewById(R.id.hvn);
        this.f163939s = (ImageView) viewInflate.findViewById(R.id.hkk);
        this.f163941t = viewInflate.findViewById(R.id.hnr);
        this.K = viewInflate.findViewById(R.id.hmt);
        this.L = viewInflate.findViewById(R.id.ow3);
        this.B = (FrameLayout) viewInflate.findViewById(R.id.hyw);
        this.f163943u = viewInflate.findViewById(R.id.hvz);
        this.f163945v = viewInflate.findViewById(R.id.hvp);
        this.N = (FrameLayout) viewInflate.findViewById(R.id.hyd);
        this.P = (FrameLayout) viewInflate.findViewById(R.id.hyc);
        View viewFindViewById2 = viewInflate.findViewById(R.id.b03);
        this.D = viewFindViewById2;
        this.E = viewInflate.findViewById(R.id.b0y);
        this.f163950y = viewInflate.findViewById(R.id.owd);
        this.f163952z = (TextView) viewInflate.findViewById(R.id.oqc);
        this.F = (ViewGroup) viewInflate.findViewById(R.id.hye);
        this.G = (TextView) viewInflate.findViewById(R.id.om5);
        this.H = (TextView) viewInflate.findViewById(R.id.oqx);
        this.I = (ViewGroup) viewInflate.findViewById(R.id.hxg);
        this.f163921J = viewInflate.findViewById(R.id.hmy);
        this.Q = viewInflate.findViewById(R.id.qpo);
        this.S = viewInflate.findViewById(R.id.qi1);
        this.R = (TextView) viewInflate.findViewById(R.id.qi2);
        this.T = viewInflate.findViewById(R.id.r9p);
        this.U = viewInflate.findViewById(R.id.qkr);
        this.V = viewInflate.findViewById(R.id.r_b);
        this.W = viewInflate.findViewById(R.id.qql);
        this.X = viewInflate.findViewById(R.id.rbo);
        if (showParam.k(128)) {
            viewInflate.setOutlineProvider(new p64.z1(true, true, is4.a.a(context, 12.0f)));
            viewInflate.setClipToOutline(true);
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        TextStatusCardFeedUIC textStatusCardFeedUIC = (TextStatusCardFeedUIC) c1VarA;
        if (showParam.k(32) && textStatusCardFeedUIC.f163830d) {
            z16 = true;
        }
        X2(z16);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new t2(this));
        }
        viewInflate.addOnAttachStateChangeListener(v2Var);
        ocVar.f164226e = new u2(this, context);
        this.f163951y0 = "";
        this.f163928l1 = "";
        this.f163936q1 = new z2(this);
        this.f163942t1 = new a3(this);
    }

    public final void l() throws JSONException {
        if (this.f163922d.f351826g == 6) {
            View view = this.f163929m;
            Object tag = view.getTag(R.id.nwo);
            e64.n1 n1Var = tag instanceof e64.n1 ? (e64.n1) tag : null;
            if (n1Var != null) {
                int i16 = TextStatusDetailActivity.f163563r;
                Context context = this.f163930n;
                kotlin.jvm.internal.o.g(context, "context");
                Intent intent = new Intent(context, (Class<?>) TextStatusDetailActivity.class);
                intent.putExtra("history_item", n1Var.toByteArray());
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDetailActivity$Companion", "start", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusHistory;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusDetailActivity$Companion", "start", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusHistory;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            Object tag2 = view.getTag(R.id.nwq);
            f64.o.g(f64.o.f226133a, this.f163930n, 27L, null, this.A, 0L, 0L, (tag2 instanceof Integer ? (Integer) tag2 : null) != null ? r4.intValue() : 0, 0L, null, null, 0L, 1972, null);
        }
    }

    private final void n() {
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(hashCode());
        sb6.append("] destroyThirdBackManual ");
        y45.r rVar = this.f163940s1;
        sb6.append(rVar != null ? Integer.valueOf(rVar.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, sb6.toString(), null);
        B();
        r(this.f163940s1);
        y45.r rVar2 = this.f163940s1;
        if (rVar2 != null) {
            rVar2.onDestroy();
        }
        this.f163940s1 = null;
        this.f163938r1 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A() {
        /*
            r5 = this;
            b64.f r0 = r5.A
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.L0()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L3a
            com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout r0 = r5.M
            com.tencent.mm.plugin.textstatus.ui.oc r2 = r5.Y
            r2.getClass()
            if (r0 == 0) goto L3a
            y64.b r0 = r0.getPlayer()
            if (r0 == 0) goto L3a
            r3 = r0
            y64.v r3 = (y64.v) r3
            boolean r3 = r3.s()
            boolean r4 = r2.f164224c
            if (r3 == 0) goto L38
            if (r4 == 0) goto L38
            r3 = 3
            r4 = 0
            y64.b.h(r0, r1, r1, r3, r4)
            android.widget.FrameLayout r0 = r5.B
            if (r0 == 0) goto L38
            r2.a(r0)
        L38:
            r2.f164224c = r1
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e3.A():void");
    }

    public final void B() {
        StringBuilder sb6 = new StringBuilder("pauseThirdPreview: ");
        y45.r rVar = this.f163940s1;
        sb6.append(rVar != null ? Integer.valueOf(rVar.hashCode()) : null);
        sb6.append(", statusId=");
        b64.f fVar = this.A;
        sb6.append(fVar != null ? fVar.field_StatusID : null);
        sb6.append(", icon=");
        p64.f fVarA = p64.i.a();
        b64.f fVar2 = this.A;
        sb6.append(fVarA.m(fVar2 != null ? ja0.i0.x(fVar2, false, 1, null) : null));
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, sb6.toString(), null);
        y45.r rVar2 = this.f163940s1;
        if (rVar2 != null) {
            rVar2.h();
        }
        y45.r rVar3 = this.f163940s1;
        if (rVar3 != null) {
            rVar3.f();
        }
    }

    public final void D() {
        y64.b player;
        y64.b player2;
        y64.b player3;
        String str = this.f163923e;
        StringBuilder sb6 = new StringBuilder("pauseVideo() called textureView:");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
        sb6.append((mMTPEffectVideoLayout == null || (player3 = mMTPEffectVideoLayout.getPlayer()) == null) ? null : Integer.valueOf(player3.hashCode()));
        sb6.append(" state:");
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.M;
        sb6.append((mMTPEffectVideoLayout2 == null || (player2 = mMTPEffectVideoLayout2.getPlayer()) == null) ? null : Integer.valueOf(((y64.v) player2).f432462e));
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.M;
        if (mMTPEffectVideoLayout3 != null && (player = mMTPEffectVideoLayout3.getPlayer()) != null) {
            y64.b.h(player, false, false, 3, null);
        }
        G();
    }

    public void E() {
        StringBuilder sb6 = new StringBuilder("playThirdPreview: onPreOpen onPostOpen ");
        sb6.append(this.f163940s1);
        sb6.append(", statusId=");
        b64.f fVar = this.A;
        sb6.append(fVar != null ? fVar.field_StatusID : null);
        sb6.append(", icon=");
        p64.f fVarA = p64.i.a();
        b64.f fVar2 = this.A;
        sb6.append(fVarA.m(fVar2 != null ? ja0.i0.x(fVar2, false, 1, null) : null));
        com.tencent.mm.sdk.platformtools.m2.m(this.f163923e, sb6.toString(), new Object[0]);
        y45.r rVar = this.f163940s1;
        if (rVar != null) {
            rVar.i();
        }
        y45.r rVar2 = this.f163940s1;
        if (rVar2 != null) {
            rVar2.g();
        }
    }

    public void F() {
        y64.b player;
        y64.b player2;
        y64.b player3;
        y64.b player4;
        y64.b player5;
        StringBuilder sb6 = new StringBuilder("playVideo() called textureView:");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
        sb6.append((mMTPEffectVideoLayout == null || (player5 = mMTPEffectVideoLayout.getPlayer()) == null) ? null : Integer.valueOf(player5.hashCode()));
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, sb6.toString(), null);
        b64.f fVar = this.A;
        boolean z16 = fVar != null && fVar.L0();
        FrameLayout frameLayout = this.B;
        oc ocVar = this.Y;
        if (z16) {
            MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.M;
            ocVar.f164223b = false;
            ocVar.f164224c = false;
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            if (mMTPEffectVideoLayout2 != null && (player4 = mMTPEffectVideoLayout2.getPlayer()) != null) {
                ((y64.v) player4).A(false);
            }
            if (mMTPEffectVideoLayout2 != null) {
                mMTPEffectVideoLayout2.setOnFrameAvailable(new mc(ocVar, frameLayout));
            }
            y64.b player6 = mMTPEffectVideoLayout2 != null ? mMTPEffectVideoLayout2.getPlayer() : null;
            if (player6 != null) {
                ((y64.v) player6).f432478u = new nc(ocVar, frameLayout);
            }
        } else {
            MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.M;
            ocVar.f164223b = false;
            ocVar.f164224c = false;
            if (mMTPEffectVideoLayout3 != null && (player = mMTPEffectVideoLayout3.getPlayer()) != null) {
                ((y64.v) player).A(true);
            }
            if (frameLayout != null) {
                frameLayout.setAlpha(1.0f);
            }
            if (mMTPEffectVideoLayout3 != null) {
                mMTPEffectVideoLayout3.setOnFirstFrameAvailable(null);
            }
            y64.b player7 = mMTPEffectVideoLayout3 != null ? mMTPEffectVideoLayout3.getPlayer() : null;
            if (player7 != null) {
                ((y64.v) player7).f432478u = null;
            }
        }
        if (this.Z) {
            this.Z = false;
            MMTPEffectVideoLayout mMTPEffectVideoLayout4 = this.M;
            if (mMTPEffectVideoLayout4 != null && (player3 = mMTPEffectVideoLayout4.getPlayer()) != null) {
                y64.b.g(player3, 0, false, null, 6, null);
            }
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout5 = this.M;
        if (mMTPEffectVideoLayout5 == null || (player2 = mMTPEffectVideoLayout5.getPlayer()) == null) {
            return;
        }
        ((y64.v) player2).O();
    }

    public final void G() {
        Objects.toString(this.f163946v1);
        ho4.j0 j0Var = this.f163946v1;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f163946v1 = null;
    }

    public void H() throws JSONException {
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this.f163930n, 9, e64.p0.class);
        if (p0Var != null) {
            Object tag = this.f163929m.getTag(R.id.nwq);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            p0Var.f219294o = num != null ? num.intValue() : 0;
            f64.o.g(f64.o.f226133a, this.f163930n, 1L, null, this.A, 0L, 0L, 0L, 0L, null, null, this.f163922d.f351826g, 1012, null);
        }
        this.f163934p1 = nt0.kc.c();
    }

    public final void I(View view, b64.f fVar, s44.f1 f1Var) {
        int i16;
        p64.q0 q0Var = p64.q0.f325403a;
        if (view == null || fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.TextStatusGroupVisibilityHelper", "setupGroupIcon: failed", new Object[0]);
            return;
        }
        String str = fVar.field_UserName;
        boolean z16 = (str == null ? false : kotlin.jvm.internal.o.b(str, tf1.a.a())) && ((i16 = fVar.field_Visibility) == 1 || i16 == 3 || i16 == 4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusGroupVisibilityHelper", "setupGroupIcon: " + z16 + ", " + fVar.field_StatusID + ", hash=" + fVar.hashCode() + ", visibility:" + fVar.field_Visibility, null);
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "setupGroupIcon", "(Landroid/view/View;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "setupGroupIcon", "(Landroid/view/View;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(null);
            return;
        }
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.h6y);
        if (weImageView != null) {
            weImageView.setImageResource(fVar.field_Visibility == 1 ? R.raw.icons_filled_lock : R.raw.icons_filled_group_detail);
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        view.setOnClickListener(new p64.p0(view, fVar, new p64.n0(context, fVar)));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "setupGroupIcon", "(Landroid/view/View;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "setupGroupIcon", "(Landroid/view/View;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void J() {
        y64.b player;
        boolean z16 = false;
        if (w()) {
            G();
        } else {
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.v.f263813c, new b3(this));
            this.f163946v1 = j0VarIg;
            if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                z16 = true;
            }
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
        if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
            return;
        }
        ((y64.v) player).C(true ^ z16);
    }

    public final void K() {
        boolean zK = this.f163922d.k(32768);
        View view = this.L;
        if (zK) {
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/StatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/StatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/StatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/StatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean L(s44.e1 e1Var) {
        if (this.f163949x0 != e1Var) {
            this.f163949x0 = e1Var;
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "updateStatusCardLifeState: skip " + e1Var, null);
        return false;
    }

    @Override // s44.n0
    public void X2(boolean z16) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Context context = this.f163930n;
        View view = this.f163950y;
        if (z16) {
            if (view == null || (layoutParams2 = view.getLayoutParams()) == null) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = is4.a.h(context, R.dimen.dg);
            layoutParams2.height = -2;
            if (view == null) {
                return;
            }
            view.setLayoutParams(layoutParams2);
            return;
        }
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        int i16 = this.f163922d.f351826g;
        if (i16 == 4 || i16 == 5 || i16 == 3) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = nk.c(context);
        }
        layoutParams.height = 0;
        if (view == null) {
            return;
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // s44.n0
    public void Z1(boolean z16) throws JSONException {
        f64.o oVar = f64.o.f226133a;
        if (z16) {
            f64.o.g(oVar, this.f163930n, 72L, null, this.A, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        } else {
            f64.o.g(oVar, this.f163930n, 71L, null, this.A, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        }
    }

    @Override // s44.q0
    public void b() throws JSONException {
        String str = this.f163923e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onStatusShowResume]", null);
        L(s44.e1.RESUMED);
        b64.f fVar = this.A;
        String str2 = fVar != null ? fVar.field_UserName : null;
        if (str2 == null ? false : kotlin.jvm.internal.o.b(str2, tf1.a.a())) {
            j54.a aVarH = r44.f0.f341985a.H();
            b64.f fVar2 = this.A;
            b64.f fVarJ = aVarH.j(fVar2 != null ? fVar2.field_UserName : null, fVar2 != null ? fVar2.field_CreateTime : 0);
            StringBuilder sb6 = new StringBuilder("onStatusShowResume ");
            b64.f fVar3 = this.A;
            sb6.append(fVar3 != null ? fVar3.field_StatusID : null);
            sb6.append(' ');
            sb6.append(fVarJ != null ? fVarJ.field_StatusID : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if (fVarJ != null) {
                b64.f fVar4 = this.A;
                if (kotlin.jvm.internal.o.b(fVar4 != null ? fVar4.field_StatusID : null, fVarJ.field_StatusID)) {
                    StringBuilder sb7 = new StringBuilder("onStatusShowResume to update ");
                    b64.f fVar5 = this.A;
                    sb7.append(fVar5 != null ? fVar5.field_StatusID : null);
                    sb7.append(' ');
                    sb7.append(fVarJ.field_StatusID);
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                    m(false);
                    String strA = tf1.a.a();
                    kotlin.jvm.internal.o.f(strA, "username(...)");
                    s44.p0.g3(this, strA, fVarJ, null, 4, null);
                    m(true);
                    s44.f1 f1Var = this.f163922d;
                    if (f1Var.k(2097152)) {
                        I(this.T, fVarJ, f1Var);
                    } else if (f1Var.k(131072)) {
                        I(this.V, fVarJ, f1Var);
                    } else {
                        I(this.X, fVarJ, f1Var);
                    }
                    View view = this.E;
                    if (view != null && view.getVisibility() == 0) {
                        f64.o.g(f64.o.f226133a, this.f163930n, 38L, null, fVarJ, 0L, 0L, 0L, 0L, null, null, f1Var.f351826g, 1012, null);
                    }
                }
            }
        }
        if (x() && iv0.m.c()) {
            iv0.m.j();
        }
        J();
        E();
        F();
        r54.h1 h1Var = this.C;
        ((r54.e1) h1Var).Y();
        ((r54.e1) h1Var).W();
        j54.a aVarH2 = r44.f0.f341985a.H();
        b64.f fVar6 = this.A;
        aVarH2.k(fVar6 != null ? fVar6.field_UserName : null, fVar6 != null ? fVar6.field_StatusID : null);
        LongTextView longTextView = this.f163931o;
        if (longTextView != null) {
            longTextView.a(false);
        }
        Map map = r54.l1.f342560a;
        Context context = this.f163930n;
        kotlin.jvm.internal.o.g(context, "context");
        a3 owner = this.f163942t1;
        kotlin.jvm.internal.o.g(owner, "owner");
        String str3 = context.getClass().getCanonicalName() + '_' + context.hashCode();
        Map map2 = r54.l1.f342560a;
        if (!map2.containsKey(str3)) {
            map2.put(str3, new r54.j1(str3, context, new r54.k1(str3)));
        }
        r54.j1 j1Var = (r54.j1) ((LinkedHashMap) map2).get(str3);
        if (j1Var == null) {
            return;
        }
        j1Var.f342534h = new WeakReference(owner);
    }

    @Override // s44.q0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "[onStatusShowDestroy]", null);
        if (L(s44.e1.DESTROYED)) {
            o();
            ((r54.e1) this.C).q();
            n();
        }
    }

    @Override // s44.q0
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "[onStatusShowPause]", null);
        if (L(s44.e1.PAUSED)) {
            B();
            D();
            ((r54.e1) this.C).N();
            LongTextView longTextView = this.f163931o;
            if (longTextView != null) {
                longTextView.a(false);
            }
        }
    }

    @Override // s44.s0
    public void f3(String str) {
        boolean z16 = str == null || wk5.n0.K(str);
        String str2 = this.f163923e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "updateByStatusId: failed", null);
            return;
        }
        b64.f fVarR = r44.f0.f341985a.H().r(str);
        this.A = fVarR;
        String str3 = fVarR != null ? fVarR.field_UserName : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        StringBuilder sb6 = new StringBuilder("updateByStatusId: ");
        sb6.append(str);
        sb6.append(", ");
        sb6.append(str4);
        sb6.append(", ");
        b64.f fVar = this.A;
        sb6.append(fVar != null ? Long.valueOf(fVar.field_profileSeq) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        s44.p0.g3(this, str4, this.A, null, 4, null);
    }

    @Override // s44.n0
    public View getView() {
        return this.f163929m;
    }

    public void i(float f16, float f17, float f18) {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:456|(6:(1:459)(1:460)|461|(1:463)(1:464)|(2:466|(1:469))|(5:471|(1:473)(1:474)|475|(1:480)|481)(1:482)|483)(2:484|(7:(1:487)(1:488)|489|(1:491)(1:492)|(2:494|(1:497))|(1:499)|(1:502)|503)(2:506|(4:(1:509)(1:510)|511|(1:513)(1:514)|(1:516))(26:517|(1:519)|520|(5:522|(1:524)(1:525)|526|(1:528)(1:529)|(1:531)(1:505))(0)|740|532|536|(1:538)|539|(2:541|(5:543|(1:545)(1:546)|547|(1:549)(1:550)|(6:552|(1:554)|555|(1:557)(1:558)|(1:560)|561))(0))|739|562|(1:568)(1:567)|(1:(1:571)(1:572))(1:(1:574)(1:575))|(1:580)(1:581)|582|(13:(1:586)|(1:588)(1:589)|(1:592)|(1:595)|(1:598)|599|(1:602)|603|(1:606)|(1:611)(1:610)|612|(1:(1:616))(1:(1:619))|620)(2:621|(5:(1:657)|(1:659)(1:660)|(1:663)|(1:666)|(5:668|(7:671|(1:673)|674|(1:676)|677|(1:679)(3:680|(1:682)|683)|684)|685|(1:(1:689))(1:(1:692))|693))(9:(1:627)(1:628)|(1:631)|(1:634)|(1:636)(1:637)|(1:640)|(1:645)(1:644)|646|(1:(1:650))(1:(1:653))|654))|(3:696|(1:698)(1:699)|700)|(3:702|(1:704)(1:705)|(1:707)(2:708|(1:711)))|712|(1:714)(1:715)|(1:717)(1:718)|719|(2:(0)(1:729)|(2:(1:735)(1:734)|(2:737|738)(1:743))(1:742))(2:(1:724)|(1:726))|728|(0)(0))))|504|505|740|532|536|(0)|539|(0)|739|562|(2:568|(0)(0))(0)|(0)(0)|582|(0)(0)|(0)|(0)|712|(0)(0)|(0)(0)|719|(1:(0)(1:728))(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x043c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x043d, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(r9, r0, "update handleVideo failed", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x04cb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x04cc, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(r9, r0, "handleThirdThumb Error", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0306 A[PHI: r16 r17 r18 r25
  0x0306: PHI (r16v5 r54.e1) = (r16v2 r54.e1), (r16v2 r54.e1), (r16v6 r54.e1) binds: [B:521:0x03ed, B:530:0x040f, B:504:0x0300] A[DONT_GENERATE, DONT_INLINE]
  0x0306: PHI (r17v6 b64.f) = (r17v2 b64.f), (r17v2 b64.f), (r17v7 b64.f) binds: [B:521:0x03ed, B:530:0x040f, B:504:0x0300] A[DONT_GENERATE, DONT_INLINE]
  0x0306: PHI (r18v21 r54.h1) = (r18v2 r54.h1), (r18v2 r54.h1), (r18v22 r54.h1) binds: [B:521:0x03ed, B:530:0x040f, B:504:0x0300] A[DONT_GENERATE, DONT_INLINE]
  0x0306: PHI (r25v17 java.lang.String) = (r25v0 java.lang.String), (r25v0 java.lang.String), (r25v18 java.lang.String) binds: [B:521:0x03ed, B:530:0x040f, B:504:0x0300] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:538:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0a10  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0a92  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0a95  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0b0c  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:742:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.lang.String r35, b64.f r36, e64.u0 r37) {
        /*
            Method dump skipped, instructions count: 2922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e3.j(java.lang.String, b64.f, e64.u0):void");
    }

    @Override // s44.n0
    public void j3(long j16) throws JSONException {
        f64.o oVar = f64.o.f226133a;
        if (j16 == 111) {
            f64.o.g(oVar, this.f163930n, j16, null, this.A, 0L, 0L, 0L, 0L, null, null, this.f163922d.f351826g, 1012, null);
            return;
        }
        long jC = nt0.kc.c();
        long j17 = this.f163934p1;
        long j18 = jC - j17;
        f64.o.g(oVar, this.f163930n, 2L, null, this.A, j16, (j18 < 0 || j17 == 0) ? 0L : j18, 0L, 0L, null, null, 0L, 1988, null);
    }

    public final void m(boolean z16) {
        s44.f1 f1Var = this.f163922d;
        if (f1Var.f351826g == 9) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "changeShowParamInHistoryScene: " + z16, null);
            f1Var.f351825f = z16;
            f1Var.f351824e = z16;
        }
    }

    public final void o() {
        y64.b player;
        y64.b player2;
        FrameLayout frameLayout = this.B;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
        if (mMTPEffectVideoLayout != null && (player2 = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((y64.v) player2).P();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.M;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            player.recycle();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.M;
        if (mMTPEffectVideoLayout3 != null) {
            mMTPEffectVideoLayout3.g();
        }
        G();
    }

    @Override // s44.s0
    public void o2(String str) {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.o(this.f163923e, "update: " + str, new Object[0]);
        b64.f fVarM = r44.f0.f341985a.M(str);
        this.A = fVarM;
        s44.p0.g3(this, str, fVarM, null, 4, null);
    }

    @Override // s44.n0
    public void onBackPressed() {
        y45.r rVar = this.f163940s1;
        if (rVar != null) {
            rVar.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/StatusCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.o4w) {
            l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/StatusCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void p(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    public void q(y45.r rVar) {
    }

    public void r(y45.r rVar) {
    }

    public boolean s() {
        return false;
    }

    public int t() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean u(b64.f r15) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e3.u(b64.f):boolean");
    }

    public final void v() throws NoSuchAlgorithmException {
        b64.f fVar;
        String str;
        int i16;
        int i17;
        LinkedList linkedList;
        e64.m0 m0Var;
        if (this.f163932p == null || (fVar = this.A) == null) {
            return;
        }
        if (fVar.field_MediaType == 2 || fVar.L0()) {
            s44.f1 f1Var = this.f163922d;
            if (f1Var.k(16)) {
                String strG = null;
                com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "playVideo create views", null);
                FrameLayout frameLayout = this.B;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
                Context context = this.f163930n;
                if (mMTPEffectVideoLayout == null) {
                    this.M = new MMTPEffectVideoLayout(context);
                }
                MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.M;
                if (mMTPEffectVideoLayout2 == null) {
                    return;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                if (frameLayout != null) {
                    frameLayout.addView(mMTPEffectVideoLayout2, layoutParams);
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                if (fVar.L0()) {
                    if (fVar.f12817j2 == null || fVar.f12818k2 != fVar.field_statusExtInfoOriBytes.hashCode()) {
                        byte[] bArr = fVar.field_statusExtInfoOriBytes;
                        if (bArr != null) {
                            if (!(bArr.length == 0)) {
                                com.tencent.mm.protobuf.f from = new e64.b0().parseFrom(fVar.field_statusExtInfoOriBytes);
                                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.StatusExtInfo");
                                fVar.f12817j2 = ((e64.b0) from).R;
                                fVar.f12818k2 = fVar.field_statusExtInfoOriBytes.hashCode();
                            }
                        }
                        if (fVar.f12817j2 == null) {
                            fVar.f12817j2 = new LinkedList();
                        }
                        linkedList = fVar.f12817j2;
                    } else {
                        linkedList = fVar.f12817j2;
                    }
                    str = (linkedList == null || (m0Var = (e64.m0) ph5.n0.X(linkedList)) == null) ? null : m0Var.f219227f;
                } else {
                    str = fVar.field_MediaUrl;
                }
                if (str != null) {
                    byte[] bytes = str.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    strG = rj.k.g(bytes);
                }
                String str2 = strG == null ? "" : strG;
                String str3 = str != null ? str : "";
                p64.n nVar = p64.n.f325388a;
                String strG2 = nVar.g("video", fVar.field_StatusID, str3);
                boolean zK = com.tencent.mm.vfs.w6.k(strG2);
                if (f1Var.f351825f) {
                    strG2 = nVar.b(str3);
                    zK = false;
                }
                int i18 = fVar.field_mediaWidth;
                int i19 = fVar.field_mediaHeight;
                if (i18 <= 0 || i19 <= 0) {
                    pg pgVarA = qg.a(context);
                    pg pgVarA2 = qg.a(context);
                    i16 = pgVarA.f196354a;
                    i17 = pgVarA2.f196355b;
                } else {
                    i16 = i18;
                    i17 = i19;
                }
                r64.a aVar = new r64.a(str2, strG2, str3, i16, i17);
                aVar.f342869e = zK;
                if (zK) {
                    e80.y0 y0Var = (e80.y0) bv4.n0.c(e80.y0.class);
                    kotlin.jvm.internal.o.d(strG2);
                    e80.x0 x0VarDa = ((d80.f2) y0Var).da(strG2, true);
                    aVar.f342871g = x0VarDa != null ? x0VarDa.f219713d : 0L;
                    aVar.f342875k = x0VarDa != null ? x0VarDa.f219715f : 0;
                }
                mMTPEffectVideoLayout2.f();
                mMTPEffectVideoLayout2.setMediaInfo(aVar);
                y64.b player = mMTPEffectVideoLayout2.getPlayer();
                if (player != null) {
                    ((y64.v) player).f432468k = true;
                }
                y64.b player2 = mMTPEffectVideoLayout2.getPlayer();
                if (player2 != null) {
                    ((y64.v) player2).A(true);
                }
                mMTPEffectVideoLayout2.getEffectManager().f();
                mMTPEffectVideoLayout2.getEffectManager().d();
                if (fVar.J0()) {
                    ra5.b bVarB = mMTPEffectVideoLayout2.getEffectManager().b();
                    bVarB.d(5.0f);
                    bVarB.e(1.0f);
                } else {
                    mMTPEffectVideoLayout2.getEffectManager().p(ra5.k.BlurEffect);
                }
                this.M = mMTPEffectVideoLayout2;
                J();
                if (f1Var.k(8192)) {
                    F();
                    return;
                }
                return;
            }
        }
        o();
    }

    public boolean w() {
        return (this.f163922d.k(64) && gp.b.y()) || gp.b.F(this.f163930n, false);
    }

    public boolean x() {
        y45.r rVar = this.f163940s1;
        return this.f163922d.k(32) && !(rVar != null ? rVar.d() : false);
    }

    public final void y() {
        n();
    }

    public final void z() {
        y64.b player;
        b64.f fVar = this.A;
        if (fVar != null && fVar.L0()) {
            MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
            oc ocVar = this.Y;
            ocVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLivePlayHandler", "outSideLongClick", null);
            if (mMTPEffectVideoLayout == null || (player = mMTPEffectVideoLayout.getPlayer()) == null) {
                return;
            }
            y64.v vVar = (y64.v) player;
            boolean zS = vVar.s();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLivePlayHandler", "outSideLongClick to play layout long press " + zS, null);
            if (zS) {
                return;
            }
            ocVar.f164223b = false;
            ocVar.f164224c = true;
            y64.b.g(player, 0, false, null, 6, null);
            vVar.O();
            di5.a aVar = ocVar.f164226e;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
