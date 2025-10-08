package ja2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class c extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h */
    public final di5.l f278822h;

    /* renamed from: i */
    public String f278823i;

    /* renamed from: m */
    public v72.b f278824m;

    /* renamed from: n */
    public int f278825n;

    /* renamed from: o */
    public int f278826o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, di5.l onPkMicSettingChange) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onPkMicSettingChange, "onPkMicSettingChange");
        this.f278822h = onPkMicSettingChange;
        this.f278825n = -1;
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            Point pointB = nk.b(a3.f181960a);
            int i16 = pointB.x;
            int i17 = pointB.y;
            System.nanoTime();
            boolean z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z16) {
                i17 = i17 >= i16 ? i17 : i16;
            }
            layoutParams.height = i17 / 3;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return f();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        TextView textViewE = e();
        textViewE.setEnabled(true);
        return textViewE;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.e3w;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.nhi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.scr;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.scr);
        if (weImageView != null) {
            i16 = R.id.scs;
            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.scs);
            if (constraintLayout != null) {
                i16 = R.id.sct;
                TextView textView = (TextView) q5.b.a(rootView, R.id.sct);
                if (textView != null) {
                    i16 = R.id.scu;
                    WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.scu);
                    if (weImageView2 != null) {
                        i16 = R.id.scv;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.scv);
                        if (constraintLayout2 != null) {
                            this.f278824m = new v72.b((LinearLayout) rootView, weImageView, constraintLayout, textView, weImageView2, constraintLayout2);
                            constraintLayout.setOnClickListener(this);
                            v72.b bVar = this.f278824m;
                            if (bVar != null) {
                                bVar.f379645e.setOnClickListener(this);
                                return;
                            } else {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveAnchorMicSettingsPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("Mic setting option clicked: ");
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        m2.j("FinderLiveAnchorMicSettingsPanelWidget", sb6.toString(), null);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.b bVar = this.f278824m;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = bVar.f379643c.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            m2.j("FinderLiveAnchorMicSettingsPanelWidget", "Selected ALL mic mode", null);
            w(0);
        } else {
            v72.b bVar2 = this.f278824m;
            if (bVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = bVar2.f379645e.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                m2.j("FinderLiveAnchorMicSettingsPanelWidget", "Selected FOLLOWED_ANCHORS mic mode", null);
                w(1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveAnchorMicSettingsPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() throws JSONException {
        a();
        int i16 = this.f278825n;
        if (i16 != this.f278826o) {
            qa2.s sVar = qa2.s.f334078a;
            if (i16 == 0) {
                qa2.s.d(sVar, yc2.m2.Z, this.f278823i, null, null, 12, null);
            } else if (i16 == 1) {
                qa2.s.d(sVar, yc2.m2.f434111p0, this.f278823i, null, null, 12, null);
            }
        }
        m2.j("FinderLiveAnchorMicSettingsPanelWidget", "Confirm button clicked, current: " + this.f278825n + ", old: " + this.f278826o, null);
        this.f278822h.invoke(Integer.valueOf(this.f278825n));
    }

    public final void w(int i16) {
        if (this.f278825n == i16) {
            return;
        }
        this.f278825n = i16;
        if (i16 == 0) {
            v72.b bVar = this.f278824m;
            if (bVar == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            bVar.f379642b.setVisibility(0);
            v72.b bVar2 = this.f278824m;
            if (bVar2 != null) {
                bVar2.f379644d.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        v72.b bVar3 = this.f278824m;
        if (bVar3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        bVar3.f379642b.setVisibility(8);
        v72.b bVar4 = this.f278824m;
        if (bVar4 != null) {
            bVar4.f379644d.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }
}
