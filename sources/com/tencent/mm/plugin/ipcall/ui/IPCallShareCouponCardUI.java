package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import wq4.ii3;
import wq4.rs6;

/* loaded from: classes10.dex */
public class IPCallShareCouponCardUI extends MMActivity implements com.tencent.mm.modelbase.u0, h45.b, h45.a {
    public static final /* synthetic */ int G = 0;
    public View F;

    /* renamed from: e */
    public View f134198e;

    /* renamed from: f */
    public TextView f134199f;

    /* renamed from: g */
    public TextView f134200g;

    /* renamed from: h */
    public TextView f134201h;

    /* renamed from: i */
    public TextView f134202i;

    /* renamed from: m */
    public Button f134203m;

    /* renamed from: n */
    public ImageView f134204n;

    /* renamed from: o */
    public final h45.j f134205o = new h45.j();

    /* renamed from: p */
    public ProgressDialog f134206p = null;

    /* renamed from: q */
    public ProgressDialog f134207q = null;

    /* renamed from: r */
    public ProgressDialog f134208r = null;

    /* renamed from: s */
    public ImageView f134209s = null;

    /* renamed from: t */
    public ProgressBar f134210t = null;

    /* renamed from: u */
    public final zy2.d f134211u = new zy2.d();

    /* renamed from: v */
    public String f134212v = null;

    /* renamed from: w */
    public String f134213w = null;

    /* renamed from: x */
    public String f134214x = null;

    /* renamed from: y */
    public String f134215y = null;

