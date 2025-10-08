package com.tencent.mm.plugin.shake.shakecard.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ShakeAcceptCouponCardEvent;
import com.tencent.mm.autogen.events.ShakeCardGiftedEvent;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.h2;
import dl.eu;
import dl.fu;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import nt0.n8;
import rj.k;
import wu0.f;

/* loaded from: classes9.dex */
public class e extends h2 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f152318J = vj0.b.D() + "card";
    public boolean A;
    public int B;
    public hq3.d C;
    public fu D;
    public String E;
    public Resources F;
    public c G;
    public d H;
    public final IListener I;

    /* renamed from: d, reason: collision with root package name */
    public View f152319d;

    /* renamed from: e, reason: collision with root package name */
    public View f152320e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f152321f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f152322g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f152323h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f152324i;

    /* renamed from: m, reason: collision with root package name */
    public Button f152325m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f152326n;

    /* renamed from: o, reason: collision with root package name */
    public ProgressBar f152327o;

    /* renamed from: p, reason: collision with root package name */
    public View f152328p;

    /* renamed from: q, reason: collision with root package name */
    public View f152329q;

    /* renamed from: r, reason: collision with root package name */
    public View f152330r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f152331s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f152332t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f152333u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f152334v;

    /* renamed from: w, reason: collision with root package name */
    public View f152335w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f152336x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f152337y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f152338z;

    public e(Context context, int i16) {
        super(context, R.style.f50315we);
        this.f152338z = false;
        this.A = false;
        this.B = 0;
        this.E = "";
        this.G = c.PRE_ACCEPT;
        final b0 b0Var = b0.f50648d;
        this.I = new IListener<ShakeCardGiftedEvent>(b0Var) { // from class: com.tencent.mm.plugin.shake.shakecard.ui.ShakeCardDialog$1
            {
                this.__eventId = 1298970405;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                e eVar = this.f152309d;
                eVar.dismiss();
                d dVar = eVar.H;
                if (dVar != null) {
                    dVar.a();
                }
                m2.j("MicroMsg.ShakeCardDialog", "gift event come, do close ShakeCardDialog", null);
                return false;
            }
        };
        a aVar = new a(this);
        m2.j("MicroMsg.ShakeCardDialog", "init shake card dialog", null);
        this.F = context.getResources();
        setCanceledOnTouchOutside(true);
        getWindow().setSoftInputMode(2);
        View viewInflate = View.inflate(context, R.layout.cmf, null);
        this.f152319d = viewInflate;
        this.f152320e = viewInflate.findViewById(R.id.mqk);
        this.f152322g = (TextView) this.f152319d.findViewById(R.id.bco);
        this.f152323h = (TextView) this.f152319d.findViewById(R.id.bc7);
        this.f152324i = (TextView) this.f152319d.findViewById(R.id.b9e);
        this.f152321f = (ImageView) this.f152319d.findViewById(R.id.b8u);
        this.f152325m = (Button) this.f152319d.findViewById(R.id.b76);
        this.f152326n = (TextView) this.f152319d.findViewById(R.id.b7b);
        this.f152327o = (ProgressBar) this.f152319d.findViewById(R.id.bbk);
        this.f152321f.setOnClickListener(aVar);
        this.f152325m.setOnClickListener(aVar);
        this.f152328p = this.f152319d.findViewById(R.id.f40248b84);
        this.f152329q = this.f152319d.findViewById(R.id.pm9);
        this.f152330r = this.f152319d.findViewById(R.id.bcs);
        this.f152331s = (ImageView) this.f152319d.findViewById(R.id.bas);
        this.f152332t = (TextView) this.f152319d.findViewById(R.id.bcg);
        this.f152333u = (TextView) this.f152319d.findViewById(R.id.b8b);
        this.f152334v = (TextView) this.f152319d.findViewById(R.id.bcd);
        this.f152335w = this.f152319d.findViewById(R.id.bbq);
        this.f152336x = (ImageView) this.f152319d.findViewById(R.id.m1v);
        this.f152337y = (TextView) this.f152319d.findViewById(R.id.m1u);
        this.B = iq3.a.c();
    }

    public static void d(e eVar) {
        eVar.getClass();
        m2.j("MicroMsg.ShakeCardDialog", "doNetSceneAccept()", null);
        if (TextUtils.isEmpty(eVar.C.f264356b)) {
            m2.e("MicroMsg.ShakeCardDialog", "card_tp_id is empty befor doNetSceneAccept", null);
            return;
        }
        ShakeAcceptCouponCardEvent shakeAcceptCouponCardEvent = new ShakeAcceptCouponCardEvent();
        shakeAcceptCouponCardEvent.f52113h = null;
        hq3.d dVar = eVar.C;
        String str = dVar.f264356b;
        eu euVar = shakeAcceptCouponCardEvent.f52112g;
        euVar.f212745a = str;
        euVar.f212746b = dVar.f264357c;
        euVar.f212747c = 15;
        shakeAcceptCouponCardEvent.f181874d = new b(eVar, shakeAcceptCouponCardEvent);
        shakeAcceptCouponCardEvent.b(Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            d dVar = this.H;
            if (dVar != null) {
                dVar.a();
            }
            if (this.G != c.ACCEPTED_SUCCES && !this.A) {
                this.A = true;
                m2.j("MicroMsg.ShakeCardDialog", "ShakeCardDialog card is not cancel accepte", null);
                s1 s1VarE = n8.e();
                hq3.d dVar2 = this.C;
                s1VarE.g(new hq3.a(dVar2.f264356b, dVar2.f264357c));
            }
            this.I.dead();
            m2.j("MicroMsg.ShakeCardDialog", "dismiss ShakeCardDialog", null);
            super.dismiss();
        } catch (Exception e16) {
            m2.e("MicroMsg.ShakeCardDialog", "dismiss exception, e = " + e16.getMessage(), null);
        }
    }

    public final void e() {
        c cVar = this.G;
        if (cVar == c.PRE_ACCEPT || cVar == c.ACCEPTED_FAIL) {
            if (TextUtils.isEmpty(this.C.f264366l)) {
                this.f152325m.setText(R.string.arj);
                return;
            } else {
                this.f152325m.setText(this.C.f264366l);
                return;
            }
        }
        if (cVar == c.ACCEPTING) {
            this.f152325m.setText("");
        } else if (cVar == c.ACCEPTED_SUCCES) {
            this.f152325m.setText(R.string.f48888j24);
        }
    }

    public final void g() {
        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.a9s);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
        Paint paint = shapeDrawable.getPaint();
        String str = this.C.f264361g;
        int iRgb = Color.rgb(66, 66, 66);
        if (str == null || str.length() < 7 || !str.startsWith("#")) {
            m2.e("MicroMsg.ShakeCardUtil", "string format error", null);
        } else {
            try {
                String upperCase = str.substring(1).toUpperCase();
                iRgb = Color.argb(255, Integer.parseInt(upperCase.substring(0, 2), 16), Integer.parseInt(upperCase.substring(2, 4), 16), Integer.parseInt(upperCase.substring(4, 6), 16));
            } catch (Exception e16) {
                m2.e("MicroMsg.ShakeCardUtil", e16.toString(), null);
            }
        }
        paint.setColor(iRgb);
        this.f152330r.setBackgroundDrawable(shapeDrawable);
        e();
        if (!TextUtils.isEmpty(this.C.f264364j)) {
            this.f152322g.setText(this.C.f264364j);
        }
        if (!TextUtils.isEmpty(this.C.f264369o)) {
            this.f152323h.setText(this.C.f264369o);
            this.f152323h.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.C.f264365k)) {
            this.f152324i.setText(this.C.f264365k);
            this.f152324i.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.C.f264360f)) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.a9r);
            ImageView imageView = this.f152331s;
            String str2 = this.C.f264360f;
            if (imageView != null && !TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str2)) {
                    imageView.setImageResource(R.raw.shake_card_package_defaultlogo);
                } else {
                    f fVar = new f();
                    fVar.f417286g = vj0.b.D();
                    fVar.f417285f = String.format("%s/%s", f152318J, k.g(str2.getBytes()));
                    fVar.f417281b = true;
                    fVar.f417299t = true;
                    fVar.f417280a = true;
                    fVar.f417290k = dimensionPixelSize;
                    fVar.f417289j = dimensionPixelSize;
                    fVar.f417294o = R.raw.shake_card_package_defaultlogo;
                    vu0.a.b().h(str2, imageView, fVar.a());
                }
            }
        }
        if (!TextUtils.isEmpty(this.C.f264358d)) {
            this.f152332t.setText(this.C.f264358d);
        }
        if (!TextUtils.isEmpty(this.C.f264359e)) {
            this.f152333u.setText(this.C.f264359e);
        }
        if (this.C.f264368n > 0) {
            TextView textView = this.f152334v;
            Context context = getContext();
            Object[] objArr = new Object[1];
            long j16 = this.C.f264368n * 1000;
            new GregorianCalendar().setTimeInMillis(j16);
            if (iq3.a.f272023a == null) {
                iq3.a.f272023a = new SimpleDateFormat("yyyy.MM.dd");
            }
            objArr[0] = iq3.a.f272023a.format(new Date(j16));
            textView.setText(context.getString(R.string.aw5, objArr));
        }
        if (this.G == c.ACCEPTED_FAIL) {
            this.f152326n.setVisibility(0);
        } else {
            this.f152326n.setVisibility(8);
        }
    }

    public final void h() {
        c cVar = this.G;
        if (cVar == c.ACCEPTED_SUCCES) {
            View view = this.f152328p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f152335w;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (cVar == c.PRE_ACCEPT || cVar == c.ACCEPTING || cVar == c.ACCEPTED_FAIL) {
            View view3 = this.f152328p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f152335w;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/shake/shakecard/ui/ShakeCardDialog", "updateLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f152319d);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            m2.j("MicroMsg.ShakeCardDialog", "back key in shake card dialog", null);
            dismiss();
            d dVar = this.H;
            if (dVar != null) {
                dVar.a();
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }
}
