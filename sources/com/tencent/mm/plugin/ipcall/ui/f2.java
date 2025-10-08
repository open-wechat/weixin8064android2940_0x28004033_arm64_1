package com.tencent.mm.plugin.ipcall.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import wq4.ii3;

/* loaded from: classes10.dex */
public class f2 extends com.tencent.mm.ui.widget.dialog.h2 {
    public PasterEditText A;
    public Button B;
    public Button C;
    public TextView D;
    public Animation E;
    public ArrayList F;
    public final com.tencent.mm.sdk.platformtools.q3 G;
    public final View.OnClickListener H;
    public final int I;

    /* renamed from: J */
    public final int f134329J;
    public final int K;
    public final int L;

    /* renamed from: d */
    public int f134330d;

    /* renamed from: e */
    public final int f134331e;

    /* renamed from: f */
    public final long f134332f;

    /* renamed from: g */
    public final Activity f134333g;

    /* renamed from: h */
    public final Context f134334h;

    /* renamed from: i */
    public View f134335i;

    /* renamed from: m */
    public ScrollView f134336m;

    /* renamed from: n */
    public LinearLayout f134337n;

    /* renamed from: o */
    public LinearLayout f134338o;

    /* renamed from: p */
    public RelativeLayout f134339p;

    /* renamed from: q */
    public RelativeLayout f134340q;

    /* renamed from: r */
    public RelativeLayout f134341r;

    /* renamed from: s */
    public ImageView f134342s;

    /* renamed from: t */
    public ImageView f134343t;

    /* renamed from: u */
    public ImageView f134344u;

    /* renamed from: v */
    public int f134345v;

    /* renamed from: w */
    public FrameLayout f134346w;

    /* renamed from: x */
    public FlowLayout f134347x;

    /* renamed from: y */
    public Button f134348y;

    /* renamed from: z */
    public Button f134349z;

    public f2(Activity activity, Context context, int i16, long j16) throws Throwable {
        bz2.f fVar;
        super(context, R.style.wd);
        this.f134330d = 0;
        this.G = new com.tencent.mm.sdk.platformtools.q3();
        this.H = new x1(this);
        this.I = R.drawable.uu;
        this.f134329J = R.color.ma;
        this.K = R.drawable.ur;
        this.L = R.color.ab0;
        setCancelable(false);
        this.f134334h = context;
        this.f134331e = i16;
        this.f134332f = j16;
        this.f134333g = activity;
        View viewInflate = View.inflate(context, R.layout.blz, null);
        this.f134335i = viewInflate;
        this.f134337n = (LinearLayout) viewInflate.findViewById(R.id.hv0);
        this.f134338o = (LinearLayout) this.f134335i.findViewById(R.id.hv1);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(com.tencent.mm.sdk.platformtools.a3.f181960a, R.anim.k);
        this.E = animationLoadAnimation;
        animationLoadAnimation.setDuration(200L);
        this.E.setStartOffset(100L);
        this.f134346w = (FrameLayout) this.f134335i.findViewById(R.id.g9f);
        this.f134347x = (FlowLayout) this.f134335i.findViewById(R.id.g9e);
        this.f134348y = (Button) this.f134335i.findViewById(R.id.c_8);
        this.f134349z = (Button) this.f134335i.findViewById(R.id.c_9);
        this.A = (PasterEditText) this.f134335i.findViewById(R.id.c_l);
        this.f134348y.setOnClickListener(new y1(this));
        this.f134349z.setOnClickListener(new z1(this));
        if (com.tencent.mm.plugin.ipcall.model.l.f134008c == null) {
            com.tencent.mm.plugin.ipcall.model.l.f134008c = new com.tencent.mm.plugin.ipcall.model.l();
        }
        com.tencent.mm.plugin.ipcall.model.l lVar = com.tencent.mm.plugin.ipcall.model.l.f134008c;
        if (lVar.f134009a == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallFeedbackConfigUpdater", "getCurrentLanugageResource try get cacheResUpdate", null);
            String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(39, 1);
            if (x8.K0(strFa)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallFeedbackConfigUpdater", "getCurrentLanugageResource get cacheResUpdate no filePath", null);
            } else {
                byte[] bArrO = w6.O(strFa, 0, -1);
                if (bArrO != null) {
                    lVar.a(bArrO);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "getCurrentLanugageResource file not exist", null);
                }
            }
        }
        if (lVar.f134009a != null) {
            String strO = com.tencent.mm.sdk.platformtools.k2.o(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
            if ("language_default".equalsIgnoreCase(strO) && Locale.getDefault() != null) {
                strO = Locale.getDefault().toString();
            }
            Iterator it = lVar.f134009a.iterator();
            while (it.hasNext()) {
                fVar = (bz2.f) it.next();
                if (strO.equalsIgnoreCase(fVar.f18731a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallFeedbackConfigUpdater", "curLang: %s,resListCount: %s", strO, Integer.valueOf(lVar.f134009a.size()));
                    break;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallFeedbackConfigUpdater", "no lanuage equal curLang, curLang: %s,resListCount: %s", strO, Integer.valueOf(lVar.f134009a.size()));
            fVar = null;
        } else {
            fVar = null;
        }
        if (fVar != null) {
            ArrayList arrayList = fVar.f18732b;
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                bz2.e eVar = (bz2.e) it5.next();
                e2 e2Var = new e2();
                e2Var.f134315a = eVar.f18729a;
                e2Var.f134316b = eVar.f18730b;
                e2Var.f134317c = false;
                arrayList2.add(e2Var);
            }
            this.F = arrayList2;
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                e2 e2Var2 = (e2) it6.next();
                FlowLayout flowLayout = this.f134347x;
                TextView textView = new TextView(getContext());
                textView.setTextSize(0, getContext().getResources().getDimension(R.dimen.xb) * is4.a.q(getContext()));
                textView.setBackgroundResource(this.I);
                textView.setTextColor(context.getResources().getColor(this.f134329J));
                textView.setTag(e2Var2);
                textView.setGravity(17);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setSingleLine();
                textView.setText(e2Var2.f134316b);
                textView.setOnClickListener(new a2(this));
                flowLayout.addView(textView);
            }
        }
        this.f134339p = (RelativeLayout) this.f134335i.findViewById(R.id.hv_);
        this.f134340q = (RelativeLayout) this.f134335i.findViewById(R.id.hva);
        this.f134341r = (RelativeLayout) this.f134335i.findViewById(R.id.hvb);
        RelativeLayout relativeLayout = this.f134339p;
        View.OnClickListener onClickListener = this.H;
        relativeLayout.setOnClickListener(onClickListener);
        this.f134340q.setOnClickListener(onClickListener);
        this.f134341r.setOnClickListener(onClickListener);
        this.f134342s = (ImageView) this.f134335i.findViewById(R.id.hae);
        this.f134343t = (ImageView) this.f134335i.findViewById(R.id.haf);
        this.f134344u = (ImageView) this.f134335i.findViewById(R.id.hag);
        this.f134345v = 0;
        d(0);
        this.B = (Button) this.f134335i.findViewById(R.id.hem);
        this.C = (Button) this.f134335i.findViewById(R.id.hen);
        this.D = (TextView) this.f134335i.findViewById(R.id.hep);
        ii3 ii3VarE = cz2.f.e();
        String str = ii3VarE != null ? String.format(context.getString(R.string.g66), ii3VarE.f401616q) : null;
        if (x8.K0(str)) {
            this.D.setVisibility(4);
        } else {
            this.D.setVisibility(0);
            this.D.setText(str);
        }
        this.B.setOnClickListener(new b2(this));
        this.C.setOnClickListener(new c2(this));
        this.f134336m = (ScrollView) this.f134335i.findViewById(R.id.e0n);
        View childAt = ((ViewGroup) this.f134333g.findViewById(android.R.id.content)).getChildAt(0);
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new v1(this, childAt));
    }

