package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class jf extends z7 implements View.OnClickListener {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f112184z = 0;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f112185h;

    /* renamed from: i, reason: collision with root package name */
    public di5.q f112186i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f112187m;

    /* renamed from: n, reason: collision with root package name */
    public final View f112188n;

    /* renamed from: o, reason: collision with root package name */
    public final View f112189o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f112190p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f112191q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f112192r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f112193s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f112194t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f112195u;

    /* renamed from: v, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f112196v;

    /* renamed from: w, reason: collision with root package name */
    public z52.h f112197w;

    /* renamed from: x, reason: collision with root package name */
    public pe0 f112198x;

    /* renamed from: y, reason: collision with root package name */
    public long f112199y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqd, (ViewGroup) this, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f112188n = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.drl);
        View viewFindViewById = viewInflate.findViewById(R.id.dsr);
        this.f112189o = viewFindViewById;
        this.f112190p = (TextView) viewInflate.findViewById(R.id.dst);
        this.f112191q = (TextView) viewInflate.findViewById(R.id.hoy);
        this.f112192r = (TextView) viewInflate.findViewById(R.id.hou);
        this.f112193s = (ImageView) viewInflate.findViewById(R.id.how);
        this.f112194t = (TextView) viewInflate.findViewById(R.id.hox);
        TextView textView = (TextView) viewInflate.findViewById(R.id.hot);
        this.f112196v = kotlinx.coroutines.y0.b();
        this.f112198x = pe0.f107836f;
        imageView.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
        textView.setOnClickListener(this);
        setTextBold(textView);
    }

    public final void b() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f112187m;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f112187m = null;
    }

    public final void c(int i16) {
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin;
        qb2.dd ddVarV0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", "showWecoinInfo scene:" + i16, null);
        View view = this.f112188n;
        if (!(view.getContext() instanceof FragmentActivity) || (basePlugin = getBasePlugin()) == null || (ddVarV0 = basePlugin.V0()) == null) {
            return;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        qb2.dd.h(ddVarV0, (FragmentActivity) context, i16, 0, new df(i16, this), 4, null);
    }

    public final di5.q getJoinCallBack() {
        return this.f112186i;
    }

    public final di5.l getWecoinClickCallBack() {
        return this.f112185h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.drl) {
            b();
        } else {
            boolean z16 = true;
            if (numValueOf != null && numValueOf.intValue() == R.id.dsr) {
                b();
                c(1);
            } else if (numValueOf != null && numValueOf.intValue() == R.id.hot) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
                    z16 = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                }
                q52.i.f333220a = jCurrentTimeMillis;
                if (z16) {
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                if (!this.f112195u) {
                    View view2 = this.f112188n;
                    tw4.u7.m(view2.getContext(), view2.getContext().getResources().getString(R.string.dk6));
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                } else {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434712o, null, this.f112198x, 2, null);
                    kotlinx.coroutines.l.d(this.f112196v, null, null, new af(this, null), 3, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansJoinWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setJoinCallBack(di5.q qVar) {
        this.f112186i = qVar;
    }

    public final void setWecoinClickCallBack(di5.l lVar) {
        this.f112185h = lVar;
    }
}
