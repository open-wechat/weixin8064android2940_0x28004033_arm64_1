package wh1;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import b94.j5;
import b94.k5;
import b94.w4;
import b94.y4;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.ui.q0;
import com.tencent.mm.plugin.ball.view.CircleAnimateView;
import com.tencent.mm.plugin.ball.view.CircleImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ji1.e0;
import ki1.i2;
import urgen.ur_0025.UR_B9B9;
import urgen.ur_0025.UR_D52B;
import vt.i0;
import wt0.d0;

/* loaded from: classes13.dex */
public class b extends c2 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;

    /* renamed from: p, reason: collision with root package name */
    public static final int f391997p = is4.a.f(a3.f181960a, R.dimen.a1o);

    /* renamed from: q, reason: collision with root package name */
    public static final int f391998q = is4.a.f(a3.f181960a, R.dimen.a17);

    /* renamed from: r, reason: collision with root package name */
    public static final int f391999r = is4.a.f(a3.f181960a, R.dimen.a1p);

    /* renamed from: s, reason: collision with root package name */
    public static final int f392000s = is4.a.f(a3.f181960a, R.dimen.a18);

    /* renamed from: t, reason: collision with root package name */
    public static final int f392001t = is4.a.f(a3.f181960a, R.dimen.f37341ao3);

    /* renamed from: u, reason: collision with root package name */
    public static final int f392002u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f392003v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f392004w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f392005x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f392006y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f392007z;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f392008d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f392009e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f392010f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f392011g;

    /* renamed from: h, reason: collision with root package name */
    public List f392012h;

    /* renamed from: i, reason: collision with root package name */
    public fi1.e f392013i;

    /* renamed from: m, reason: collision with root package name */
    public fi1.c f392014m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f392015n;

    /* renamed from: o, reason: collision with root package name */
    public i2 f392016o;

    static {
        is4.a.f(a3.f181960a, R.dimen.anz);
        f392002u = is4.a.f(a3.f181960a, R.dimen.a1l);
        f392003v = is4.a.f(a3.f181960a, R.dimen.a1m);
        f392004w = is4.a.f(a3.f181960a, R.dimen.a1k);
        is4.a.f(a3.f181960a, R.dimen.a1e);
        is4.a.f(a3.f181960a, R.dimen.a1g);
        is4.a.f(a3.f181960a, R.dimen.a1a);
        is4.a.f(a3.f181960a, R.dimen.a1c);
        f392005x = is4.a.f(a3.f181960a, R.dimen.a1f);
        f392006y = is4.a.f(a3.f181960a, R.dimen.a1h);
        f392007z = is4.a.f(a3.f181960a, R.dimen.a1b);
        A = is4.a.f(a3.f181960a, R.dimen.a1d);
        B = e0.a(is4.a.f(a3.f181960a, R.dimen.f36464bn));
        C = e0.a(is4.a.f(a3.f181960a, R.dimen.a1h));
        D = e0.a(is4.a.f(a3.f181960a, R.dimen.a1b));
        E = e0.a(is4.a.f(a3.f181960a, R.dimen.f36464bn));
        is4.a.f(a3.f181960a, R.dimen.anx);
        is4.a.f(a3.f181960a, R.dimen.anw);
        a3.f181964e.getString(R.string.ntx);
        a3.f181964e.getString(R.string.nty);
        a3.f181964e.getColor(R.color.ajr);
        a3.f181964e.getColor(R.color.ajq);
    }

    public b(Context context) {
        j5 j5Var;
        String str = z.f182616a;
        this.f392008d = false;
        this.f392009e = context;
        int i16 = y4.f13534d;
        w4 w4Var = (w4) UR_B9B9.UR_1332();
        if (w4Var == null || (j5Var = (j5) UR_B9B9.UR_A27C(((y4) w4Var).getCppPointer())) == null) {
            return;
        }
        this.f392008d = UR_D52B.UR_8067(((k5) j5Var).getCppPointer(), "clicfg_enable_ting_audio_interaction", false) | false;
    }

    public static boolean v(BallInfo ballInfo) {
        int i16;
        return ((i0) ((wt.e0) n0.c(wt.e0.class))).da().U() ? ballInfo.K : !ballInfo.I || (i16 = ballInfo.f87634d) == 16 || i16 == 17 || i16 == 19 || i16 == 20;
    }

    public final void A(k kVar, BallInfo ballInfo) {
        if (ballInfo.I) {
            y(kVar, ji1.w.o(ballInfo), ballInfo);
            return;
        }
        int i16 = ballInfo.f87648u;
        if (i16 != -1) {
            y(kVar, i16, ballInfo);
            return;
        }
        int iN = ji1.w.n(ballInfo);
        if (x8.K0(ballInfo.f87645r)) {
            y(kVar, iN, ballInfo);
        } else {
            kVar.f392047t = -1;
            d0.f417016a.m(new f(this, kVar, iN, ballInfo), ballInfo.f87645r, ki1.a.f289686d);
        }
    }

    public final void C(final k kVar, BallInfo ballInfo) {
        boolean zV = v(ballInfo);
        int i16 = 8;
        if (kVar.f392043p != null) {
            boolean zW = w();
            ImageView imageView = kVar.f392043p;
            if (zW) {
                BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
                imageView.setImageResource(ballButtonInfo.f87657d ? R.raw.icons_filled_pause : R.raw.icons_filled_specialplay);
                Boolean bool = ji1.w.f280213a;
                imageView.setVisibility(((ballInfo.H == 2) && ballButtonInfo.f87658e) ? 0 : 8);
                if (imageView.getVisibility() == 0) {
                    imageView.setTag(R.id.nwb, new ViewTag());
                    imageView.post(new h(this, kVar));
                }
                imageView.setOnClickListener(new i(this, ballInfo));
            } else {
                imageView.setVisibility(v(ballInfo) ? 0 : 8);
            }
        }
        ImageView imageView2 = kVar.f392044q;
        if (imageView2 != null) {
            if (w() && this.f392008d) {
                Boolean bool2 = ji1.w.f280213a;
                if ((ballInfo.H == 2) && ballInfo.f87637g.equals("TingMusicFloatBall")) {
                    i16 = 0;
                }
                imageView2.setVisibility(i16);
                if (imageView2.getVisibility() == 0) {
                    imageView2.setTag(R.id.nwb, new ViewTag());
                    imageView2.post(new Runnable() { // from class: wh1.b$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ExpandTouchDelegate.expand(kVar.f392044q, 50, 50, 50, 50);
                        }
                    });
                }
                imageView2.setOnClickListener(new g(this, ballInfo));
            } else {
                imageView2.setVisibility(8);
            }
        }
        kVar.itemView.setTag(ballInfo);
        if (!zV || this.f392013i == null) {
            kVar.itemView.setOnClickListener(null);
        } else {
            kVar.itemView.setOnClickListener(new j(this, ballInfo));
        }
        boolean z16 = q0.e().f87932g;
        int i17 = f392002u;
        if (z16) {
            View view = kVar.itemView;
            boolean z17 = this.f392010f;
            view.setPadding(z17 ? B : C + i17, 0, z17 ? D + i17 : E, 0);
        } else {
            View view2 = kVar.itemView;
            boolean z18 = this.f392010f;
            view2.setPadding(z18 ? f392005x : f392006y + i17, 0, z18 ? f392007z + i17 : A, 0);
        }
    }

    public final void F(k kVar, BallInfo ballInfo) {
        View view = ballInfo.f87640m;
        if (view != null && ballInfo.I) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) ballInfo.f87640m.getParent()).removeView(ballInfo.f87640m);
            }
            LinearLayout linearLayout = kVar.f392045r;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = kVar.f392046s;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
                linearLayout2.removeAllViews();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 8388627;
                linearLayout2.addView(ballInfo.f87640m, layoutParams);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = kVar.f392045r;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        LinearLayout linearLayout4 = kVar.f392046s;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        p pVar = o.f392050a;
        TextView textView = kVar.f392040m;
        if (!pVar.b(textView, ballInfo)) {
            int i16 = ballInfo.f87634d;
            Context context = this.f392009e;
            if (i16 == 20) {
                String string = context.getString(R.string.far);
                Object[] objArr = new Object[1];
                String str = ballInfo.f87651x;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                objArr[0] = str;
                H(textView, String.format(string, objArr));
            } else {
                H(textView, x8.u1(ballInfo.f87651x, context.getString(R.string.ntv)));
            }
        }
        String str2 = ballInfo.f87653z;
        TextView textView2 = kVar.f392041n;
        H(textView2, str2);
        int visibility = textView.getVisibility();
        LinearLayout linearLayout5 = kVar.f392042o;
        if (visibility == 8 && textView2.getVisibility() == 8) {
            linearLayout5.setVisibility(8);
        } else {
            linearLayout5.setVisibility(0);
        }
    }

    public final void G(k kVar, BallInfo ballInfo) {
        if (this.f392011g) {
            kVar.f392039i.setVisibility(4);
        } else {
            kVar.f392039i.setVisibility(0);
            if (w()) {
                kVar.f392038h.setImageResource(R.raw.float_ball_icon_close_regular);
                ImageView imageView = kVar.f392038h;
                imageView.setColorFilter(is4.a.d(imageView.getContext(), R.color.BW_50));
            } else {
                kVar.f392038h.setImageResource(R.raw.icons_filled_close);
                ImageView imageView2 = kVar.f392038h;
                imageView2.setColorFilter(is4.a.d(imageView2.getContext(), R.color.BW_50));
            }
            kVar.f392039i.setOnClickListener(new d(this, ballInfo, kVar));
        }
        int i16 = ballInfo.f87635e;
        if (i16 == 6) {
            kVar.f392039i.setContentDescription(a3.f181964e.getString(R.string.jpg));
            return;
        }
        if (i16 == 2 || i16 == 50) {
            kVar.f392039i.setContentDescription(a3.f181964e.getString(R.string.jox));
        } else if (i16 == 16) {
            kVar.f392039i.setContentDescription(a3.f181964e.getString(R.string.f49073jp4));
        } else {
            kVar.f392039i.setContentDescription(a3.f181964e.getString(R.string.f49071jp2));
        }
    }

    public final void H(TextView textView, String str) {
        if (x8.K0(str)) {
            textView.setText("");
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(Html.fromHtml(str));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        if (ji1.w.a(this.f392012h)) {
            return this.f392012h.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (!ji1.w.a(this.f392012h) || i16 < 0 || i16 >= this.f392012h.size()) {
            return 1;
        }
        BallInfo ballInfo = (BallInfo) this.f392012h.get(i16);
        return (ballInfo.I || ballInfo.f87634d == 20) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        k kVar = (k) h3Var;
        if (!ji1.w.a(this.f392012h) || i16 < 0 || i16 >= this.f392012h.size()) {
            return;
        }
        BallInfo ballInfo = (BallInfo) this.f392012h.get(i16);
        kVar.f392035e = i16;
        kVar.f392034d = ballInfo;
        kVar.itemView.setTranslationX(0.0f);
        View view = kVar.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$FloatMenuViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$FloatMenuViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        G(kVar, ballInfo);
        A(kVar, ballInfo);
        F(kVar, ballInfo);
        C(kVar, ballInfo);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        boolean zW = w();
        int i17 = f392004w;
        int i18 = f392002u;
        if (zW) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.e9_, (ViewGroup) null, false);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(f392001t + i18, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i17;
            viewInflate.setLayoutParams(layoutParams);
            return new k(this, viewInflate, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.e98, (ViewGroup) viewInflate.findViewById(R.id.u5i), false));
        }
        if (i16 == 1) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bo9, (ViewGroup) null, false);
            viewInflate2.setLayoutParams(new RecyclerView.LayoutParams(f391997p + i18, f391998q + f392003v + i17));
            return new k(this, viewInflate2, null);
        }
        View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bo_, (ViewGroup) null, false);
        viewInflate3.setLayoutParams(new RecyclerView.LayoutParams(f391999r + i18, f392000s));
        return new k(this, viewInflate3, null);
    }

    public boolean w() {
        return ((i0) ((wt.e0) n0.c(wt.e0.class))).da().U();
    }

    public void x() {
        super.notifyDataSetChanged();
    }

    public final void y(k kVar, int i16, BallInfo ballInfo) {
        if (i16 != -1) {
            if (y1.b(a3.f181960a, i16)) {
                int i17 = kVar.f392047t;
                CircleAnimateView circleAnimateView = kVar.f392037g;
                if (i17 != i16) {
                    kVar.f392036f.setVisibility(8);
                    circleAnimateView.setVisibility(0);
                    try {
                        circleAnimateView.setImageResource(i16);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.FloatBallMenuAdapter", e16, "setIconAnimateView exception:%s", e16);
                        circleAnimateView.setImageResource(ji1.w.o(ballInfo));
                    }
                }
                long j16 = ballInfo.A;
                if (j16 >= 0) {
                    circleAnimateView.setProgress(j16);
                } else {
                    circleAnimateView.setProgress(-2147483648L);
                }
            } else {
                int i18 = kVar.f392047t;
                CircleImageView circleImageView = kVar.f392036f;
                if (i18 != i16) {
                    kVar.f392037g.setVisibility(8);
                    circleImageView.setVisibility(0);
                    try {
                        circleImageView.setImageResource(i16);
                    } catch (Exception e17) {
                        m2.n("MicroMsg.FloatBallMenuAdapter", e17, "setIconImageView exception:%s", e17);
                        int iN = ji1.w.n(ballInfo);
                        circleImageView.setImageResource(iN);
                        ballInfo.f87648u = iN;
                    }
                }
                long j17 = ballInfo.A;
                if (j17 >= 0) {
                    circleImageView.setProgress(j17);
                } else {
                    circleImageView.setProgress(-2147483648L);
                }
            }
        } else if (ballInfo.f87650w != null) {
            kVar.f392036f.setVisibility(8);
            CircleAnimateView circleAnimateView2 = kVar.f392037g;
            circleAnimateView2.setVisibility(0);
            Drawable drawable = ballInfo.f87650w;
            if (drawable != kVar.f392048u) {
                kVar.f392048u = drawable;
                circleAnimateView2.setImageDrawable(drawable);
                if (drawable instanceof AnimationDrawable) {
                    ((AnimationDrawable) drawable).start();
                }
            }
        } else {
            kVar.f392036f.setVisibility(4);
            kVar.f392037g.setVisibility(4);
        }
        kVar.f392047t = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        k kVar = (k) h3Var;
        if (!ji1.w.a(this.f392012h) || i16 < 0 || i16 >= this.f392012h.size()) {
            return;
        }
        BallInfo ballInfo = (BallInfo) this.f392012h.get(i16);
        kVar.f392035e = i16;
        kVar.f392034d = ballInfo;
        kVar.itemView.setTranslationX(0.0f);
        View view = kVar.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$FloatMenuViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/ball/adapter/FloatBallMenuAdapter$FloatMenuViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        G(kVar, ballInfo);
        A(kVar, ballInfo);
        F(kVar, ballInfo);
        C(kVar, ballInfo);
    }
}
