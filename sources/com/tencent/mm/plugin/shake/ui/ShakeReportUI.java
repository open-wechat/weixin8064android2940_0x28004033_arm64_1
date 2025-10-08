package com.tencent.mm.plugin.shake.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b94.e2;
import b94.u1;
import b94.w1;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.unit_rc.BaseObjectDef;
import f74.j4;
import f74.k8;
import gf5.kb0;
import gf5.xc0;
import gl.d4;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.i8;
import nt0.n8;
import nt0.x7;
import pa0.m4;
import pa0.z2;
import tw4.m9;
import tw4.u7;
import urgen.ur_0025.UR_8227;
import vj.i9;
import vj.k9;
import vj.q8;
import vj.u8;
import vr.v1;
import wq4.n64;
import wq4.p64;

@tw4.a(32)
@p55.d(0)
/* loaded from: classes9.dex */
public class ShakeReportUI extends MMActivity implements i8, eq3.x, ht4.x0, ht4.o0, yy0.r0, hq3.e {

    /* renamed from: l2 */
    public static final List f152366l2 = new CopyOnWriteArrayList();
    public Animation A;
    public Animation B;
    public WeImageView B1;
    public Animation C;
    public TextView C1;
    public Animation D;
    public WeImageView D1;
    public Animation E;
    public TextView E1;
    public Animation F;
    public ImageView F1;
    public Animation G;
    public Animation H;
    public ImageView H1;
    public Animation I;
    public View I1;
    public ImageView J1;
    public ImageView K1;
    public View L;
    public ImageView L1;
    public View M;
    public ImageView M1;
    public View N;
    public View N1;
    public View O1;
    public View P;
    public View P1;
    public View Q;
    public View Q1;
    public AnimatorSet R;
    public View R1;
    public AnimatorSet S;
    public AnimatorSet T;
    public com.tencent.mm.plugin.shake.shakecard.ui.e T1;
    public jq3.t V;
    public MMAnimateView W;
    public MMAnimateView X;
    public ImageView Y;
    public boolean Z;
    public boolean Z1;

    /* renamed from: b2 */
    public ru0.e f152369b2;

    /* renamed from: d2 */
    public kb0 f152371d2;

    /* renamed from: e2 */
    public xc0 f152373e2;

    /* renamed from: f2 */
    public int f152375f2;

    /* renamed from: g */
    public boolean f152376g;

    /* renamed from: g2 */
    public boolean f152377g2;

    /* renamed from: h2 */
    public boolean f152379h2;

    /* renamed from: i2 */
    public long f152381i2;

    /* renamed from: j2 */
    public final IListener f152382j2;

    /* renamed from: k2 */
    public final View.OnClickListener f152383k2;

    /* renamed from: l1 */
    public WeImageView f152384l1;

    /* renamed from: o */
    public wp4.d f152387o;

    /* renamed from: p */
    public i f152388p;

    /* renamed from: p0 */
    public TextView f152389p0;

    /* renamed from: p1 */
    public WeImageView f152390p1;

    /* renamed from: q1 */
    public WeImageView f152392q1;

    /* renamed from: r */
    public View f152393r;

    /* renamed from: r1 */
    public WeImageView f152394r1;

    /* renamed from: s */
    public View f152395s;

    /* renamed from: t */
    public TextView f152397t;

    /* renamed from: u */
    public TextView f152399u;

    /* renamed from: v */
    public TextView f152401v;

    /* renamed from: w */
    public View f152403w;

    /* renamed from: x */
    public View f152405x;

    /* renamed from: x0 */
    public TextView f152406x0;

    /* renamed from: y */
    public View f152408y;

    /* renamed from: y0 */
    public int f152409y0;

    /* renamed from: z */
    public View f152411z;

    /* renamed from: z1 */
    public Dialog f152412z1;

    /* renamed from: e */
    public boolean f152372e = false;

    /* renamed from: f */
    public boolean f152374f = false;

    /* renamed from: h */
    public boolean f152378h = false;

    /* renamed from: i */
    public boolean f152380i = false;

    /* renamed from: m */
    public boolean f152385m = false;

    /* renamed from: n */
    public int f152386n = 22;

    /* renamed from: q */
    public final eq3.a0 f152391q = new eq3.a0();

    /* renamed from: J */
    public boolean f152367J = false;
    public int K = 1;
    public Boolean U = Boolean.FALSE;

    /* renamed from: s1 */
    public View f152396s1 = null;

    /* renamed from: t1 */
    public View f152398t1 = null;

    /* renamed from: u1 */
    public MMImageView f152400u1 = null;

    /* renamed from: v1 */
    public TextView f152402v1 = null;

    /* renamed from: w1 */
    public ImageView f152404w1 = null;

    /* renamed from: x1 */
    public String f152407x1 = "";

    /* renamed from: y1 */
    public Bitmap f152410y1 = null;
    public eq3.r A1 = null;
    public int G1 = 1;
    public int S1 = 0;
    public boolean U1 = false;
    public final Map V1 = new HashMap();
    public boolean W1 = false;
    public boolean X1 = true;
    public boolean Y1 = false;

    /* renamed from: a2 */
    public boolean f152368a2 = false;

    /* renamed from: c2 */
    public final ru0.c f152370c2 = new ru0.c() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.1

