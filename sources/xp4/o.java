package xp4;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.y9;
import java.util.LinkedList;
import vj.s6;
import vj.w6;
import wq4.al6;

/* loaded from: classes7.dex */
public class o implements rt.e0, gr.e, n3 {

    /* renamed from: d */
    public final Context f426063d;

    /* renamed from: e */
    public final int f426064e;

    /* renamed from: f */
    public String f426065f;

    /* renamed from: g */
    public String f426066g;

    /* renamed from: h */
    public String f426067h;

    /* renamed from: i */
    public int f426068i;

    /* renamed from: m */
    public String f426069m;

    /* renamed from: n */
    public int f426070n;

    /* renamed from: o */
    public final m3 f426071o;

    /* renamed from: p */
    public ProgressDialog f426072p;

    /* renamed from: q */
    public com.tencent.mm.ui.widget.dialog.g0 f426073q;

    /* renamed from: r */
    public com.tencent.mm.modelbase.u0 f426074r;

    /* renamed from: s */
    public com.tencent.mm.storage.d3 f426075s;

    /* renamed from: t */
    public final String f426076t;

    /* renamed from: u */
    public boolean f426077u;

    /* renamed from: v */
    public boolean f426078v;

    /* renamed from: w */
    public String f426079w;

    /* renamed from: x */
    public final boolean f426080x;

    public o(Context context, String str, int i16, m3 m3Var, qo4.a aVar, boolean z16) {
        this(context, str, i16, m3Var);
        d(aVar);
        this.f426080x = z16;
    }

    @Override // rt.e0
    public void U(String str) {
        com.tencent.mm.storage.d3 d3Var = this.f426075s;
        if (d3Var != null) {
            boolean z16 = d3Var.h1() != null && this.f426075s.h1().equals(str);
            boolean z17 = this.f426075s.y0() != null && this.f426075s.y0().equals(str);
            if (!z16 && !z17) {
                return;
            }
        } else {
            String str2 = this.f426076t;
            if (str2 == null || !str2.equals(str)) {
                return;
            }
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f426073q;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new l(this));
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        ProgressDialog progressDialog = this.f426072p;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (!z16) {
            b(-1);
            return;
        }
        this.f426075s.Q2();
        this.f426075s.c2(str);
        if (((int) this.f426075s.f61774x2) == 0) {
            rg0.j1.i();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(this.f426075s);
        } else {
            rg0.j1.i();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(this.f426075s.h1(), this.f426075s);
        }
        if (this.f426078v) {
            Context context = this.f426063d;
            tw4.e1.T(context, context.getResources().getString(R.string.law), 1);
        }
        b(1);
    }

    public final void b(int i16) {
        m3 m3Var = this.f426071o;
        if (m3Var != null) {
            m3Var.a(i16);
        }
    }

    public final void c(com.tencent.mm.storage.d3 d3Var) {
        ProgressDialog progressDialog = this.f426072p;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        Context context = this.f426063d;
        boolean z16 = this.f426080x;
        if (!z16) {
            Context context2 = this.f426063d;
            this.f426072p = tw4.e1.P(context2, context2.getString(R.string.yv), context.getString(R.string.lat), true, true, null);
        }
        a aVar = new a(context, this);
        LinkedList linkedList = new LinkedList();
        linkedList.add(Integer.valueOf(this.f426064e));
        al6 al6Var = new al6();
        al6Var.f394886e = this.f426065f;
        al6Var.f394889h = this.f426066g;
        al6Var.f394888g = this.f426067h;
        al6Var.f394885d = this.f426068i;
        aVar.F = al6Var;
        aVar.C = 0;
        aVar.D = this.f426069m;
        aVar.f425878w = !z16;
        aVar.b(d3Var.h1(), linkedList, false, this.f426079w);
    }

    public final void d(qo4.a aVar) {
        if (aVar != null) {
            this.f426077u = aVar.f338459g;
            this.f426079w = aVar.f338453a;
            this.f426070n = aVar.f338454b;
            this.f426065f = aVar.f338455c;
            this.f426066g = aVar.f338456d;
            this.f426067h = aVar.f338457e;
            this.f426068i = aVar.f338458f;
            this.f426069m = "";
            this.f426078v = aVar.f338460h;
        }
    }

    public final void e(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "searchContact %s", str);
        if (this.f426074r == null) {
            this.f426074r = new m(this);
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.a(106, this.f426074r);
        p53.q1 q1Var = new p53.q1(str, this.f426070n);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(q1Var);
    }

