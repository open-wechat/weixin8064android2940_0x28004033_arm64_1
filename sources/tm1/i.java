package tm1;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.s4;
import com.tencent.mm.plugin.card.ui.x3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import tw4.d5;
import v80.w1;
import w80.b2;

/* loaded from: classes13.dex */
public abstract class i extends m {

    /* renamed from: b */
    public MMActivity f365787b;

    /* renamed from: c */
    public x3 f365788c;

    /* renamed from: d */
    public cm1.j f365789d;

    /* renamed from: e */
    public Bitmap f365790e;

    /* renamed from: f */
    public Bitmap f365791f;

    /* renamed from: g */
    public ViewGroup f365792g;

    /* renamed from: h */
    public l0 f365793h;

    /* renamed from: i */
    public String f365794i;

    /* renamed from: j */
    public ViewStub f365795j;

    /* renamed from: k */
    public final View.OnLongClickListener f365796k = new h(this);

    @Override // tm1.m
    public void c() {
        s4 s4Var = this.f365826a;
        this.f365787b = ((com.tencent.mm.plugin.card.ui.b0) s4Var).f89558e;
        this.f365788c = ((com.tencent.mm.plugin.card.ui.b0) s4Var).C;
        cm1.j jVar = ((com.tencent.mm.plugin.card.ui.b0) s4Var).E;
        this.f365789d = jVar;
        if (jVar == null) {
            m2.e("MicroMsg.CardBaseCodeView", "initView failure! cardInfo is null!", null);
            return;
        }
        int i16 = jVar.q0().f416323p;
        if (i16 == 0) {
            this.f365793h = i();
        } else if (i16 == 1) {
            this.f365793h = g();
        } else if (i16 != 2) {
            this.f365793h = j();
        } else {
            this.f365793h = j();
        }
        if (this.f365793h == null) {
            m2.e("MicroMsg.CardBaseCodeView", "iniView failure! codeContainer is null!", null);
            return;
        }
        int i17 = this.f365789d.q0().f416323p;
        if (i17 != 0) {
            if (i17 != 1) {
                if (i17 != 2) {
                    if (this.f365795j == null) {
                        this.f365795j = (ViewStub) b(R.id.bbl);
                    }
                } else if (this.f365795j == null) {
                    this.f365795j = (ViewStub) b(R.id.bbl);
                }
            } else if (this.f365795j == null) {
                this.f365795j = (ViewStub) b(R.id.b83);
            }
        } else if (this.f365795j == null) {
            this.f365795j = (ViewStub) b(R.id.b92);
        }
        if (this.f365795j == null) {
            m2.e("MicroMsg.CardBaseCodeView", "initTargetView failure! viewStub is null!", null);
        } else {
            l0 l0Var = this.f365793h;
            if (l0Var == null) {
                m2.e("MicroMsg.CardBaseCodeView", "iniView failure! codeContainer is null!", null);
            } else if (l0Var.getLayoutId() == 0) {
                m2.e("MicroMsg.CardBaseCodeView", "initTargetView failure! codeContainer.getLayoutId()  is 0!", null);
            } else {
                this.f365795j.setLayoutResource(this.f365793h.getLayoutId());
                if (this.f365792g == null) {
                    this.f365792g = (ViewGroup) this.f365795j.inflate();
                }
            }
        }
        if (this.f365792g == null) {
            m2.e("MicroMsg.CardBaseCodeView", "iniView failure! targetView is null!", null);
        }
    }

    @Override // tm1.m
    public void d(int i16) {
        ViewGroup viewGroup = this.f365792g;
        if (viewGroup != null) {
            viewGroup.setVisibility(i16);
        }
    }

    @Override // tm1.m
    public void e() {
        if (this.f365789d == null) {
            m2.e("MicroMsg.CardBaseCodeView", "update  failure! mCardInfo is null!", null);
            return;
        }
        if (this.f365793h == null) {
            m2.e("MicroMsg.CardBaseCodeView", "update failure! codeContainer is null!", null);
            return;
        }
        if (this.f365792g == null) {
            m2.e("MicroMsg.CardBaseCodeView", "update failure! targetView is null!", null);
            return;
        }
        x3 x3Var = this.f365788c;
        if (x3Var.f90070o < 0.8f) {
            WindowManager.LayoutParams attributes = x3Var.f90056a.getWindow().getAttributes();
            attributes.screenBrightness = 0.8f;
            x3Var.f90056a.getWindow().setAttributes(attributes);
        }
        l(um1.e.CARDCODEREFRESHACTION_ENTERCHANGE);
        this.f365793h.e(this.f365792g, this.f365789d);
    }

    public void f() {
        this.f365826a = null;
        this.f365787b = null;
        this.f365788c = null;
        this.f365789d = null;
        this.f365792g = null;
        this.f365793h = null;
        um1.a0.F(this.f365790e);
        um1.a0.F(this.f365791f);
    }

