package com.tencent.mm.plugin.finder.live.ktv.view;

import ae2.a0;
import ae2.b0;
import ae2.m;
import ae2.z;
import aj0.b;
import aj0.c;
import android.content.Context;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import b92.e;
import b92.i;
import b92.j;
import b92.k;
import b92.l;
import b92.q;
import b92.s;
import b92.v;
import b92.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import g72.a;
import h62.t;
import i82.h;
import java.util.LinkedList;
import k82.l1;
import ka2.w;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ld2.u;
import n5.g1;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.f0;
import oh5.g;
import oh5.n;
import pp2.f5;
import qb2.w6;
import r82.r;
import rg0.j1;
import v72.p;
import wa2.m0;
import wq4.dj1;
import wq4.jo1;
import wq4.oo1;
import wq4.th1;
import z52.f;
import zd2.q0;
import zd2.v0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget;", "Landroid/widget/FrameLayout;", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setText", "Landroid/view/View$OnLongClickListener;", "l", "setOnLongClickListener", "Lv72/p;", "i", "Loh5/g;", "getBinding", "()Lv72/p;", "binding", "Li82/h;", "w", "getOnGiftItemCallback", "()Li82/h;", "onGiftItemCallback", "", "getEnableContinueClick", "()Z", "enableContinueClick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class KTVInteractiveWidget extends FrameLayout {

    /* renamed from: z */
    public static final /* synthetic */ int f105771z = 0;

    /* renamed from: d */
    public boolean f105772d;

    /* renamed from: e */
    public boolean f105773e;

    /* renamed from: f */
    public int f105774f;

    /* renamed from: g */
    public String f105775g;

    /* renamed from: h */
    public th1 f105776h;

    /* renamed from: i, reason: from kotlin metadata */
    public final g binding;

    /* renamed from: m */
    public final float f105778m;

    /* renamed from: n */
    public final float f105779n;

    /* renamed from: o */
    public final long f105780o;

    /* renamed from: p */
    public View.OnLongClickListener f105781p;

    /* renamed from: q */
    public final Object f105782q;

    /* renamed from: r */
    public w f105783r;

    /* renamed from: s */
    public k0 f105784s;

    /* renamed from: t */
    public k0 f105785t;

    /* renamed from: u */
    public k0 f105786u;

    /* renamed from: v */
    public q2 f105787v;

    /* renamed from: w, reason: from kotlin metadata */
    public final g onGiftItemCallback;

    /* renamed from: x */
    public i1 f105789x;

    /* renamed from: y */
    public l1 f105790y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KTVInteractiveWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final boolean a(KTVInteractiveWidget kTVInteractiveWidget, Context context, int i16, String str) {
        r rVar;
        kTVInteractiveWidget.getClass();
        boolean zO = j1.u().d().o(y2.USERINFO_FINDER_LIVE_KTV_SEND_GIFT_SHOWN_BOOLEAN_SYNC, false);
        m2.j("KTVInteractiveWidget", "[checkAndShowGuide] hasShownGuide:" + zO, null);
        if (!zO) {
            kTVInteractiveWidget.f105789x = new i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.df2, null);
            o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(lk.a(context, 12), lk.a(context, 12), 0.0f, 0.0f);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.eb4);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.f2w);
            TextView textView3 = (TextView) roundedCornerFrameLayout.findViewById(R.id.q56);
            TextView textView4 = (TextView) roundedCornerFrameLayout.findViewById(R.id.b5i);
            View viewFindViewById = roundedCornerFrameLayout.findViewById(R.id.khs);
            textView.setText(R.string.njl);
            sj.a(textView);
            o.d(textView4);
            sj.a(textView4);
            o.d(textView2);
            sj.a(textView2);
            o.d(textView3);
            sj.a(textView3);
            textView2.setText(String.valueOf(kTVInteractiveWidget.f105774f * i16));
            textView4.setOnClickListener(new j(kTVInteractiveWidget, str));
            viewFindViewById.setOnClickListener(new k(kTVInteractiveWidget, str, i16));
            i1 i1Var = kTVInteractiveWidget.f105789x;
            if (i1Var != null) {
                i1Var.f198461i = new l(kTVInteractiveWidget, roundedCornerFrameLayout);
            }
            if (i1Var != null) {
                i1Var.e(true);
            }
            i1 i1Var2 = kTVInteractiveWidget.f105789x;
            if (i1Var2 != null) {
                i1Var2.u();
            }
            w wVar = kTVInteractiveWidget.f105783r;
            if (wVar != null && (rVar = (r) wVar.T0(r.class)) != null) {
                rVar.Q3(1, str);
            }
        }
        return zO;
    }

    public static final void b(KTVInteractiveWidget kTVInteractiveWidget, String str, int i16) {
        th1 th1Var;
        FinderContact finderContact;
        kTVInteractiveWidget.f105775g = str;
        m2.j("KTVInteractiveWidget", "jumpToSendGift curGiftId:" + kTVInteractiveWidget.f105775g + " click!", null);
        w wVar = kTVInteractiveWidget.f105783r;
        if (wVar == null) {
            return;
        }
        Object obj = kTVInteractiveWidget.f105782q;
        if (obj instanceof Vibrator) {
            ((Vibrator) obj).vibrate(50L);
        }
        b bVar = b.U1;
        c cVar = wVar.f287993p;
        c.e(cVar, bVar, null, 2, null);
        b bVar2 = b.T1;
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", kTVInteractiveWidget.f105775g);
        bundle.putInt("PARAM_FINDER_LIVE_GIFT_BATCH_SUM", i16);
        bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", false);
        bundle.putBoolean("PARAM_FINDER_LIVE_GIFT_IS_PKG", false);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_FREE_GIFT", false);
        bundle.putBoolean("PARAM_FINDER_LIVE_GIFT_SEND_BY_KTV_OUTER", true);
        th1 th1Var2 = kTVInteractiveWidget.f105776h;
        if (!o.b((th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact.getUsername(), ((v0) wVar.P0(v0.class)).f444185n) && (th1Var = kTVInteractiveWidget.f105776h) != null) {
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            bundle.putString("PARAM_FINDER_LIVE_SEND_GIFT_TARGET_USER_NAME", finderContact2 != null ? finderContact2.getUsername() : null);
        }
        cVar.statusChange(bVar2, bundle);
    }

    private final p getBinding() {
        return (p) ((n) this.binding).getValue();
    }

    private final h getOnGiftItemCallback() {
        return (h) ((n) this.onGiftItemCallback).getValue();
    }

    private final void setText(String str) {
        getBinding().f379923c.setText(str);
        g1.a(this, null);
    }

    public final void c(Context context, m0 pluginAbility, a0 singState) {
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(singState, "singState");
        m2.j("KTVInteractiveWidget", "bindSendGift", null);
        if (pluginAbility instanceof w) {
            getBinding().f379924d.setVisibility(8);
            w wVar = (w) pluginAbility;
            this.f105783r = wVar;
            if (singState instanceof b0) {
                m mVar = ((b0) singState).f2585a;
                mVar.getClass();
                this.f105776h = mVar.f2661b;
            } else if (singState instanceof z) {
                m mVar2 = ((z) singState).f2696a;
                mVar2.getClass();
                this.f105776h = mVar2.f2661b;
            }
            e((dj1) ((t) wVar.P0(t.class)).f259306n.getValue(), context, wVar);
            this.f105785t = new e(this, context, pluginAbility);
            k0 k0Var = this.f105785t;
            o.d(k0Var);
            ((t) wVar.P0(t.class)).f259306n.observe((y) pluginAbility, k0Var);
        }
    }

    public final void d(m0 pluginAbility) {
        o.g(pluginAbility, "pluginAbility");
        m2.j("KTVInteractiveWidget", "bindTuning", null);
        a aVar = (a) pluginAbility.l(a.class);
        if (aVar != null) {
            aVar.N3(1, 2);
        }
        setText(getContext().getString(R.string.mjh));
        getBinding().f379922b.setVisibility(8);
        getBinding().f379924d.setVisibility(0);
        getBinding().f379924d.setImageResource(R.raw.icon_slippery_filled);
        setOnClickListener(new b92.g(pluginAbility));
        if (pluginAbility instanceof w) {
            this.f105784s = new b92.h(pluginAbility);
            k0 k0Var = this.f105784s;
            o.d(k0Var);
            ((t) ((w) pluginAbility).P0(t.class)).f259306n.observe((y) pluginAbility, k0Var);
            setVisibility(0);
        }
    }

    public final void e(dj1 dj1Var, Context context, w wVar) {
        jo1 jo1Var;
        String string;
        int i16;
        f0 f0Var;
        r rVar;
        LinkedList list;
        if (this.f105772d) {
            return;
        }
        this.f105772d = true;
        if (!(dj1Var != null && dj1Var.getInteger(4) == 1) || (jo1Var = (jo1) dj1Var.getCustom(0)) == null || (string = jo1Var.getString(0)) == null) {
            return;
        }
        w6 w6Var = w6.f335063a;
        f fVar = z52.h.J1;
        jo1 jo1Var2 = (jo1) dj1Var.getCustom(0);
        o.d(jo1Var2);
        w6Var.a(fVar.b(jo1Var2));
        if (((v0) wVar.P0(v0.class)).f444163i3 <= 0) {
            u.j(wVar, null, null, new b92.n(wVar, null), 3, null);
        }
        jo1 jo1Var3 = (jo1) dj1Var.getCustom(0);
        this.f105774f = jo1Var3 != null ? (int) jo1Var3.getFloat(9) : 1;
        this.f105775g = string;
        r rVar2 = (r) wVar.T0(r.class);
        if (rVar2 != null) {
            rVar2.f343297m = string;
        }
        if (this.f105790y == null) {
            this.f105790y = new l1(context, getOnGiftItemCallback(), b92.t.f13359d);
        }
        String string2 = dj1Var.getString(2);
        if (string2 == null) {
            string2 = context.getString(R.string.djc);
        }
        setText(string2);
        if (dj1Var.getInteger(3) > 0) {
            q2 q2Var = this.f105787v;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            i16 = 2;
            this.f105787v = u.j(wVar, null, null, new v(dj1Var, wVar, context, null), 3, null);
        } else {
            i16 = 2;
        }
        jo1 jo1Var4 = (jo1) dj1Var.getCustom(0);
        if (jo1Var4 != null) {
            oo1 oo1Var = (oo1) jo1Var4.getCustom(23);
            this.f105773e = (oo1Var == null || (list = oo1Var.getList(0)) == null || list.size() != 0) ? false : true;
            String string3 = jo1Var4.getString(i16);
            if (this.f105786u == null) {
                this.f105786u = new b92.o(this, string3, wVar);
                LiveMutableData liveMutableData = ((v0) wVar.P0(v0.class)).f444168j3;
                k0 k0Var = this.f105786u;
                o.d(k0Var);
                liveMutableData.observe(wVar, k0Var);
            }
            getBinding().f379922b.setVisibility(0);
            m2.j("KTVInteractiveWidget", "updateExposedGiftInfo sendGiftBtn show", null);
            gj0.c cVarA = new m1((ij0.e) ((n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(jo1Var4.getString(i16), f40.f119622f));
            ImageView ivInteractive = getBinding().f379922b;
            o.f(ivInteractive, "ivInteractive");
            cVarA.c(ivInteractive);
            setVisibility(0);
            w wVar2 = this.f105783r;
            if (wVar2 != null && (rVar = (r) wVar2.T0(r.class)) != null) {
                rVar.O3(1, dj1Var.getInteger(5), string);
            }
            setOnClickListener(new b92.w(jo1Var4, this, dj1Var, string, context));
            setOnLongClickListener(new x(jo1Var4, this, dj1Var, string));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("KTVInteractiveWidget", "updateExposedGiftInfo getGiftInfo null", null);
            setVisibility(8);
        }
    }

    /* renamed from: getEnableContinueClick, reason: from getter */
    public final boolean getF105773e() {
        return this.f105773e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        LiveMutableData liveMutableData;
        LiveMutableData liveMutableData2;
        super.onDetachedFromWindow();
        this.f105772d = false;
        setVisibility(8);
        w wVar = this.f105783r;
        if (wVar != null && (liveMutableData2 = ((t) wVar.P0(t.class)).f259306n) != null) {
            w wVar2 = this.f105783r;
            o.d(wVar2);
            liveMutableData2.removeObservers(wVar2);
        }
        w wVar3 = this.f105783r;
        if (wVar3 != null && (liveMutableData = ((v0) wVar3.P0(v0.class)).f444168j3) != null) {
            w wVar4 = this.f105783r;
            o.d(wVar4);
            liveMutableData.removeObservers(wVar4);
            q0 q0Var = (q0) liveMutableData.getValue();
            if (q0Var != null) {
                liveMutableData.postValue(new q0(xb5.m.f422286h, q0Var.f444006b, q0Var.f444007c));
            }
        }
        this.f105786u = null;
        i1 i1Var = this.f105789x;
        if (i1Var != null) {
            i1Var.t();
        }
        this.f105789x = null;
        l1 l1Var = this.f105790y;
        if (l1Var != null) {
            l1Var.f287199e.dismiss();
        }
        this.f105790y = null;
        m2.j("KTVInteractiveWidget", "onDetachedFromWindow", null);
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f105781p = onLongClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KTVInteractiveWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105774f = 1;
        this.binding = oh5.h.a(new i(context, this));
        this.f105778m = 1.1f;
        this.f105779n = 1.0f;
        this.f105780o = 150L;
        this.f105782q = context.getSystemService("vibrator");
        this.onGiftItemCallback = oh5.h.a(new q(this, context));
        setOnTouchListener(new b92.r(new GestureDetector(getContext(), new s(this)), this));
    }
}
