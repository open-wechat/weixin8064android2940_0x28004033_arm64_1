package r54;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity;
import com.tencent.mm.plugin.textstatus.ui.dd;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusProfileShowDebugInfo;
import com.tencent.mm.repairer.config.textstatus.flutter.RepairerConfigTextStatusFlutterSquarePage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import nt0.kc;
import org.json.JSONException;
import p64.x1;
import p64.z1;
import s44.q1;
import s44.r1;

/* loaded from: classes10.dex */
public final class a0 extends e1 implements g1 {
    public View A1;
    public View B1;
    public TextView C1;
    public View D1;
    public int E1;
    public final oh5.g F1;
    public boolean G1;
    public x1 H1;
    public boolean I1;
    public float J1;
    public boolean K1;
    public boolean L1;
    public long M1;

    /* renamed from: v1 */
    public final String f342459v1;

    /* renamed from: w1 */
    public View f342460w1;

    /* renamed from: x1 */
    public FrameLayout f342461x1;

    /* renamed from: y1 */
    public PullDownListView f342462y1;

    /* renamed from: z1 */
    public TextView f342463z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(s44.f1 showParam) {
        super(showParam);
        kotlin.jvm.internal.o.g(showParam, "showParam");
        this.f342459v1 = "MicroMsg.TextStatus.BaseProfileLoadLogic@" + hashCode();
        this.E1 = 1;
        this.F1 = oh5.h.a(new o(this));
        oh5.h.a(new n(this));
        oh5.h.a(new l(this));
        oh5.h.a(new y(this));
        oh5.h.a(new x(this));
        oh5.h.a(new m(this));
    }

