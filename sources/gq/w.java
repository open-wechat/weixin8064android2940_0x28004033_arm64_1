package gq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class w extends c2 {

    /* renamed from: d */
    public final dq.h f255275d;

    /* renamed from: e */
    public final dq.x0 f255276e;

    /* renamed from: f */
    public final n0 f255277f;

    /* renamed from: g */
    public final n0 f255278g;

    /* renamed from: h */
    public final s65.f0 f255279h;

    /* renamed from: i */
    public final String f255280i;

    /* renamed from: m */
    public final ArrayList f255281m;

    /* renamed from: n */
    public final v2 f255282n;

    /* renamed from: o */
    public j0 f255283o;

    /* renamed from: p */
    public com.tencent.mm.pluginsdk.ui.k0 f255284p;

    public w(dq.h config, dq.x0 lifeCycle, n0 smileyItemSize, n0 emojiItemSize, s65.f0 indicatorWrapper) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(lifeCycle, "lifeCycle");
        kotlin.jvm.internal.o.g(smileyItemSize, "smileyItemSize");
        kotlin.jvm.internal.o.g(emojiItemSize, "emojiItemSize");
        kotlin.jvm.internal.o.g(indicatorWrapper, "indicatorWrapper");
        this.f255275d = config;
        this.f255276e = lifeCycle;
        this.f255277f = smileyItemSize;
        this.f255278g = emojiItemSize;
        this.f255279h = indicatorWrapper;
        this.f255280i = "MicroMsg.EmojiPanelGroupAdapter";
        this.f255281m = new ArrayList();
        v2 v2Var = new v2();
        this.f255282n = v2Var;
        v2Var.e(0, 50);
        v2Var.e(1, 30);
        v2Var.e(2, 3);
        v2Var.e(3, 1);
        v2Var.e(4, 2);
        v2Var.e(5, 3);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f255281m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return this.f255281m.get(i16) instanceof dq.c1 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        t holder = (t) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f255281m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.i((dq.t0) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.a6v, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new v(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.a6u, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new u(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        t holder = (t) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        holder.j();
    }
}
