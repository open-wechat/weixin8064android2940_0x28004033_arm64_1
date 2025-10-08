package com.tencent.mm.plugin.collect.ui;

import a15.c0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import bp1.f;
import bv4.n0;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import d05.z;
import ep1.a3;
import ep1.b3;
import ep1.c3;
import ep1.h;
import ep1.i;
import ep1.k;
import ep1.l;
import ep1.m;
import ep1.n;
import ep1.o;
import ep1.q;
import ep1.u;
import ep1.x2;
import hp1.a4;
import hp1.a5;
import hp1.a6;
import hp1.c5;
import hp1.d4;
import hp1.d5;
import hp1.d6;
import hp1.e4;
import hp1.e5;
import hp1.e6;
import hp1.f5;
import hp1.g4;
import hp1.g5;
import hp1.h5;
import hp1.i4;
import hp1.i5;
import hp1.j4;
import hp1.j5;
import hp1.k5;
import hp1.l5;
import hp1.l6;
import hp1.m3;
import hp1.m4;
import hp1.m5;
import hp1.n2;
import hp1.n3;
import hp1.n5;
import hp1.o4;
import hp1.o5;
import hp1.p3;
import hp1.p5;
import hp1.q2;
import hp1.q5;
import hp1.r3;
import hp1.r5;
import hp1.s5;
import hp1.t5;
import hp1.u3;
import hp1.u5;
import hp1.v3;
import hp1.v5;
import hp1.w4;
import hp1.w5;
import hp1.x4;
import hp1.x5;
import hp1.y3;
import hp1.y4;
import hp1.y5;
import hp1.z4;
import j11.w0;
import j11.z0;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import m70.g;
import mq4.p;
import n70.b0;
import nt0.w1;
import rd5.t0;
import rg0.a2;
import rg0.j1;
import s20.e;
import tw4.a;
import vr.b2;
import wq4.ba4;
import wq4.c60;
import wq4.f85;
import wq4.g85;
import wq4.i84;
import wq4.pl3;
import wq4.rt;
import wq4.ul;
import wq4.v35;
import wq4.w35;
import wq4.wb4;
import wq4.wl;
import wq4.yh5;
import wq4.zh5;
import x90.x;

@a2
@a(0)
/* loaded from: classes10.dex */
public class WalletCollectQrCodeUI extends WalletBaseUI implements u, i7, TextWatcher {
    public static int V;
    public d6 A;
    public a6 B;
    public long C;
    public Vibrator D;
    public long E;
    public o3 F;
    public i1 G;
    public r1 H;
    public i1 I;

    /* renamed from: J */
    public o3 f91017J;
    public View K;
    public v1 L;
    public z3 M;
    public int N;
    public int P;
    public boolean Q;
    public boolean R;
    public int S;

    /* renamed from: f */
    public a3 f91019f;

    /* renamed from: g */
    public a3 f91020g;

    /* renamed from: h */
    public b3 f91021h;

    /* renamed from: i */
    public b3 f91022i;

    /* renamed from: m */
    public ViewGroup f91023m;

    /* renamed from: n */
    public LinearLayout f91024n;

    /* renamed from: o */
    public TextView f91025o;

    /* renamed from: p */
    public LinearLayout f91026p;

    /* renamed from: q */
    public RelativeLayout f91027q;

    /* renamed from: r */
    public CdnImageView f91028r;

    /* renamed from: s */
    public TextView f91029s;

    /* renamed from: t */
    public boolean f91030t;

    /* renamed from: u */
    public RelativeLayout f91031u;

    /* renamed from: v */
    public View f91032v;

    /* renamed from: w */
    public TextView f91033w;

    /* renamed from: x */
    public TextView f91034x;

    /* renamed from: y */
    public View f91035y;

    /* renamed from: e */
    public int f91018e = 1;

    /* renamed from: z */
    public boolean f91036z = false;
    public int T = 1;
    public final e U = new y3(this);

    public static void M6(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        if (i16 == 0) {
            i16 = walletCollectQrCodeUI.f91018e;
        }
        a3 a3VarC7 = walletCollectQrCodeUI.c7(i16);
        if (walletCollectQrCodeUI.d7(i16).f222696j.getHeight() != 0) {
            a3VarC7.f222673y = r1.f222696j.getHeight();
        } else {
            a3VarC7.f222673y = V;
        }
    }

