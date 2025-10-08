package et2;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.MediaTabAlbumUI;
import com.tencent.mm.plugin.gallery.view.AlbumFooterBarView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wq4.c2;
import wq4.ky5;

/* loaded from: classes4.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final o f223884d;

    /* renamed from: e */
    public final ky5 f223885e;

    /* renamed from: f */
    public LinearLayout f223886f;

    /* renamed from: g */
    public ImageButton f223887g;

    /* renamed from: h */
    public TextView f223888h;

    /* renamed from: i */
    public LinearLayout f223889i;

    /* renamed from: m */
    public TextView f223890m;

    /* renamed from: n */
    public int f223891n;

    /* renamed from: o */
    public final j0 f223892o;

    /* renamed from: p */
    public final j0 f223893p;

    /* renamed from: q */
    public di5.a f223894q;

    /* renamed from: r */
    public final x0 f223895r;

    /* renamed from: s */
    public di5.l f223896s;

    /* renamed from: t */
    public di5.a f223897t;

    /* renamed from: u */
    public tt2.b f223898u;

    /* renamed from: v */
    public final oh5.g f223899v;

    public x(o templateView, ky5 ky5Var) {
        LinearLayout linearLayout;
        kotlin.jvm.internal.o.g(templateView, "templateView");
        this.f223884d = templateView;
        this.f223885e = ky5Var;
        this.f223891n = 1;
        n nVar = n.f223850d;
        Object value = n.f223860q.getValue();
        kotlin.jvm.internal.o.d(value);
        this.f223892o = new j0(Integer.valueOf(((Number) value).intValue()));
        Object value2 = n.f223861r.getValue();
        kotlin.jvm.internal.o.d(value2);
        this.f223893p = new j0((String) value2);
        this.f223894q = r.f223869d;
        x0 x0VarA = y0.a(p1.f293214a);
        this.f223895r = x0VarA;
        this.f223897t = u.f223877d;
        this.f223899v = oh5.h.a(v.f223878d);
        AppCompatActivity activity = templateView.getActivity();
        this.f223886f = (LinearLayout) activity.findViewById(R.id.o17);
        this.f223887g = (ImageButton) activity.findViewById(R.id.o12);
        this.f223888h = (TextView) activity.findViewById(R.id.o1l);
        if (activity instanceof MediaTabAlbumUI) {
            AlbumFooterBarView albumFooterBarViewH7 = ((MediaTabAlbumUI) activity).H7();
            albumFooterBarViewH7 = albumFooterBarViewH7 instanceof View ? albumFooterBarViewH7 : null;
            if (albumFooterBarViewH7 == null) {
                m2.e("MicroMsg.MJTemplateUI", "initView: albumFooterBarDelegate null", null);
            }
            if (albumFooterBarViewH7 != null) {
                this.f223886f = (LinearLayout) albumFooterBarViewH7.findViewById(R.id.o17);
                this.f223887g = (ImageButton) albumFooterBarViewH7.findViewById(R.id.o12);
                this.f223888h = (TextView) albumFooterBarViewH7.findViewById(R.id.o1l);
                m2.j("MicroMsg.MJTemplateUI", "initView: albumFooterBarDelegate from SnsPostAlbumUI", null);
            }
        }
        TextView textView = this.f223888h;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(a3.f181960a, R.dimen.ia));
        }
        this.f223889i = (LinearLayout) activity.findViewById(R.id.o10);
        this.f223890m = (TextView) activity.findViewById(R.id.o11);
        ImageButton imageButton = this.f223887g;
        if (imageButton != null) {
            imageButton.setOnClickListener(this);
        }
        TextView textView2 = this.f223888h;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        if (n.f223864u) {
            LinearLayout linearLayout2 = this.f223886f;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ImageButton imageButton2 = this.f223887g;
            if (imageButton2 != null) {
                imageButton2.setSelected(d());
            }
            if (templateView.d() && !c()) {
                kotlinx.coroutines.l.d(x0VarA, null, null, new t(this, null), 3, null);
            }
        }
        if (!templateView.a() && (linearLayout = this.f223889i) != null) {
            linearLayout.setVisibility(8);
        }
        if (c()) {
            ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
            e(0, null);
        }
    }

    public final fs0.f a() {
        return (fs0.f) ((oh5.n) this.f223899v).getValue();
    }

    public final void b(c2 c2Var) {
        m2.j("MicroMsg.MJTemplateUI", "hitActivityTipPositiveEvent: selected=" + d(), null);
        di5.l lVar = this.f223896s;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(c2Var.f396093m));
        }
    }

    public final boolean c() {
        ky5 ky5Var = this.f223885e;
        return (ky5Var != null ? ky5Var.f403605e : null) != null;
    }

    public final boolean d() {
        Integer num = (Integer) this.f223892o.getValue();
        a[] aVarArr = a.f223838d;
        return num == null || num.intValue() != 0;
    }

    public final void e(int i16, Boolean bool) {
        j0 j0Var = this.f223892o;
        if (i16 == 0) {
            ImageButton imageButton = this.f223887g;
            if (imageButton != null) {
                imageButton.setSelected(true);
            }
            ImageButton imageButton2 = this.f223887g;
            if (imageButton2 != null) {
                imageButton2.setEnabled(bool != null ? bool.booleanValue() : false);
            }
            TextView textView = this.f223888h;
            if (textView != null) {
                textView.setClickable(false);
            }
            m2.e("MicroMsg.MJTemplateUI", "[updateTemplateView] selectTemplateState.value = MJTemplateHandleNew.TemplateSelectType.SELECTED_NO_ENABLE_CHANGE.value", null);
            a[] aVarArr = a.f223838d;
            j0Var.setValue(2);
            this.f223891n = 2;
        } else if (d()) {
            ImageButton imageButton3 = this.f223887g;
            if (imageButton3 != null) {
                imageButton3.setSelected(true);
            }
            ImageButton imageButton4 = this.f223887g;
            if (imageButton4 != null) {
                imageButton4.setEnabled(bool != null ? bool.booleanValue() : true);
            }
            TextView textView2 = this.f223888h;
            if (textView2 != null) {
                textView2.setClickable(true);
            }
            m2.e("MicroMsg.MJTemplateUI", "[updateTemplateView] selectTemplateState.value = MJTemplateHandleNew.TemplateSelectType.SELECTED.value", null);
            a[] aVarArr2 = a.f223838d;
            j0Var.setValue(1);
            this.f223891n = 1;
        }
        if (d()) {
            ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/mjtemplate/refactor/MJTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (((numValueOf != null && numValueOf.intValue() == R.id.o12) || (numValueOf != null && numValueOf.intValue() == R.id.o1l)) != false) {
            if (!d() && !((Boolean) this.f223894q.invoke()).booleanValue()) {
                m2.s("MicroMsg.MJTemplateUI", "not enable to select", null);
                ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/refactor/MJTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            d();
            j0 j0Var = this.f223892o;
            if (d()) {
                a[] aVarArr = a.f223838d;
                i16 = 0;
            } else {
                a[] aVarArr2 = a.f223838d;
                i16 = 1;
            }
            j0Var.setValue(i16);
            ImageButton imageButton = this.f223887g;
            if (imageButton != null) {
                imageButton.setSelected(d());
            }
            n nVar = n.f223850d;
            n.f223865v = d() ? 1 : 0;
            if (d()) {
                ((ps0.i) ((fs0.g) n0.c(fs0.g.class))).da(true);
                ((m) n.f223868y).invoke();
            }
            c2 c2Var = (c2) this.f223897t.invoke();
            StringBuilder sb6 = new StringBuilder("checkHitAliveActivityTemplateTip: ");
            sb6.append(c2Var != null ? Long.valueOf(c2Var.f396093m) : null);
            sb6.append(", ");
            sb6.append(d());
            m2.j("MicroMsg.MJTemplateUI", sb6.toString(), null);
            if (c2Var == null || !d()) {
                m2.j("MicroMsg.MJTemplateUI", "hitActivityTipNegativeEvent: ", null);
                di5.l lVar = this.f223896s;
                if (lVar != null) {
                    lVar.invoke(0L);
                }
            } else {
                b(c2Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/mjtemplate/refactor/MJTemplateUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
