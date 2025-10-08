package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.vr2;
import wq4.xr2;

/* loaded from: classes2.dex */
public final class v4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final int f118515d;

    /* renamed from: e */
    public boolean f118516e;

    /* renamed from: f */
    public int f118517f;

    /* renamed from: g */
    public final /* synthetic */ FinderTopicSearchUI f118518g;

    public v4(FinderTopicSearchUI finderTopicSearchUI, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 4 : i16;
        this.f118518g = finderTopicSearchUI;
        this.f118515d = i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int i16 = this.f118515d;
        FinderTopicSearchUI finderTopicSearchUI = this.f118518g;
        if (i16 == 3 && finderTopicSearchUI.f118157m.size() != 0) {
            this.f118517f = 0;
            this.f118516e = false;
            Iterator it = finderTopicSearchUI.f118157m.iterator();
            while (it.hasNext()) {
                vr2 vr2Var = (vr2) ((xr2) it.next()).getCustom(0);
                boolean z16 = vr2Var != null && vr2Var.getInteger(5) > 0;
                this.f118516e = z16;
                if (!z16) {
                    break;
                }
                this.f118517f++;
            }
            if (this.f118516e) {
                return this.f118517f == finderTopicSearchUI.f118157m.size() ? finderTopicSearchUI.f118157m.size() : finderTopicSearchUI.f118157m.size() + 2;
            }
        }
        return finderTopicSearchUI.f118157m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (this.f118515d != 4 || !this.f118516e || this.f118517f == this.f118518g.f118157m.size()) {
            return 3;
        }
        if (i16 == 0) {
            return 1;
        }
        return i16 == this.f118517f + 1 ? 2 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        v(holder, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderTopicSearchUI finderTopicSearchUI = this.f118518g;
        if (i16 == 3) {
            AppCompatActivity context = finderTopicSearchUI.getContext();
            kotlin.jvm.internal.o.d(context);
            View viewInflate = context.getLayoutInflater().inflate(R.layout.aj4, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new u2(viewInflate, false, false, false, 14, null);
        }
        AppCompatActivity context2 = finderTopicSearchUI.getContext();
        kotlin.jvm.internal.o.d(context2);
        View viewInflate2 = context2.getLayoutInflater().inflate(R.layout.b5j, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new u4(finderTopicSearchUI, viewInflate2);
    }

    public final void v(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String string;
        boolean z16 = h3Var instanceof u4;
        FinderTopicSearchUI finderTopicSearchUI = this.f118518g;
        if (z16) {
            if (getItemViewType(i16) == 1) {
                ((u4) h3Var).f118478d.setText(finderTopicSearchUI.getString(R.string.cqb));
                return;
            } else {
                ((u4) h3Var).f118478d.setText(finderTopicSearchUI.getString(R.string.cqd));
                return;
            }
        }
        xr2 xr2Var = (this.f118515d == 4 && this.f118516e && this.f118517f != finderTopicSearchUI.f118157m.size()) ? i16 < this.f118517f + 1 ? (xr2) finderTopicSearchUI.f118157m.get(i16 - 1) : (xr2) finderTopicSearchUI.f118157m.get(i16 - 2) : (xr2) finderTopicSearchUI.f118157m.get(i16);
        kotlin.jvm.internal.o.d(xr2Var);
        vr2 vr2Var = (vr2) xr2Var.getCustom(0);
        if (vr2Var == null || (string = vr2Var.getString(0)) == null) {
            string = "";
        }
        HashMap map = finderTopicSearchUI.f118161q;
        if (!map.containsKey(string)) {
            e0 e0Var = new e0();
            e0Var.f118228b = string;
            e0Var.f118227a = i16;
            e0Var.f118229c = 1;
            e0Var.f118230d = System.currentTimeMillis();
            map.put(string, e0Var);
            if (map.size() % 30 == 0) {
                finderTopicSearchUI.N6(false);
            }
        }
        vr2 vr2Var2 = (vr2) xr2Var.getCustom(0);
        if (vr2Var2 != null) {
            TextView textView = (TextView) h3Var.itemView.findViewById(R.id.gbc);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = h3Var.itemView.getContext();
            String string2 = vr2Var2.getString(0);
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
            ((TextView) h3Var.itemView.findViewById(R.id.gbb)).setText(h3Var.itemView.getContext().getString(R.string.er4, com.tencent.mm.plugin.finder.assist.w2.g(2, vr2Var2.getInteger(2))));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(holder, i16);
    }
}