    public static boolean N6(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        if (i16 == 0) {
            i16 = walletCollectQrCodeUI.f91018e;
        } else {
            walletCollectQrCodeUI.getClass();
        }
        if (i16 == 1) {
            return f.ga().sa();
        }
        if (i16 != 2) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
            return false;
        }
        f.ga().getClass();
        String str = (String) j1.u().d().m(y2.USERINFO_F2F_RING_TONE_MCH_STRING, "");
        m2.j("MicroMsg.SubCoreCollect", "isF2fRingToneOpenMch : %s ", str);
        return !x8.K0(str) && str.equals("cash.caf");
    }

    public static void O6(WalletCollectQrCodeUI walletCollectQrCodeUI, String str) {
        r1 r1Var = new r1(walletCollectQrCodeUI.getContext());
        if (x8.K0(str)) {
            str = walletCollectQrCodeUI.getContext().getString(R.string.l0g);
        }
        r1Var.g(str);
        r1Var.l(new n5(walletCollectQrCodeUI));
        r1Var.n(walletCollectQrCodeUI.getContext().getString(R.string.ke6));
        r1Var.o();
    }

    public static void P6(WalletCollectQrCodeUI walletCollectQrCodeUI, String str, String str2, int i16, pl3 pl3Var, c60 c60Var, int i17, zh5 zh5Var, yh5 yh5Var) throws Resources.NotFoundException {
        Bitmap bitmapU6;
        int i18 = i17 == 0 ? walletCollectQrCodeUI.f91018e : i17;
        a3 a3VarC7 = walletCollectQrCodeUI.c7(i18);
        a3VarC7.getClass();
        a3VarC7.f222668t = i16;
        a3VarC7.P = pl3Var;
        a3VarC7.N = false;
        boolean zN7 = walletCollectQrCodeUI.n7(a3VarC7.f222659k, a3VarC7.f222661m, a3VarC7.f222663o, a3VarC7.f222662n);
        i84 i84VarK7 = walletCollectQrCodeUI.k7(a3VarC7.U, Long.valueOf(a3VarC7.T));
        String str3 = i84VarK7 != null ? i84VarK7.f401409f : "";
        if (!a3VarC7.S || i18 != 2) {
            str3 = a3VarC7.Q;
        }
        if (zN7) {
            a3VarC7.f222667s = str;
            bitmapU6 = walletCollectQrCodeUI.U6(i18, str, str3, a3VarC7.f222668t);
            g0.INSTANCE.c(11343, 1, Integer.valueOf((int) Math.round(a3VarC7.f222659k * 100.0d)));
        } else {
            a3VarC7.f222666r = str;
            bitmapU6 = walletCollectQrCodeUI.U6(i18, str, str3, a3VarC7.f222668t);
            g0.INSTANCE.c(11343, 0);
        }
        if (bitmapU6 == null || bitmapU6.isRecycled()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "\u3010mSaveQrcodeBitmap == null", null);
            co.a.makeText(walletCollectQrCodeUI.getContext(), walletCollectQrCodeUI.getString(R.string.b_v), 1).show();
            g0.INSTANCE.c(25983, 17, Integer.valueOf(i18));
            return;
        }
        if (!walletCollectQrCodeUI.f91036z) {
            walletCollectQrCodeUI.f91036z = true;
            walletCollectQrCodeUI.f91035y = ((ViewStub) walletCollectQrCodeUI.findViewById(R.id.c5m)).inflate();
        }
        View view = walletCollectQrCodeUI.f91035y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "saveQrcodeToLocal", "(Ljava/lang/String;Ljava/lang/String;ILcom/tencent/mm/protocal/protobuf/HalfPage;Lcom/tencent/mm/protocal/protobuf/CoverInfo;ILcom/tencent/mm/protocal/protobuf/SaveSuccJumpInfo;Lcom/tencent/mm/protocal/protobuf/SaveQrcodeSuccJumpInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "saveQrcodeToLocal", "(Ljava/lang/String;Ljava/lang/String;ILcom/tencent/mm/protocal/protobuf/HalfPage;Lcom/tencent/mm/protocal/protobuf/CoverInfo;ILcom/tencent/mm/protocal/protobuf/SaveSuccJumpInfo;Lcom/tencent/mm/protocal/protobuf/SaveQrcodeSuccJumpInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ImageView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5f)).setImageBitmap(bitmapU6);
        TextView textView = (TextView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5i);
        LinearLayout linearLayout = (LinearLayout) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5j);
        ImageView imageView = (ImageView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5k);
        RelativeLayout relativeLayout = (RelativeLayout) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5e);
        TextView textView2 = (TextView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5b);
        TextView textView3 = (TextView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5c);
        TextView textView4 = (TextView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5h);
        TextView textView5 = (TextView) walletCollectQrCodeUI.f91035y.findViewById(R.id.c5d);
        RelativeLayout relativeLayout2 = (RelativeLayout) walletCollectQrCodeUI.f91035y.findViewById(R.id.c4u);
        x xVar = (x) n0.c(x.class);
        SpannableStringBuilder spannableStringBuilderL7 = walletCollectQrCodeUI.l7(i18);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(a0.j(walletCollectQrCodeUI, spannableStringBuilderL7, textSize));
        com.tencent.mm.wallet_core.ui.r1.d(textView);
        textView.setTextSize(1, 17.0f);
        textView3.setTextSize(1, 13.0f);
        textView4.setTextSize(1, 13.0f);
        textView5.setTextSize(1, 24.0f);
        textView2.setTextSize(1, 24.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout2.getLayoutParams();
        layoutParams.width = is4.a.b(walletCollectQrCodeUI.getContext(), 176);
        layoutParams.height = is4.a.b(walletCollectQrCodeUI.getContext(), 176);
        if (a3VarC7.f222659k <= 0.0d || x8.K0(walletCollectQrCodeUI.i7(i18))) {
            layoutParams.topMargin = is4.a.b(walletCollectQrCodeUI.getContext(), 16);
        } else {
            layoutParams.topMargin = is4.a.b(walletCollectQrCodeUI.getContext(), 12);
        }
        relativeLayout2.setLayoutParams(layoutParams);
        walletCollectQrCodeUI.w7(i18, textView3);
        walletCollectQrCodeUI.x7(i18, textView4);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) relativeLayout2.getLayoutParams();
        layoutParams2.topMargin = is4.a.b(walletCollectQrCodeUI, 16);
        relativeLayout2.setLayoutParams(layoutParams2);
        if (a3VarC7.f222659k > 0.0d) {
            relativeLayout.setVisibility(0);
            textView5.setText(com.tencent.mm.wallet_core.ui.r1.o(a3VarC7.f222659k));
            textView2.setText(walletCollectQrCodeUI.e7(0));
            if (textView3.getVisibility() == 0 && textView.getLineCount() >= 2) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams3.bottomMargin = is4.a.b(walletCollectQrCodeUI, 24);
                imageView.setLayoutParams(layoutParams3);
            }
        } else {
            relativeLayout.setVisibility(8);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams4.bottomMargin = is4.a.b(walletCollectQrCodeUI, 32);
            imageView.setLayoutParams(layoutParams4);
        }
        ((g) ((b0) n0.c(b0.class))).ma(walletCollectQrCodeUI, new d4(walletCollectQrCodeUI, linearLayout, a3VarC7, c60Var, i18, yh5Var, zh5Var, i18), new e4(walletCollectQrCodeUI, i18));
    }

    public static void Q6(WalletCollectQrCodeUI walletCollectQrCodeUI, Context context, String str, int i16, c60 c60Var) {
        walletCollectQrCodeUI.getClass();
        Toast toastMakeText = co.a.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.rq, null);
        ((WeImageView) viewInflate.findViewById(R.id.oe2)).setImageResource(i16);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
        new q3().postDelayed(new l5(walletCollectQrCodeUI, toastMakeText, c60Var), 750L);
    }

    public static void R6(WalletCollectQrCodeUI walletCollectQrCodeUI, zh5 zh5Var, a3 a3Var) {
        walletCollectQrCodeUI.getClass();
        boolean z16 = zh5Var != null ? zh5Var.f416020d : false;
        m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "isNavigateToBusinessQRCodePage: " + z16, null);
        if (z16) {
            String strC = l6.c(a3Var);
            AppCompatActivity context = walletCollectQrCodeUI.getContext();
            if (zh5Var == null || context == null) {
                m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "navigateToBusinessQRCodePage: saveSuccJumpInfo or context is null", null);
                return;
            }
            ba4 ba4Var = zh5Var.f416021e;
            if ((ba4Var != null ? ba4Var.f395393h : null) == null) {
                m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "navigateToBusinessQRCodePage: waapp_path is null", null);
                return;
            }
            StringBuilder sb6 = new StringBuilder("navigateToBusinessAccountQRCodePage - username: ");
            ba4 ba4Var2 = zh5Var.f416021e;
            sb6.append(ba4Var2 != null ? ba4Var2.f395392g : null);
            sb6.append(", path: ");
            ba4 ba4Var3 = zh5Var.f416021e;
            sb6.append(ba4Var3 != null ? ba4Var3.f395393h : null);
            m2.j("MicroMsg.WalletCollectQrCodeUIHelp", sb6.toString(), null);
            w0 w0Var = new w0();
            ba4 ba4Var4 = zh5Var.f416021e;
            w0Var.f275950a = ba4Var4 != null ? ba4Var4.f395392g : null;
            w0Var.f275960f = ba4Var4 != null ? ba4Var4.f395393h : null;
            w0Var.f275967k = 1001;
            w0Var.f275965i = new e6(strC);
            b5 b5Var = (b5) n0.c(b5.class);
            if (b5Var != null) {
                ((oc) b5Var).Ia(context, w0Var);
                return;
            }
            return;
        }
        pl3 pl3Var = a3Var.P;
        v1 v1Var = new v1(walletCollectQrCodeUI);
        walletCollectQrCodeUI.L = v1Var;
        v1Var.f198618f.setFocusable(false);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(walletCollectQrCodeUI).inflate(R.layout.zg, (ViewGroup) null);
        walletCollectQrCodeUI.L.k(linearLayout);
        Button button = (Button) linearLayout.findViewById(R.id.b1e);
        Button button2 = (Button) linearLayout.findViewById(R.id.b0e);
        Button button3 = (Button) linearLayout.findViewById(R.id.b0f);
        w35 w35Var = pl3Var.f407441f;
        if (w35Var != null) {
            button2.setText(w35Var.f413131d);
            button3.setText(pl3Var.f407442g.f413131d);
            button2.setOnClickListener(new w4(walletCollectQrCodeUI, pl3Var));
            button3.setOnClickListener(new x4(walletCollectQrCodeUI, pl3Var));
        } else {
            button2.setVisibility(8);
            button3.setVisibility(8);
            button.setText(pl3Var.f407442g.f413131d);
            button.setVisibility(0);
            button.setOnClickListener(new y4(walletCollectQrCodeUI, pl3Var));
        }
        ((TextView) linearLayout.findViewById(R.id.nrq)).setText(pl3Var.f407439d.f402189e);
        if (pl3Var.f407443h == 0) {
            TextView textView = (TextView) linearLayout.findViewById(R.id.nrp);
            textView.setVisibility(0);
            textView.setText(pl3Var.f407440e);
        } else {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.nrr);
            linearLayout2.setGravity(3);
            Iterator it = pl3Var.f407444i.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                LinearLayout linearLayout3 = (LinearLayout) LayoutInflater.from(walletCollectQrCodeUI).inflate(R.layout.zf, (ViewGroup) null);
                ((TextView) linearLayout3.findViewById(R.id.c3g)).setText(str);
                linearLayout2.addView(linearLayout3);
            }
        }
        walletCollectQrCodeUI.L.q();
    }

    public static void S6(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        if (i16 == 2) {
            walletCollectQrCodeUI.f91018e = 2;
            walletCollectQrCodeUI.f91022i.f222695i.setVisibility(0);
            walletCollectQrCodeUI.f91022i.f222683c.post(new hp1.b5(walletCollectQrCodeUI));
            g0.INSTANCE.c(25983, 2, Integer.valueOf(i16));
        } else {
            walletCollectQrCodeUI.f91018e = 1;
            walletCollectQrCodeUI.f91021h.f222695i.setVisibility(0);
            walletCollectQrCodeUI.f91021h.f222683c.post(new m5(walletCollectQrCodeUI));
            g0.INSTANCE.c(25983, 1, Integer.valueOf(i16));
        }
        walletCollectQrCodeUI.Y6(i16, false);
    }

    public static void T6(WalletCollectQrCodeUI walletCollectQrCodeUI, b3 b3Var) {
        walletCollectQrCodeUI.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(270.0f, 90.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new s5(walletCollectQrCodeUI, b3Var));
        valueAnimatorOfFloat.start();
        b3Var.f222680a0.setVisibility(8);
        b3Var.f222683c.callOnClick();
    }

    public final void A7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        String string = a3VarC7.L ? getString(R.string.b_9) : getString(R.string.b_7);
        g85 g85Var = a3VarC7.f222650b0;
        if (g85Var != null && g85Var.f399717d) {
            string = getString(R.string.b_9);
        }
        String str = string;
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[setSetMoneyTv]\uff0cneedRefreshType\uff1a%s, receive_option_entrance:%s ", Integer.valueOf(i16), Boolean.valueOf(a3VarC7.L));
        com.tencent.mm.wallet_core.ui.r1.y0(b3VarD7.f222709w, str, 0, str.length(), new com.tencent.mm.wallet_core.ui.a0(6, new p3(this, i16, a3VarC7)), getContext());
    }

    public final boolean B7() {
        a3 a3Var = this.f91020g;
        return a3Var != null && a3Var.R == 5;
    }

    public final void C7(v35 v35Var) {
        o3 o3Var;
        if (v35Var == null) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "actionInfo is null", null);
            return;
        }
        m2.j("MicroMsg.WalletCollectQrCodeUI", "actionInfo.action_type\uff1a%s", Integer.valueOf(v35Var.f412213d));
        int i16 = v35Var.f412213d;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 == 2) {
                    D7(v35Var.f412215f, 0, false, null);
                    return;
                }
                if (i16 != 3) {
                    m2.j("MicroMsg.WalletCollectQrCodeUI", "unknow actionInfo.action_type", null);
                    return;
                }
                ul ulVar = v35Var.f412216g;
                if (ulVar == null) {
                    m2.j("MicroMsg.WalletCollectQrCodeUI", " bottomCell == null", null);
                    return;
                }
                this.G = new i1((Context) getContext(), 1, true);
                TextView textView = new TextView(getContext());
                textView.setGravity(17);
                textView.setHeight(is4.a.b(getContext(), 56));
                textView.setTextSize(12.0f);
                textView.setTextColor(getResources().getColor(R.color.FG_1));
                if (!x8.K0(ulVar.f411709d)) {
                    textView.setText(ulVar.f411709d);
                    this.G.r(textView, false);
                    this.G.Q1 = true;
                }
                i1 i1Var = this.G;
                i1Var.f198461i = new j5(this, ulVar);
                i1Var.f198469q = new k5(this, ulVar);
                i1Var.u();
                return;
            }
            pl3 pl3Var = v35Var.f412214e;
            if (pl3Var == null || ((o3Var = this.F) != null && o3Var.h())) {
                m2.j("MicroMsg.WalletCollectQrCodeUI", "mHalfBottomDialog != null || mHalfBottomDialog.isShowing() || halfPage == null ", null);
                return;
            }
            i1 i1Var2 = this.G;
            if (i1Var2 != null && i1Var2.i()) {
                m2.j("MicroMsg.WalletCollectQrCodeUI", "mBottomSheet != null && mBottomSheet.isShowing()", null);
                return;
            }
            a3 a3VarC7 = c7(0);
            w35 w35Var = pl3Var.f407441f;
            w35 w35Var2 = pl3Var.f407442g;
            a3VarC7.f222670v = 4;
            o3 o3Var2 = new o3(getContext(), 1, 3);
            this.F = o3Var2;
            o3Var2.m(w35Var.f413131d, w35Var2.f413131d);
            o3 o3Var3 = this.F;
            c5 c5Var = new c5(this, a3VarC7, w35Var);
            d5 d5Var = new d5(this, a3VarC7, w35Var2);
            o3Var3.D = c5Var;
            o3Var3.E = d5Var;
            if (pl3Var.f407439d.f402188d == 2) {
                View viewInflate = View.inflate(getContext(), R.layout.z_, null);
                ((ImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new e5(this));
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.c2l);
                textView2.setText(pl3Var.f407439d.f402189e);
                oj.o0(textView2.getPaint(), 0.8f);
                this.F.r(viewInflate);
            } else {
                View viewInflate2 = View.inflate(getContext(), R.layout.z9, null);
                TextView textView3 = (TextView) viewInflate2.findViewById(R.id.gwd);
                textView3.setText(pl3Var.f407439d.f402189e);
                oj.o0(textView3.getPaint(), 0.8f);
                this.F.r(viewInflate2);
            }
            View viewInflate3 = View.inflate(getContext(), R.layout.z8, null);
            ((TextView) viewInflate3.findViewById(R.id.gw8)).setText(pl3Var.f407440e);
            this.F.j(viewInflate3);
            this.F.A();
        }
    }

    public final void D7(c60 c60Var, int i16, boolean z16, z0 z0Var) {
        if (c60Var == null) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", " coverInfo == null", null);
            return;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        a3VarC7.Z = z16;
        b3VarD7.O.setVisibility(0);
        b3VarD7.O.setOnClickListener(new f5(this));
        b3VarD7.R.setText(c60Var.f396186d);
        b3VarD7.S.setVisibility(8);
        if (B7()) {
            g0.INSTANCE.c(25983, 20, Integer.valueOf(i16));
            ((LinearLayout.LayoutParams) b3VarD7.R.getLayoutParams()).setMargins(is4.a.b(getContext(), 60), is4.a.b(getContext(), 24), is4.a.b(getContext(), 60), 0);
            b3VarD7.S.setVisibility(0);
            b3VarD7.S.removeAllViews();
            for (int i17 = 0; i17 < this.f91020g.Y.f396190h.size(); i17++) {
                String str = (String) this.f91020g.Y.f396190h.get(i17);
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dpq, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.rg4)).setText(str);
                b3VarD7.S.addView(viewInflate);
                if (i17 != 0) {
                    ((LinearLayout.LayoutParams) viewInflate.getLayoutParams()).setMargins(0, is4.a.b(getContext(), 8), 0, 0);
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = b3VarD7.O.getLayoutParams();
        if (z16) {
            b3VarD7.f222697k.postDelayed(new g5(this, b3VarD7, layoutParams, a3VarC7), 20L);
        } else {
            b3VarD7.f222697k.getHeight();
            b3VarD7.C.getHeight();
            is4.a.b(getContext(), 1);
            layoutParams.height = (b3VarD7.f222697k.getHeight() - b3VarD7.C.getHeight()) - is4.a.b(getContext(), 1);
            b3VarD7.O.setLayoutParams(layoutParams);
            b3VarD7.O.setBackgroundResource(R.drawable.c0t);
            b3VarD7.P.setBackgroundResource(R.drawable.c0u);
        }
        b3VarD7.T.setText(c60Var.f396187e.f413131d);
        b3VarD7.T.setOnClickListener(new h5(this, i16, c60Var, z0Var));
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b3VarD7.Q.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) b3VarD7.T.getLayoutParams();
        if (c60Var.f396189g == 0) {
            layoutParams2.topMargin = is4.a.b(getContext(), 36);
            layoutParams3.topMargin = is4.a.b(getContext(), 36);
            b3VarD7.U.setVisibility(0);
            b3VarD7.U.setText(c60Var.f396188f.f413131d);
            b3VarD7.U.setOnClickListener(new i5(this, c60Var, z0Var));
        } else {
            if (b3VarD7.f222681b.getVisibility() == 0) {
                layoutParams2.topMargin = is4.a.b(getContext(), 48);
            } else {
                layoutParams2.topMargin = is4.a.b(getContext(), 80);
            }
            if (B7()) {
                layoutParams3.topMargin = is4.a.b(getContext(), 48);
                layoutParams3.bottomMargin = is4.a.b(getContext(), 64);
            } else {
                layoutParams3.topMargin = is4.a.b(getContext(), 64);
            }
            b3VarD7.U.setVisibility(8);
        }
        b3VarD7.Q.setLayoutParams(layoutParams2);
        b3VarD7.T.setLayoutParams(layoutParams3);
    }

    public void E7(a3 a3Var, int i16) throws ClassNotFoundException {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "startQrcodeCollectionSettingPage", null);
        if (!a3Var.L) {
            Intent intent = new Intent();
            intent.setClass(getContext(), WalletCollectQrCodeSettingUI.class);
            intent.putExtra("key_currency_unit", a3Var.f222665q);
            intent.putExtra("key_type", i16);
            if (a3Var.S && i16 == 2) {
                intent.putExtra("ftf_fixed_current_shop_id", a3Var.T);
            }
            startActivityForResult(intent, 4096);
            return;
        }
        f85 f85Var = a3Var.M;
        m2.j("MicroMsg.WalletCollectQrCodeUI", "qrcode setting page-title data\uff0ctitle\uff1a%s  subTitle\uff1a%s fillTitle\uff1a%s  fillHint\uff1a%s", f85Var.f398877d, f85Var.f398878e, f85Var.f398879f, f85Var.f398880g);
        m2.j("MicroMsg.WalletCollectQrCodeUI", "qrcode setting page-money data\uff0cfee\uff1a%s desc\uff1a%s desc_required\uff1a%s desc_placeholder\uff1a%s", Double.valueOf(a3Var.f222659k), a3Var.f222661m, Boolean.valueOf(a3Var.f222663o), a3Var.f222662n);
        Intent intent2 = new Intent();
        intent2.putExtra("key_type", i16);
        intent2.putExtra("key_payer_desc_switch_title", a3Var.M.f398877d);
        intent2.putExtra("key_payer_desc_switch_sub_title", a3Var.M.f398878e);
        intent2.putExtra("key_payer_desc_fill_title", a3Var.M.f398879f);
        intent2.putExtra("key_payer_desc_fill_hint", a3Var.M.f398880g);
        intent2.putExtra("key_currency_unit", a3Var.f222665q);
        intent2.putExtra("ftf_fixed_fee", com.tencent.mm.wallet_core.ui.r1.k0(a3Var.f222659k + "", "100"));
        intent2.putExtra("ftf_fixed_desc", a3Var.f222661m);
        intent2.putExtra("ftf_fixed_desc_required", a3Var.f222663o);
        intent2.putExtra("ftf_fixed_desc_placeholder", a3Var.f222662n);
        if (a3Var.S && i16 == 2) {
            intent2.putExtra("ftf_fixed_current_shop_id", a3Var.T);
        }
        ((p) n0.c(p.class)).startQrcodeCollectionSettingUseCase(intent2, new hp1.q3(this, i16));
    }

    public final void F7(int i16) {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[startShortTermQrCodeErrorTimer]\uff0cneedRefreshType\uff1a%s", Integer.valueOf(i16));
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        if (i16 == 2 && !m7()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "do not has mch code,return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = a3VarC7.B;
        if (e4Var == null) {
            a3VarC7.B = new com.tencent.mm.sdk.platformtools.e4(new p5(this, a3VarC7, b3VarD7), false);
        } else {
            e4Var.d();
        }
        a3VarC7.B.c(3000L, 3000L);
    }

    public final void G7(int i16) {
        a3 a3VarC7 = c7(i16);
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[startShortTermQrCodeTimer]\uff0cneedRefreshType\uff1a%s dataModel.refresh_url_interval:%s", Integer.valueOf(i16), Integer.valueOf(a3VarC7.f222674z));
        if (i16 == 2 && !m7()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "do not has mch code\uff0creturn", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = a3VarC7.A;
        if (e4Var == null) {
            a3VarC7.A = new com.tencent.mm.sdk.platformtools.e4(new o5(this, i16), false);
        } else {
            e4Var.d();
        }
        if (a3VarC7.f222674z < 60) {
            a3VarC7.f222674z = 60;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = a3VarC7.A;
        long j16 = a3VarC7.f222674z * 1000;
        e4Var2.c(j16, j16);
    }

    public final void L6(w35 w35Var, z0 z0Var) {
        if (w35Var == null) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", " buttonInfo == null", null);
            return;
        }
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[ClickButtonAction]\uff0cbuttonInfoType:%s\uff0cmCollectType\uff1a%s", Integer.valueOf(w35Var.f413132e), Integer.valueOf(this.f91018e));
        b3 b3VarD7 = d7(0);
        switch (w35Var.f413132e) {
            case 1:
                if (b3VarD7.O.isShown()) {
                    b3VarD7.O.setVisibility(8);
                }
                o3 o3Var = this.F;
                if (o3Var != null) {
                    o3Var.z();
                    break;
                }
                break;
            case 2:
                if (this.S == 1) {
                    g0.INSTANCE.c(25983, 12, Integer.valueOf(this.f91018e));
                }
                if (this.S == 2) {
                    g0.INSTANCE.c(25983, 15, Integer.valueOf(this.f91018e));
                }
                a7(0, null);
                break;
            case 3:
                if (this.S == 2) {
                    g0.INSTANCE.c(25983, 14, Integer.valueOf(this.f91018e));
                }
                com.tencent.mm.wallet_core.ui.r1.Y(getContext(), w35Var.f413133f, true);
                break;
            case 4:
                wb4 wb4Var = w35Var.f413134g;
                com.tencent.mm.wallet_core.ui.r1.e0(wb4Var.f413272d, wb4Var.f413273e, 0, 1072, z0Var);
                break;
            case 5:
                D7(w35Var.f413135h, 0, false, null);
                break;
            case 6:
                a7(0, w35Var.f413135h);
                break;
            case 7:
                V6();
                break;
            case 8:
                a7(0, null);
                break;
            case 9:
                finish();
                break;
            default:
                m2.j("MicroMsg.WalletCollectQrCodeUI", "unknow buttonInfo.type", null);
                break;
        }
        int i16 = this.S;
        if (i16 == 1 || i16 == 2) {
            g0.INSTANCE.c(20032, "wxface2face", "ClickHalfDialogButton", "", "", "", "", 4, 0, Integer.valueOf(w35Var.f413132e), h7(), Integer.valueOf(j7(0)), i7(0));
        } else if (i16 != 3) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "unknow clickButtonSource", null);
        } else {
            g0.INSTANCE.c(20032, "wxface2face", "ClickCoverPageButton", "", "", "", "", 5, 0, Integer.valueOf(w35Var.f413132e), h7(), Integer.valueOf(j7(0)), i7(0));
        }
    }

    public final Bitmap U6(int i16, String str, String str2, int i17) {
        int iD = j.d(this, 206.0f);
        e eVar = this.U;
        return i16 == 2 ? ep1.y2.a(this, str, w1.s(), str2, true, iD, eVar, true, i17, 0.0f, false, 0.0d) : ep1.y2.a(this, str, w1.s(), "", true, iD, eVar, false, i17, 0.0f, true, 0.0d);
    }

    public final void V6() {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "doApplyQrCode\uff0cmCollectType\uff1a%s", Integer.valueOf(this.f91018e));
        if (this.f91018e == 2) {
            return;
        }
        if (!c7(1).N) {
            a7(1, null);
            return;
        }
        ma5.g gVarJ = new h(g7(1)).j();
        gVarJ.m(this);
        gVarJ.s(new o4(this));
    }

    public final void W6(int i16) throws Throwable {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[doGetQrCodeConfig]", null);
        if (i16 == 0) {
            a3 a3Var = this.f91019f;
            m2.j("MicroMsg.WalletCollectQrCodeLogic", "[getPersonalConfig]", null);
            rt rtVar = new rt();
            String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(y2.USERINFO_WX_PAY_COLLECT_QRCODE_CONFIG_STRING_SYNC, null);
            if (x8.K0(str)) {
                m2.j("MicroMsg.WalletCollectQrCodeLogic", "getConfig failed", null);
            } else {
                try {
                    rtVar.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                    m2.j("MicroMsg.WalletCollectQrCodeLogic", "getConfig success", null);
                } catch (Exception e16) {
                    m2.e("MicroMsg.WalletCollectQrCodeLogic", "parse fail, " + e16.getLocalizedMessage(), null);
                }
            }
            c3.a(a3Var, rtVar, null);
            if (!x8.K0(this.f91019f.f222647a)) {
                r7(-1);
            }
        }
        ep1.y2.f(this.f91021h, this.f91019f, getContext());
        ma5.g gVarJ = new k().j();
        gVarJ.m(this);
        gVarJ.s(new m3(this));
    }

    public final void X6(int i16) throws Throwable {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[doGetQrCodeMchConfig] scene:%s", Integer.valueOf(i16));
        if (i16 == 0) {
            p7(-1);
        }
        if (i16 != 0 && i16 != 2) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
            return;
        }
        ep1.y2.f(this.f91022i, this.f91020g, getContext());
        ma5.g gVarJ = new l(0).j();
        gVarJ.m(this);
        gVarJ.s(new n3(this));
    }

    public void Y6(int i16, boolean z16) {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[doGetShortTermQrcode]\uff0cneedRefreshType\uff1a%s", Integer.valueOf(i16));
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        long j16 = n7(a3VarC7.f222659k, a3VarC7.f222661m, a3VarC7.f222663o, a3VarC7.f222662n) ? a3VarC7.E : a3VarC7.D;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z16 && jCurrentTimeMillis - j16 < ((a3VarC7.f222674z * 1000) - 3000) - 500) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "do not refresh\uff1ahardRefresh or overtime", null);
            return;
        }
        if (!ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "do not refresh\uff1ais not in Foreground", null);
            return;
        }
        if (i16 == 1) {
            if (b3VarD7.V.getVisibility() == 0) {
                ep1.y2.f(b3VarD7, a3VarC7, getContext());
            }
            a3VarC7.C = false;
            F7(i16);
            ma5.g gVarJ = new i(j7(i16), e7(i16), i7(i16), a3VarC7.f222663o, f7(i16), 0).j();
            gVarJ.m(this);
            gVarJ.s(new q5(this, a3VarC7, i16, b3VarD7));
            return;
        }
        if (i16 != 2) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
            return;
        }
        if (!m7()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "[doGetShortTermQrCode] do not has mch code,retrun ", null);
            return;
        }
        if (b3VarD7.V.getVisibility() == 0) {
            ep1.y2.f(b3VarD7, a3VarC7, getContext());
        }
        a3VarC7.C = false;
        F7(i16);
        ma5.g gVarJ2 = new ep1.j(j7(i16), e7(i16), i7(i16), a3VarC7.f222663o, f7(i16), 0, a3VarC7.S ? a3VarC7.T : 0L).j();
        gVarJ2.m(this);
        gVarJ2.s(new r5(this, a3VarC7, i16, b3VarD7));
    }

    public void Z6() {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[doGetVoiceSwitchMch]", null);
        if (x8.K0(this.f91020g.f222647a)) {
            m2.e("MicroMsg.WalletCollectQrCodeUI", "qrcode_url is null.", null);
            return;
        }
        a3 a3Var = this.f91020g;
        ma5.g gVarJ = new q(1, a3Var.S ? a3Var.T : 0L).j();
        gVarJ.m(this);
        gVarJ.s(new v3(this));
    }

    public final void a7(int i16, c60 c60Var) {
        int i17 = i16 == 0 ? this.f91018e : i16;
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[doSaveQrCode] mCollectType\uff1a%s", Integer.valueOf(i17));
        a3 a3VarC7 = c7(i17);
        wq4.r1 r1VarB = rf4.g0.b();
        if (r1VarB == null) {
            r1VarB = new wq4.r1();
        }
        if (i17 == 1) {
            ma5.g gVarJ = new m(a3VarC7.f222659k, a3VarC7.f222660l, a3VarC7.O, r1VarB.f408632i, r1VarB.f408633m, String.valueOf(r1VarB.f408631h), g7(0), i7(i17), a3VarC7.f222663o, f7(i17)).j();
            gVarJ.m(this);
            gVarJ.s(new hp1.z3(this, c60Var, i17));
        } else {
            if (i17 != 2) {
                m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
                return;
            }
            ma5.g gVarJ2 = new n(a3VarC7.f222659k, a3VarC7.f222660l, a3VarC7.O, r1VarB.f408632i, r1VarB.f408633m, String.valueOf(r1VarB.f408631h), g7(0), i7(i17), a3VarC7.f222663o, f7(i17)).j();
            gVarJ2.m(this);
            gVarJ2.s(new a4(this, c60Var, i17));
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f91018e == 2) {
            return;
        }
        a3 a3VarC7 = c7(1);
        if (editable == null || editable.toString().equals("")) {
            this.f91017J.b(false);
            return;
        }
        this.f91017J.b(true);
        if (editable.length() <= 16) {
            a3VarC7.O = editable.toString();
            return;
        }
        PasterEditText pasterEditText = (PasterEditText) this.K.findViewById(R.id.c3k);
        pasterEditText.setText(editable.toString().substring(0, 16));
        String strSubstring = editable.toString().substring(0, 16);
        a3VarC7.O = strSubstring;
        pasterEditText.setSelection(strSubstring.length());
    }

    public final void b7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        int iJ7 = j7(i16);
        String strI7 = i7(i16);
        int i17 = a3VarC7.f222670v;
        a3 a3VarC72 = c7(i16 == 0 ? this.f91018e : i16);
        String str = "";
        if (n7(a3VarC72.f222659k, a3VarC72.f222661m, a3VarC72.f222663o, a3VarC72.f222662n)) {
            if (i17 == 1) {
                if (!x8.K0(a3VarC72.f222657i)) {
                    str = a3VarC72.f222657i;
                }
            } else if (!x8.K0(a3VarC72.f222667s)) {
                str = a3VarC72.f222667s;
            }
        } else if (i17 == 1) {
            if (!x8.K0(a3VarC72.f222647a)) {
                str = a3VarC72.f222647a;
            }
        } else if (!x8.K0(a3VarC72.f222666r)) {
            str = a3VarC72.f222666r;
        }
        String str2 = str;
        com.tencent.mm.protobuf.g gVarG7 = g7(i16);
        boolean z16 = a3VarC7.f222663o;
        String strF7 = f7(i16);
        if (i16 == 1) {
            ma5.g gVarJ = new o(a3VarC7.f222670v, iJ7, strI7, str2, gVarG7, z16, strF7).j();
            gVarJ.m(this);
            gVarJ.s(new z4(this));
        } else {
            if (i16 != 2) {
                m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
                return;
            }
            ma5.g gVarJ2 = new ep1.p(a3VarC7.f222670v, iJ7, strI7, str2, gVarG7, z16, strF7).j();
            gVarJ2.m(this);
            gVarJ2.s(new a5(this));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    public final a3 c7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        return i16 == 2 ? this.f91020g : this.f91019f;
    }

    public final b3 d7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        return i16 == 2 ? this.f91022i : this.f91021h;
    }

    public String e7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        c7(i16).f222660l = "CNY";
        return com.tencent.mm.wallet_core.ui.r1.y("CNY");
    }

    public final String f7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        return !x8.K0(a3VarC7.f222662n) ? a3VarC7.f222662n : "";
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    public final com.tencent.mm.protobuf.g g7(int i16) {
        com.tencent.mm.protobuf.g gVar;
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        return (n7(a3VarC7.f222659k, a3VarC7.f222661m, a3VarC7.f222663o, a3VarC7.f222662n) && (gVar = a3VarC7.f222658j) != null && i16 == 2) ? gVar : a3VarC7.f222649b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.zm;
    }

    public final String h7() {
        a3 a3VarC7 = c7(0);
        return n7(a3VarC7.f222659k, a3VarC7.f222661m, a3VarC7.f222663o, a3VarC7.f222662n) ? x8.K0(a3VarC7.f222657i) ? "" : a3VarC7.f222657i : x8.K0(a3VarC7.f222647a) ? "" : a3VarC7.f222647a;
    }

    public final String i7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        return !x8.K0(a3VarC7.f222661m) ? a3VarC7.f222661m : "";
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Ia("wxalite190b0cf18204487696c6d9890f89c090@pay", new u5(this, this));
        setMMTitle(R.string.hdw);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.c58);
        this.f91023m = viewGroup;
        viewGroup.setBackgroundColor(getResources().getColor(R.color.am));
        ((ScrollView) findViewById(R.id.c5_)).setBackgroundColor(getResources().getColor(R.color.am));
        this.f91024n = (LinearLayout) findViewById(R.id.c4p);
        this.f91025o = (TextView) findViewById(R.id.c4o);
        this.f91026p = (LinearLayout) findViewById(R.id.c23);
        this.f91027q = (RelativeLayout) findViewById(R.id.c25);
        this.f91029s = (TextView) findViewById(R.id.c26);
        this.f91028r = (CdnImageView) findViewById(R.id.c24);
        j1.i();
        this.f91018e = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_COLLECT_TYPE_INT_SYNC, 1)).intValue();
        b3 b3Var = new b3();
        this.f91021h = b3Var;
        b3Var.a(findViewById(R.id.c4m), getContext(), 1);
        this.f91021h.N = new x2(1, getContext(), this.f91019f, this.f91021h, this);
        this.f91021h.f222683c.setOnClickListener(new v5(this));
        this.f91021h.f222682b0.setOnClickListener(new w5(this));
        b3 b3Var2 = new b3();
        this.f91022i = b3Var2;
        b3Var2.a(findViewById(R.id.c4l), getContext(), 2);
        this.f91022i.N = new x2(2, getContext(), this.f91020g, this.f91022i, this);
        this.f91031u = (RelativeLayout) findViewById(R.id.c4g);
        this.f91032v = findViewById(R.id.c4e);
        this.f91033w = (TextView) findViewById(R.id.c4i);
        this.f91034x = (TextView) findViewById(R.id.c4f);
        z3 z3Var = new z3(this);
        this.M = z3Var;
        z3Var.f197543b = new x5(this);
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((q2) z.f207384a.a(activity).a(q2.class)).getClass();
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "8";
        walletGetBulletinEvent.f181874d = new y5(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    public final int j7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        if (a3VarC7.f222659k <= 0.0d || x8.J0(b3VarD7.f222703q.a())) {
            return 0;
        }
        return com.tencent.mm.wallet_core.ui.r1.k0(a3VarC7.f222659k + "", "100");
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x008e  */
    @Override // ep1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k5(ep1.g2 r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI.k5(ep1.g2):void");
    }

    public final i84 k7(LinkedList linkedList, Long l16) {
        if (linkedList == null) {
            return null;
        }
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            if (l16.longValue() == ((i84) linkedList.get(i16)).f401407d) {
                return (i84) linkedList.get(i16);
            }
        }
        return null;
    }

    public final SpannableStringBuilder l7(int i16) throws Resources.NotFoundException {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        if (x8.K0(a3VarC7.f222651c)) {
            String strQ = ((pb0.a3) n0.c(pb0.a3.class)).Ma().q();
            a3VarC7.f222651c = strQ;
            a3VarC7.f222651c = com.tencent.mm.wallet_core.ui.r1.A(strQ);
        }
        if (i16 != 2) {
            String strZ = com.tencent.mm.wallet_core.ui.r1.z(w1.s());
            if (!x8.K0(a3VarC7.f222651c)) {
                strZ = strZ + getString(R.string.b_m, a3VarC7.f222651c);
            }
            return new SpannableStringBuilder(strZ);
        }
        Drawable drawable = getResources().getDrawable(R.drawable.c6v);
        drawable.setBounds(0, 0, lk.a(getContext(), 44), lk.a(getContext(), 20));
        y45.n nVar = new y45.n(drawable, 1);
        i84 i84VarK7 = k7(a3VarC7.U, Long.valueOf(a3VarC7.T));
        String str = i84VarK7 != null ? i84VarK7.f401408e : "";
        if (!a3VarC7.S || i16 != 2) {
            str = a3VarC7.f222651c;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + "  ");
        spannableStringBuilder.setSpan(nVar, str.length() + 1, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public final boolean m7() {
        int i16;
        return (this.f91022i.f222679a.getVisibility() != 0 || (i16 = this.f91020g.R) == 4 || i16 == 5) ? false : true;
    }

    public final boolean n7(double d16, String str, boolean z16, String str2) {
        boolean z17 = d16 > 0.0d;
        boolean z18 = !x8.K0(str);
        boolean z19 = z16 || !x8.K0(str2);
        m2.j("MicroMsg.WalletCollectQrCodeUI", "isFixedMode\uff1afee\uff1a%s desc:%s desc_required:%s desc_placeholder:%s", Double.valueOf(d16), str, Boolean.valueOf(z16), str2);
        return z17 || z18 || z19;
    }

    public final void o7(wl wlVar) throws Throwable {
        if (wlVar == null || !wlVar.f413518d) {
            this.f91026p.setVisibility(8);
            m2.j("MicroMsg.WalletCollectQrCodeUI", "bottomEntrance == null || !bottomEntrance.need_show", null);
            return;
        }
        this.f91026p.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f91026p.getLayoutParams();
        if (this.f91022i.f222679a.getVisibility() == 0) {
            layoutParams.addRule(3, R.id.c4l);
        } else if (this.f91031u.getVisibility() == 0) {
            layoutParams.addRule(3, R.id.c4g);
        } else {
            layoutParams.addRule(3, R.id.c4m);
        }
        this.f91026p.setLayoutParams(layoutParams);
        g0.INSTANCE.c(25982, 7);
        int iB = is4.a.b(getContext(), 16);
        this.f91028r.b(wlVar.f413520f, iB, iB, R.raw.icon_outlined_collect_security);
        ba4 ba4Var = wlVar.f413519e;
        this.f91029s.setText(ba4Var.f395390e);
        this.f91027q.setOnClickListener(new g4(this, ba4Var));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[onActivityResult]\uff0cmCollectType\uff1a%s", Integer.valueOf(this.f91018e));
        int intExtra = this.f91018e;
        if (intent != null) {
            intExtra = intent.getIntExtra("key_type", intExtra);
            if (intExtra == 0) {
                intExtra = this.f91018e;
            }
            intent.putExtra("key_type", intExtra);
        }
        a3 a3VarC7 = c7(intExtra);
        if (i16 != 4096) {
            if (i16 != 4097) {
                return;
            }
            w1.k();
            a3VarC7.getClass();
            return;
        }
        if (i17 != -1 || intent == null) {
            v7(a3VarC7);
            this.T = 2;
        } else {
            y7(intent);
        }
        t7(intExtra);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setMMTitle(R.string.hdw);
        setIsDarkActionbarBg(true);
        setNavigationbarColor(getResources().getColor(R.color.am));
        getContentView().setBackgroundColor(getResources().getColor(R.color.am));
        setActionbarColor(getResources().getColor(R.color.am));
        setActionbarElementColor(getResources().getColor(R.color.an));
        hideActionbarLine();
        overridePendingTransition(R.anim.ea, R.anim.e6);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness < 0.85f) {
            attributes.screenBrightness = 0.85f;
            getWindow().setAttributes(attributes);
        }
        setBackBtn(new m4(this));
        initView();
        int iB = is4.a.b(this, 49);
        int iB2 = is4.a.b(this, 238);
        V = iB + iB2 + is4.a.b(this, 77) + is4.a.b(this, 60);
        this.f91019f = new a3();
        this.f91020g = new a3();
        W6(0);
        X6(0);
        this.E = w1.k();
        this.D = (Vibrator) getSystemService("vibrator");
        this.C = x8.i1();
        LinkedList linkedList = (LinkedList) f.ga().ma().f222869d;
        if (!linkedList.contains(this)) {
            linkedList.add(this);
        }
        g0.INSTANCE.c(14021, 2, Integer.valueOf(getIntent().getIntExtra("key_from_scene", 1)));
        n1.d(16, 0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[onDestroy]\uff0cmCollectType\uff1a%s", Integer.valueOf(this.f91018e));
        j1.i();
        j1.u().d().x(y2.USERINFO_WALLET_COLLECT_TYPE_INT_SYNC, Integer.valueOf(this.f91018e));
        Bitmap bitmap = c7(2).f222669u;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        a3 a3VarC7 = c7(2);
        com.tencent.mm.sdk.platformtools.e4 e4Var = a3VarC7.A;
        if (e4Var != null) {
            e4Var.d();
            a3VarC7.A = null;
        }
        Bitmap bitmap2 = c7(1).f222669u;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        a3 a3VarC72 = c7(1);
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = a3VarC72.A;
        if (e4Var2 != null) {
            e4Var2.d();
            a3VarC72.A = null;
        }
        this.D.cancel();
        ((LinkedList) f.ga().ma().f222869d).remove(this);
        s20.f fVar = (s20.f) n0.c(s20.f.class);
        e eVar = this.U;
        ((r20.e) fVar).getClass();
        yy0.w0.e(eVar);
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().r(this.A);
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().r(this.B);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((c0) ((b2) n0.c(b2.class))).fa(this, this);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes != null) {
            attributes.screenBrightness = -1.0f;
            getWindow().setAttributes(attributes);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        ((c0) ((b2) n0.c(b2.class))).aa(this, this);
        this.M.e();
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[checkShortTermQrCodeTiming]\uff0cpageScene\uff1a%s", Integer.valueOf(this.T));
        if (this.T != 2) {
            this.T = 2;
        } else {
            Y6(1, false);
            Y6(2, false);
        }
        if (this.f91030t) {
            X6(0);
            this.f91030t = false;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes == null || attributes.screenBrightness >= 0.85f) {
            return;
        }
        attributes.screenBrightness = 0.85f;
        getWindow().setAttributes(attributes);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.M.e();
        }
    }

    public final void p7(int i16) throws Throwable {
        ep1.y2.c(this.f91020g);
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[checkMchEntranceView] entrance_type:%s", Integer.valueOf(this.f91020g.R));
        if (this.A != null) {
            ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
            jc3.i.ga().r(this.A);
            this.A = null;
        }
        this.A = new d6(this, this.f91020g.R);
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.A);
        int i17 = this.f91020g.R;
        if (i17 == 2) {
            this.f91018e = 1;
            this.f91031u.setVisibility(0);
            View view = this.f91022i.f222679a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s7(8);
            if (!x8.K0(this.f91020g.W.f409705e)) {
                this.f91033w.setText(this.f91020g.W.f409705e);
            }
            if (x8.K0(this.f91020g.W.f409706f)) {
                this.f91034x.setVisibility(8);
            } else {
                this.f91034x.setText(this.f91020g.W.f409706f);
                this.f91034x.setVisibility(0);
            }
            wb4 wb4Var = this.f91020g.W.f409704d;
            if (wb4Var != null) {
                m2.j("MicroMsg.WalletCollectQrCodeUI", "username:%s\uff0cpage_path\uff1a%s", wb4Var.f413272d, wb4Var.f413273e);
                this.B = new a6(this);
                ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
                jc3.i.ga().k(this.B);
                if (i16 != -1) {
                    if (this.B.f222935e.getVisibility() == 0) {
                        g0.INSTANCE.c(25982, 2);
                        return;
                    } else {
                        g0.INSTANCE.c(25982, 3);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i17 != 3) {
            if (i17 != 4 && i17 != 5) {
                if (i16 != -1) {
                    g0.INSTANCE.c(25982, 1);
                }
                this.f91018e = 1;
                this.f91031u.setVisibility(8);
                View view2 = this.f91022i.f222679a;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                s7(8);
                return;
            }
            this.f91031u.setVisibility(8);
            View view3 = this.f91022i.f222679a;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            D7(B7() ? this.f91020g.Y : this.f91020g.X, 2, true, new t5(this, 2, 2));
            s7(0);
            if (this.f91018e == 1) {
                this.f91022i.f222683c.setBackgroundResource(R.drawable.p6);
                this.f91022i.f222681b.setBackgroundResource(R.drawable.p4);
                this.f91022i.f222687e.setRotation(90.0f);
                ViewGroup.LayoutParams layoutParams = this.f91022i.f222695i.getLayoutParams();
                layoutParams.height = 0;
                this.f91022i.f222695i.setLayoutParams(layoutParams);
                this.f91020g.f222673y = V;
                if (i16 != -1) {
                    if (this.A.f222934d.getVisibility() == 0) {
                        g0.INSTANCE.c(25982, 4);
                    } else {
                        g0.INSTANCE.c(25982, 5);
                    }
                }
            } else if (i16 != -1) {
                g0.INSTANCE.c(25982, 6);
            }
            if (i16 != -1) {
                ep1.y2.d(this.f91022i);
                return;
            }
            return;
        }
        this.f91031u.setVisibility(8);
        this.f91022i.O.setVisibility(8);
        if (x8.K0(this.f91020g.f222647a)) {
            View view4 = this.f91022i.f222679a;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s7(8);
            return;
        }
        View view5 = this.f91022i.f222679a;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal5 = c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI", "refreshMchViewModel", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        u7(2);
        s7(0);
        if (this.f91018e == 1) {
            this.f91022i.f222683c.setBackgroundResource(R.drawable.p6);
            this.f91022i.f222681b.setBackgroundResource(R.drawable.p4);
            this.f91022i.f222687e.setRotation(90.0f);
            ViewGroup.LayoutParams layoutParams2 = this.f91022i.f222695i.getLayoutParams();
            layoutParams2.height = 0;
            this.f91022i.f222695i.setLayoutParams(layoutParams2);
            this.f91020g.f222673y = V;
            if (i16 != -1) {
                if (this.A.f222934d.getVisibility() == 0) {
                    g0.INSTANCE.c(25982, 4);
                } else {
                    g0.INSTANCE.c(25982, 5);
                }
            }
        } else if (i16 != -1) {
            g0.INSTANCE.c(25982, 6);
        }
        if (i16 != -1) {
            G7(2);
            this.f91020g.D = System.currentTimeMillis();
            ep1.y2.d(this.f91022i);
            Z6();
        }
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((n2) z.f207384a.a(activity).a(n2.class)).B3(this.f91020g, this.f91022i);
    }

    public void q7(int i16) {
        List list;
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        if (((LinkedList) a3VarC7.f222671w).size() <= 0) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "dataModel.payer_msg_List.size() <=  0", null);
            b3VarD7.H.setVisibility(8);
            return;
        }
        b3VarD7.C.setBackgroundResource(R.drawable.pj);
        b3VarD7.H.setVisibility(0);
        int i17 = 0;
        double d16 = 0.0d;
        while (true) {
            list = a3VarC7.f222671w;
            if (i17 >= ((LinkedList) list).size()) {
                break;
            }
            ep1.b0 b0Var = (ep1.b0) ((LinkedList) list).get(i17);
            if (b0Var.f222759m == 1 && b0Var.f222675s) {
                d16 += b0Var.f222755f;
            }
            i17++;
        }
        if (d16 > 0.0d) {
            b3VarD7.I.setVisibility(0);
            b3VarD7.L.setText(com.tencent.mm.wallet_core.ui.r1.n(d16, ((ep1.b0) ((LinkedList) list).get(0)).f222756g));
        } else {
            b3VarD7.I.setVisibility(8);
        }
        a3VarC7.f222672x.notifyDataSetChanged();
        b3VarD7.M.setVisibility(0);
    }

    public final void r7(int i16) throws Throwable {
        int i17;
        u7(1);
        a3 a3Var = new a3();
        ep1.y2.c(a3Var);
        if (this.f91018e == 2 && (!x8.K0(a3Var.f222647a) || (i17 = a3Var.R) == 4 || i17 == 5)) {
            this.f91021h.f222683c.setBackgroundResource(R.drawable.p6);
            this.f91021h.f222681b.setBackgroundResource(R.drawable.p4);
            this.f91021h.f222687e.setRotation(90.0f);
            ViewGroup.LayoutParams layoutParams = this.f91021h.f222695i.getLayoutParams();
            layoutParams.height = 0;
            this.f91021h.f222695i.setLayoutParams(layoutParams);
            this.f91019f.f222673y = V;
        }
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((n2) z.f207384a.a(activity).a(n2.class)).B3(this.f91019f, this.f91021h);
    }

    public final void s7(int i16) {
        this.f91021h.f222681b.setVisibility(i16);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f91021h.f222698l.getLayoutParams();
        layoutParams.topMargin = is4.a.b(this, i16 == 0 ? 32 : 64);
        this.f91021h.f222698l.setLayoutParams(layoutParams);
        if (i16 != 8) {
            this.f91021h.f222695i.setBackgroundResource(R.drawable.pd);
            this.f91021h.f222696j.setBackgroundResource(R.drawable.pd);
            this.f91021h.f222697k.setBackgroundResource(R.drawable.pd);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.f91021h.f222695i.getLayoutParams();
            layoutParams2.height = -2;
            this.f91021h.f222695i.setLayoutParams(layoutParams2);
            this.f91021h.f222695i.setBackgroundResource(R.drawable.p4);
            this.f91021h.f222696j.setBackgroundResource(R.drawable.p4);
            this.f91021h.f222697k.setBackgroundResource(R.drawable.p4);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.addAll(super.importUIComponents());
        hashSet.add(q2.class);
        hashSet.add(n2.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        r1 r1Var;
        o3 o3Var;
        v1 v1Var;
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        m2.j("MicroMsg.WalletCollectQrCodeUI", "[onScreenShot]\uff0cmCollectType\uff1a%s", Integer.valueOf(this.f91018e));
        a3 a3VarC7 = c7(0);
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.c(25983, 11, Integer.valueOf(this.f91018e));
        g0Var2.c(13944, 9);
        if (a3VarC7.f222653e != null) {
            g0Var2.c(20032, "wxface2face", "ScreenShot", "", "", "", "", 1, Integer.valueOf(a3VarC7.f222653e.f412213d), 0, h7(), Integer.valueOf(j7(0)), i7(0));
        }
        i1 i1Var = this.I;
        if ((i1Var != null && i1Var.i()) || (((r1Var = this.H) != null && (g0Var = r1Var.f198589c) != null && g0Var.isShowing()) || (((o3Var = this.f91017J) != null && o3Var.h()) || ((v1Var = this.L) != null && v1Var.f())))) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "helper.isShowing() || isShowTips, do not showScreen Action", null);
            return;
        }
        if (this.f91018e == 2 && !m7()) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "[onScreenShot] mch type but do not have code ,do not screen shot", null);
            return;
        }
        C7(a3VarC7.f222653e);
        a3VarC7.f222670v = 1;
        b7(this.f91018e);
        Y6(this.f91018e, true);
    }

    public final void t7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        ((t0) t0.f344539d).B(new i4(this, a3VarC7, i16, b3VarD7));
    }

    public final void u7(int i16) throws Throwable {
        int i17 = i16 == 0 ? this.f91018e : i16;
        if (x8.K0(c7(i17).f222647a)) {
            m2.e("MicroMsg.WalletCollectQrCodeUI", "[refreshView], qrcode_url is null.", null);
            return;
        }
        t7(i17);
        int i18 = i17 == 0 ? this.f91018e : i17;
        a3 a3VarC7 = c7(i18);
        b3 b3VarD7 = d7(i18);
        String string = getString(R.string.b_n);
        com.tencent.mm.wallet_core.ui.r1.y0(b3VarD7.f222708v, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0(6, new hp1.o3(this, a3VarC7, i18)), getContext());
        A7(i17);
        z7(i17);
        if (i17 == 0) {
            i17 = this.f91018e;
        }
        a3 a3VarC72 = c7(i17);
        b3 b3VarD72 = d7(i17);
        ba4 ba4Var = a3VarC72.f222656h;
        LinearLayout linearLayout = b3VarD72.C;
        CdnImageView cdnImageView = b3VarD72.D;
        TextView textView = b3VarD72.E;
        TextView textView2 = b3VarD72.F;
        ImageView imageView = b3VarD72.G;
        if (ba4Var == null || x8.K0(ba4Var.f395390e)) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "empty item return", null);
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            cdnImageView.setVisibility(8);
            textView.setText(ba4Var.f395390e);
            if (x8.K0(ba4Var.f395394i)) {
                textView2.setVisibility(4);
            } else {
                textView2.setText(ba4Var.f395394i);
                textView2.setVisibility(0);
            }
            if (ba4Var.f395395m == 1) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            linearLayout.setOnClickListener(new j4(this, ba4Var, textView2, imageView));
            int i19 = ba4Var.f395389d;
            if (i19 == 1) {
                g0 g0Var = g0.INSTANCE;
                g0Var.c(14526, 1, 1, ba4Var.f395390e, "", "", "", 1);
                if (ba4Var.f395395m == 1) {
                    g0Var.c(14526, 3, 1, ba4Var.f395390e, "", "", "", 1);
                }
            } else if (i19 == 2) {
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.c(14526, 1, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
                if (ba4Var.f395395m == 1) {
                    g0Var2.c(14526, 3, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
                }
            } else if (i19 == 3) {
                g0 g0Var3 = g0.INSTANCE;
                g0Var3.c(14526, 1, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
                if (ba4Var.f395395m == 1) {
                    g0Var3.c(14526, 3, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
                }
            }
        }
        o7(this.f91019f.K);
        a3 a3VarC73 = c7(0);
        wq4.r1 r1VarB = rf4.g0.b();
        int i26 = a3VarC73.f222659k > 0.0d ? 33 : 32;
        if (r1VarB != null) {
            g0.INSTANCE.c(13447, Integer.valueOf(i26), r1VarB.f408632i, r1VarB.f408633m, a3VarC73.f222647a, Double.valueOf(a3VarC73.f222659k), Long.valueOf(x8.i1()), Long.valueOf(r1VarB.f408631h), r1VarB.f408634n, r1VarB.f408635o);
        }
    }

    public void v7(a3 a3Var) {
        a3Var.f222657i = "";
        a3Var.f222659k = 0.0d;
        a3Var.f222661m = "";
        a3Var.f222662n = "";
        a3Var.f222663o = false;
        a3Var.f222658j = null;
    }

    public final void w7(int i16, TextView textView) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        if (x8.K0(a3VarC7.f222661m)) {
            textView.setVisibility(8);
            return;
        }
        x xVar = (x) n0.c(x.class);
        AppCompatActivity context = getContext();
        String str = a3VarC7.f222661m;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(a0.j(context, str, textSize));
        textView.setVisibility(0);
    }

    public final void x7(int i16, TextView textView) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        String string = a3VarC7.f222662n;
        if (a3VarC7.f222663o && x8.K0(string)) {
            string = getString(R.string.b_h);
        }
        if (x8.K0(string)) {
            textView.setVisibility(8);
            return;
        }
        x xVar = (x) n0.c(x.class);
        AppCompatActivity context = getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(a0.j(context, string, textSize));
        textView.setVisibility(0);
    }

    public final void y7(Intent intent) {
        m2.j("MicroMsg.WalletCollectQrCodeUI", "setMoneyResult", null);
        int intExtra = intent.getIntExtra("key_type", this.f91018e);
        a3 a3VarC7 = c7(intExtra);
        double dJ = com.tencent.mm.wallet_core.ui.r1.j("" + intent.getIntExtra("ftf_fixed_fee", 0), "100", 2, RoundingMode.HALF_UP);
        String stringExtra = intent.getStringExtra("ftf_fixed_desc");
        String stringExtra2 = intent.getStringExtra("ftf_fixed_desc_placeholder");
        boolean booleanExtra = intent.getBooleanExtra("ftf_fixed_desc_required", false);
        if (n7(dJ, stringExtra, booleanExtra, stringExtra2)) {
            a3VarC7.f222657i = intent.getStringExtra("ftf_pay_url");
            a3VarC7.f222664p = intent.getIntExtra("key_error_level", -1);
            a3VarC7.f222659k = dJ;
            a3VarC7.f222660l = intent.getStringExtra("ftf_fixed_fee_type");
            a3VarC7.f222665q = intent.getStringExtra("key_currency_unit");
            a3VarC7.f222661m = stringExtra;
            if (x8.K0(stringExtra)) {
                g0.INSTANCE.c(25983, 4, Integer.valueOf(intExtra));
            } else {
                g0.INSTANCE.c(25983, 5, Integer.valueOf(intExtra));
            }
            a3VarC7.f222662n = stringExtra2;
            a3VarC7.f222663o = booleanExtra;
            if (intExtra == 2) {
                String stringExtra3 = intent.getStringExtra("key_save_notify_info");
                if (!x8.K0(stringExtra3)) {
                    a3VarC7.f222658j = new com.tencent.mm.protobuf.g(stringExtra3.getBytes());
                }
            }
            a3VarC7.E = System.currentTimeMillis();
        } else {
            a3VarC7.f222647a = intent.getStringExtra("ftf_pay_url");
            a3VarC7.f222652d = intent.getIntExtra("key_error_level", -1);
            a3VarC7.D = System.currentTimeMillis();
            if (intExtra == 2) {
                String stringExtra4 = intent.getStringExtra("key_save_notify_info");
                if (!x8.K0(stringExtra4)) {
                    a3VarC7.f222649b = new com.tencent.mm.protobuf.g(stringExtra4.getBytes());
                }
            }
            v7(a3VarC7);
        }
        m2.j("MicroMsg.WalletCollectQrCodeUI", "setMoneyResult\uff0curl\uff1a%s\uff0cfee\uff1a%s \uff0cdesc\uff1a%s \uff0cdesc\uff1aplaceholder\uff1a%s", a3VarC7.f222657i, Double.valueOf(a3VarC7.f222659k), a3VarC7.f222661m, a3VarC7.f222662n);
        if (!a3VarC7.L) {
            int i16 = intExtra == 0 ? this.f91018e : intExtra;
            a3 a3VarC72 = c7(i16);
            b3 b3VarD7 = d7(i16);
            String string = getString(R.string.b_8);
            com.tencent.mm.wallet_core.ui.r1.y0(b3VarD7.f222709w, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0(6, new r3(this, a3VarC72, i16)), getContext());
        }
        G7(intExtra);
    }

    public final void z7(int i16) {
        if (i16 == 0) {
            i16 = this.f91018e;
        }
        a3 a3VarC7 = c7(i16);
        b3 b3VarD7 = d7(i16);
        LinkedList<ba4> linkedList = a3VarC7.f222655g;
        if (linkedList == null) {
            m2.j("MicroMsg.WalletCollectQrCodeUI", "menuItems == null", null);
            return;
        }
        String string = getString(R.string.b_b);
        com.tencent.mm.wallet_core.ui.r1.y0(b3VarD7.f222710x, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0(6, new u3(this, i16, linkedList)), getContext());
        for (ba4 ba4Var : linkedList) {
            int i17 = ba4Var.f395389d;
            if (i17 == 1) {
                g0.INSTANCE.c(14526, 2, 1, ba4Var.f395390e, "", "", "", 1);
            } else if (i17 == 2) {
                g0.INSTANCE.c(14526, 2, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
            } else if (i17 == 3) {
                g0.INSTANCE.c(14526, 2, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
            }
        }
    }
}