    /* renamed from: z */
    public String f134216z = null;
    public String A = null;
    public String B = null;
    public rs6 C = null;
    public String D = null;
    public int E = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap K6() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = nt0.w1.s()
            java.lang.String r1 = py2.a.a()
            java.lang.String r2 = py2.a.b()
            java.lang.String r3 = "qr_"
            byte[] r0 = r0.getBytes()
            java.lang.String r4 = rj.k.g(r0)
            java.lang.String r5 = ".png"
            r6 = 1
            r7 = 1
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.h1.a(r1, r2, r3, r4, r5, r6, r7)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 0
            java.lang.String r3 = "MicroMsg.IPCallShareCouponCardUI"
            if (r1 == 0) goto L2d
            java.lang.String r0 = "filename is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r2)
            goto L55
        L2d:
            r1 = 0
            java.io.RandomAccessFile r0 = com.tencent.mm.vfs.w6.C(r0, r1)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            long r4 = r0.length()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r0.read(r4)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r0.close()     // Catch: java.lang.Exception -> L56
            goto L56
        L40:
            r1 = move-exception
            r2 = r0
            goto L5e
        L43:
            r4 = move-exception
            goto L49
        L45:
            r0 = move-exception
            goto L5f
        L47:
            r4 = move-exception
            r0 = r2
        L49:
            java.lang.String r5 = ""
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L40
            com.tencent.mm.sdk.platformtools.m2.n(r3, r4, r5, r1)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L55
            r0.close()     // Catch: java.lang.Exception -> L55
        L55:
            r4 = r2
        L56:
            if (r4 != 0) goto L59
            return r2
        L59:
            android.graphics.Bitmap r0 = com.tencent.mm.sdk.platformtools.x.C(r4)
            return r0
        L5e:
            r0 = r1
        L5f:
            if (r2 == 0) goto L64
            r2.close()     // Catch: java.lang.Exception -> L64
        L64:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.ui.IPCallShareCouponCardUI.K6():android.graphics.Bitmap");
    }

    public final void L6(int i16, String str, String str2) throws Throwable {
        View viewInflate = View.inflate(getContext(), R.layout.a02, null);
        this.F = viewInflate;
        EditText editText = (EditText) viewInflate.findViewById(R.id.c_l);
        this.f134209s = (ImageView) this.F.findViewById(R.id.c_i);
        this.f134210t = (ProgressBar) this.F.findViewById(R.id.imb);
        editText.setText(str);
        Bitmap bitmapK6 = K6();
        if (bitmapK6 == null) {
            n8.e().g(new nv0.a(nt0.w1.s(), x8.q1((Integer) n8.b().q().l(66561, null)), 0));
            this.f134210t.setVisibility(0);
        } else {
            ImageView imageView = this.f134209s;
            if (imageView != null) {
                imageView.setImageBitmap(bitmapK6);
            }
        }
        xp4.i1.i(this.mController, str2, this.F, getResources().getString(R.string.ya), new d4(this, editText, str, i16));
    }

    @Override // h45.a
    public void c0(h45.c cVar) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blp;
    }

    @Override // h45.b
    public void h4(h45.c cVar) {
        ProgressDialog progressDialog = this.f134207q;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            tw4.e1.n(getContext(), R.string.k25, R.string.yv, new n4(this), new o4(this));
        } else {
            if (iOrdinal != 1) {
                return;
            }
            tw4.e1.n(getContext(), R.string.k24, R.string.yv, new n4(this), new o4(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (x8.K0(stringExtra)) {
            return;
        }
        xp4.i1.j(getController(), this.f134215y, this.f134214x, this.f134213w, null, true, getResources().getString(R.string.ya), new g4(this, stringExtra));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.g6b);
        setBackBtn(new h4(this));
        this.f134198e = findViewById(R.id.hur);
        this.f134199f = (TextView) findViewById(R.id.ckd);
        this.f134200g = (TextView) findViewById(R.id.cqh);
        this.f134201h = (TextView) findViewById(R.id.ck3);
        this.f134202i = (TextView) findViewById(R.id.cke);
        this.f134203m = (Button) findViewById(R.id.msh);
        this.f134204n = (ImageView) findViewById(R.id.gyk);
        View view = this.f134198e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "initview", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "initview", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.f134204n, nt0.w1.s(), 0.5f);
        this.f134208r = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.g3z), true, true, new i4(this));
        if (az2.b.f10459b == null) {
            az2.b.f10459b = new az2.b();
        }
        az2.b.f10459b.a(false);
        this.E = getIntent().getIntExtra("IPCallShareCouponCardUI_KFrom", 0);
        n8.e().a(CdnLogic.kAppTypeFestivalImage, this);
        n8.e().a(1804, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(CdnLogic.kAppTypeFestivalImage, this);
        n8.e().s(1804, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof yy2.g)) {
            if (!(n1Var instanceof dv0.q0)) {
                if ((n1Var instanceof nv0.a) && i16 == 0 && i17 == 0 && this.f134209s != null) {
                    ProgressBar progressBar = this.f134210t;
                    if (progressBar != null) {
                        progressBar.setVisibility(8);
                    }
                    this.f134209s.setImageBitmap(K6());
                    return;
                }
                return;
            }
            ProgressDialog progressDialog = this.f134206p;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.f134206p = null;
            }
            qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            AppCompatActivity context = getContext();
            ((f7) q1VarAa).getClass();
            if (ic.a(context, i16, i17, str, 7)) {
                return;
            }
            if (i16 == 0 && i17 == 0) {
                tw4.e1.S(this, getResources().getString(R.string.bb2));
                return;
            } else {
                tw4.e1.i(getContext(), R.string.iil, R.string.yv);
                return;
            }
        }
        if (i16 != 0 || i17 != 0) {
            ProgressDialog progressDialog2 = this.f134208r;
            if (progressDialog2 == null || !progressDialog2.isShowing()) {
                return;
            }
            this.f134208r.dismiss();
            tw4.e1.s(getContext(), getString(R.string.g3x), getString(R.string.g3s), new j4(this));
            return;
        }
        View view = this.f134198e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ii3 ii3VarE = cz2.f.e();
        if (ii3VarE != null) {
            this.f134212v = ii3VarE.f401606d;
            this.f134213w = ii3VarE.f401609g;
            this.f134214x = ii3VarE.f401610h;
            this.f134215y = ii3VarE.f401608f;
            this.f134216z = ii3VarE.f401611i;
            this.A = ii3VarE.f401614o;
            this.B = ii3VarE.f401616q;
            this.C = ii3VarE.f401615p;
            this.D = ii3VarE.f401617r;
        }
        this.f134199f.setText(this.B);
        this.f134200g.setText(String.format(getContext().getString(R.string.g65), this.f134212v));
        this.f134203m.setOnClickListener(new k4(this));
        this.f134201h.setText(String.format(getString(R.string.g67), this.B));
        TextView textView = this.f134202i;
        String str2 = String.format(getString(R.string.g66), this.B);
        String string = getString(R.string.g6a);
        if (x8.K0(string)) {
            textView.setText(str2);
        } else {
            String string2 = getString(R.string.g6c);
            TextPaint paint = textView.getPaint();
            float fMeasureText = paint.measureText(str2);
            float fMeasureText2 = paint.measureText(string2);
            float fB = is4.a.B(getContext()) - (((LinearLayout.LayoutParams) textView.getLayoutParams()).leftMargin + ((LinearLayout.LayoutParams) textView.getLayoutParams()).rightMargin);
            int iCeil = (int) Math.ceil(fMeasureText / fB);
            int iCeil2 = (int) Math.ceil((fMeasureText + fMeasureText2) / fB);
            if (iCeil == 0) {
                iCeil = 1;
            }
            if (iCeil2 > iCeil) {
                string2 = "\n" + string2;
            }
            textView.setGravity(17);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str2 + string2);
            spannableNewSpannable.setSpan(new f4(this, string), str2.length(), str2.length() + string2.length(), 33);
            textView.setText(spannableNewSpannable);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        ProgressDialog progressDialog3 = this.f134208r;
        if (progressDialog3 == null || !progressDialog3.isShowing()) {
            return;
        }
        this.f134208r.dismiss();
    }
}
