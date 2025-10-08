package ne2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import md2.k4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import wq4.jo1;
import zd2.i2;
import zd2.k2;

/* loaded from: classes.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public me2.a f310753d;

    /* renamed from: e */
    public final View f310754e;

    /* renamed from: f */
    public final RelativeLayout f310755f;

    /* renamed from: g */
    public final ConstraintLayout f310756g;

    /* renamed from: h */
    public final ImageView f310757h;

    /* renamed from: i */
    public final TextView f310758i;

    /* renamed from: m */
    public final TextView f310759m;

    /* renamed from: n */
    public final TextView f310760n;

    /* renamed from: o */
    public final View f310761o;

    /* renamed from: p */
    public final /* synthetic */ p f310762p;

    public i(p pVar, me2.a aVar) {
        this.f310762p = pVar;
        this.f310753d = aVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(pVar.f111732d);
        ConstraintLayout constraintLayout = pVar.f310781u;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.anm, (ViewGroup) constraintLayout, false);
        this.f310754e = viewInflate;
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.f0s);
        this.f310755f = relativeLayout;
        this.f310756g = (ConstraintLayout) viewInflate.findViewById(R.id.f0v);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.f0t);
        this.f310757h = (ImageView) viewInflate.findViewById(R.id.f0o);
        this.f310758i = (TextView) viewInflate.findViewById(R.id.f11);
        TextView giftPrice = (TextView) viewInflate.findViewById(R.id.f2w);
        this.f310759m = giftPrice;
        TextView textView = (TextView) viewInflate.findViewById(R.id.f15);
        this.f310760n = textView;
        this.f310761o = viewInflate.findViewById(R.id.f3g);
        relativeLayout.setOnClickListener(this);
        weImageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        viewInflate.setId(viewInflate.hashCode());
        kotlin.jvm.internal.o.f(giftPrice, "giftPrice");
        j42.n.b(giftPrice, false);
        a(this.f310753d);
    }

    public final void a(me2.a aVar) {
        jo1 jo1Var;
        this.f310753d = aVar;
        View view = this.f310754e;
        ConstraintLayout constraintLayout = this.f310756g;
        RelativeLayout relativeLayout = this.f310755f;
        if (aVar == null) {
            relativeLayout.setVisibility(0);
            constraintLayout.setVisibility(8);
            view.setTag("NULL_ITEM");
        } else {
            relativeLayout.setVisibility(8);
            constraintLayout.setVisibility(0);
            view.setTag(aVar.f304441a.getString(0));
        }
        if (aVar != null) {
            m1 m1Var = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            jo1 jo1Var2 = aVar.f304441a;
            gj0.c cVarA = m1Var.a(new z3(jo1Var2.getString(2), f40.f119622f));
            ImageView giftView = this.f310757h;
            kotlin.jvm.internal.o.f(giftView, "giftView");
            cVarA.c(giftView);
            this.f310758i.setText(jo1Var2.getString(8));
            this.f310759m.setText(String.valueOf((int) jo1Var2.getFloat(9)));
            this.f310760n.setText(this.f310762p.f111732d.getResources().getString(R.string.ekr, Long.valueOf(aVar.f304442b)));
        }
        k4 k4Var = k4.f304092a;
        View tagView = this.f310761o;
        kotlin.jvm.internal.o.f(tagView, "tagView");
        k4Var.P2(tagView, (aVar == null || (jo1Var = aVar.f304441a) == null) ? null : z52.h.J1.b(jo1Var));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        jo1 jo1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/widget/WishEditPanelWidget$GiftItemView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        p pVar = this.f310762p;
        if (numValueOf != null && numValueOf.intValue() == R.id.f0s) {
            mk0 mk0Var = (mk0) pVar.f310775o;
            mk0Var.u1().a();
            ((k2) mk0Var.P0(k2.class)).f443866f.postValue(new i2(true, 1));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f0t) {
            ((j) pVar.f310780t).invoke(this.f310753d);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f15) {
            pVar.a();
            oh5.g gVar = pVar.f310777q;
            w wVar = (w) ((oh5.n) gVar).getValue();
            me2.a aVar = this.f310753d;
            if (aVar == null || (jo1Var = aVar.f304441a) == null || (string = jo1Var.getString(0)) == null) {
                string = "";
            }
            me2.a aVar2 = this.f310753d;
            long j16 = aVar2 != null ? aVar2.f304442b : 0L;
            wVar.getClass();
            wVar.f310795m = string;
            wVar.f310796n = j16;
            MMEditText mMEditText = wVar.f310794i;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("editText");
                throw null;
            }
            mMEditText.setText("");
            MMEditText mMEditText2 = wVar.f310794i;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("editText");
                throw null;
            }
            mMEditText2.setSelection(0);
            m2.j("WishKeyBoardInputWidget", "bindCurrentGift: ".concat(string), null);
            ((w) ((oh5.n) gVar).getValue()).u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/widget/WishEditPanelWidget$GiftItemView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