        /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$1$1 */
        class DialogInterfaceOnClickListenerC00641 implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC00641() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                l2.c(ShakeReportUI.this);
            }
        }

        public AnonymousClass1() {
        }

        @Override // ru0.c
        public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            if (!z16) {
                if (!shakeReportUI.Z1 && !l2.a()) {
                    ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                    shakeReportUI2.Z1 = true;
                    tw4.e1.B(shakeReportUI2, shakeReportUI2.getString(R.string.fs_), shakeReportUI.getString(R.string.yv), shakeReportUI.getString(R.string.g6z), shakeReportUI.getString(R.string.sg), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.1.1
                        public DialogInterfaceOnClickListenerC00641() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i162) {
                            l2.c(ShakeReportUI.this);
                        }
                    }, null);
                }
                m2.s("MicroMsg.ShakeReportUI", "getLocation fail", null);
                return false;
            }
            n8.b().q().x(y2.USERINFO_SHAKE_TV_LATITUDE_STRING, f17 + "");
            n8.b().q().x(y2.USERINFO_SHAKE_TV_LONGTITUDE_STRING, f16 + "");
            n8.b().q().x(y2.USERINFO_SHAKE_TV_ACCURACY_STRING, d17 + "");
            shakeReportUI.f152368a2 = true;
            ru0.e eVar = shakeReportUI.f152369b2;
            if (eVar == null) {
                return false;
            }
            ((ru0.p) eVar).k(shakeReportUI.f152370c2);
            return false;
        }
    };

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$1 */
    public class AnonymousClass1 implements ru0.c {

        /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$1$1 */
        class DialogInterfaceOnClickListenerC00641 implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC00641() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                l2.c(ShakeReportUI.this);
            }
        }

        public AnonymousClass1() {
        }

        @Override // ru0.c
        public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            if (!z16) {
                if (!shakeReportUI.Z1 && !l2.a()) {
                    ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                    shakeReportUI2.Z1 = true;
                    tw4.e1.B(shakeReportUI2, shakeReportUI2.getString(R.string.fs_), shakeReportUI.getString(R.string.yv), shakeReportUI.getString(R.string.g6z), shakeReportUI.getString(R.string.sg), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.1.1
                        public DialogInterfaceOnClickListenerC00641() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i162) {
                            l2.c(ShakeReportUI.this);
                        }
                    }, null);
                }
                m2.s("MicroMsg.ShakeReportUI", "getLocation fail", null);
                return false;
            }
            n8.b().q().x(y2.USERINFO_SHAKE_TV_LATITUDE_STRING, f17 + "");
            n8.b().q().x(y2.USERINFO_SHAKE_TV_LONGTITUDE_STRING, f16 + "");
            n8.b().q().x(y2.USERINFO_SHAKE_TV_ACCURACY_STRING, d17 + "");
            shakeReportUI.f152368a2 = true;
            ru0.e eVar = shakeReportUI.f152369b2;
            if (eVar == null) {
                return false;
            }
            ((ru0.p) eVar).k(shakeReportUI.f152370c2);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$10 */
    class AnonymousClass10 implements MessageQueue.IdleHandler {
        public AnonymousClass10() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
            n8.b().q().w(4117, Boolean.TRUE);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$11 */
    class AnonymousClass11 implements View.OnClickListener {

        /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$11$1 */
        public class AnonymousClass1 implements tw4.c1 {
            public AnonymousClass1() {
            }

            @Override // tw4.c1
            public void l(int i16) {
                ShakeReportUI.this.f152385m = true;
                if (i16 != 0) {
                    return;
                }
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(null, 13);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                ((i70.e) oVar).getClass();
                g7.g(shakeReportUI, 1, null);
            }
        }

        /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$11$2 */
        public class AnonymousClass2 implements DialogInterface.OnCancelListener {
            public AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                ShakeReportUI.this.f152385m = true;
            }
        }

        public AnonymousClass11() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            if (!shakeReportUI.f152374f) {
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            shakeReportUI.f152385m = false;
            shakeReportUI.f152372e = true;
            shakeReportUI.Z6(false);
            tw4.e1.f(ShakeReportUI.this.getContext(), null, new String[]{ShakeReportUI.this.getString(R.string.j2p)}, "", "", true, new tw4.c1() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.11.1
                public AnonymousClass1() {
                }

                @Override // tw4.c1
                public void l(int i16) {
                    ShakeReportUI.this.f152385m = true;
                    if (i16 != 0) {
                        return;
                    }
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    aq3.a aVar = new aq3.a(null, 13);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.w(aVar, 100L, null);
                    j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                    ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                    ((i70.e) oVar).getClass();
                    g7.g(shakeReportUI2, 1, null);
                }
            }, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.11.2
                public AnonymousClass2() {
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    ShakeReportUI.this.f152385m = true;
                }
            });
            rd5.u0 u0Var = rd5.t0.f344539d;
            aq3.a aVar = new aq3.a(null, 12);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar, 100L, null);
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$12 */
    /* loaded from: classes.dex */
    class AnonymousClass12 implements View.OnClickListener {
        public AnonymousClass12() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            Intent intent = new Intent(ShakeReportUI.this, (Class<?>) ShakeSayHiListUI.class);
            intent.putExtra("IntentSayHiType", 1);
            intent.putExtra("IntentNewSayHiMsg", true);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(shakeReportUI, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            shakeReportUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$13 */
    /* loaded from: classes.dex */
    class AnonymousClass13 implements View.OnClickListener {
        public AnonymousClass13() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            Intent intent = new Intent(shakeReportUI, (Class<?>) ShakeMsgListUI.class);
            intent.putExtra("shake_msg_from", 1);
            intent.putExtra("shake_msg_list_title", shakeReportUI.getString(R.string.j3o));
            ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(shakeReportUI2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            shakeReportUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(shakeReportUI2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$14 */
    class AnonymousClass14 implements Animation.AnimationListener {
        public AnonymousClass14() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            eq3.z zVar;
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            List list = ShakeReportUI.f152366l2;
            shakeReportUI.d7(true);
            ShakeReportUI.this.f152381i2 = System.currentTimeMillis();
            ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
            if (shakeReportUI2.f152372e) {
                return;
            }
            shakeReportUI2.f152378h = true;
            shakeReportUI2.Y6();
            eq3.a0 a0Var = ShakeReportUI.this.f152391q;
            int i16 = a0Var.f223118a;
            if (i16 == 2) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().e0();
                boolean zCb = ((k8) ((i9) bv4.n0.c(i9.class))).cb();
                ShakeReportUI shakeReportUI3 = ShakeReportUI.this;
                shakeReportUI3.f152379h2 = false;
                if (zCb) {
                    shakeReportUI3.f152371d2 = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
                    ShakeReportUI.this.f152373e2 = ((k8) ((i9) bv4.n0.c(i9.class))).Jb();
                    ShakeReportUI.this.f152375f2 = ((k8) ((i9) bv4.n0.c(i9.class))).ya();
                    ((k8) ((i9) bv4.n0.c(i9.class))).lb();
                    ShakeReportUI.this.f152377g2 = true;
                } else {
                    shakeReportUI3.f152371d2 = null;
                    shakeReportUI3.f152377g2 = false;
                    ((i9) bv4.n0.c(i9.class)).getClass();
                    f84.a aVar = f84.a.f227371a;
                    if (aVar.b()) {
                        ((i9) bv4.n0.c(i9.class)).getClass();
                        BaseObjectDef baseObjectDefA = aVar.a();
                        if (baseObjectDefA != null) {
                            ((do5.n) baseObjectDefA).o0();
                        }
                        ShakeReportUI.this.f152379h2 = true;
                    }
                }
            } else if (i16 == 4 && (zVar = a0Var.f223119b) != null && (zVar instanceof jq3.r)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(ShakeReportUI.f152366l2);
                ((jq3.r) zVar).f282278f = arrayList;
            }
            eq3.a0 a0Var2 = ShakeReportUI.this.f152391q;
            a0Var2.getClass();
            a0Var2.f223120c = System.currentTimeMillis();
            ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
            rd5.u0 u0Var = rd5.t0.f344539d;
            aq3.a aVar2 = new aq3.a(shakeActionReportStruct, 2);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar2, 100L, null);
            ShakeReportUI.this.f152391q.f223119b.e();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            shakeReportUI.f152372e = false;
            shakeReportUI.d7(false);
            shakeReportUI.f152380i = true;
            shakeReportUI.i7(true);
            int i16 = shakeReportUI.G1;
            if (i16 != 2) {
                shakeReportUI.f152374f = true;
            }
            if (i16 != 2) {
                if (shakeReportUI.Z) {
                    return;
                }
                View view = shakeReportUI.N;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                shakeReportUI.W.x();
                return;
            }
            if (shakeReportUI.Z) {
                shakeReportUI.Y.setVisibility(8);
                shakeReportUI.f152406x0.setVisibility(8);
            }
            View view2 = shakeReportUI.L;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            shakeReportUI.X.x();
            if (shakeReportUI.R == null) {
                shakeReportUI.R = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shakeReportUI.P, "scaleX", 1.0f, 0.7f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(shakeReportUI.P, "scaleY", 1.0f, 0.7f);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat2.setRepeatCount(-1);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(shakeReportUI.P, "alpha", 0.0f, 1.0f, 0.0f);
                objectAnimatorOfFloat3.setRepeatCount(-1);
                shakeReportUI.R.setInterpolator(new LinearInterpolator());
                shakeReportUI.R.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                shakeReportUI.R.setDuration(3000L);
            }
            shakeReportUI.R.start();
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$15 */
    /* loaded from: classes.dex */
    class AnonymousClass15 implements Runnable {
        public AnonymousClass15() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = ShakeReportUI.this.f152393r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$16 */
    class AnonymousClass16 implements Runnable {
        public AnonymousClass16() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = ShakeReportUI.this.f152397t;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$17 */
    class AnonymousClass17 implements Animator.AnimatorListener {
        public AnonymousClass17() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ShakeReportUI.this.U = Boolean.FALSE;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ShakeReportUI.this.U = Boolean.FALSE;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ShakeReportUI.this.U = Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$18 */
    class AnonymousClass18 implements Animation.AnimationListener {
        public AnonymousClass18() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            if (shakeReportUI.K == 2) {
                if (shakeReportUI.Z) {
                    shakeReportUI.Y.setVisibility(0);
                    shakeReportUI.f152406x0.setVisibility(0);
                }
                View view = shakeReportUI.L;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                shakeReportUI.X.y();
                shakeReportUI.R.cancel();
                AnimatorSet animatorSet = shakeReportUI.S;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
            } else if (!shakeReportUI.Z) {
                View view2 = shakeReportUI.N;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                shakeReportUI.W.y();
            }
            shakeReportUI.f152374f = false;
            shakeReportUI.f152380i = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$19 */
    class AnonymousClass19 implements Runnable {
        public AnonymousClass19() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = ShakeReportUI.f152366l2;
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            shakeReportUI.X6(false);
            shakeReportUI.Z6(false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$2 */
    class AnonymousClass2 implements DialogInterface.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            ShakeReportUI.this.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$20 */
    class AnonymousClass20 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ hq3.d f152436d;

        public AnonymousClass20(hq3.d dVar) {
            dVar = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = ShakeReportUI.f152366l2;
            ShakeReportUI.this.c7(dVar);
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$21 */
    class AnonymousClass21 implements DialogInterface.OnCancelListener {
        public AnonymousClass21() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            shakeReportUI.f152385m = true;
            shakeReportUI.T1 = null;
            shakeReportUI.f152401v.setText("");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$22 */
    class AnonymousClass22 implements com.tencent.mm.plugin.shake.shakecard.ui.d {
        public AnonymousClass22() {
        }

        @Override // com.tencent.mm.plugin.shake.shakecard.ui.d
        public void a() {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            shakeReportUI.f152385m = true;
            shakeReportUI.f152401v.setText("");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$23 */
    /* loaded from: classes.dex */
    class AnonymousClass23 implements yt4.l0 {
        public AnonymousClass23() {
        }

        @Override // yt4.l0
        public void onOp(Boolean bool) {
            ShakeReportUI.this.Y1 = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$24 */
    public class AnonymousClass24 extends IListener<MusicPlayerEvent> {
        public AnonymousClass24(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((MusicPlayerEvent) iEvent).f51857g.f213155a == 0 && ShakeReportUI.this.f152377g2) {
                iv0.m.h(0);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$25 */
    public class AnonymousClass25 implements View.OnClickListener {
        public AnonymousClass25() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            if (x8.K0((String) ShakeReportUI.this.f152393r.getTag())) {
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            eq3.r rVar = ShakeReportUI.this.A1;
            if (rVar == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String str = rVar.field_username;
            d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            if (d3VarN.u2()) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", str);
                intent.putExtra("Sns_from_Scene", 22);
                if (str != null && str.length() > 0) {
                    if (d3VarN.o2()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str + "," + ShakeReportUI.this.f152386n);
                        intent.putExtra("Contact_Scene", ShakeReportUI.this.f152386n);
                    }
                    intent.putExtra("CONTACT_INFO_UI_SOURCE", 31);
                    intent.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3102);
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, ShakeReportUI.this);
                }
            } else {
                if ((rVar.field_reserved1 & 8) > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, rVar.field_username + "," + ShakeReportUI.this.f152386n);
                }
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", rVar.field_username);
                intent2.putExtra("Contact_Nick", rVar.field_nickname);
                intent2.putExtra("Contact_Distance", rVar.field_distance);
                intent2.putExtra("Contact_Signature", rVar.field_signature);
                intent2.putExtra("Contact_Province", rVar.D0());
                intent2.putExtra("Contact_City", rVar.y0());
                intent2.putExtra("Contact_Sex", rVar.field_sex);
                intent2.putExtra("Contact_IsLBSFriend", true);
                intent2.putExtra("Contact_VUser_Info", rVar.field_reserved3);
                intent2.putExtra("Contact_VUser_Info_Flag", rVar.field_reserved1);
                intent2.putExtra("Contact_KSnsIFlag", rVar.field_snsFlag);
                intent2.putExtra("Contact_KSnsBgUrl", rVar.field_sns_bgurl);
                intent2.putExtra("Contact_Scene", ShakeReportUI.this.f152386n);
                intent2.putExtra("Sns_from_Scene", 22);
                intent2.putExtra("CONTACT_INFO_UI_SOURCE", 31);
                intent2.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3102);
                ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent2, ShakeReportUI.this);
            }
            ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
            shakeActionReportStruct.f57408f = shakeActionReportStruct.b("ToUsername", rVar.field_username, true);
            shakeActionReportStruct.f57411i = ShakeReportUI.this.A1.field_sex;
            shakeActionReportStruct.f57413k = x8.K0(rVar.field_signature) ? 1L : 2L;
            shakeActionReportStruct.f57412j = shakeActionReportStruct.b("ToUinDistanceStr", rVar.field_distance, true);
            shakeActionReportStruct.f57410h = 1L;
            rd5.u0 u0Var = rd5.t0.f344539d;
            aq3.a aVar = new aq3.a(shakeActionReportStruct, 4);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar, 100L, null);
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$26 */
    /* loaded from: classes.dex */
    class AnonymousClass26 implements View.OnClickListener {
        public AnonymousClass26() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12108, "", 1, 3);
            Intent intent = new Intent();
            intent.setClass(ShakeReportUI.this.getContext(), ShakeTvHistoryListUI.class);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(shakeReportUI, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            shakeReportUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$27 */
    /* loaded from: classes.dex */
    class AnonymousClass27 implements DialogInterface.OnClickListener {
        public AnonymousClass27() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            AppCompatActivity context = shakeReportUI.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
            shakeReportUI.Y1 = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$28 */
    /* loaded from: classes.dex */
    class AnonymousClass28 implements DialogInterface.OnClickListener {
        public AnonymousClass28() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
            ShakeReportUI.this.Y1 = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$29 */
    /* loaded from: classes.dex */
    class AnonymousClass29 implements DialogInterface.OnClickListener {
        public AnonymousClass29() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            AppCompatActivity context = shakeReportUI.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
            shakeReportUI.X1 = true;
            shakeReportUI.Y1 = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$3 */
    class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wp4.c cVar;
            wp4.d dVar = ShakeReportUI.this.f152387o;
            if (dVar == null || (cVar = dVar.f394260b) == null) {
                return;
            }
            cVar.reset();
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$30 */
    /* loaded from: classes.dex */
    class AnonymousClass30 implements DialogInterface.OnClickListener {
        public AnonymousClass30() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            ShakeReportUI shakeReportUI = ShakeReportUI.this;
            shakeReportUI.X1 = true;
            shakeReportUI.Y1 = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$4 */
    class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            if (ShakeReportUI.this.G1 != 4) {
                Intent intent = new Intent(ShakeReportUI.this.getContext(), (Class<?>) ProfileHdHeadImg.class);
                intent.putExtra(d4.COL_USERNAME, (String) ShakeReportUI.this.f152393r.getTag());
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(shakeReportUI, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                shakeReportUI.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(null, 5);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$5 */
    class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            List list = ShakeReportUI.f152366l2;
            ShakeReportUI.this.N6(view);
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$6 */
    /* loaded from: classes.dex */
    class AnonymousClass6 implements DialogInterface.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Dialog dialog = ShakeReportUI.this.f152412z1;
            if (dialog != null) {
                dialog.cancel();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$7 */
    class AnonymousClass7 implements DialogInterface.OnCancelListener {
        public AnonymousClass7() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            n8.b().q().z(4118, 1);
            ShakeReportUI.this.F1.setVisibility(8);
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$8 */
    class AnonymousClass8 implements DialogInterface.OnCancelListener {

        /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$8$1 */
        class AnonymousClass1 implements MessageQueue.IdleHandler {
            public AnonymousClass1() {
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
                n8.b().q().w(4117, Boolean.TRUE);
                return false;
            }
        }

        public AnonymousClass8() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.8.1
                public AnonymousClass1() {
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
                    n8.b().q().w(4117, Boolean.TRUE);
                    return false;
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$9 */
    /* loaded from: classes.dex */
    class AnonymousClass9 implements View.OnClickListener {
        public AnonymousClass9() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            ShakeReportUI.this.f152412z1.cancel();
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    public static class SensorListener extends wp4.c {

        /* renamed from: d */
        public long f152456d;

        /* renamed from: e */
        public final WeakReference f152457e;

        /* renamed from: f */
        public Vibrator f152458f;

        /* renamed from: g */
        public final long[] f152459g;

        public SensorListener(ShakeReportUI shakeReportUI) {
            boolean z16 = x8.f182599a;
            this.f152456d = SystemClock.elapsedRealtime();
            this.f152459g = new long[]{300, 200, 300, 200};
            this.f152457e = new WeakReference(shakeReportUI);
        }

        @Override // wp4.c
        public void onRelease() {
        }

        @Override // wp4.c
        public void onShake(boolean z16) throws Resources.NotFoundException {
            Animation animation;
            Animation animation2;
            WeakReference weakReference = this.f152457e;
            ShakeReportUI shakeReportUI = (ShakeReportUI) weakReference.get();
            if (shakeReportUI == null) {
                return;
            }
            if (shakeReportUI.isFinishing()) {
                m2.e("MicroMsg.ShakeReportUI", "ui finished", null);
                return;
            }
            if (!shakeReportUI.f152385m) {
                m2.j("MicroMsg.ShakeReportUI", "tryShake the status is can's shake", null);
                return;
            }
            com.tencent.mm.plugin.shake.shakecard.ui.e eVar = shakeReportUI.T1;
            if (eVar != null && eVar.isShowing()) {
                shakeReportUI.T1.dismiss();
            }
            shakeReportUI.T1 = null;
            int i16 = shakeReportUI.G1;
            if (i16 == 1 ? shakeReportUI.L6() : (i16 == 2 || i16 == 3) ? shakeReportUI.M6() : true) {
                long j16 = this.f152456d;
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                if (jElapsedRealtime < 1200) {
                    m2.j("MicroMsg.ShakeReportUI", "tryStartShake delay too short:" + jElapsedRealtime, null);
                    return;
                }
                m2.s("MicroMsg.ShakeReportUI", "tryStartShake delaytoo enough:" + jElapsedRealtime, null);
                this.f152456d = SystemClock.elapsedRealtime();
                i iVar = shakeReportUI.f152388p;
                if (iVar != null) {
                    View view = iVar.f152527a;
                    if (view != null) {
                        view.setKeepScreenOn(true);
                    }
                    iVar.f152528b.c(30000L, 30000L);
                }
                if (!shakeReportUI.f152380i) {
                    if (shakeReportUI.f152376g) {
                        ShakeReportUI shakeReportUI2 = (ShakeReportUI) weakReference.get();
                        if (shakeReportUI2 != null) {
                            z5.b(shakeReportUI2, R.string.j3j);
                        }
                    } else {
                        ShakeReportUI shakeReportUI3 = (ShakeReportUI) weakReference.get();
                        if (shakeReportUI3 != null) {
                            if (this.f152458f == null) {
                                this.f152458f = (Vibrator) shakeReportUI3.getSystemService("vibrator");
                            }
                            Vibrator vibrator = this.f152458f;
                            if (vibrator != null) {
                                vibrator.vibrate(this.f152459g, -1);
                            }
                        }
                    }
                }
                reset();
                if (shakeReportUI.f152380i) {
                    return;
                }
                shakeReportUI.f152406x0.setText(shakeReportUI.f152409y0);
                shakeReportUI.f152389p0.setText(shakeReportUI.f152409y0);
                int i17 = shakeReportUI.G1;
                if (i17 == 2) {
                    shakeReportUI.f152408y = shakeReportUI.f152403w;
                } else {
                    shakeReportUI.f152408y = shakeReportUI.f152411z;
                }
                AnonymousClass14 anonymousClass14 = new Animation.AnimationListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.14
                    public AnonymousClass14() {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation3) {
                        eq3.z zVar;
                        ShakeReportUI shakeReportUI4 = ShakeReportUI.this;
                        List list = ShakeReportUI.f152366l2;
                        shakeReportUI4.d7(true);
                        ShakeReportUI.this.f152381i2 = System.currentTimeMillis();
                        ShakeReportUI shakeReportUI22 = ShakeReportUI.this;
                        if (shakeReportUI22.f152372e) {
                            return;
                        }
                        shakeReportUI22.f152378h = true;
                        shakeReportUI22.Y6();
                        eq3.a0 a0Var = ShakeReportUI.this.f152391q;
                        int i162 = a0Var.f223118a;
                        if (i162 == 2) {
                            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().e0();
                            boolean zCb = ((k8) ((i9) bv4.n0.c(i9.class))).cb();
                            ShakeReportUI shakeReportUI32 = ShakeReportUI.this;
                            shakeReportUI32.f152379h2 = false;
                            if (zCb) {
                                shakeReportUI32.f152371d2 = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
                                ShakeReportUI.this.f152373e2 = ((k8) ((i9) bv4.n0.c(i9.class))).Jb();
                                ShakeReportUI.this.f152375f2 = ((k8) ((i9) bv4.n0.c(i9.class))).ya();
                                ((k8) ((i9) bv4.n0.c(i9.class))).lb();
                                ShakeReportUI.this.f152377g2 = true;
                            } else {
                                shakeReportUI32.f152371d2 = null;
                                shakeReportUI32.f152377g2 = false;
                                ((i9) bv4.n0.c(i9.class)).getClass();
                                f84.a aVar = f84.a.f227371a;
                                if (aVar.b()) {
                                    ((i9) bv4.n0.c(i9.class)).getClass();
                                    BaseObjectDef baseObjectDefA = aVar.a();
                                    if (baseObjectDefA != null) {
                                        ((do5.n) baseObjectDefA).o0();
                                    }
                                    ShakeReportUI.this.f152379h2 = true;
                                }
                            }
                        } else if (i162 == 4 && (zVar = a0Var.f223119b) != null && (zVar instanceof jq3.r)) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(ShakeReportUI.f152366l2);
                            ((jq3.r) zVar).f282278f = arrayList;
                        }
                        eq3.a0 a0Var2 = ShakeReportUI.this.f152391q;
                        a0Var2.getClass();
                        a0Var2.f223120c = System.currentTimeMillis();
                        ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
                        rd5.u0 u0Var = rd5.t0.f344539d;
                        aq3.a aVar2 = new aq3.a(shakeActionReportStruct, 2);
                        rd5.t0 t0Var = (rd5.t0) u0Var;
                        t0Var.getClass();
                        t0Var.w(aVar2, 100L, null);
                        ShakeReportUI.this.f152391q.f223119b.e();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation3) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation3) {
                        ShakeReportUI shakeReportUI4 = ShakeReportUI.this;
                        shakeReportUI4.f152372e = false;
                        shakeReportUI4.d7(false);
                        shakeReportUI4.f152380i = true;
                        shakeReportUI4.i7(true);
                        int i162 = shakeReportUI4.G1;
                        if (i162 != 2) {
                            shakeReportUI4.f152374f = true;
                        }
                        if (i162 != 2) {
                            if (shakeReportUI4.Z) {
                                return;
                            }
                            View view2 = shakeReportUI4.N;
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            shakeReportUI4.W.x();
                            return;
                        }
                        if (shakeReportUI4.Z) {
                            shakeReportUI4.Y.setVisibility(8);
                            shakeReportUI4.f152406x0.setVisibility(8);
                        }
                        View view22 = shakeReportUI4.L;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view22, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view22.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view22, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        shakeReportUI4.X.x();
                        if (shakeReportUI4.R == null) {
                            shakeReportUI4.R = new AnimatorSet();
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shakeReportUI4.P, "scaleX", 1.0f, 0.7f);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(shakeReportUI4.P, "scaleY", 1.0f, 0.7f);
                            objectAnimatorOfFloat.setRepeatCount(-1);
                            objectAnimatorOfFloat2.setRepeatCount(-1);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(shakeReportUI4.P, "alpha", 0.0f, 1.0f, 0.0f);
                            objectAnimatorOfFloat3.setRepeatCount(-1);
                            shakeReportUI4.R.setInterpolator(new LinearInterpolator());
                            shakeReportUI4.R.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                            shakeReportUI4.R.setDuration(3000L);
                        }
                        shakeReportUI4.R.start();
                    }
                };
                shakeReportUI.f152367J = true;
                shakeReportUI.K = i17;
                if (i17 == 2 && iv0.q.c()) {
                    if (shakeReportUI.F == null) {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(shakeReportUI.getContext(), R.anim.f0);
                        shakeReportUI.F = animationLoadAnimation;
                        animationLoadAnimation.setAnimationListener(anonymousClass14);
                    }
                    if (shakeReportUI.H == null) {
                        shakeReportUI.H = AnimationUtils.loadAnimation(shakeReportUI.getContext(), R.anim.eu);
                    }
                    animation2 = shakeReportUI.F;
                    animation = shakeReportUI.H;
                } else {
                    if (shakeReportUI.A == null) {
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(shakeReportUI.getContext(), R.anim.ez);
                        shakeReportUI.A = animationLoadAnimation2;
                        animationLoadAnimation2.setAnimationListener(anonymousClass14);
                    }
                    if (shakeReportUI.B == null) {
                        shakeReportUI.B = AnimationUtils.loadAnimation(shakeReportUI.getContext(), R.anim.et);
                    }
                    animation = shakeReportUI.B;
                    animation2 = shakeReportUI.A;
                }
                Animation animation3 = shakeReportUI.C;
                if (animation3 != null && shakeReportUI.f152399u != null) {
                    animation3.cancel();
                }
                shakeReportUI.e7(3);
                shakeReportUI.f152397t.setVisibility(4);
                shakeReportUI.f152408y.startAnimation(animation2);
                shakeReportUI.f152405x.startAnimation(animation);
                View view2 = shakeReportUI.f152393r;
                if (view2 != null && view2.getVisibility() == 0) {
                    Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(shakeReportUI.getContext(), R.anim.dx);
                    animationLoadAnimation3.setFillAfter(true);
                    shakeReportUI.f152393r.startAnimation(animationLoadAnimation3);
                    new q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.15
                        public AnonymousClass15() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = ShakeReportUI.this.f152393r;
                            if (view3 != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(8);
                                Collections.reverse(arrayList);
                                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view3, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }, animationLoadAnimation3.getDuration());
                }
                new q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.16
                    public AnonymousClass16() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        TextView textView = ShakeReportUI.this.f152397t;
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    }
                }, 1200L);
            }
        }
    }

    public ShakeReportUI() {
        new ConcurrentHashMap();
        this.f152377g2 = false;
        this.f152379h2 = false;
        this.f152382j2 = new IListener<MusicPlayerEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.24
            public AnonymousClass24(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((MusicPlayerEvent) iEvent).f51857g.f213155a == 0 && ShakeReportUI.this.f152377g2) {
                    iv0.m.h(0);
                }
                return false;
            }
        };
        this.f152383k2 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.25
            public AnonymousClass25() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                if (x8.K0((String) ShakeReportUI.this.f152393r.getTag())) {
                    ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                eq3.r rVar = ShakeReportUI.this.A1;
                if (rVar == null) {
                    ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                String str = rVar.field_username;
                d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                if (d3VarN.u2()) {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_User", str);
                    intent.putExtra("Sns_from_Scene", 22);
                    if (str != null && str.length() > 0) {
                        if (d3VarN.o2()) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str + "," + ShakeReportUI.this.f152386n);
                            intent.putExtra("Contact_Scene", ShakeReportUI.this.f152386n);
                        }
                        intent.putExtra("CONTACT_INFO_UI_SOURCE", 31);
                        intent.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3102);
                        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, ShakeReportUI.this);
                    }
                } else {
                    if ((rVar.field_reserved1 & 8) > 0) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, rVar.field_username + "," + ShakeReportUI.this.f152386n);
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("Contact_User", rVar.field_username);
                    intent2.putExtra("Contact_Nick", rVar.field_nickname);
                    intent2.putExtra("Contact_Distance", rVar.field_distance);
                    intent2.putExtra("Contact_Signature", rVar.field_signature);
                    intent2.putExtra("Contact_Province", rVar.D0());
                    intent2.putExtra("Contact_City", rVar.y0());
                    intent2.putExtra("Contact_Sex", rVar.field_sex);
                    intent2.putExtra("Contact_IsLBSFriend", true);
                    intent2.putExtra("Contact_VUser_Info", rVar.field_reserved3);
                    intent2.putExtra("Contact_VUser_Info_Flag", rVar.field_reserved1);
                    intent2.putExtra("Contact_KSnsIFlag", rVar.field_snsFlag);
                    intent2.putExtra("Contact_KSnsBgUrl", rVar.field_sns_bgurl);
                    intent2.putExtra("Contact_Scene", ShakeReportUI.this.f152386n);
                    intent2.putExtra("Sns_from_Scene", 22);
                    intent2.putExtra("CONTACT_INFO_UI_SOURCE", 31);
                    intent2.putExtra("CONTACT_INFO_UI_SUB_SOURCE", 3102);
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent2, ShakeReportUI.this);
                }
                ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
                shakeActionReportStruct.f57408f = shakeActionReportStruct.b("ToUsername", rVar.field_username, true);
                shakeActionReportStruct.f57411i = ShakeReportUI.this.A1.field_sex;
                shakeActionReportStruct.f57413k = x8.K0(rVar.field_signature) ? 1L : 2L;
                shakeActionReportStruct.f57412j = shakeActionReportStruct.b("ToUinDistanceStr", rVar.field_distance, true);
                shakeActionReportStruct.f57410h = 1L;
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(shakeActionReportStruct, 4);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        MMImageView mMImageView;
        if (str == null || bitmap == null || bitmap.isRecycled() || (mMImageView = this.f152400u1) == null || mMImageView.getTag() == null || !str.equals((String) this.f152400u1.getTag())) {
            return;
        }
        this.f152400u1.setImageBitmap(bitmap);
    }

    public final void K6(int i16, boolean z16) {
        m9.a(z16, new Intent().putExtra("classname", String.format("%1$s-shaketype-%2$d", getClass().getName(), Integer.valueOf(i16))));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L6() {
        /*
            r7 = this;
            boolean r0 = r7.Y1
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            r7.Y1 = r0
            boolean r2 = r7.W1
            if (r2 == 0) goto Lf
            r7.X1 = r1
        Lf:
            boolean r2 = r7.X1
            if (r2 == 0) goto Ld0
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            r3 = 0
            r4 = 274436(0x43004, float:3.84567E-40)
            java.lang.Object r2 = r2.l(r4, r3)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = cv0.c.f(r2)
            r3 = 64
            java.lang.String r4 = "android.permission.ACCESS_FINE_LOCATION"
            java.lang.Class<h70.j> r5 = h70.j.class
            if (r2 == 0) goto L81
            bv4.m r2 = bv4.n0.c(r5)
            h70.j r2 = (h70.j) r2
            g70.f r2 = (g70.f) r2
            r2.getClass()
            boolean r2 = pp4.u.d(r7, r4, r0)
            if (r2 != 0) goto L7e
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r1.m(r2, r6)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L6f
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131770739(0x7f103d73, float:1.917279E38)
            java.lang.String r1 = r7.getString(r2, r1)
            r2 = 30764(0x782c, float:4.311E-41)
            c01.b.c(r7, r1, r2, r0)
            goto Ld2
        L6f:
            bv4.m r1 = bv4.n0.c(r5)
            h70.j r1 = (h70.j) r1
            g70.f r1 = (g70.f) r1
            r1.getClass()
            pp4.u.i(r7, r4, r3)
            goto Ld2
        L7e:
            r7.Y1 = r1
            goto Ld2
        L81:
            bv4.m r2 = bv4.n0.c(r5)
            h70.j r2 = (h70.j) r2
            r5 = 2131776358(0x7f105366, float:1.9184186E38)
            java.lang.String r5 = r7.getString(r5)
            g70.f r2 = (g70.f) r2
            r2.getClass()
            java.lang.String r2 = ""
            boolean r2 = pp4.u.a(r7, r4, r3, r2, r5)
            if (r2 == 0) goto Lb5
            java.lang.Class<yt4.n0> r2 = yt4.n0.class
            bv4.m r2 = bv4.n0.c(r2)
            yt4.n0 r2 = (yt4.n0) r2
            yt4.h0 r3 = yt4.h0.LOCAION
            yt4.g0 r4 = yt4.g0.Q
            com.tencent.mm.plugin.shake.ui.ShakeReportUI$23 r5 = new com.tencent.mm.plugin.shake.ui.ShakeReportUI$23
            r5.<init>()
            yt4.e1 r2 = (yt4.e1) r2
            boolean r2 = r2.ga(r3, r4, r5)
            if (r2 != 0) goto Lb5
            goto Lb6
        Lb5:
            r0 = r1
        Lb6:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            com.tencent.mm.sdk.platformtools.c4 r3 = new com.tencent.mm.sdk.platformtools.c4
            r3.<init>()
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r7}
            java.lang.String r3 = "MicroMsg.ShakeReportUI"
            java.lang.String r4 = "summerper checkPermission checkposition[%b], stack[%s], activity[%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            if (r0 == 0) goto Lcf
            r7.Y1 = r1
        Lcf:
            return r0
        Ld0:
            r7.Y1 = r1
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.shake.ui.ShakeReportUI.L6():boolean");
    }

    public final boolean M6() {
        if (this.Y1) {
            return false;
        }
        this.Y1 = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        String string = getString(R.string.j3p);
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(this, "android.permission.RECORD_AUDIO", 80, "", string);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.ShakeReportUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new c4(), this);
        if (zA) {
            this.Y1 = false;
        }
        return zA;
    }

    public final void N6(View view) throws Resources.NotFoundException {
        int i16;
        ru0.e eVar;
        if (view == null) {
            return;
        }
        W6("", false);
        if (this.f152367J) {
            S6();
        }
        if (view.getId() == R.id.mrq) {
            L6();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11722, 1);
            int i17 = this.G1;
            if (i17 != 1) {
                if (i17 == 3) {
                    K6(3, false);
                }
                this.G1 = 1;
                Y6();
                f7(false);
                View view2 = this.f152393r;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "doTabClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "doTabClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        } else if (view.getId() == R.id.mrt) {
            M6();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11722, 2);
            if (!this.f152368a2 && (eVar = this.f152369b2) != null) {
                ((ru0.p) eVar).j(this.f152370c2, true, false, false);
                com.tencent.mm.plugin.report.service.c1.e(22, 10);
            }
            if (!gp.b.C(this) && !gp.b.v(this) && !gp.b.e(this) && (i16 = this.G1) != 2) {
                if (i16 == 3) {
                    K6(3, false);
                }
                this.G1 = 2;
                Y6();
                f7(false);
                View view3 = this.f152393r;
                if (view3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "doTabClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "doTabClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            if (iv0.q.b() && n8.b().q().q(4118, 0) == 0) {
                com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(getContext());
                f0Var.g(R.string.yv);
                f0Var.d(R.string.j2l);
                f0Var.f(R.string.j2k);
                AnonymousClass6 anonymousClass6 = new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.6
                    public AnonymousClass6() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        Dialog dialog = ShakeReportUI.this.f152412z1;
                        if (dialog != null) {
                            dialog.cancel();
                        }
                    }
                };
                com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                aVar.E = anonymousClass6;
                aVar.A = true;
                aVar.G = new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.7
                    public AnonymousClass7() {
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        n8.b().q().z(4118, 1);
                        ShakeReportUI.this.F1.setVisibility(8);
                    }
                };
                com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
                this.f152412z1 = g0VarA;
                g0VarA.show();
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            aq3.a aVar2 = new aq3.a(null, 251);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar2, 100L, null);
        }
        d7(true);
        Z6(false);
        i7(true);
    }

    public final void O6() {
        int iJ1 = x8.j1((Integer) n8.b().q().l(12290, null), 0);
        Bitmap bitmap = this.f152410y1;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f152410y1.recycle();
        }
        if (x8.t1((Boolean) n8.b().q().l(4110, null))) {
            this.Z = false;
            this.Y.setVisibility(8);
            this.f152406x0.setVisibility(8);
        } else {
            this.Z = true;
            this.Y.setVisibility(0);
            this.f152410y1 = ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).da((String) n8.b().q().l(4111, null));
            this.Y.setImageDrawable(new BitmapDrawable(this.f152410y1));
            this.f152406x0.setVisibility(0);
        }
        this.X.u(w6.O("assets:///flower_song.wxam", 0, -1), "");
        this.W.u(w6.O("assets:///flower_people_and_tv.wxam", 0, -1), "");
        WeImageView weImageView = (WeImageView) findViewById(R.id.mqx);
        WeImageView weImageView2 = (WeImageView) findViewById(R.id.mqw);
        weImageView.setImageResource(iJ1 == 2 ? R.drawable.cfb : R.drawable.cf6);
        weImageView2.setImageResource(iJ1 == 2 ? R.drawable.cfa : R.drawable.cf5);
        AnonymousClass11 anonymousClass11 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.11

            /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$11$1 */
            public class AnonymousClass1 implements tw4.c1 {
                public AnonymousClass1() {
                }

                @Override // tw4.c1
                public void l(int i16) {
                    ShakeReportUI.this.f152385m = true;
                    if (i16 != 0) {
                        return;
                    }
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    aq3.a aVar = new aq3.a(null, 13);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.w(aVar, 100L, null);
                    j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                    ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                    ((i70.e) oVar).getClass();
                    g7.g(shakeReportUI2, 1, null);
                }
            }

            /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$11$2 */
            public class AnonymousClass2 implements DialogInterface.OnCancelListener {
                public AnonymousClass2() {
                }

                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    ShakeReportUI.this.f152385m = true;
                }
            }

            public AnonymousClass11() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                if (!shakeReportUI.f152374f) {
                    ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                shakeReportUI.f152385m = false;
                shakeReportUI.f152372e = true;
                shakeReportUI.Z6(false);
                tw4.e1.f(ShakeReportUI.this.getContext(), null, new String[]{ShakeReportUI.this.getString(R.string.j2p)}, "", "", true, new tw4.c1() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.11.1
                    public AnonymousClass1() {
                    }

                    @Override // tw4.c1
                    public void l(int i16) {
                        ShakeReportUI.this.f152385m = true;
                        if (i16 != 0) {
                            return;
                        }
                        rd5.u0 u0Var = rd5.t0.f344539d;
                        aq3.a aVar = new aq3.a(null, 13);
                        rd5.t0 t0Var = (rd5.t0) u0Var;
                        t0Var.getClass();
                        t0Var.w(aVar, 100L, null);
                        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                        ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                        ((i70.e) oVar).getClass();
                        g7.g(shakeReportUI2, 1, null);
                    }
                }, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.11.2
                    public AnonymousClass2() {
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        ShakeReportUI.this.f152385m = true;
                    }
                });
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(null, 12);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        weImageView.setOnClickListener(anonymousClass11);
        weImageView2.setOnClickListener(anonymousClass11);
    }

    public final void P6() throws Resources.NotFoundException {
        wp4.c cVar;
        TextView textView;
        O6();
        n8.b().a(this);
        n8.b().q().a(this);
        eq3.h0.ma().add(this);
        eq3.a0 a0Var = this.f152391q;
        eq3.z zVar = a0Var.f223119b;
        if (zVar != null) {
            zVar.d();
        }
        this.f152385m = true;
        com.tencent.mm.plugin.shake.shakecard.ui.e eVar = this.T1;
        if (eVar != null && eVar.isShowing() && !this.T1.f152338z) {
            this.f152385m = false;
        }
        m2.j("MicroMsg.ShakeReportUI", "tryStartShake", null);
        wp4.d dVar = this.f152387o;
        if (dVar != null) {
            if (!(dVar.f394260b != null)) {
                dVar.b(new SensorListener(this));
                if (!this.f152387o.a() || (textView = this.f152397t) == null) {
                    this.f152397t.setText(getString(R.string.j35));
                } else {
                    textView.setText(getString(R.string.j1o));
                }
            }
        }
        new q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                wp4.c cVar2;
                wp4.d dVar2 = ShakeReportUI.this.f152387o;
                if (dVar2 == null || (cVar2 = dVar2.f394260b) == null) {
                    return;
                }
                cVar2.reset();
            }
        }, 1000L);
        wp4.d dVar2 = this.f152387o;
        if (dVar2 != null && (cVar = dVar2.f394260b) != null) {
            cVar.reset();
        }
        X6(false);
        Z6(false);
        k7();
        String str = (String) n8.b().q().l(327696, "1");
        if (str.equals("2")) {
            N6(findViewById(R.id.mrt));
        } else if (str.equals("1")) {
            N6(findViewById(R.id.mrq));
        }
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a.g().b(262154, 266258);
        if (this.W1) {
            this.G1 = 2;
            Y6();
        } else if (getIntent().getBooleanExtra("shake_music", false) && iv0.q.c() && a0Var.f223118a != 2) {
            getIntent().putExtra("shake_music", false);
            this.G1 = 2;
            Y6();
        } else {
            Y6();
        }
        d7(true);
        if (yy0.o1.f440460j) {
            n8.e().g(new mv0.g0(7));
        }
        i7(true);
        j7();
    }

    @Override // nt0.i8
    public void Q() {
        eq3.a0 a0Var = this.f152391q;
        a0Var.getClass();
        Y6();
        if (this.f152378h) {
            a0Var.getClass();
        }
    }

    public void Q6(int i16, hq3.d dVar, long j16) throws Throwable {
        eq3.z zVar;
        this.U1 = true;
        if (i16 == 1251) {
            if (dVar == null) {
                return;
            }
            m2.j("MicroMsg.ShakeReportUI", "onShakeCardReturn MMFunc_Biz_GetLbsCard", null);
            iq3.a.a();
            j7();
            h7();
            this.S1 = 4;
            hq3.c cVarFa = eq3.h0.fa();
            cVarFa.getClass();
            if (TextUtils.isEmpty("key_shake_card_item")) {
                return;
            }
            ((HashMap) cVarFa.f264349a).put("key_shake_card_item", dVar);
            return;
        }
        if (i16 == 1250) {
            if (dVar == null) {
                this.A1 = null;
                a7(null);
                return;
            }
            boolean z16 = this.f152378h;
            if (z16 && !z16) {
                this.A1 = null;
                a7(null);
                return;
            }
            this.f152378h = false;
            m2.j("MicroMsg.ShakeReportUI", "onShakeCardReturn MMFunc_Biz_ShakeCard", null);
            eq3.a0 a0Var = this.f152391q;
            if (a0Var.f223118a == 5 && (zVar = a0Var.f223119b) != null && (zVar instanceof hq3.m)) {
                hq3.m mVar = (hq3.m) zVar;
                int i17 = (int) j16;
                if (i17 != 1) {
                    if (i17 != 2) {
                        return;
                    }
                    m2.j("MicroMsg.ShakeReportUI", "onShakeGetReturn() ShakeCardService RETURN_ERR_REPORT", null);
                    a7(getString(R.string.j1x));
                    return;
                }
                m2.j("MicroMsg.ShakeReportUI", "onShakeGetReturn() ShakeCardService RETURN_OK", null);
                if (mVar.f264388f == 3) {
                    m2.j("MicroMsg.ShakeReportUI", "onShakeGetReturn() actionType is  MMBIZ_SHAKE_CARD_ACTION_TYPE_NO_CARD", null);
                    if (TextUtils.isEmpty(dVar.f264367m)) {
                        a7(getString(R.string.j1x));
                        return;
                    } else {
                        a7(dVar.f264367m);
                        return;
                    }
                }
                m2.j("MicroMsg.ShakeReportUI", "onShakeGetReturn() actionType is " + mVar.f264388f, null);
                e7(3);
                if (dVar.f264355a == 1) {
                    this.f152385m = false;
                }
                com.tencent.mm.plugin.shake.shakecard.ui.e eVar = this.T1;
                if (eVar == null || !eVar.isShowing()) {
                    if (!dVar.f264370p) {
                        c7(dVar);
                        return;
                    }
                    ViewStub viewStub = (ViewStub) findViewById(R.id.p2i);
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                    ((ShakeEggAnimFrame) findViewById(R.id.bhk)).a(this, 30);
                    new q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.20

                        /* renamed from: d */
                        public final /* synthetic */ hq3.d f152436d;

                        public AnonymousClass20(hq3.d dVar2) {
                            dVar = dVar2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            List list = ShakeReportUI.f152366l2;
                            ShakeReportUI.this.c7(dVar);
                        }
                    }, 1000L);
                }
            }
        }
    }

    public void R6(List list, long j16) {
        LinkedList linkedList;
        ShakeActionReportStruct shakeActionReportStruct;
        String str;
        Long lValueOf;
        int i16;
        S6();
        i7(true);
        if (list == null || !this.f152378h || j16 == 6) {
            this.A1 = null;
            if (j16 == 6) {
                a7(getString(R.string.j2j));
                return;
            }
            if (j16 == 7) {
                a7(getString(R.string.j2h));
                return;
            }
            if (j16 == 8) {
                a7(getString(R.string.j2f));
                return;
            }
            if (j16 == 9) {
                a7(getString(R.string.j2e));
                return;
            } else if (j16 == 10) {
                a7(getString(R.string.j2i));
                return;
            } else {
                a7(null);
                return;
            }
        }
        this.f152378h = false;
        if (list.size() > 0) {
            this.A1 = (eq3.r) list.get(0);
        }
        int i17 = this.f152391q.f223118a;
        if (i17 != 1) {
            if (i17 != 2) {
                if (i17 == 3) {
                    i7(true);
                    int size = list.size();
                    if (size == 0) {
                        a7(getString(R.string.j3q));
                        return;
                    }
                    if (size == 1) {
                        if (this.f152376g) {
                            z5.b(getContext(), R.string.j2u);
                        }
                        e7(3);
                        new q3().postDelayed(new jq3.x((eq3.r) list.get(0), this), 100L);
                        ShakeActionReportStruct shakeActionReportStruct2 = new ShakeActionReportStruct();
                        shakeActionReportStruct2.f57410h = 1L;
                        shakeActionReportStruct2.f57416n = this.f152391q.a();
                        rd5.u0 u0Var = rd5.t0.f344539d;
                        aq3.a aVar = new aq3.a(shakeActionReportStruct2, 3);
                        rd5.t0 t0Var = (rd5.t0) u0Var;
                        t0Var.getClass();
                        t0Var.w(aVar, 100L, null);
                        return;
                    }
                    return;
                }
                return;
            }
            int size2 = list.size();
            if (size2 == 0) {
                a7(getString(R.string.j31));
                return;
            }
            if (size2 == 1) {
                if (this.f152376g) {
                    z5.b(getContext(), R.string.j2u);
                }
                e7(3);
                if (((eq3.r) list.get(0)).field_type != 4) {
                    m2.s("MicroMsg.ShakeReportUI", "Unexpected type, ignore.", null);
                    return;
                }
                p64 p64Var = new p64();
                String str2 = System.currentTimeMillis() + "";
                ShakeActionReportStruct shakeActionReportStruct3 = new ShakeActionReportStruct();
                shakeActionReportStruct3.f57416n = this.f152391q.a();
                shakeActionReportStruct3.f57418p = shakeActionReportStruct3.b("SharkSessionID", str2, true);
                try {
                    p64Var.parseFrom(((eq3.r) list.get(0)).field_lvbuffer);
                    LinkedList linkedList2 = p64Var.f407153i;
                    String str3 = ".ui.shake.MusicMainUINew";
                    if (linkedList2 == null) {
                        linkedList = p64Var.f407153i;
                        if (linkedList == null && linkedList.size() > 1) {
                            n64 n64Var = (n64) p64Var.f407153i.get(0);
                            String str4 = str3;
                            iv0.r rVarA = jq3.v.a(n64Var);
                            lq3.e.a(rVarA, false);
                            ArrayList arrayList = new ArrayList();
                            for (int i18 = 1; i18 < p64Var.f407153i.size(); i18++) {
                                arrayList.add(jq3.v.a((n64) p64Var.f407153i.get(i18)));
                            }
                            Intent intent = new Intent();
                            Float fValueOf = Float.valueOf(rVarA.f272609f + Float.parseFloat(String.valueOf(Long.valueOf(System.currentTimeMillis() - this.f152381i2))) + 800.0f);
                            fValueOf.intValue();
                            intent.putExtra("key_offset", fValueOf);
                            intent.putExtra("key_pure", n64Var.f405436y);
                            intent.putExtra("key_recommend_list", arrayList);
                            intent.putExtra("key_byuser", n64Var.f405418d);
                            intent.putExtra("key_duration", n64Var.f405427p);
                            intent.putExtra("report_sessionid", aq3.b.f8730a);
                            intent.putExtra("shake_sessionid", str2);
                            intent.putExtra("key_music_wrapper", rVarA);
                            intent.putExtra("key_copyright_report", 2);
                            if (this.f152371d2 != null) {
                                intent.putExtra("key_hasPre", true);
                            }
                            oq4.l.n(this, "mv", str4, intent, 4);
                            shakeActionReportStruct = shakeActionReportStruct3;
                            shakeActionReportStruct.f57423u = 2L;
                        }
                    } else if (linkedList2.size() == 1) {
                        n64 n64Var2 = (n64) p64Var.f407153i.get(0);
                        iv0.r rVarA2 = jq3.v.a(n64Var2);
                        Intent intent2 = new Intent();
                        Long lValueOf2 = Long.valueOf(System.currentTimeMillis() - this.f152381i2);
                        lq3.e.a(rVarA2, false);
                        if (n64Var2.f405428q != null) {
                            str = "key_hasPre";
                            intent2.putExtra("key_copyright", true);
                            lValueOf = Long.valueOf(lValueOf2.longValue() + 700);
                            intent2.putExtra("key_copyright_report", 1);
                            shakeActionReportStruct3.f57423u = 1L;
                        } else {
                            str = "key_hasPre";
                            lValueOf = Long.valueOf(lValueOf2.longValue() + 800);
                            intent2.putExtra("key_copyright_report", 3);
                            shakeActionReportStruct3.f57423u = 3L;
                        }
                        Float fValueOf2 = Float.valueOf(rVarA2.f272609f + Float.parseFloat(String.valueOf(lValueOf)));
                        fValueOf2.intValue();
                        intent2.putExtra("key_offset", fValueOf2);
                        intent2.putExtra("key_pure", n64Var2.f405436y);
                        intent2.putExtra("key_byuser", n64Var2.f405418d);
                        intent2.putExtra("key_duration", n64Var2.f405427p);
                        intent2.putExtra("key_music_wrapper", rVarA2);
                        intent2.putExtra("report_sessionid", aq3.b.f8730a);
                        intent2.putExtra("shake_sessionid", str2);
                        if (this.f152371d2 != null) {
                            intent2.putExtra(str, true);
                        }
                        oq4.l.n(this, "mv", ".ui.shake.MusicMainUINew", intent2, 4);
                        shakeActionReportStruct = shakeActionReportStruct3;
                        p64Var = p64Var;
                    } else {
                        str3 = ".ui.shake.MusicMainUINew";
                        linkedList = p64Var.f407153i;
                        shakeActionReportStruct = linkedList == null ? shakeActionReportStruct3 : shakeActionReportStruct3;
                    }
                    LinkedList linkedList3 = p64Var.f407153i;
                    if (linkedList3 == null || linkedList3.size() < 1) {
                        return;
                    }
                    n64 n64Var3 = (n64) p64Var.f407153i.get(0);
                    shakeActionReportStruct.f57422t = shakeActionReportStruct.b("ToSongDataurl", n64Var3.f405428q, true);
                    shakeActionReportStruct.f57421s = shakeActionReportStruct.b("ToSongWeburl", n64Var3.f405428q, true);
                    shakeActionReportStruct.f57419q = shakeActionReportStruct.b("ToSongName", n64Var3.f405421g, true);
                    shakeActionReportStruct.f57420r = shakeActionReportStruct.b("ToSongSinger", n64Var3.f405422h, true);
                    shakeActionReportStruct.f57409g = shakeActionReportStruct.b("ToSongOrTv", n64Var3.f405419e + "", true);
                    rd5.u0 u0Var2 = rd5.t0.f344539d;
                    aq3.a aVar2 = new aq3.a(shakeActionReportStruct, 3);
                    rd5.t0 t0Var2 = (rd5.t0) u0Var2;
                    t0Var2.getClass();
                    t0Var2.w(aVar2, 100L, null);
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        if (list.size() > 0 && ((eq3.r) list.get(0)).field_type != 0) {
            a7(null);
            return;
        }
        this.f152386n = ((eq3.r) list.get(0)).f223176x0;
        int size3 = list.size();
        if (size3 == 0) {
            a7(null);
            return;
        }
        if (size3 != 1) {
            if (this.f152376g) {
                z5.b(getContext(), R.string.j2u);
            }
            e7(3);
            f7(false);
            Intent intent3 = new Intent(this, (Class<?>) ShakeItemListUI.class);
            intent3.putExtra("_key_show_type_", -1);
            intent3.putExtra("_key_title_", getString(R.string.j2s));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "onShakeGetReturn", "(Ljava/util/List;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "onShakeGetReturn", "(Ljava/util/List;J)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        eq3.r rVar = (eq3.r) list.get(0);
        m2.j("MicroMsg.ShakeReportUI", "1 u:" + rVar.field_username + " n:" + rVar.field_nickname + " d:" + rVar.field_distance, null);
        if (this.f152376g) {
            z5.b(getContext(), R.string.j2u);
        }
        e7(3);
        if (x8.K0(rVar.field_username)) {
            return;
        }
        this.f152393r.setTag(rVar.field_username);
        View view = this.f152393r;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d3 d3VarN = ((o3) n8.b().r()).n(rVar.field_username, true);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rVar.field_nickname);
        sb6.append(d3VarN.u2() ? getString(R.string.j2v) : "");
        String string = sb6.toString();
        int i19 = rVar.field_sex;
        if (i19 == 1) {
            this.f152393r.setContentDescription(string + rVar.field_distance + getContext().getString(R.string.j3i));
        } else if (i19 == 2) {
            this.f152393r.setContentDescription(string + rVar.field_distance + getContext().getString(R.string.j3h));
        } else {
            this.f152393r.setContentDescription(string + rVar.field_distance);
        }
        TextView textView = (TextView) this.f152393r.findViewById(R.id.mr0);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(rVar.field_nickname);
        sb7.append(d3VarN.u2() ? getString(R.string.j2v) : "");
        String string2 = sb7.toString();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string2, textSize));
        if (this.H1 != null) {
            if (x8.K0(string)) {
                this.H1.setContentDescription(getString(R.string.j1v));
            } else {
                this.H1.setContentDescription(String.format(getString(R.string.j1u), string));
            }
        }
        ((TextView) this.f152393r.findViewById(R.id.mqy)).setText(rVar.field_distance);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) this.f152393r.findViewById(R.id.mqz), rVar.field_username);
        ImageView imageView = (ImageView) this.f152393r.findViewById(R.id.mr2);
        if (rVar.field_reserved1 == 0 || x7.b() == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(((o24.d) x7.b()).b(rVar.field_reserved1, true), 2.0f));
        }
        if (rVar.field_reserved1 != 0 || (i16 = rVar.field_sex) == 0) {
            View viewFindViewById = this.f152393r.findViewById(R.id.mr1);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            Drawable drawableI = is4.a.i(this, i16 == 1 ? R.raw.ic_sex_male : R.raw.ic_sex_female);
            View viewFindViewById2 = this.f152393r.findViewById(R.id.mr1);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "displayResultByMatchCard", "(Lcom/tencent/mm/plugin/shake/model/ShakeItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((ImageView) this.f152393r.findViewById(R.id.mr1)).setImageDrawable(drawableI);
        }
        if (rVar.D0() == null) {
            m2.e("MicroMsg.ShakeReportUI", "PROVINCE NULL", null);
            rVar.field_province = "";
        }
        if (rVar.y0() == null) {
            m2.e("MicroMsg.ShakeReportUI", "CITY NULL", null);
            rVar.field_city = "";
        }
        this.f152393r.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.dw));
        ShakeActionReportStruct shakeActionReportStruct4 = new ShakeActionReportStruct();
        shakeActionReportStruct4.f57416n = this.f152391q.a();
        shakeActionReportStruct4.f57408f = shakeActionReportStruct4.b("ToUsername", rVar.field_username, true);
        eq3.r rVar2 = this.A1;
        shakeActionReportStruct4.f57411i = rVar2.field_sex;
        shakeActionReportStruct4.f57413k = x8.K0(rVar2.field_signature) ? 1L : 2L;
        shakeActionReportStruct4.f57412j = shakeActionReportStruct4.b("ToUinDistanceStr", rVar.field_distance, true);
        shakeActionReportStruct4.f57410h = 1L;
        shakeActionReportStruct4.f57416n = this.f152391q.a();
        rd5.u0 u0Var3 = rd5.t0.f344539d;
        aq3.a aVar3 = new aq3.a(shakeActionReportStruct4, 3);
        rd5.t0 t0Var3 = (rd5.t0) u0Var3;
        t0Var3.getClass();
        t0Var3.w(aVar3, 100L, null);
    }

    public final void S6() throws Resources.NotFoundException {
        if (this.f152380i) {
            AnonymousClass18 anonymousClass18 = new Animation.AnimationListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.18
                public AnonymousClass18() {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    if (shakeReportUI.K == 2) {
                        if (shakeReportUI.Z) {
                            shakeReportUI.Y.setVisibility(0);
                            shakeReportUI.f152406x0.setVisibility(0);
                        }
                        View view = shakeReportUI.L;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        shakeReportUI.X.y();
                        shakeReportUI.R.cancel();
                        AnimatorSet animatorSet = shakeReportUI.S;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                    } else if (!shakeReportUI.Z) {
                        View view2 = shakeReportUI.N;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "stopShakeAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        shakeReportUI.W.y();
                    }
                    shakeReportUI.f152374f = false;
                    shakeReportUI.f152380i = false;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            };
            this.f152367J = false;
            if (this.G1 == 2 && iv0.q.c()) {
                if (this.I == null) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.ew);
                    this.I = animationLoadAnimation;
                    animationLoadAnimation.setAnimationListener(anonymousClass18);
                }
                if (this.G == null) {
                    this.G = AnimationUtils.loadAnimation(getContext(), R.anim.f1);
                }
                this.f152408y.startAnimation(this.G);
                this.f152405x.startAnimation(this.I);
                return;
            }
            if (this.E == null) {
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.ev);
                this.E = animationLoadAnimation2;
                animationLoadAnimation2.setAnimationListener(anonymousClass18);
            }
            if (this.D == null) {
                this.D = AnimationUtils.loadAnimation(getContext(), R.anim.f4);
            }
            this.f152408y.startAnimation(this.D);
            this.f152405x.startAnimation(this.E);
        }
    }

    public final void T6(boolean z16) {
        int iD = z16 ? is4.a.d(this, R.color.BW_100_Alpha_0_8) : is4.a.d(this, R.color.BW_100_Alpha_0_3);
        this.B1.setIconColor(iD);
        this.C1.setTextColor(iD);
    }

    public final void U6(boolean z16) {
        if (z16) {
            is4.a.d(this, R.color.BW_100_Alpha_0_8);
        } else {
            is4.a.d(this, R.color.BW_100_Alpha_0_3);
        }
    }

    public final void V6(boolean z16) {
        int iD = z16 ? is4.a.d(this, R.color.an) : is4.a.d(this, R.color.BW_100_Alpha_0_3);
        this.E1.setTextColor(iD);
        this.D1.setIconColor(iD);
    }

    public final void W6(String str, boolean z16) {
        this.f152378h = false;
        if (this.C == null) {
            this.C = AnimationUtils.loadAnimation(getContext(), R.anim.b8);
        }
        e7(2);
        X6(true);
        if (str != null && str.length() > 1) {
            this.f152399u.setText(str);
        } else if (z16) {
            this.f152399u.setText(R.string.j1y);
        } else {
            this.f152399u.setText("");
            X6(false);
        }
    }

    public final void X6(boolean z16) {
        TextView textView = this.f152399u;
        if (textView != null) {
            if (z16) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
                this.f152399u.cancelLongPress();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y6() {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.shake.ui.ShakeReportUI.Y6():void");
    }

    public final void Z6(boolean z16) {
        View view = this.f152395s;
        if (view != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "setShakeWaitingTVVisiblility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "setShakeWaitingTVVisiblility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "setShakeWaitingTVVisiblility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "setShakeWaitingTVVisiblility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void a7(String str) {
        this.f152378h = false;
        if (this.f152376g) {
            z5.b(getContext(), R.string.j34);
        }
        if (this.C == null) {
            this.C = AnimationUtils.loadAnimation(getContext(), R.anim.b8);
        }
        e7(2);
        if (str == null || str.length() <= 1) {
            this.f152399u.setText(R.string.j2b);
        } else {
            this.f152399u.setText(str);
        }
        this.f152399u.startAnimation(this.C);
        x3.i(new Runnable() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.19
            public AnonymousClass19() {
            }

            @Override // java.lang.Runnable
            public void run() {
                List list = ShakeReportUI.f152366l2;
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                shakeReportUI.X6(false);
                shakeReportUI.Z6(false);
            }
        }, this.C.getDuration());
        ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
        shakeActionReportStruct.f57416n = this.f152391q.a();
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(shakeActionReportStruct, 14);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
    }

    public final void b7(boolean z16) {
        View view = this.R1;
        if (view != null) {
            if (this.W1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showBottomTabLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showBottomTabLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showBottomTabLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showBottomTabLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void c7(hq3.d dVar) {
        AnonymousClass21 anonymousClass21 = new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.21
            public AnonymousClass21() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                shakeReportUI.f152385m = true;
                shakeReportUI.T1 = null;
                shakeReportUI.f152401v.setText("");
            }
        };
        AnonymousClass22 anonymousClass22 = new com.tencent.mm.plugin.shake.shakecard.ui.d() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.22
            public AnonymousClass22() {
            }

            @Override // com.tencent.mm.plugin.shake.shakecard.ui.d
            public void a() {
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                shakeReportUI.f152385m = true;
                shakeReportUI.f152401v.setText("");
            }
        };
        String str = com.tencent.mm.plugin.shake.shakecard.ui.e.f152318J;
        com.tencent.mm.plugin.shake.shakecard.ui.e eVar = null;
        if (!isFinishing()) {
            com.tencent.mm.plugin.shake.shakecard.ui.e eVar2 = new com.tencent.mm.plugin.shake.shakecard.ui.e(this, R.style.we);
            eVar2.setOnCancelListener(anonymousClass21);
            eVar2.setCancelable(true);
            eVar2.C = dVar;
            if (dVar == null) {
                m2.e("MicroMsg.ShakeCardDialog", "updateView() mCardItem == null", null);
            } else {
                if (TextUtils.isEmpty(dVar.f264358d)) {
                    eVar2.f152322g.setText(eVar2.C.f264358d);
                }
                m2.j("MicroMsg.ShakeCardDialog", "updateView() action_type is has card", null);
                eVar2.G = com.tencent.mm.plugin.shake.shakecard.ui.c.PRE_ACCEPT;
                eVar2.h();
                eVar2.g();
                if (eVar2.B == 0) {
                    eVar2.f152320e.setBackgroundResource(R.drawable.azs);
                    eVar2.f152329q.setBackgroundResource(R.drawable.azt);
                    eVar2.f152322g.setTextColor(eVar2.F.getColor(R.color.a0c));
                    eVar2.f152323h.setTextColor(eVar2.F.getColor(R.color.zx));
                    eVar2.f152324i.setTextColor(eVar2.F.getColor(R.color.zx));
                    eVar2.f152337y.setTextColor(eVar2.getContext().getResources().getColor(R.color.a0c));
                    eVar2.f152325m.setBackgroundResource(R.drawable.jk);
                    eVar2.f152325m.setTextColor(eVar2.getContext().getResources().getColor(R.color.ab0));
                    eVar2.f152326n.setTextColor(eVar2.getContext().getResources().getColor(R.color.a06));
                }
            }
            eVar2.H = anonymousClass22;
            eVar2.show();
            tw4.e1.a(this, eVar2);
            eVar = eVar2;
        }
        this.T1 = eVar;
    }

    public final void d7(boolean z16) {
        f7(z16);
        if (this.f152398t1 == null) {
            this.f152398t1 = findViewById(R.id.gtb);
        }
        if (!z16) {
            View view = this.f152398t1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int iX0 = eq3.h0.sa().x0();
        if (iX0 <= 0) {
            View view2 = this.f152398t1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f152402v1 == null) {
            this.f152402v1 = (TextView) this.f152398t1.findViewById(R.id.mr3);
        }
        this.f152402v1.setText(getString(R.string.j2w, Integer.valueOf(iX0)));
        this.f152398t1.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.13
            public AnonymousClass13() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view3);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                Intent intent = new Intent(shakeReportUI, (Class<?>) ShakeMsgListUI.class);
                intent.putExtra("shake_msg_from", 1);
                intent.putExtra("shake_msg_list_title", shakeReportUI.getString(R.string.j3o));
                ShakeReportUI shakeReportUI2 = ShakeReportUI.this;
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(intent);
                Collections.reverse(arrayList22);
                ie0.a.d(shakeReportUI2, arrayList22.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                shakeReportUI2.startActivity((Intent) arrayList22.get(0));
                ie0.a.f(shakeReportUI2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (this.f152400u1 == null) {
            this.f152400u1 = (MMImageView) findViewById(R.id.mr9);
        }
        eq3.u uVarSa = eq3.h0.sa();
        eq3.t tVar = null;
        Cursor cursorA = uVarSa.f223181d.a("SELECT * FROM " + uVarSa.getTableName() + " where status != 1 ORDER BY rowid DESC LIMIT 1", null, 2);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                tVar = new eq3.t();
                tVar.convertFrom(cursorA);
            }
            cursorA.close();
        }
        if (tVar != null) {
            String str = tVar.field_thumburl;
            if (x8.K0(str)) {
                this.f152400u1.setImageResource(R.raw.app_attach_file_icon_webpage);
            } else {
                lq3.h hVar = new lq3.h(str);
                ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
                Bitmap bitmapD = yy0.w0.d(hVar);
                this.f152400u1.setTag(hVar.d());
                if (bitmapD == null || bitmapD.isRecycled()) {
                    this.f152400u1.setImageResource(R.raw.app_attach_file_icon_webpage);
                } else {
                    this.f152400u1.setImageBitmap(bitmapD);
                }
            }
        }
        View view3 = this.f152398t1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showShakeMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e7(int i16) {
        Z6(i16 == 1);
        if (i16 == 2) {
            X6(true);
        } else {
            X6(false);
        }
    }

    public final void f7(boolean z16) {
        if (this.f152396s1 == null) {
            this.f152396s1 = findViewById(R.id.gta);
        }
        int i16 = this.f152391q.f223118a;
        if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || !z16) {
            View view = this.f152396s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int iS0 = yv0.w.ga().S0();
        if (iS0 <= 0) {
            View view2 = this.f152396s1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f152396s1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showSayHiMsgLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) this.f152396s1.findViewById(R.id.m9z)).setText(getResources().getQuantityString(R.plurals.a1, iS0, Integer.valueOf(iS0)));
        this.f152396s1.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.12
            public AnonymousClass12() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(view4);
                Object[] array = arrayList4.toArray();
                arrayList4.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                Intent intent = new Intent(ShakeReportUI.this, (Class<?>) ShakeSayHiListUI.class);
                intent.putExtra("IntentSayHiType", 1);
                intent.putExtra("IntentNewSayHiMsg", true);
                ShakeReportUI shakeReportUI = ShakeReportUI.this;
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(intent);
                Collections.reverse(arrayList22);
                ie0.a.d(shakeReportUI, arrayList22.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                shakeReportUI.startActivity((Intent) arrayList22.get(0));
                ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (this.f152404w1 == null) {
            this.f152404w1 = (ImageView) findViewById(R.id.jd0);
        }
        com.tencent.mm.storage.m9 m9VarG0 = yv0.w.ga().G0();
        if (m9VarG0 != null) {
            this.f152407x1 = m9VarG0.field_sayhiuser;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f152404w1, this.f152407x1);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        onNotifyChange("", null);
    }

    public final void g7() {
        if (this.G1 == 5 && iq3.a.h()) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zB = ke0.a.g().b(262154, 266258);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            boolean zB2 = ke0.a.g().b(262155, 266259);
            if (zB) {
                W6((String) n8.b().q().m(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_DESC_STRING_SYNC, ""), true);
                return;
            }
            if (zB2) {
                W6((String) n8.b().q().m(y2.USERINFO_SHAKE_CARD_TAB_RED_DOT_DESC_STRING_SYNC, ""), true);
                return;
            }
            if (this.U1) {
                return;
            }
            r2 r2VarQ = n8.b().q();
            y2 y2Var = y2.USERINFO_SHAKE_CARD_ENTRANCE_TIP_STRING_SYNC;
            if (TextUtils.isEmpty((String) r2VarQ.m(y2Var, ""))) {
                W6(getString(R.string.j1y), true);
            } else {
                W6((String) n8.b().q().m(y2Var, ""), true);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cms;
    }

    public final void h7() {
        boolean zG = iq3.a.g();
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB = ke0.a.g().b(262154, 266258);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        boolean zB2 = ke0.a.g().b(262155, 266259);
        int intExtra = getIntent().getBooleanExtra("shake_card", false) ? getIntent().getIntExtra("shake_card", 0) : 0;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11668, 1, Integer.valueOf(intExtra), Integer.valueOf(zB ? 1 : 0), Integer.valueOf(zG ? 1 : 0), iq3.a.d(), Integer.valueOf(iq3.a.c()));
        g0Var.c(11668, 2, Integer.valueOf(intExtra), Integer.valueOf(zB2 ? 1 : 0), Integer.valueOf(zG ? 1 : 0), iq3.a.d(), Integer.valueOf(iq3.a.c()));
    }

    public final void i7(boolean z16) {
        if (this.G1 != 3 || z16) {
            View view = this.I1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        jq3.i0 i0VarYa = eq3.h0.ya();
        i0VarYa.getClass();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorA = i0VarYa.f282264d.a("SELECT * FROM shaketvhistory ORDER BY createtime DESC LIMIT 4", null, 2);
        while (cursorA.moveToNext()) {
            jq3.h0 h0Var = new jq3.h0();
            h0Var.convertFrom(cursorA);
            arrayList2.add(h0Var);
        }
        cursorA.close();
        int size = arrayList2.size();
        if (size == 0) {
            View view2 = this.I1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.N1;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.O1;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.P1;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.Q1;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (size >= 1) {
            f1.b(this.J1, ((jq3.h0) arrayList2.get(0)).field_iconurl, 0, true);
            ImageView imageView = this.J1;
            jq3.h0 h0Var2 = (jq3.h0) arrayList2.get(0);
            AppCompatActivity context = getContext();
            if (imageView != null) {
                imageView.setOnClickListener(new jq3.y(h0Var2, context));
            }
            View view7 = this.N1;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view7, arrayList8.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (size >= 2) {
            f1.b(this.K1, ((jq3.h0) arrayList2.get(1)).field_iconurl, 0, true);
            ImageView imageView2 = this.K1;
            jq3.h0 h0Var3 = (jq3.h0) arrayList2.get(1);
            AppCompatActivity context2 = getContext();
            if (imageView2 != null) {
                imageView2.setOnClickListener(new jq3.y(h0Var3, context2));
            }
            View view8 = this.O1;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view8, arrayList9.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (size >= 3) {
            f1.b(this.L1, ((jq3.h0) arrayList2.get(2)).field_iconurl, 0, true);
            ImageView imageView3 = this.L1;
            jq3.h0 h0Var4 = (jq3.h0) arrayList2.get(2);
            AppCompatActivity context3 = getContext();
            if (imageView3 != null) {
                imageView3.setOnClickListener(new jq3.y(h0Var4, context3));
            }
            View view9 = this.P1;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view9, arrayList10.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (size >= 4) {
            this.M1.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.26
                public AnonymousClass26() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view10) {
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.add(view10);
                    Object[] array = arrayList11.toArray();
                    arrayList11.clear();
                    ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12108, "", 1, 3);
                    Intent intent = new Intent();
                    intent.setClass(ShakeReportUI.this.getContext(), ShakeTvHistoryListUI.class);
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    ArrayList arrayList22 = new ArrayList();
                    arrayList22.add(intent);
                    Collections.reverse(arrayList22);
                    ie0.a.d(shakeReportUI, arrayList22.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    shakeReportUI.startActivity((Intent) arrayList22.get(0));
                    ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            View view10 = this.Q1;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view10, arrayList11.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view11 = this.I1;
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(0);
        Collections.reverse(arrayList12);
        ie0.a.d(view11, arrayList12.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateShakeTVHistoryLl", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        iq3.a.a();
        Map map = this.V1;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put(1, bool);
        Boolean bool2 = Boolean.FALSE;
        map2.put(2, bool2);
        map2.put(3, bool2);
        map2.put(4, bool2);
        map2.put(5, bool2);
        new vu0.a(this);
        this.R1 = findViewById(R.id.mrk);
        this.f152397t = (TextView) findViewById(R.id.mro);
        this.f152395s = findViewById(R.id.mrw);
        this.f152399u = (TextView) findViewById(R.id.mrf);
        this.f152401v = (TextView) findViewById(R.id.mrn);
        this.I1 = findViewById(R.id.ms_);
        this.J1 = (ImageView) findViewById(R.id.mry);
        this.K1 = (ImageView) findViewById(R.id.ms0);
        this.L1 = (ImageView) findViewById(R.id.ms2);
        this.M1 = (ImageView) findViewById(R.id.ms4);
        this.N1 = findViewById(R.id.mrz);
        this.O1 = findViewById(R.id.ms1);
        this.P1 = findViewById(R.id.ms3);
        this.Q1 = findViewById(R.id.ms5);
        this.N = findViewById(R.id.mre);
        this.W = (MMAnimateView) findViewById(R.id.mrg);
        this.M = findViewById(R.id.mr_);
        this.L = findViewById(R.id.jzy);
        this.X = (MMAnimateView) findViewById(R.id.mrm);
        this.P = findViewById(R.id.mrb);
        this.Q = findViewById(R.id.mra);
        this.f152403w = findViewById(R.id.msa);
        this.f152405x = findViewById(R.id.mqn);
        this.f152411z = findViewById(R.id.mrd);
        this.f152384l1 = (WeImageView) findViewById(R.id.kdk);
        this.f152390p1 = (WeImageView) findViewById(R.id.kdl);
        this.f152392q1 = (WeImageView) findViewById(R.id.jzx);
        this.f152394r1 = (WeImageView) findViewById(R.id.k0w);
        View viewFindViewById = findViewById(R.id.mrl);
        this.f152393r = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f152383k2);
        this.Y = (ImageView) findViewById(R.id.mrh);
        this.f152389p0 = (TextView) findViewById(R.id.mrj);
        this.f152406x0 = (TextView) findViewById(R.id.mri);
        ImageView imageView = (ImageView) this.f152393r.findViewById(R.id.mqz);
        this.H1 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.4
            public AnonymousClass4() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                if (ShakeReportUI.this.G1 != 4) {
                    Intent intent = new Intent(ShakeReportUI.this.getContext(), (Class<?>) ProfileHdHeadImg.class);
                    intent.putExtra(d4.COL_USERNAME, (String) ShakeReportUI.this.f152393r.getTag());
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(shakeReportUI, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    shakeReportUI.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    aq3.a aVar = new aq3.a(null, 5);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.w(aVar, 100L, null);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        O6();
        View viewInflate = View.inflate(getContext(), R.layout.cmm, null);
        h2 h2Var = new h2(getContext(), R.style.wd);
        this.f152412z1 = h2Var;
        h2Var.setContentView(viewInflate);
        this.f152412z1.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.8

            /* renamed from: com.tencent.mm.plugin.shake.ui.ShakeReportUI$8$1 */
            class AnonymousClass1 implements MessageQueue.IdleHandler {
                public AnonymousClass1() {
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
                    n8.b().q().w(4117, Boolean.TRUE);
                    return false;
                }
            }

            public AnonymousClass8() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.8.1
                    public AnonymousClass1() {
                    }

                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        ShakeReportUI shakeReportUI = ShakeReportUI.this;
                        u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
                        n8.b().q().w(4117, Boolean.TRUE);
                        return false;
                    }
                });
            }
        });
        ((Button) viewInflate.findViewById(R.id.mqr)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.9
            public AnonymousClass9() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                ShakeReportUI.this.f152412z1.cancel();
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        boolean zN1 = x8.n1((Boolean) n8.b().q().l(4108, bool));
        boolean zN12 = x8.n1((Boolean) n8.b().q().l(4117, null));
        if (!zN1 && !this.W1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showIntroInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "showIntroInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f152412z1.show();
            n8.b().q().w(4108, bool);
        } else if (!zN12) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.10
                public AnonymousClass10() {
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    u7.p(shakeReportUI, 0, shakeReportUI.getString(R.string.j3f), 2000L);
                    n8.b().q().w(4117, Boolean.TRUE);
                    return false;
                }
            });
        }
        int iK = is4.a.k(getContext());
        int iB = is4.a.B(getContext());
        int iH = nk.h(this);
        int i16 = iB - 50;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.W.getLayoutParams();
        double d16 = iK;
        int i17 = (int) (0.35d * d16);
        layoutParams.setMargins(0, i17, 0, 0);
        this.W.setLayoutParams(layoutParams);
        int iF = is4.a.f(getContext(), R.dimen.by);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f152389p0.getLayoutParams();
        int i18 = i17 + iF;
        layoutParams2.setMargins(0, i18, 0, 0);
        this.f152389p0.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
        layoutParams3.setMargins(0, (int) (d16 * 0.2d), 0, 0);
        layoutParams3.height = i16;
        this.M.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f152406x0.getLayoutParams();
        layoutParams4.setMargins(0, i18, 0, 0);
        this.f152406x0.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.P.getLayoutParams();
        layoutParams5.width = i16;
        layoutParams5.height = i16;
        this.P.setLayoutParams(layoutParams5);
        this.f152403w.setPadding(0, iH, 0, 0);
        this.L.setPadding(0, iH, 0, 0);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI$$d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShakeReportUI shakeReportUI = this.f152416d;
                List list = ShakeReportUI.f152366l2;
                shakeReportUI.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", shakeReportUI, array);
                if (shakeReportUI.f152378h) {
                    ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
                    shakeActionReportStruct.f57416n = shakeReportUI.f152391q.a();
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    aq3.a aVar = new aq3.a(shakeActionReportStruct, 15);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.w(aVar, 100L, null);
                }
                shakeReportUI.f152378h = false;
                shakeReportUI.finish();
                ie0.a.h(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI$$e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException, ClassNotFoundException {
                ShakeReportUI shakeReportUI = this.f152417d;
                List list = ShakeReportUI.f152366l2;
                shakeReportUI.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", shakeReportUI, array);
                if (shakeReportUI.f152380i) {
                    shakeReportUI.S6();
                    eq3.z zVar = shakeReportUI.f152391q.f223119b;
                    if (zVar != null) {
                        zVar.a();
                    }
                }
                shakeReportUI.f152378h = false;
                Intent intent = new Intent();
                intent.setClass(shakeReportUI, ShakePersonalInfoUI.class);
                shakeReportUI.startActivityForResult(intent, 3);
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(null, 51);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
                ie0.a.h(shakeReportUI, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        this.f152384l1.setOnClickListener(onClickListener);
        this.f152392q1.setOnClickListener(onClickListener);
        this.f152390p1.setOnClickListener(onClickListener2);
        this.f152394r1.setOnClickListener(onClickListener2);
        AnonymousClass5 anonymousClass5 = new View.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.5
            public AnonymousClass5() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Resources.NotFoundException {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeReportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                List list = ShakeReportUI.f152366l2;
                ShakeReportUI.this.N6(view);
                ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeReportUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        this.B1 = (WeImageView) findViewById(R.id.mrp);
        this.C1 = (TextView) findViewById(R.id.mrr);
        this.D1 = (WeImageView) findViewById(R.id.mrs);
        this.E1 = (TextView) findViewById(R.id.mrv);
        this.F1 = (ImageView) findViewById(R.id.mru);
        findViewById(R.id.mrq).setOnClickListener(anonymousClass5);
        findViewById(R.id.mrt).setOnClickListener(anonymousClass5);
        View viewFindViewById2 = findViewById(R.id.r0q);
        int i19 = this.W1 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i19));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void j7() {
        boolean z16 = this.W1;
        Map map = this.V1;
        if (z16) {
            m2.j("MicroMsg.ShakeReportUI", "updateTabView enableTingDiscoverEntry and only show music", null);
            ((HashMap) map).put(2, Boolean.TRUE);
            b7(false);
            return;
        }
        if (iv0.q.c()) {
            m2.j("MicroMsg.ShakeReportUI", "is not oversea user, show shake music", null);
            ((HashMap) map).put(2, Boolean.TRUE);
            View viewFindViewById = findViewById(R.id.mrt);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateTabView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateTabView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (iv0.q.b()) {
                if (n8.b().q().q(4118, 0) == 0) {
                    this.F1.setVisibility(0);
                } else {
                    this.F1.setVisibility(8);
                }
            }
        } else {
            ((HashMap) map).put(2, Boolean.FALSE);
            View viewFindViewById2 = findViewById(R.id.mrt);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateTabView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/shake/ui/ShakeReportUI", "updateTabView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m2.j("MicroMsg.ShakeReportUI", "is oversea user, hide shake music", null);
        }
        if (jq3.z.e()) {
            ((HashMap) map).put(3, Boolean.TRUE);
            m2.j("MicroMsg.ShakeReportUI", "show shake tv tab", null);
        } else {
            ((HashMap) map).put(3, Boolean.FALSE);
            m2.j("MicroMsg.ShakeReportUI", "hide shake tv tab", null);
        }
        if (iq3.a.h()) {
            ((HashMap) map).put(5, Boolean.TRUE);
            m2.j("MicroMsg.ShakeReportUI", "show shake card tab", null);
        } else {
            ((HashMap) map).put(5, Boolean.FALSE);
            m2.j("MicroMsg.ShakeReportUI", "hide shake card tab", null);
        }
        Iterator it = ((HashMap) map).values().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue()) {
                i16++;
            }
        }
        b7(i16 != 1);
        if (i16 > 4) {
            m2.j("MicroMsg.ShakeReportUI", "show tab count is > 4 and beaconMap.size() <= 0.", null);
        }
    }

    public final void k7() {
        boolean zT1 = x8.t1((Boolean) n8.b().q().l(4112, null));
        this.f152376g = zT1;
        if (zT1) {
            setTitleMuteIconVisibility(8);
        } else {
            setTitleMuteIconVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        u1 u1VarA;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (intent == null) {
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("CropImageMode", 4);
            intent2.putExtra("CropImage_Filter", true);
            intent2.putExtra("CropImage_DirectlyIntoFilter", true);
            intent2.putExtra("CropImage_OutputPath", py2.a.a() + "custom_shake_img_filename.jpg");
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.o(intent2, 2, this, intent);
            return;
        }
        if (i16 == 2) {
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            n8.b().q().w(4110, Boolean.FALSE);
            n8.b().q().w(4111, stringExtra);
            O6();
            return;
        }
        if (i16 != 4) {
            if (i16 != 30764) {
                return;
            }
            if (intent == null) {
                this.X1 = true;
                finish();
                return;
            }
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            if (bundleExtra == null || !bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
                this.X1 = true;
                finish();
                return;
            } else {
                rg0.j1.u().d().x(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
                this.X1 = false;
                return;
            }
        }
        if (i17 == -1) {
            if (this.f152371d2 == null) {
                if (this.f152379h2) {
                    ((i9) bv4.n0.c(i9.class)).getClass();
                    BaseObjectDef baseObjectDef = (((m4) ((k9) bv4.n0.c(k9.class))).Ma() == null || (u1VarA = w1.f13530d.a()) == null) ? null : (e2) UR_8227.UR_EDB6(((w1) u1VarA).getCppPointer());
                    if (baseObjectDef != null) {
                        ((do5.n) baseObjectDef).Z0();
                        return;
                    }
                    return;
                }
                return;
            }
            ((j4) ((u8) bv4.n0.c(u8.class))).fa(true);
            x74.e eVar = new x74.e();
            eVar.f421297c = this.f152375f2;
            eVar.f421298d = true;
            xc0 xc0Var = this.f152373e2;
            if (xc0Var != null && xc0Var.f246107i[2]) {
                ((k8) ((i9) bv4.n0.c(i9.class))).sb(this.f152371d2, null, this.f152373e2.b(), null, eVar);
            } else {
                eVar.f421296b = 0;
                ((k8) ((i9) bv4.n0.c(i9.class))).ob(this.f152371d2.b(), this.f152371d2, eVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        hideActionbarLine();
        hideActionBarOperationArea();
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        setNavigationbarColor(0);
        aq3.b.f8732c = getIntent().getIntExtra("enter_from_scene", 1);
        hideTitleView();
        hideActionbarLine();
        boolean zCa = ((z2) ((q8) bv4.n0.c(q8.class))).Ca();
        if (zCa) {
            this.W1 = true;
        } else {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            this.f152369b2 = ru0.p.d();
        }
        m2.j("MicroMsg.ShakeReportUI", "enterShakeReportUI enableTingDiscoverEntry: %s", Boolean.valueOf(zCa));
        n8.b().q().x(y2.USERINFO_SHAKE_TV_LATITUDE_STRING, "");
        n8.b().q().x(y2.USERINFO_SHAKE_TV_LONGTITUDE_STRING, "");
        n8.b().q().x(y2.USERINFO_SHAKE_TV_ACCURACY_STRING, "");
        hq3.i iVarGa = eq3.h0.ga();
        if (iVarGa.f264381a == null) {
            iVarGa.f264381a = new ArrayList();
        }
        ((ArrayList) iVarGa.f264381a).add(new WeakReference(this));
        initView();
        this.f152388p = new i(getBodyView());
        wp4.d dVar = new wp4.d(this);
        this.f152387o = dVar;
        if (!dVar.a()) {
            tw4.e1.m(this, R.string.j35, R.string.yv, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.2
                public AnonymousClass2() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    ShakeReportUI.this.finish();
                }
            });
        }
        ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).Ca();
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.a(this);
        m2.j("MicroMsg.ShakeReportUI", "%s", getResources().getDisplayMetrics().toString());
        int iX0 = eq3.h0.sa().x0();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11317, Integer.valueOf(iX0), f1.a());
        g0Var.c(11710, 1);
        g0Var.B(834L, 0L, 1L);
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(null, 1);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
        this.V = new ShakeReportUI$$f(this);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ShakeReportUI)).sd(this, qq1.a.Shake);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        hq3.e eVar;
        Bitmap bitmap = this.f152410y1;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f152410y1.recycle();
        }
        Dialog dialog = this.f152412z1;
        if (dialog != null && dialog.isShowing()) {
            this.f152412z1.dismiss();
            this.f152412z1 = null;
        }
        eq3.z zVar = this.f152391q.f223119b;
        if (zVar != null) {
            zVar.a();
        }
        wp4.d dVar = this.f152387o;
        if (dVar != null) {
            dVar.c();
            this.f152387o = null;
        }
        jq3.w wVar = jq3.w.f282287g;
        if (wVar == null || wVar.f223185d == null) {
            jq3.w.f282287g = new jq3.w(this, null);
        }
        jq3.w.f282287g.getClass();
        jq3.w.f282287g = null;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.e(this);
        n8.b().q().x(y2.USERINFO_IBEACON_PUSH_IS_IN_SHAKEUI_BOOLEAN, Boolean.FALSE);
        int i16 = 0;
        if (iq3.a.h()) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().p(262154, false);
        }
        com.tencent.mm.plugin.shake.shakecard.ui.e eVar2 = this.T1;
        if (eVar2 != null && eVar2.isShowing()) {
            this.T1.dismiss();
        }
        this.T1 = null;
        hq3.i iVarGa = eq3.h0.ga();
        if (iVarGa.f264381a != null) {
            while (true) {
                if (i16 < ((ArrayList) iVarGa.f264381a).size()) {
                    WeakReference weakReference = (WeakReference) ((ArrayList) iVarGa.f264381a).get(i16);
                    if (weakReference != null && (eVar = (hq3.e) weakReference.get()) != null && eVar.equals(this)) {
                        ((ArrayList) iVarGa.f264381a).remove(weakReference);
                        break;
                    }
                    i16++;
                } else {
                    break;
                }
            }
        }
        hq3.c cVarFa = eq3.h0.fa();
        cVarFa.f264352d = -85.0f;
        cVarFa.f264353e = -1000.0f;
        ru0.e eVar3 = this.f152369b2;
        if (eVar3 != null) {
            ((ru0.p) eVar3).k(this.f152370c2);
        }
        this.f152382j2.dead();
        super.onDestroy();
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        k7();
        if (this.f152380i) {
            return;
        }
        d7(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.b().H(this);
        n8.b().q().e(this);
        eq3.h0.ma().remove(this);
        eq3.z zVar = this.f152391q.f223119b;
        if (zVar != null) {
            zVar.c();
        }
        this.f152385m = false;
        wp4.d dVar = this.f152387o;
        if (dVar != null) {
            dVar.c();
        }
        View view = this.f152388p.f152527a;
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        if (this.G1 != 4) {
            n8.b().q().w(327696, this.G1 + "");
        }
        if (this.G1 == 3) {
            K6(3, false);
        }
        this.f152382j2.dead();
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Resources.NotFoundException {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.ShakeReportUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.ShakeReportUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64) {
            if (i16 != 80) {
                return;
            }
            if (iArr[0] == 0) {
                this.Y1 = false;
                return;
            } else {
                tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.27
                    public AnonymousClass27() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        dialogInterface.dismiss();
                        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                        ShakeReportUI shakeReportUI = ShakeReportUI.this;
                        AppCompatActivity context = shakeReportUI.getContext();
                        ((g70.f) jVar).getClass();
                        pp4.u.g(context);
                        shakeReportUI.Y1 = false;
                    }
                }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.28
                    public AnonymousClass28() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        dialogInterface.dismiss();
                        ShakeReportUI.this.Y1 = false;
                    }
                });
                return;
            }
        }
        if (iArr[0] == 0) {
            P6();
            this.Y1 = false;
        } else {
            this.X1 = false;
            tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.29
                public AnonymousClass29() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    AppCompatActivity context = shakeReportUI.getContext();
                    ((g70.f) jVar).getClass();
                    pp4.u.g(context);
                    shakeReportUI.X1 = true;
                    shakeReportUI.Y1 = false;
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.shake.ui.ShakeReportUI.30
                public AnonymousClass30() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    ShakeReportUI shakeReportUI = ShakeReportUI.this;
                    shakeReportUI.X1 = true;
                    shakeReportUI.Y1 = false;
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        this.f152382j2.alive();
        P6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(bq3.a.class);
    }
}
