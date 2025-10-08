package j72;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import md2.j4;
import org.json.JSONException;
import wq4.ws1;
import y62.wk;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f278088d;

    /* renamed from: e, reason: collision with root package name */
    public final wk f278089e;

    /* renamed from: f, reason: collision with root package name */
    public final String f278090f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f278091g;

    /* renamed from: h, reason: collision with root package name */
    public View f278092h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f278093i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f278094m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f278095n;

    /* renamed from: o, reason: collision with root package name */
    public WeImageView f278096o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f278097p;

    public a(View root, wk controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278088d = root;
        this.f278089e = controller;
        this.f278090f = controller.f432076m;
    }

    public final void a() {
        TextView textView;
        WeImageView weImageView;
        TextView textView2;
        TextView textView3;
        WeImageView weImageView2;
        ViewGroup viewGroup = this.f278091g;
        TextView textView4 = null;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) this.f278088d.findViewById(R.id.is8);
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            } else {
                viewGroup = null;
            }
        }
        this.f278091g = viewGroup;
        View viewFindViewById = this.f278092h;
        if (viewFindViewById == null) {
            if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.kpj)) == null) {
                viewFindViewById = null;
            } else {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.f278092h = viewFindViewById;
        TextView textView5 = this.f278093i;
        h12.f fVar = h12.f.f257991a;
        if (textView5 == null) {
            ViewGroup viewGroup2 = this.f278091g;
            if (viewGroup2 == null || (textView5 = (TextView) viewGroup2.findViewById(R.id.kcw)) == null) {
                textView5 = null;
            } else {
                Context context = textView5.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                h12.f.a(fVar, context, textView5, 17.0f, 0.0f, 8, null);
            }
        }
        this.f278093i = textView5;
        ImageView imageView = this.f278094m;
        if (imageView == null) {
            ViewGroup viewGroup3 = this.f278091g;
            imageView = viewGroup3 != null ? (ImageView) viewGroup3.findViewById(R.id.f42692l22) : null;
        }
        this.f278094m = imageView;
        TextView textView6 = this.f278095n;
        if (textView6 == null) {
            ViewGroup viewGroup4 = this.f278091g;
            if (viewGroup4 == null || (textView6 = (TextView) viewGroup4.findViewById(R.id.kpn)) == null) {
                textView6 = null;
            } else {
                textView6.setOnClickListener(this);
            }
        }
        this.f278095n = textView6;
        WeImageView weImageView3 = this.f278096o;
        if (weImageView3 == null) {
            ViewGroup viewGroup5 = this.f278091g;
            if (viewGroup5 == null || (weImageView3 = (WeImageView) viewGroup5.findViewById(R.id.kpo)) == null) {
                weImageView3 = null;
            } else {
                weImageView3.setOnClickListener(this);
            }
        }
        this.f278096o = weImageView3;
        TextView textView7 = this.f278097p;
        if (textView7 != null) {
            textView4 = textView7;
        } else {
            ViewGroup viewGroup6 = this.f278091g;
            if (viewGroup6 != null && (textView7 = (TextView) viewGroup6.findViewById(R.id.nfl)) != null) {
                Context context2 = textView7.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                h12.f.a(fVar, context2, textView7, 14.0f, 0.0f, 8, null);
                textView4 = textView7;
            }
        }
        this.f278097p = textView4;
        ViewGroup viewGroup7 = this.f278091g;
        if (viewGroup7 != null && (weImageView2 = (WeImageView) viewGroup7.findViewById(R.id.f42601r43)) != null) {
            ld2.d2.c(weImageView2, 3);
        }
        ViewGroup viewGroup8 = this.f278091g;
        if (viewGroup8 != null && (textView3 = (TextView) viewGroup8.findViewById(R.id.kcw)) != null) {
            ld2.d2.e(textView3, 3);
        }
        ViewGroup viewGroup9 = this.f278091g;
        if (viewGroup9 != null && (textView2 = (TextView) viewGroup9.findViewById(R.id.kpn)) != null) {
            ld2.d2.e(textView2, 3);
        }
        ViewGroup viewGroup10 = this.f278091g;
        if (viewGroup10 != null && (weImageView = (WeImageView) viewGroup10.findViewById(R.id.kpo)) != null) {
            ld2.d2.c(weImageView, 3);
        }
        ViewGroup viewGroup11 = this.f278091g;
        if (viewGroup11 == null || (textView = (TextView) viewGroup11.findViewById(R.id.nfl)) == null) {
            return;
        }
        ld2.d2.e(textView, 5);
    }

    public final void b(boolean z16, boolean z17, Integer num) {
        String str;
        if (!z16) {
            TextView textView = this.f278095n;
            if (textView != null) {
                textView.setVisibility(8);
            }
            WeImageView weImageView = this.f278096o;
            if (weImageView == null) {
                return;
            }
            weImageView.setVisibility(8);
            return;
        }
        TextView textView2 = this.f278095n;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        WeImageView weImageView2 = this.f278096o;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        t tVar = t.f278342a;
        ws1 ws1Var = this.f278089e.f432085v;
        if (ws1Var == null || (str = ws1Var.f413671d) == null) {
            str = "";
        }
        tVar.e(str, 20, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : num);
    }

    public final void c(int i16) {
        boolean zE = j4.f304079a.E();
        String str = this.f278090f;
        if (zE) {
            StringBuilder sb6 = new StringBuilder("setVisible:");
            sb6.append(i16);
            sb6.append(",participantContainner visibility:");
            ViewGroup viewGroup = this.f278091g;
            sb6.append(viewGroup != null ? Integer.valueOf(viewGroup.getVisibility()) : null);
            m2.o(str, sb6.toString(), new Object[0]);
        } else {
            StringBuilder sb7 = new StringBuilder("setVisible:");
            sb7.append(i16);
            sb7.append(",participantContainner visibility:");
            ViewGroup viewGroup2 = this.f278091g;
            sb7.append(viewGroup2 != null ? Integer.valueOf(viewGroup2.getVisibility()) : null);
            m2.j(str, sb7.toString(), null);
        }
        if (this.f278091g == null) {
            a();
        }
        ViewGroup viewGroup3 = this.f278091g;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setVisibility(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(wq4.ws1 r22) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.a.d(wq4.ws1):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultParticipantPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.kpn) && (numValueOf == null || numValueOf.intValue() != R.id.kpo)) {
            z16 = false;
        }
        wk wkVar = this.f278089e;
        if (z16) {
            t tVar = t.f278342a;
            ws1 ws1Var = wkVar.f432085v;
            if (ws1Var == null || (str = ws1Var.f413671d) == null) {
                str = "";
            }
            tVar.e(str, 21, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : 3);
            wkVar.Q3(this.f278091g);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.kpj) {
            di5.l lVar = wkVar.f432087x;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            wkVar.N3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultParticipantPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
