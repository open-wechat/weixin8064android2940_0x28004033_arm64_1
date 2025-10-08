package ps2;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import ph5.n0;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class b0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f330508d;

    /* renamed from: e, reason: collision with root package name */
    public String f330509e;

    /* renamed from: f, reason: collision with root package name */
    public long f330510f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f330511g;

    /* renamed from: h, reason: collision with root package name */
    public long f330512h;

    /* renamed from: i, reason: collision with root package name */
    public int f330513i;

    /* renamed from: m, reason: collision with root package name */
    public String f330514m;

    /* renamed from: n, reason: collision with root package name */
    public String f330515n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f330516o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f330517p;

    /* renamed from: q, reason: collision with root package name */
    public hl.w f330518q;

    /* renamed from: r, reason: collision with root package name */
    public final u f330519r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f330508d = "MicroMsg.FTS.FTSRelevantSearchFooterUIC";
        this.f330509e = "";
        this.f330511g = new LinkedList();
        this.f330513i = 10;
        this.f330514m = "";
        this.f330515n = "";
        this.f330519r = new u(false);
    }

    public static final void I3(b0 b0Var, String str, long j16, LinkedList linkedList, boolean z16, String str2, boolean z17, boolean z18) {
        ft4.f stateCenter;
        String str3;
        String str4;
        CharSequence charSequenceG;
        char c16;
        hl.w wVar = b0Var.f330518q;
        if (wVar != null) {
            if (!x8.K0(str2)) {
                if (wVar.f263022e == null) {
                    wVar.f263022e = (TextView) wVar.f263018a.findViewById(R.id.ltq);
                }
                wVar.f263022e.setText(str2);
            }
            wVar.a().removeAllViews();
            boolean z19 = false;
            if (qy1.d.g().i("clicfg_search_global_fts_sug_disable_raw_sug", 0, true, false) == 1 && z18) {
                return;
            }
            if (!z16) {
                hl.w wVar2 = b0Var.f330518q;
                LinearLayout linearLayoutB = wVar2 != null ? wVar2.b() : null;
                if (linearLayoutB == null) {
                    return;
                }
                linearLayoutB.setVisibility(8);
                return;
            }
            hl.w wVar3 = b0Var.f330518q;
            LinearLayout linearLayoutB2 = wVar3 != null ? wVar3.b() : null;
            if (linearLayoutB2 != null) {
                linearLayoutB2.setVisibility(0);
            }
            LinkedList linkedList2 = new LinkedList();
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x46 x46Var = (x46) obj;
                if (!b0Var.f330516o || i16 < b0Var.f330513i) {
                    gk0 gk0Var = new gk0();
                    gk0Var.f399999f = j16;
                    gk0Var.f399998e = i16;
                    gk0Var.f399997d = x46Var;
                    linkedList2.add(gk0Var);
                }
                i16 = i17;
            }
            if (linkedList2.isEmpty()) {
                gk0 gk0Var2 = new gk0();
                gk0Var2.f399999f = j16;
                gk0Var2.f399998e = 0;
                x46 x46Var2 = new x46();
                x46Var2.f414009d = str;
                x46Var2.f414010e = "LocalRelevantQuery";
                x46Var2.f414013h = 1;
                gk0Var2.f399997d = x46Var2;
                linkedList2.add(gk0Var2);
            }
            Activity context = b0Var.getContext();
            String str5 = "context";
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Class<ns2.g> cls = ns2.g.class;
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(cls);
            String str6 = "get(...)";
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            if (((ns2.g) c1VarA).R3() && !linkedList2.isEmpty()) {
                x46 x46Var3 = ((gk0) n0.V(linkedList2)).f399997d;
                if (kotlin.jvm.internal.o.b(x46Var3 != null ? x46Var3.f414009d : null, str)) {
                    m2.j(b0Var.f330508d, "[fts] removeSugItemEqualToQueryAtFirstIfNeeded: " + str, null);
                    linkedList2.removeFirst();
                }
            }
            String str7 = "";
            b0Var.f330515n = "";
            Activity context2 = b0Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA2 = zVar.a((AppCompatActivity) context2).a(cls);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            boolean zR3 = ((ns2.g) c1VarA2).R3();
            int i18 = 0;
            for (Object obj2 : linkedList2) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                gk0 gk0Var3 = (gk0) obj2;
                View viewInflate = LayoutInflater.from(b0Var.getActivity()).inflate(R.layout.bcx, wVar.a(), z19);
                Activity context3 = b0Var.getContext();
                kotlin.jvm.internal.o.g(context3, str5);
                d05.z zVar2 = d05.z.f207384a;
                if (!(context3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA3 = zVar2.a((AppCompatActivity) context3).a(cls);
                kotlin.jvm.internal.o.f(c1VarA3, str6);
                ns2.g gVar = (ns2.g) c1VarA3;
                if (zR3) {
                    kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
                    str3 = str6;
                    viewInflate.setPadding(is4.a.h(context3, R.dimen.f36490c9), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
                } else {
                    str3 = str6;
                }
                WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.f40000se4);
                weImageView.setVisibility(zR3 ? 0 : 8);
                ((WeImageView) viewInflate.findViewById(R.id.f39999d15)).setVisibility(zR3 ? 8 : 0);
                weImageView.setOnClickListener(new a0(gVar, gk0Var3));
                x46 x46Var4 = gk0Var3.f399997d;
                if (x8.K0(x46Var4 != null ? x46Var4.f414017o : null)) {
                    x46 x46Var5 = gk0Var3.f399997d;
                    if (x46Var5 == null || (str4 = x46Var5.f414009d) == null) {
                        str4 = str7;
                    }
                    charSequenceG = es2.q.d(fs2.i.c(str4, fs2.q.b(str, false), false, false)).f233078a;
                } else {
                    x46 x46Var6 = gk0Var3.f399997d;
                    charSequenceG = es2.q.g(x46Var6 != null ? x46Var6.f414017o : null);
                }
                ((TextView) viewInflate.findViewById(R.id.ltk)).setText(charSequenceG);
                if (i18 == linkedList.size() - 1) {
                    View viewFindViewById = viewInflate.findViewById(R.id.lt8);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    c16 = '\b';
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "buildRelevantFooter", "(Ljava/lang/String;JLjava/util/LinkedList;ZLjava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "buildRelevantFooter", "(Ljava/lang/String;JLjava/util/LinkedList;ZLjava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    c16 = '\b';
                    View viewFindViewById2 = viewInflate.findViewById(R.id.lt8);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "buildRelevantFooter", "(Ljava/lang/String;JLjava/util/LinkedList;ZLjava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC", "buildRelevantFooter", "(Ljava/lang/String;JLjava/util/LinkedList;ZLjava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                String str8 = str3;
                String str9 = str7;
                Class<ns2.g> cls2 = cls;
                String str10 = str5;
                viewInflate.setOnClickListener(new v(b0Var, str, j16, gk0Var3, i18, z17));
                viewInflate.setTag(gk0Var3);
                wVar.a().addView(viewInflate);
                String str11 = b0Var.f330515n;
                if (!(str11 == null || str11.length() == 0)) {
                    b0Var.f330515n += '|';
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(b0Var.f330515n);
                x46 x46Var7 = gk0Var3.f399997d;
                sb6.append(x46Var7 != null ? x46Var7.f414009d : null);
                b0Var.f330515n = sb6.toString();
                i18 = i19;
                str6 = str8;
                str7 = str9;
                cls = cls2;
                str5 = str10;
                z19 = false;
            }
            BaseMvvmActivity baseMvvmActivityC3 = b0Var.C3();
            if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
                return;
            }
            stateCenter.v(new tc0.i(str, j16, linkedList));
        }
    }

    public final void J3(String str, long j16, boolean z16, Boolean bool) {
        m2.j(this.f330508d, "[fts][sug] footer onStartSearch: " + str + ", " + j16 + ", " + z16 + ", " + bool, null);
        hl.w wVar = this.f330518q;
        if (wVar != null) {
            wVar.a().removeAllViews();
            hl.w wVar2 = this.f330518q;
            LinearLayout linearLayoutB = wVar2 != null ? wVar2.b() : null;
            if (linearLayoutB != null) {
                linearLayoutB.setVisibility(8);
            }
        }
        synchronized (this.f330519r) {
            this.f330519r.f330559a = false;
        }
        this.f330517p = false;
        this.f330511g = new LinkedList();
        this.f330513i = 10;
        this.f330514m = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(java.lang.String r41, wq4.gk0 r42, int r43, boolean r44) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ps2.b0.K3(java.lang.String, wq4.gk0, int, boolean):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new y(this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.o0(getActivity(), new z(this));
        }
    }
}