    public void f() {
        Context context = this.f426063d;
        boolean z16 = false;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddContactDialog", e16, "checkTeenModeAllow exception", new Object[0]);
        }
        if (((w6) rg0.j1.s(w6.class)).i9()) {
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "addContact checkTeenModeAllow false", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            ((w6) rg0.j1.s(w6.class)).W0(8, "");
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "checkTeenModeAllow false, can not add contact", null);
            b(-1);
            return;
        }
        rg0.j1.i();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        String str = this.f426076t;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        this.f426075s = d3VarN;
        if (d3VarN != null && ((int) d3VarN.f61774x2) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "dealAddContact get by username fail, try alias, %s", str);
            rg0.j1.i();
            this.f426075s = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(str);
        }
        com.tencent.mm.storage.d3 d3Var = this.f426075s;
        boolean z17 = this.f426080x;
        if (d3Var == null || ((int) d3Var.f61774x2) <= 0) {
            Context context2 = this.f426063d;
            if (context2 == null) {
                return;
            }
            if (!z17) {
                this.f426072p = tw4.e1.P(context2, context2.getString(R.string.yv), context.getString(R.string.lat), true, true, new j(this));
            }
            e(str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddContactDialog", "The contact already exists, so go to dealAddContact.", null);
        com.tencent.mm.storage.d3 d3Var2 = this.f426075s;
        if (d3Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "dealAddContact fail, contact is null", null);
            b(-1);
            return;
        }
        String strH1 = d3Var2.h1();
        if (this.f426075s.o2()) {
            if (!this.f426075s.u2()) {
                g(this.f426075s);
                return;
            } else {
                tw4.e1.T(context, context.getResources().getString(R.string.law), 1);
                b(-2);
                return;
            }
        }
        ((nt0.h0) ((s6) bv4.n0.c(s6.class))).getClass();
        if (bu0.x2.Ka().g1(strH1).Z0()) {
            if (!z17) {
                this.f426072p = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.lat), true, true, null);
            }
            e(strH1);
        } else if ((context instanceof MMActivity) && tw4.e1.D(context, context.getString(R.string.las), "", context.getString(R.string.vi), false, new n(this)) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "dealAddContact fail, connot show dialog", null);
            b(-1);
        }
    }

    public final void g(com.tencent.mm.storage.d3 d3Var) {
        com.tencent.mm.ui.widget.dialog.g0 g0VarA;
        EditText editText;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "showContact fail, contact is null", null);
            b(-1);
            return;
        }
        Context context = this.f426063d;
        String string = context.getString(R.string.lar);
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String strH1 = d3Var.h1();
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(strH1);
        if (bitmapA == null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().a(this);
        }
        if (bitmapA != null && d3Var.o2()) {
            bitmapA = com.tencent.mm.sdk.platformtools.x.o0(bitmapA, false, bitmapA.getWidth() / 2);
        }
        String strS0 = d3Var.S0();
        this.f426073q = null;
        if (context instanceof MMActivity) {
            if (!this.f426077u) {
                c(d3Var);
                return;
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(d3Var.h1());
            String strD = (q0VarQ0 == null || x8.K0(q0VarQ0.d())) ? null : q0VarQ0.d();
            y9 controller = ((MMActivity) context).getController();
            k kVar = new k(this, d3Var);
            if ((string == null || string.length() == 0) && (strS0 == null || strS0.length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMConfirmDialog", "showDialogItem6 fail, title message both are empty", null);
                g0VarA = null;
            } else {
                View viewInflate = ((LayoutInflater) controller.x().getSystemService("layout_inflater")).inflate(R.layout.a05, (ViewGroup) null);
                com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(controller.x());
                com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                aVar.A = false;
                aVar.B = false;
                if (viewInflate != null && (editText = (EditText) viewInflate.findViewById(R.id.c_l)) != null) {
                    editText.setVisibility(8);
                }
                i1.e(controller, f0Var, kVar, viewInflate, controller.x().getResources().getString(R.string.bbp));
                TextView textView = (TextView) viewInflate.findViewById(R.id.c_o);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity appCompatActivityX = controller.x();
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(appCompatActivityX, string, textSize));
                textView.getPaint().setFakeBoldText(true);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.c_k);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity appCompatActivityX2 = controller.x();
                float textSize2 = textView2.getTextSize();
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(appCompatActivityX2, strS0, textSize2));
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.c_m);
                if (imageView != null) {
                    if (bitmapA != null && !bitmapA.isRecycled()) {
                        imageView.setImageBitmap(bitmapA);
                        aVar.H = new v0(bitmapA);
                    } else if (x8.K0(strD)) {
                        imageView.setImageResource(R.drawable.bgo);
                    } else {
                        vu0.a aVarB = vu0.a.b();
                        wu0.f fVar = new wu0.f();
                        fVar.f417294o = R.drawable.bgo;
                        fVar.f417282c = true;
                        fVar.f417299t = true;
                        aVarB.h(strD, imageView, fVar.a());
                    }
                }
                aVar.L = viewInflate;
                g0VarA = f0Var.a();
                g0VarA.show();
            }
            this.f426073q = g0VarA;
        }
        if (this.f426073q == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "showContact fail, cannot show dialog", null);
            b(-1);
        }
    }

    public o(Context context, String str, int i16, m3 m3Var) {
        this.f426069m = "";
        this.f426070n = 0;
        this.f426074r = null;
        this.f426077u = true;
        this.f426078v = true;
        this.f426063d = context;
        this.f426076t = str;
        this.f426064e = i16;
        this.f426071o = m3Var;
    }
}