    public final void d(int i16) {
        this.f134345v = i16;
        if (i16 == 0) {
            this.f134342s.setVisibility(4);
            this.f134343t.setVisibility(4);
            this.f134344u.setVisibility(4);
            this.f134349z.setEnabled(false);
            g(0);
            return;
        }
        if (i16 == 1) {
            this.f134342s.setVisibility(0);
            this.f134343t.setVisibility(4);
            this.f134344u.setVisibility(4);
            this.f134349z.setEnabled(true);
            g(1);
            return;
        }
        if (i16 == 2) {
            this.f134342s.setVisibility(0);
            this.f134343t.setVisibility(0);
            this.f134344u.setVisibility(4);
            this.f134349z.setEnabled(true);
            g(1);
            return;
        }
        if (i16 == 3) {
            this.f134342s.setVisibility(0);
            this.f134343t.setVisibility(0);
            this.f134344u.setVisibility(0);
            this.f134349z.setEnabled(true);
            g(0);
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallFeedbackDialog", "dismiss exception, e = " + e16.getMessage(), null);
        }
    }

    public final String e(int i16) {
        if (i16 == 3) {
            return "";
        }
        String str = !x8.K0(this.A.getText().toString().trim()) ? "0" : "";
        ArrayList arrayList = this.F;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e2 e2Var = (e2) it.next();
                if (e2Var.f134317c) {
                    if (str.equals("")) {
                        str = e2Var.f134315a;
                    } else {
                        str = str + "_" + e2Var.f134315a;
                    }
                }
            }
        }
        return str;
    }

    public void g(int i16) {
        if (i16 == 0) {
            this.f134337n.setVisibility(0);
            this.f134338o.setVisibility(4);
            if (this.f134330d == 1) {
                ((LinearLayout.LayoutParams) this.f134346w.getLayoutParams()).height = 0;
                this.f134346w.requestLayout();
            }
            x8.s0(this.f134335i);
        } else if (i16 == 1) {
            this.f134337n.setVisibility(0);
            this.f134338o.setVisibility(4);
            if (this.f134330d == 0) {
                ((LinearLayout.LayoutParams) this.f134346w.getLayoutParams()).height = -2;
                this.f134346w.requestLayout();
                this.f134346w.startAnimation(this.E);
            }
        } else if (i16 == 2) {
            this.f134337n.setVisibility(4);
            this.f134338o.setVisibility(0);
            x8.s0(this.f134335i);
        }
        this.f134330d = i16;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f134335i);
        getWindow().getAttributes().width = getWindow().getWindowManager().getDefaultDisplay().getWidth();
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        g(0);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog
    public void show() {
        super.show();
    }
}
