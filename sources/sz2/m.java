package sz2;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelRecommendUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import nt0.n8;

/* loaded from: classes.dex */
public final class m extends UIComponent implements es2.x {

    /* renamed from: d */
    public String f359907d;

    /* renamed from: e */
    public FlowLayout f359908e;

    /* renamed from: f */
    public di5.a f359909f;

    /* renamed from: g */
    public di5.l f359910g;

    /* renamed from: h */
    public boolean f359911h;

    /* renamed from: i */
    public boolean f359912i;

    /* renamed from: m */
    public int f359913m;

    /* renamed from: n */
    public int f359914n;

    /* renamed from: o */
    public final oh5.g f359915o;

    /* renamed from: p */
    public final ArrayList f359916p;

    /* renamed from: q */
    public final ArrayList f359917q;

    /* renamed from: r */
    public final ArrayList f359918r;

    /* renamed from: s */
    public final ArrayList f359919s;

    /* renamed from: t */
    public boolean f359920t;

    /* renamed from: u */
    public Set f359921u;

    /* renamed from: v */
    public long f359922v;

    /* renamed from: w */
    public final q3 f359923w;

    /* renamed from: x */
    public boolean f359924x;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359915o = oh5.h.a(new j(activity));
        this.f359916p = new ArrayList();
        this.f359917q = new ArrayList();
        this.f359918r = new ArrayList();
        this.f359919s = new ArrayList();
        this.f359921u = new HashSet();
        this.f359923w = new q3(Looper.getMainLooper());
    }

    public final void B3(ArrayList arrayList, int i16) {
        this.f359914n = i16;
        if (arrayList != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "deal label result: " + arrayList, null);
            ArrayList arrayList2 = this.f359917q;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            this.f359919s.clear();
        }
        I3();
        di5.a aVar = this.f359909f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final String C3() {
        return (String) ((oh5.n) this.f359915o).getValue();
    }

    public final boolean D3() {
        return this.f359919s.size() > 0;
    }

    public final void E3(String userName, boolean z16, FlowLayout flowLayout, di5.a onRecommendTagSelect) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(onRecommendTagSelect, "onRecommendTagSelect");
        this.f359907d = userName;
        this.f359911h = z16;
        this.f359908e = flowLayout;
        if (flowLayout != null) {
            flowLayout.setVisibility(0);
        }
        this.f359909f = onRecommendTagSelect;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "init " + userName + ", stranger: " + z16, null);
        G3();
    }

    public final void F3() {
        if (this.f359911h) {
            v9 v9VarG0 = ((x9) n8.b().C()).G0(this.f359907d);
            lz2.b bVarA = lz2.a.a();
            ArrayList arrayList = this.f359917q;
            String strH = ((kz2.b) bVarA).h(arrayList);
            if (x8.K0(strH)) {
                v9VarG0.field_contactLabels = "";
                ((x9) n8.b().C()).replace(v9VarG0);
            } else {
                v9VarG0.field_contactLabels = strH;
                if (x8.K0(v9VarG0.field_encryptUsername)) {
                    v9VarG0.field_encryptUsername = this.f359907d;
                }
                ((x9) n8.b().C()).replace(v9VarG0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "saveStrangerLabel: " + arrayList, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G3() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sz2.m.G3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    @Override // es2.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H0(fs2.u r19) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sz2.m.H0(fs2.u):void");
    }

    public final void I3() {
        TextView textView;
        StringBuilder sb6 = new StringBuilder("showRecommendByChatroom start, chatroom labels: ");
        ArrayList arrayList = this.f359916p;
        sb6.append(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", sb6.toString(), null);
        FlowLayout flowLayout = this.f359908e;
        if (flowLayout != null) {
            flowLayout.removeAllViews();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!this.f359917q.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List<String> listI0 = ph5.n0.I0(arrayList2, 3);
        if (this.f359908e == null) {
            di5.l lVar = this.f359910g;
            if (lVar != null) {
                lVar.invoke(listI0);
                return;
            }
            return;
        }
        int i16 = 0;
        for (String str : listI0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e1_, (ViewGroup) null);
            if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R.id.u3_)) != null) {
                textView.setText(str);
                oj.o0(textView.getPaint(), 0.8f);
                textView.setSingleLine();
            }
            FlowLayout flowLayout2 = this.f359908e;
            if (flowLayout2 != null) {
                if (viewInflate != null) {
                    viewInflate.setOnClickListener(new k(this, str, flowLayout2, viewInflate));
                }
                flowLayout2.addView(viewInflate);
                i16++;
            }
        }
        if (i16 == 0) {
            FlowLayout flowLayout3 = this.f359908e;
            if (flowLayout3 != null) {
                flowLayout3.setVisibility(8);
            }
            this.f359912i = true;
        } else if (!this.f359924x) {
            this.f359924x = true;
            ah0.v.J(null, new i(i16, this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "showRecommendByChatroom end, total shown labels: " + i16, null);
    }

    public final void J3(int i16, Intent intent, boolean z16, ArrayList labels) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(labels, "labels");
        intent.putExtra("Contact_ReportSessionId", C3());
        if (z16) {
            intent.putStringArrayListExtra("label_str_list", labels);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "[startContactLabelUI]: jumpDirectly: " + labels, null);
            this.f359920t = true;
            this.f359912i = true;
            FlowLayout flowLayout = this.f359908e;
            if (flowLayout != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "hide recommend labels for jumpDirectly", null);
                flowLayout.setVisibility(8);
            }
        } else {
            ArrayList arrayList = this.f359917q;
            intent.putStringArrayListExtra("label_str_list", new ArrayList<>(arrayList));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "[startContactLabelUI]: " + arrayList, null);
        }
        intent.putExtra("label_username", this.f359907d);
        String str = this.f359907d;
        if (str != null) {
            com.tencent.mm.plugin.profile.half_screen.l1 l1Var = com.tencent.mm.plugin.profile.half_screen.l1.f144731a;
            Activity context = getContext();
            Integer numValueOf = Integer.valueOf(i16);
            kotlin.jvm.internal.o.g(context, "context");
            l1Var.a(intent, context, str, ContactLabelRecommendUI.class, numValueOf, false);
        }
        ah0.v.J(null, new l(this));
    }

    public final List K3(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        ArrayList arrayList = this.f359918r;
        arrayList.clear();
        arrayList.addAll(list);
        ArrayList arrayList2 = this.f359917q;
        arrayList2.clear();
        arrayList2.addAll(list);
        ArrayList arrayList3 = this.f359919s;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!list.contains((String) obj)) {
                arrayList4.add(obj);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        arrayList2.addAll(arrayList3);
        StringBuilder sb6 = new StringBuilder("updateTv: ");
        sb6.append(this.f359911h ? "stranger" : "contact");
        sb6.append('=');
        sb6.append(list);
        sb6.append(", save=");
        sb6.append(arrayList3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", sb6.toString(), null);
        return arrayList2;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        String str;
        FlowLayout flowLayout = this.f359908e;
        if ((!(flowLayout != null && flowLayout.getVisibility() == 0) && this.f359910g == null) || this.f359920t || this.f359911h || (str = this.f359907d) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "set in black list: ".concat(str), null);
        this.f359921u.add(str);
        Set blackList = this.f359921u;
        kotlin.jvm.internal.o.g(blackList, "blackList");
        r4.H("MMKV_Name_ShowOuterRecommendLabels").putStringSet("MMKV_Key_ShowOuterRecommendLabels", blackList);
    }
}
