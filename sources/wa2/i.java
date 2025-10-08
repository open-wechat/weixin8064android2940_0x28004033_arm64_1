package wa2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptTouchRelativeLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import md2.k4;
import oe2.o1;
import oe2.p1;
import rd5.t0;
import ud2.c1;
import ud2.e1;
import ud2.g2;
import ud2.h1;
import ud2.i1;
import ud2.i2;
import ud2.x1;
import wq4.tf1;
import wq4.th1;

/* loaded from: classes3.dex */
public abstract class i extends FinderLiveInterceptTouchRelativeLayout {

    /* renamed from: e */
    public be2.a f390130e;

    /* renamed from: f */
    public xd2.p f390131f;

    /* renamed from: g */
    public l92.a f390132g;

    /* renamed from: h */
    public boolean f390133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context, null, 0);
        kotlin.jvm.internal.o.g(context, "context");
        this.f390130e = be2.a.f14702f;
    }

    public final xd2.p getBindLinkMicUser() {
        return this.f390131f;
    }

    public final l92.a getBindMicData() {
        return this.f390132g;
    }

    public final be2.a getCurWidgetMode() {
        return this.f390130e;
    }

    public final l92.a getFinderLiveMicCoverData() {
        return this.f390132g;
    }

    public final String getTAG() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getTagString());
        sb6.append('_');
        sb6.append(this.f390130e);
        sb6.append('_');
        sb6.append(hashCode());
        sb6.append('_');
        xd2.p pVar = this.f390131f;
        sb6.append(pVar != null ? pVar.f422722d : null);
        return sb6.toString();
    }

    public Drawable getTagLayoutBackgroundDrawable() {
        return getContext().getResources().getDrawable(R.color.q2);
    }

    public abstract String getTagString();

    public String getTagText() {
        return "";
    }

    public int getTagTextColor() {
        return getContext().getResources().getColor(R.color.q4);
    }

    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        this.f390130e = widgetMode;
        this.f390132g = data;
        this.f390131f = data.f296806a;
    }

    public boolean m() {
        l92.h hVar;
        l92.a aVar = this.f390132g;
        return ((aVar == null || (hVar = aVar.f296807b) == null) ? 0.0f : hVar.f13002a) <= 0.1f;
    }

    public boolean n() {
        return p();
    }

    public final boolean o() {
        xd2.p pVar;
        l92.h hVar;
        l92.h hVar2;
        l92.a aVar = this.f390132g;
        boolean zB = false;
        i = 0;
        int i16 = 0;
        zB = false;
        if (((aVar == null || (hVar2 = aVar.f296807b) == null) ? 0 : hVar2.f296840j) != 0) {
            if (aVar != null && (hVar = aVar.f296807b) != null) {
                i16 = hVar.f296840j;
            }
            return !ah0.v.y(i16, 1);
        }
        if (aVar != null && (pVar = aVar.f296806a) != null) {
            zB = kotlin.jvm.internal.o.b(pVar.f422738t, Boolean.TRUE);
        }
        return !zB;
    }

    public final boolean p() {
        l92.h hVar;
        l92.a aVar = this.f390132g;
        Integer numValueOf = (aVar == null || (hVar = aVar.f296807b) == null) ? null : Integer.valueOf(hVar.f296835e);
        return (((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) || (numValueOf != null && numValueOf.intValue() == 6)) || (numValueOf != null && numValueOf.intValue() == 7);
    }

    public final void q(ImageView imageView) throws Throwable {
        xd2.p pVar = this.f390131f;
        if (pVar == null || imageView == null) {
            return;
        }
        m2.j(getTAG(), "showAudioBackground: " + pVar + " bgView: " + imageView, null);
        String str = pVar.f422720b;
        if (str == null || str.length() == 0) {
            ((t0) t0.f344539d).g(new zi0.d(ao.b.decodeResource(getContext().getResources(), R.raw.default_avatar, null), new c(imageView), (4 & 4) != 0 ? 20.0f : 0.0f, (4 & 2) == 0 ? getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_4) : 0));
            return;
        }
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.c().b(new oe2.n0(pVar.f422720b, f40.f119622f), p1Var.h(o1.f319029h));
        d dVar = new d(this);
        cVarB.getClass();
        cVarB.f247289h = dVar;
        cVarB.f247288g = new e(this);
        cVarB.f247287f = new f(this);
        cVarB.c(imageView);
    }

    public void r(View view, TextView textView, ViewGroup viewGroup) {
        if (view == null || textView == null || viewGroup == null) {
            return;
        }
        viewGroup.setBackgroundDrawable(getTagLayoutBackgroundDrawable());
        textView.setTextColor(getTagTextColor());
        textView.setText(getTagText());
        if (viewGroup.getTranslationY() == 0.0f) {
            viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(new g(viewGroup));
        }
    }

    public void s(TextView textView) {
        oh5.f0 f0Var;
        String tagText = getTagText();
        if (textView == null || tagText == null) {
            f0Var = null;
        } else {
            if (tagText.length() > 0) {
                textView.setText(tagText);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var != null || textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void setAnchorAudioMode(boolean z16) {
        this.f390133h = z16;
    }

    public final void setAnchorShareMode(boolean z16) {
    }

    public final void setBindLinkMicUser(xd2.p pVar) {
        this.f390131f = pVar;
    }

    public final void setBindMicData(l92.a aVar) {
        this.f390132g = aVar;
    }

    public final void setCurWidgetMode(be2.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.f390130e = aVar;
    }

    public final void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
    }

    public void t(ImageView imageView) {
        xd2.p pVar = this.f390131f;
        if (pVar == null || imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        boolean zL3 = d3.L3(pVar.f422721c);
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new oe2.w(pVar.f422720b, null, 2, null), imageView, p1Var.h(o1.f319029h));
        } else {
            p1Var.l().c(new oe2.w(pVar.f422720b, null, 2, null), imageView, p1Var.h(o1.f319033o));
        }
    }

    public void u(TextView textView, i2 size) {
        th1 th1Var;
        LinkedList<tf1> list;
        kotlin.jvm.internal.o.g(size, "size");
        if (textView != null) {
            ViewParent parent = textView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            xd2.p pVar = this.f390131f;
            if (pVar == null || (th1Var = pVar.f422736r) == null || (list = th1Var.getList(11)) == null) {
                return;
            }
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                c1 c1Var = c1.f372194a;
                h hVar = new h(size);
                g2 g2Var = g2.f372232g;
                LinkedList linkedList = new LinkedList();
                for (tf1 tf1Var : list) {
                    int integer = tf1Var.getInteger(0);
                    if (integer != 2) {
                        if (integer == 18) {
                            Context context = a3.f181960a;
                            int i16 = i1.f372279f;
                            e1 e1Var = new e1();
                            e1Var.b(0, new ud2.t(g2Var, null, 2, null));
                            e1Var.g((int) context.getResources().getDimension(R.dimen.a1));
                            h1 h1Var = e1Var.f372224a;
                            h1Var.f372244f = 0;
                            h1Var.f372247i = c1.f372194a.j();
                            e1Var.c((int) context.getResources().getDimension(R.dimen.bn));
                            String string = tf1Var.getString(4);
                            if (string == null) {
                                string = "";
                            }
                            e1Var.f(string);
                            i1 i1VarA = e1Var.a();
                            tf1Var.getInteger(0);
                            linkedList.add(i1VarA);
                        }
                    } else if (tf1Var.getInteger(2) > 0) {
                        ud2.p pVar2 = ud2.q.f372339e;
                        ud2.r rVar = new ud2.r();
                        rVar.e(tf1Var.getInteger(2), String.valueOf(tf1Var.getInteger(2)), new x1(g2Var, size));
                        rVar.f372344a.f372315a = 0;
                        rVar.h(tf1Var.getString(3));
                        hVar.invoke(rVar);
                        ud2.q qVarA = rVar.a(textView);
                        tf1Var.getInteger(0);
                        linkedList.add(qVarA);
                    }
                }
                if (!(!linkedList.isEmpty())) {
                    textView.setVisibility(8);
                    return;
                }
                SpannableString spannableString = new SpannableString("  ");
                spannableString.setSpan(linkedList.get(0), 0, 1, 33);
                textView.setText(spannableString);
                textView.setVisibility(0);
            }
        }
    }

    public final void v(TextView textView) {
        xd2.p pVar = this.f390131f;
        if (pVar == null || textView == null) {
            return;
        }
        textView.setText(k4.G0(k4.f304092a, pVar.f422721c, pVar.f422722d, false, 4, null));
    }
}