    public abstract l0 g();

    public abstract String h(um1.e eVar);

    public abstract l0 i();

    public abstract l0 j();

    public abstract boolean k(cm1.j jVar);

    public void l(um1.e eVar) {
        cm1.j jVar;
        ViewGroup viewGroup;
        cm1.j jVar2 = this.f365789d;
        if (jVar2 == null) {
            m2.e("MicroMsg.CardBaseCodeView", "updateCodeView getCode mCardInfo  is null ! cannot show code view", null);
            return;
        }
        if (eVar == null) {
            m2.e("MicroMsg.CardBaseCodeView", "updateCodeView failure!refreshReason is null!", null);
            return;
        }
        boolean zB = this.f365793h.b(jVar2);
        int i16 = eVar.f374304d;
        if (!zB) {
            m2.e("MicroMsg.CardBaseCodeView", "updateCodeView failure! can not get qrcode! refreshReason = %s", Integer.valueOf(i16));
            l0 l0Var = this.f365793h;
            if (l0Var == null || (jVar = this.f365789d) == null || (viewGroup = this.f365792g) == null) {
                return;
            }
            l0Var.d(viewGroup, jVar);
            return;
        }
        this.f365793h.a(this.f365792g, this.f365789d);
        m2.j("MicroMsg.CardBaseCodeView", "updateCodeView from refreshReason = %s", Integer.valueOf(i16));
        String strH = h(eVar);
        this.f365794i = strH;
        if (x8.K0(strH)) {
            m2.e("MicroMsg.CardBaseCodeView", "updateCodeView getCode is empty! cannot show code view", null);
            return;
        }
        int i17 = this.f365789d.q0().f416323p;
        int i18 = 1;
        if (i17 == 0) {
            ViewGroup viewGroup2 = this.f365792g;
            String str = this.f365794i;
            TextView textView = (TextView) viewGroup2.findViewById(R.id.c0u);
            textView.setText(um1.g0.a(4, str, true));
            textView.setOnLongClickListener(this.f365796k);
            String str2 = this.f365789d.x0().f397571p;
            if (!x8.K0(str2)) {
                textView.setTextColor(um1.a0.d(str2));
            }
            if (str.length() <= 12) {
                textView.setTextSize(1, 33.0f);
                return;
            }
            if (str.length() > 12 && str.length() <= 16) {
                textView.setTextSize(1, 30.0f);
                return;
            }
            if (str.length() > 16 && str.length() <= 20) {
                textView.setTextSize(1, 24.0f);
                return;
            }
            if (str.length() > 20 && str.length() <= 40) {
                textView.setTextSize(1, 18.0f);
                return;
            } else {
                if (str.length() > 40) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (i17 == 1) {
            ViewGroup viewGroup3 = this.f365792g;
            String str3 = this.f365794i;
            try {
                ImageView imageView = (ImageView) viewGroup3.findViewById(R.id.c06);
                um1.a0.F(this.f365791f);
                if (str3 != null && str3.length() > 0) {
                    this.f365791f = ((w1) ((b2) n0.c(b2.class))).fa(this.f365787b, str3, 5, 0);
                }
                Bitmap bitmap = this.f365791f;
                if (imageView != null && bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                }
                imageView.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
                this.f365788c.f90059d = this.f365791f;
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.CardBaseCodeView", e16, "", new Object[0]);
                return;
            }
        }
        if (i17 != 2) {
            return;
        }
        ViewGroup viewGroup4 = this.f365792g;
        String str4 = this.f365794i;
        try {
            ImageView imageView2 = (ImageView) viewGroup4.findViewById(R.id.c0m);
            um1.a0.F(this.f365790e);
            cm1.j jVar3 = this.f365789d;
            if (jVar3 != null && jVar3.x0() != null) {
                i18 = this.f365789d.x0().f397590y0;
            }
            Bitmap bitmapFa = ((w1) ((b2) n0.c(b2.class))).fa(this.f365787b, str4, 12, i18);
            this.f365790e = bitmapFa;
            if (imageView2 != null && bitmapFa != null) {
                imageView2.setImageBitmap(bitmapFa);
            }
            imageView2.setOnClickListener(((com.tencent.mm.plugin.card.ui.b0) this.f365826a).X);
            x3 x3Var = this.f365788c;
            x3Var.f90058c = this.f365790e;
            d5 d5Var = x3Var.f90061f;
            if (d5Var == null || !d5Var.isShowing()) {
                return;
            }
            x3Var.f90063h.setImageBitmap(x3Var.f90058c);
        } catch (Exception e17) {
            m2.n("MicroMsg.CardBaseCodeView", e17, "", new Object[0]);
        }
    }
}
