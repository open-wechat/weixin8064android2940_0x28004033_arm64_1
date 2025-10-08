package xq0;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class ma implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f426557d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f426558e;

    /* renamed from: f, reason: collision with root package name */
    public final z f426559f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f426560g;

    /* renamed from: h, reason: collision with root package name */
    public x9 f426561h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f426562i;

    /* renamed from: m, reason: collision with root package name */
    public volatile ji5.k f426563m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f426564n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f426565o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f426566p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f426567q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f426568r;

    public ma(RecyclerView templateListRv, TextView selectedTemplateNameTv, z controller) {
        kotlin.jvm.internal.o.g(templateListRv, "templateListRv");
        kotlin.jvm.internal.o.g(selectedTemplateNameTv, "selectedTemplateNameTv");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f426557d = templateListRv;
        this.f426558e = selectedTemplateNameTv;
        this.f426559f = controller;
        this.f426561h = new z9(0);
        this.f426562i = new ArrayList();
        this.f426563m = new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f426566p = true;
        this.f426567q = oh5.h.b(oh5.i.f319905f, new ia(this));
        this.f426568r = true;
    }

    public static final void a(ma maVar) {
        x9 x9Var = maVar.f426561h;
        z9 z9Var = x9Var instanceof z9 ? (z9) x9Var : null;
        if (z9Var == null) {
            return;
        }
        x9Var.f426838h = null;
        maVar.f426560g = null;
        int i16 = z9Var.f426834d;
        z9Var.f426834d = 0;
        v9 v9Var = v9.f426783e;
        z9Var.notifyItemChanged(i16, v9Var);
        z9Var.notifyItemChanged(0, v9Var);
        TextView textView = maVar.f426558e;
        textView.setText("");
        textView.setVisibility(8);
    }

    public final void b(String str, boolean z16) {
        int i16 = 0;
        boolean z17 = str == null || str.length() == 0;
        RecyclerView recyclerView = this.f426557d;
        if (z17 || kotlin.jvm.internal.o.b(str, "kEmptyTemplateId")) {
            if (this.f426560g != null) {
                recyclerView.post(new ja(this));
                return;
            }
            return;
        }
        x9 x9Var = this.f426561h;
        Iterator it = x9Var.f426836f.iterator();
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, str)) {
                break;
            } else {
                i16++;
            }
        }
        recyclerView.post(new ka(this, x9Var.x(i16), z16));
    }

    public final void c(int i16) {
        this.f426561h.f426838h = null;
        this.f426560g = Integer.valueOf(i16);
        x9 x9Var = this.f426561h;
        int i17 = x9Var.f426834d;
        x9Var.f426834d = x9Var.x(i16);
        v9 v9Var = v9.f426783e;
        x9Var.notifyItemChanged(i17, v9Var);
        x9Var.notifyItemChanged(x9Var.f426834d, v9Var);
        String str = ((hi3.o) this.f426562i.get(i16)).f261958c;
        TextView textView = this.f426558e;
        textView.setText(str);
        textView.setVisibility(0);
    }

    @Override // ki3.r2
    public void onPause() {
        this.f426560g = null;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        x9 x9Var = this.f426561h;
        ga gaVar = new ga(this);
        x9Var.getClass();
        x9Var.f426837g = gaVar;
        x9 x9Var2 = this.f426561h;
        z9 z9Var = x9Var2 instanceof z9 ? (z9) x9Var2 : null;
        if (z9Var != null) {
            z9Var.f426873i = new ha(this);
        }
        RecyclerView recyclerView = this.f426557d;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.f426561h);
        recyclerView.N(new ca());
        sj.a(this.f426558e);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f426566p) {
            RecyclerView recyclerView = this.f426557d;
            if (i16 != 0) {
                if (recyclerView.getVisibility() == 0) {
                    kw4.a.c(this.f426557d, 0, 0L, null, 7, null);
                }
            } else if (recyclerView.getVisibility() == 4 || recyclerView.getVisibility() == 8) {
                kw4.a.b(this.f426557d, 0.0f, 0L, null, 7, null);
            }
        }
    }
}