    @Override // r54.e1
    public void A(String str) throws Resources.NotFoundException {
        CharSequence charSequence;
        super.A(str);
        G();
        if (str == null || str.length() == 0) {
            P(0);
        }
        x1 x1Var = this.H1;
        if (wk5.i0.o((x1Var == null || (charSequence = x1Var.f325485f) == null) ? null : charSequence.toString(), str, false, 2, null)) {
            x1 x1Var2 = this.H1;
            if (((x1Var2 == null || !x1Var2.f325484e) ? 0 : 1) != 0) {
                P(x1Var2 != null ? x1Var2.f325483d : 0);
            }
            m2.j(this.f342459v1, "handleDesc: is same textStatusDesc, return ", null);
            return;
        }
        TextView textView = this.C1;
        if (textView != null) {
            x1 x1Var3 = new x1(textView);
            x1Var3.g(str != null ? str : "");
            x1Var3.f325500u = new p64.v0(this.f342502r1);
            String string = s().getResources().getString(R.string.jvn);
            x1Var3.f325491l = null;
            x1Var3.f325486g = string;
            if (string != null) {
                x1Var3.i(s().getResources().getString(R.string.jvh).length(), string.length(), R.color.BW_100_Alpha_0_6, new q(this));
            }
            s65.a1.h(textView, new s(this, str));
            String string2 = s().getResources().getString(R.string.jvp);
            x1Var3.f325492m = null;
            x1Var3.f325487h = string2;
            x1Var3.f325488i = Integer.valueOf(R.color.BW_100_Alpha_0_6);
            x1Var3.f325495p = G() ? 1 : 3;
            x1Var3.f325491l = null;
            x1Var3.f325492m = null;
            Transition transition = x1Var3.f325496q;
            if (transition != null) {
                LongTextView longTextView = this.f342489g;
                ((TransitionSet) transition).Z(longTextView != null ? longTextView.getAnimationDuration() : 0L);
            }
            ViewParent parent = x1Var3.f325480a.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            x1Var3.f325498s = (ViewGroup) parent;
            x1Var3.c(false);
            textView.setOnClickListener(new t(this));
            this.H1 = x1Var3;
        }
        View view = this.Y;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "handleDesc", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "handleDesc", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // r54.e1
    public void B() {
        super.B();
        int i16 = G() ? 1 : 3;
        x1 x1Var = this.H1;
        if (x1Var == null || x1Var.f325495p == i16) {
            return;
        }
        x1Var.f325495p = i16;
        x1Var.f325491l = null;
        x1Var.f325492m = null;
        x1Var.c(false);
    }

    @Override // r54.e1
    public void D() throws JSONException {
        j54.a aVarH = r44.f0.f341985a.H();
        b64.f fVar = this.Q;
        if (aVarH.v(fVar != null ? b64.c.c(ja0.i0.x(fVar, false, 1, null)) : null, ph5.c0.d(this.f342490h)).size() <= 0) {
            K();
            return;
        }
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
        int i16 = p0Var != null && p0Var.f219292m == 5 ? 6 : 4;
        a0(s());
        f64.o.g(f64.o.f226133a, s(), 28L, f64.b.f226103a.a(u(i16), r1.d().f351854a, this.K1), this.Q, 0L, 0L, 0L, u(i16), null, null, 0L, 1904, null);
    }

    @Override // r54.e1
    public void I() {
        J(4);
    }

    @Override // r54.e1
    public boolean K() throws JSONException {
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        int i16 = kotlin.jvm.internal.o.b(tf1.a.a(), this.f342490h) ? 6 : 4;
        f64.o.g(f64.o.f226133a, s(), 28L, f64.b.f226103a.a(u(i16), r1.d().f351854a, this.K1), this.Q, 0L, 0L, 0L, u(i16), null, null, 0L, 1904, null);
        a0(s());
        return true;
    }

    @Override // r54.e1
    public void Q() {
        x(false);
        super.Q();
    }

    @Override // r54.e1
    public boolean U() throws JSONException {
        PullDownListView pullDownListView;
        StringBuilder sb6 = new StringBuilder("suffixOnClick: isPostOpen:");
        sb6.append(this.X);
        sb6.append(' ');
        TextView textView = this.C1;
        sb6.append(textView != null ? Integer.valueOf(textView.getVisibility()) : null);
        sb6.append(", ");
        PullDownListView pullDownListView2 = this.f342462y1;
        sb6.append(pullDownListView2 != null ? Float.valueOf(pullDownListView2.getTranslationY()) : null);
        m2.j(this.f342459v1, sb6.toString(), null);
        if (this.X && (pullDownListView = this.f342462y1) != null && pullDownListView.getTranslationY() <= 0.0d) {
            return false;
        }
        boolean z16 = this.X;
        f64.o oVar = f64.o.f226133a;
        if (z16) {
            TextView textView2 = this.C1;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            f64.o.g(oVar, s(), 82L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
            return true;
        }
        TextView textView3 = this.C1;
        if (textView3 != null) {
            textView3.setVisibility(4);
        }
        Context contextS = s();
        d05.z zVar = d05.z.f207384a;
        if (!(contextS instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) contextS).e(j64.e.class);
        if (eVar != null) {
            eVar.f277668p = true;
        }
        PullDownListView pullDownListView3 = this.f342462y1;
        if (pullDownListView3 != null) {
            pullDownListView3.o();
        }
        this.G1 = true;
        f64.o.g(oVar, s(), 81L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        return true;
    }

    @Override // r54.e1
    public void W() {
        if (!this.X) {
            String str = this.f342490h;
            if ((str == null ? false : kotlin.jvm.internal.o.b(str, tf1.a.a())) && this.f342486d.f351826g == 5) {
                String str2 = this.f342459v1;
                m2.j(str2, "updateCommentBtn: !isPostOpen", null);
                m2.j(str2, "hideCommentLayout: ", null);
                View view = this.f342515z;
                if (view == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "hideCommentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "hideCommentLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        super.W();
    }

    @Override // r54.e1
    public void Y() {
        if (!this.X) {
            String str = this.f342490h;
            if ((str == null ? false : kotlin.jvm.internal.o.b(str, tf1.a.a())) && this.f342486d.f351826g == 5) {
                String str2 = this.f342459v1;
                m2.j(str2, "updateLikeNum: !isPostOpen", null);
                m2.j(str2, "hideLikeLayout: ", null);
                View view = this.f342513y;
                if (view == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "hideLikeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "hideLikeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        super.Y();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void a(int i16) {
    }

    public void a0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f342486d.f351826g == 5) {
            q1 q1VarD = r1.d();
            int i16 = q1VarD.f351854a;
            if (i16 != 0) {
                rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_FRIENDS_BUTTON_STYLE_CLICK_TAG_STRING, r1.c(String.valueOf(i16), q1VarD.f351855b));
            }
            p64.s sVar = this.f342506t1;
            if (sVar != null && sVar.f325426a) {
                rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_SQUARE_RED_DOT_TAG_STRING, r1.c("squrered", sVar.f325427b));
            }
        }
        long jU = u(6);
        if (1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTextStatusFlutterSquarePage())) {
            ia0.r0 r0Var = (ia0.r0) ((ja0.c0) bv4.n0.c(ja0.c0.class));
            m2.j(r0Var.f268664d, "openStatusSquarePage: ", null);
            ja0.c0.gb(r0Var, context, "StatusSquarePage", new LinkedHashMap(), "com.tencent.mm.plugin.textstatus.ui.FlutterTextStatusTransparentActivity", null, 16, null);
        } else {
            dd.a(TextStatusOtherTopicFriendsActivity.f163719y, context, null, 6, jU, r1.d().f351854a, false, 34, null);
        }
        f64.o.f(f64.o.f226133a, 52L, f64.b.f226103a.a(u(kotlin.jvm.internal.o.b(tf1.a.a(), this.f342490h) ? 6 : 4), r1.d().f351854a, this.K1), com.tencent.mm.plugin.finder.gallery.b0.f105517b, 0L, null, 0L, 56, null);
    }

    public void b0() {
        String strC;
        b64.f fVar = this.Q;
        if (fVar != null) {
            r44.f0 f0Var = r44.f0.f341985a;
            int size = f0Var.H().v(b64.c.c(ja0.i0.x(fVar, false, 1, null)), ph5.c0.d(this.f342490h)).size();
            int iM = p64.i.a().J() ? f0Var.H().m(tf1.a.a()) : 0;
            if (!this.f342486d.k(4) || ((size <= 0 || p64.i.a().J()) && (iM <= 0 || !p64.i.a().J()))) {
                TextView textView = this.f342491i;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                this.L1 = false;
                return;
            }
            m2.j(this.f342459v1, "sameTopicSize " + size + " allFriendsTopicSize:" + iM, null);
            TextView textView2 = this.f342491i;
            if (textView2 != null) {
                if (p64.i.a().J()) {
                    String string = s().getString(R.string.jvq, Integer.valueOf(iM));
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    strC = String.format(string, Arrays.copyOf(new Object[0], 0));
                    kotlin.jvm.internal.o.f(strC, "format(...)");
                } else if (p64.i.a().F()) {
                    String string2 = s().getString(R.string.jvq, Integer.valueOf(size));
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    strC = String.format(string2, Arrays.copyOf(new Object[0], 0));
                    kotlin.jvm.internal.o.f(strC, "format(...)");
                } else {
                    strC = p64.i.a().c(ja0.i0.x(fVar, false, 1, null), size, p64.i.a().m(ja0.i0.x(fVar, false, 1, null)), 1);
                }
                textView2.setText(strC);
            }
            this.L1 = true;
            TextView textView3 = this.f342491i;
            if (textView3 != null) {
                textView3.setAlpha(1.0f);
            }
            TextView textView4 = this.f342491i;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
            if (p0Var != null) {
                p0Var.f219290h = size;
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void c() {
    }

    public final void c0() {
        TextView textView = this.C1;
        if (textView != null) {
            textView.setVisibility(x8.J0(textView.getText()) ? 8 : 0);
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void e(int i16) {
    }

    @Override // r54.e1
    public void f() throws JSONException {
        super.f();
        if (this.E1 == 2) {
            b64.f fVar = this.Q;
            if (kotlin.jvm.internal.o.b(fVar != null ? n54.a.d(ja0.i0.x(fVar, false, 1, null)) : null, "music_player@inner")) {
                f64.o.g(f64.o.f226133a, s(), 63L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void g() {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void h(int i16) {
    }

    @Override // s44.b1
    public void i(float f16, float f17, float f18) {
        EmojiStatusView emojiStatusView;
        float f19 = (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) == 0 ? 0.0f : f17 - this.J1;
        this.J1 = f17;
        TextView textView = this.C1;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.A = (f16 * 0.5f) + 0.5f;
                textView.setLayoutParams(layoutParams2);
            }
        }
        if (f17 >= f18 || f19 >= 0.0f) {
            return;
        }
        View view = this.Y;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c0();
        if (!G() || (emojiStatusView = this.S) == null) {
            return;
        }
        emojiStatusView.setVisibility(0);
    }

    @Override // r54.e1, r54.h1
    public boolean j(String username, b64.f fVar, e64.u0 u0Var) {
        kotlin.jvm.internal.o.g(username, "username");
        boolean zJ = super.j(username, fVar, u0Var);
        TextView textView = this.Z;
        if (textView != null) {
            textView.setVisibility(8);
        }
        b64.f fVar2 = this.Q;
        if (fVar2 != null) {
            b0();
            if (this.L1) {
                ImageView imageView = this.B;
                if (imageView != null) {
                    imageView.setAlpha(1.0f);
                }
            } else {
                ImageView imageView2 = this.B;
                if (imageView2 != null) {
                    String field_IconID = fVar2.field_IconID;
                    kotlin.jvm.internal.o.f(field_IconID, "field_IconID");
                    imageView2.setAlpha(1.0f);
                }
            }
            if (zJ) {
                e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
                if (p0Var != null) {
                    p0Var.f219295p = this.E1;
                }
            }
            View view = this.B1;
            if (view != null) {
                int i16 = (!zJ || com.tencent.mm.plugin.textstatus.ui.c.d(fVar2, k())) ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (zJ) {
            View view2 = this.P;
            if (view2 != null) {
                view2.addOnLayoutChangeListener(new z(this));
            }
            boolean z16 = true;
            String strD = fVar2 != null ? n54.a.d(ja0.i0.x(fVar2, false, 1, null)) : null;
            if (!(strD == null || wk5.n0.K(strD))) {
                s44.h0 h0VarK = k();
                FrameLayout frameLayout = this.f342461x1;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                FrameLayout frameLayout2 = this.f342461x1;
                Boolean boolValueOf = frameLayout2 == null ? Boolean.FALSE : h0VarK != null ? Boolean.valueOf(h0VarK.o(frameLayout2)) : null;
                CharSequence charSequenceF = h0VarK != null ? h0VarK.f() : null;
                if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
                    if (charSequenceF != null && !wk5.n0.K(charSequenceF)) {
                        z16 = false;
                    }
                    if (!z16) {
                        TextView textView2 = this.f342463z1;
                        if (textView2 != null) {
                            textView2.setText(charSequenceF);
                        }
                        LinearLayout linearLayout = this.f342503s;
                        if (linearLayout != null) {
                            linearLayout.setOnClickListener(new p(h0VarK, this, fVar2));
                        }
                    }
                }
            }
        }
        if (p64.i.a().I()) {
            ImageView imageView3 = this.B;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            TextView textView3 = this.C;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        return zJ;
    }

    @Override // r54.e1, r54.h1
    public void n(View contentView) {
        ViewGroup viewGroup;
        WeakReference weakReference;
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.n(contentView);
        contentView.toString();
        Context contextS = s();
        d05.z zVar = d05.z.f207384a;
        if (!(contextS instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) contextS).e(j64.e.class);
        this.f342462y1 = (eVar == null || (weakReference = eVar.f277661f) == null) ? null : (PullDownListView) weakReference.get();
        Context contextS2 = s();
        d05.z zVar2 = d05.z.f207384a;
        if (!(contextS2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.Y = null;
        this.f342460w1 = contentView.findViewById(R.id.owg);
        this.f342461x1 = (FrameLayout) contentView.findViewById(R.id.hvk);
        this.f342463z1 = (TextView) contentView.findViewById(R.id.ol2);
        this.A = contentView.findViewById(R.id.hy7);
        this.A1 = contentView.findViewById(R.id.hxj);
        this.D1 = contentView.findViewById(R.id.hym);
        this.C1 = (TextView) contentView.findViewById(R.id.ops);
        this.f342497p0 = contentView.findViewById(R.id.owc);
        this.B1 = contentView.findViewById(R.id.ow2);
        ViewGroup viewGroup2 = this.T;
        if ((viewGroup2 != null && viewGroup2.getVisibility() == 0) && (viewGroup = this.T) != null) {
            viewGroup.setOnClickListener(new u(this));
        }
        View view = this.A;
        if (view != null) {
            view.setOnClickListener(new v(this));
        }
        FrameLayout frameLayout = this.f342461x1;
        float fA = is4.a.a(s(), 10.0f);
        boolean z16 = (12 & 4) != 0;
        boolean z17 = (12 & 8) != 0;
        if (frameLayout != null) {
            frameLayout.setOutlineProvider(new z1(z16, z17, fA));
        }
        if (frameLayout != null) {
            frameLayout.setClipToOutline(true);
        }
        int iB = is4.a.b(s(), 20);
        View view2 = this.D1;
        if (view2 != null) {
            view2.setOnTouchListener(new w(this, iB));
        }
        if ((vs4.c.a() || v9.f182561c) && v55.c1.f378898a.g(new RepairerConfigTextStatusProfileShowDebugInfo()) == 1) {
            String strConcat = "Debug: Status DB On ".concat(r44.u.f342024d ? "Aff" : "Native");
            TextView textView = new TextView(contentView.getContext());
            textView.setTextColor(is4.a.d(contentView.getContext(), R.color.f9));
            textView.setTextSize(12.0f);
            textView.setText(strConcat);
            textView.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12, -1);
            layoutParams.setMargins(s65.x.a(contentView.getContext(), 18.0f), 0, 0, 0);
            RelativeLayout relativeLayout = contentView instanceof RelativeLayout ? (RelativeLayout) contentView : null;
            if (relativeLayout != null) {
                relativeLayout.addView(textView, layoutParams);
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostClose() throws JSONException {
        LinearLayout linearLayout;
        TextView textView;
        long jC = kc.c() - this.M1;
        this.X = false;
        Y();
        W();
        this.E1 = 1;
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
        if (p0Var != null) {
            p0Var.f219295p = this.E1;
        }
        TextView textView2 = this.Z;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        b64.f fVar = this.Q;
        boolean zA = fVar != null ? p64.i.a().a(ja0.i0.x(fVar, false, 1, null).f219264e) : false;
        if (!this.L1 && !zA && (textView = this.f342491i) != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.f342503s;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        b64.f fVar2 = this.Q;
        e64.o0 o0VarX = fVar2 != null ? ja0.i0.x(fVar2, false, 1, null) : null;
        if ((o0VarX != null && L(o0VarX)) && (linearLayout = this.f342501r) != null) {
            linearLayout.setVisibility(0);
        }
        String strD = o0VarX != null ? n54.a.d(o0VarX) : null;
        if (!(strD == null || wk5.n0.K(strD))) {
            s44.h0 h0VarK = k();
            if (h0VarK != null && h0VarK.j()) {
                LongTextView longTextView = this.f342489g;
                if (longTextView != null) {
                    f1.b(longTextView);
                }
                View view = this.A;
                if (view != null) {
                    f1.b(view);
                }
                View view2 = this.A1;
                if (view2 != null) {
                    f1.b(view2);
                }
                TextView textView3 = this.f342499q;
                if (textView3 != null) {
                    f1.b(textView3);
                }
            }
        }
        f64.o oVar = f64.o.f226133a;
        f64.o.g(oVar, s(), 65L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        b64.f fVar3 = this.Q;
        if (kotlin.jvm.internal.o.b(fVar3 != null ? n54.a.d(ja0.i0.x(fVar3, false, 1, null)) : null, "music_player@inner") && jC > 5000) {
            f64.o.g(oVar, s(), 64L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        }
        V();
        c0();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostOpen(boolean z16) throws JSONException {
        TextView textView;
        LinearLayout linearLayout;
        TextView textView2;
        EmojiStatusView emojiStatusView;
        TextView textView3;
        this.M1 = kc.c();
        this.X = true;
        Y();
        W();
        this.E1 = 2;
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s(), 9, e64.p0.class);
        if (p0Var != null) {
            p0Var.f219295p = this.E1;
        }
        TextView textView4 = this.f342491i;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        b64.f fVar = this.Q;
        String strD = fVar != null ? n54.a.d(ja0.i0.x(fVar, false, 1, null)) : null;
        if (!(strD == null || wk5.n0.K(strD))) {
            s44.h0 h0VarK = k();
            if (h0VarK != null && h0VarK.j()) {
                s44.h0 h0VarK2 = k();
                if ((h0VarK2 != null ? h0VarK2.l() : true) && (textView3 = this.Z) != null) {
                    CharSequence text = textView3.getText();
                    textView3.setVisibility(text == null || wk5.n0.K(text) ? 8 : 0);
                }
                LongTextView longTextView = this.f342489g;
                if (longTextView != null) {
                    f1.a(longTextView);
                }
                View view = this.A1;
                if (view != null) {
                    f1.a(view);
                }
                TextView textView5 = this.f342499q;
                if (textView5 != null) {
                    f1.a(textView5);
                }
            }
        }
        V();
        f64.o.g(f64.o.f226133a, s(), 42L, null, this.Q, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        if (this.G1) {
            J(4);
            TextView textView6 = this.C1;
            if (textView6 != null) {
                textView6.setVisibility(4);
            }
            Context contextS = s();
            d05.z zVar = d05.z.f207384a;
            if (!(contextS instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((j64.m) zVar.a((AppCompatActivity) contextS).a(j64.m.class)).B3();
        } else {
            Context contextS2 = s();
            d05.z zVar2 = d05.z.f207384a;
            if (!(contextS2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j64.m mVar = (j64.m) zVar2.a((AppCompatActivity) contextS2).a(j64.m.class);
            b64.f fVar2 = this.Q;
            mVar.C3(null, fVar2 != null ? fVar2.field_UserName : null);
            if (G()) {
                EmojiStatusView emojiStatusView2 = this.S;
                if (!(emojiStatusView2 != null && emojiStatusView2.getVisibility() == 0) && (emojiStatusView = this.S) != null) {
                    emojiStatusView.setVisibility(0);
                }
            }
            b64.f fVar3 = this.Q;
            String str = fVar3 != null ? fVar3.field_PoiName : null;
            if ((!(str == null || wk5.n0.K(str))) && (textView2 = this.f342499q) != null) {
                textView2.setVisibility(0);
            }
            b64.f fVar4 = this.Q;
            e64.o0 o0VarX = fVar4 != null ? ja0.i0.x(fVar4, false, 1, null) : null;
            if ((o0VarX != null && L(o0VarX)) && (linearLayout = this.f342501r) != null) {
                linearLayout.setVisibility(0);
            }
            if (F() && (textView = this.Z) != null) {
                textView.setVisibility(0);
            }
            V();
            c0();
        }
        this.G1 = false;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreClose() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View view = this.f342460w1;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) ? null : viewPropertyAnimatorAnimate.alpha(0.15f);
        if (viewPropertyAnimatorAlpha == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setDuration(200L);
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreOpen() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View view = this.f342460w1;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) ? null : viewPropertyAnimatorAnimate.alpha(0.0f);
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setDuration(200L);
        }
        z();
    }

    @Override // r54.e1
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
        textView2.setVisibility(((text == null || wk5.n0.K(text)) || !this.X) ? 8 : 0);
    }
}
