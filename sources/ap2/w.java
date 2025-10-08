package ap2;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.n0;

/* loaded from: classes6.dex */
public final class w extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f8565d;

    /* renamed from: e, reason: collision with root package name */
    public final List f8566e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8567f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8568g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8569h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8570i;

    /* renamed from: m, reason: collision with root package name */
    public final int f8571m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f8572n;

    /* renamed from: o, reason: collision with root package name */
    public int f8573o;

    /* renamed from: p, reason: collision with root package name */
    public int f8574p;

    /* renamed from: q, reason: collision with root package name */
    public di5.l f8575q;

    /* renamed from: r, reason: collision with root package name */
    public di5.l f8576r;

    /* renamed from: s, reason: collision with root package name */
    public final Map f8577s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8578t;

    /* renamed from: u, reason: collision with root package name */
    public final v f8579u;

    public w(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f8565d = context;
        this.f8566e = Collections.synchronizedList(new ArrayList());
        this.f8567f = 50;
        this.f8568g = 24;
        this.f8569h = 60;
        this.f8570i = 1;
        this.f8571m = 2;
        this.f8573o = 2;
        this.f8574p = -1;
        this.f8577s = new HashMap();
        this.f8579u = new v(this);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f8566e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((r) this.f8566e.get(i16)).f8558c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16, List payloads) {
        View view;
        EditText editText;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Object objX = n0.X(payloads);
        if (!(objX instanceof Integer) || !kotlin.jvm.internal.o.b(objX, Integer.valueOf(i16))) {
            onBindViewHolder(holder, i16);
            return;
        }
        q qVar = holder instanceof q ? (q) holder : null;
        if (qVar == null || (view = qVar.itemView) == null || (editText = (EditText) view.findViewById(R.id.p9w)) == null) {
            return;
        }
        editText.requestFocus();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1r, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new h(this, viewInflate);
        }
        if (i16 == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1k, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new j(this, viewInflate2);
        }
        if (i16 != 2) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1o, parent, false);
            kotlin.jvm.internal.o.d(viewInflate3);
            return new q(this, viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1o, parent, false);
        kotlin.jvm.internal.o.d(viewInflate4);
        return new q(this, viewInflate4);
    }

    public final void v() {
        List dataList = this.f8566e;
        kotlin.jvm.internal.o.f(dataList, "dataList");
        Iterator it = dataList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!(((r) it.next()).f8556a.length() == 0)) {
                i16++;
            }
        }
        di5.l lVar = this.f8576r;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(i16 >= 2));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        int itemViewType = holder.getItemViewType();
        o3 o3Var = o3.MODE_CHINESE_AS_2;
        if (itemViewType == 0) {
            h hVar = holder instanceof h ? (h) holder : null;
            if (hVar != null) {
                View itemView = holder.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                LinearLayout linearLayout = (LinearLayout) itemView.findViewById(R.id.p_7);
                TextView textView = (TextView) itemView.findViewById(R.id.p_8);
                EditText editText = (EditText) itemView.findViewById(R.id.p_a);
                FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.p_9);
                TextView textView2 = (TextView) itemView.findViewById(R.id.p__);
                kotlin.jvm.internal.o.d(textView);
                sj.a(textView);
                w wVar = hVar.f8530d;
                linearLayout.setOnClickListener(new d(itemView, wVar, i16, textView));
                InputFilter[] inputFilterArr = {new t(wVar), new u(wVar.f8569h, o3Var)};
                if (editText != null) {
                    editText.setFilters(inputFilterArr);
                }
                editText.setOnFocusChangeListener(new e(itemView, wVar));
                v vVar = wVar.f8579u;
                editText.removeTextChangedListener(vVar);
                editText.addTextChangedListener(vVar);
                frameLayout.setOnClickListener(new g(wVar, itemView, textView2, i16));
                return;
            }
            return;
        }
        if (itemViewType == 1) {
            j jVar = holder instanceof j ? (j) holder : null;
            if (jVar != null) {
                View itemView2 = holder.itemView;
                kotlin.jvm.internal.o.f(itemView2, "itemView");
                ConstraintLayout constraintLayout = (ConstraintLayout) itemView2.findViewById(R.id.p9u);
                constraintLayout.setOnClickListener(new i(i16, jVar.f8535d, constraintLayout, (TextView) itemView2.findViewById(R.id.p9z)));
                return;
            }
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        q qVar = holder instanceof q ? (q) holder : null;
        if (qVar != null) {
            View itemView3 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView3, "itemView");
            WeImageView weImageView = (WeImageView) itemView3.findViewById(R.id.p9v);
            EditText editText2 = (EditText) itemView3.findViewById(R.id.p9w);
            w wVar2 = qVar.f8555d;
            editText2.removeTextChangedListener((TextWatcher) ((HashMap) wVar2.f8577s).get(Integer.valueOf(itemView3.hashCode())));
            a aVar = new a(wVar2);
            aVar.f8486d = i16;
            ((HashMap) wVar2.f8577s).put(Integer.valueOf(itemView3.hashCode()), aVar);
            editText2.addTextChangedListener(aVar);
            List list = wVar2.f8566e;
            editText2.setText(((r) list.get(i16)).f8556a);
            weImageView.setOnClickListener(new k(wVar2, i16, editText2, itemView3));
            editText2.setFocusable(true);
            editText2.setFocusableInTouchMode(true);
            editText2.setCursorVisible(true);
            editText2.setFilters(new InputFilter[]{new t(wVar2), new u(wVar2.f8568g, o3Var)});
            editText2.setOnEditorActionListener(new l(wVar2, i16, editText2));
            editText2.setOnFocusChangeListener(new o(itemView3, wVar2, editText2, i16));
            if (wVar2.f8574p == i16 && i16 == list.size() - 2) {
                editText2.requestFocus();
                wVar2.f8574p = -1;
            } else if (i16 == 1 && ((r) list.get(i16)).f8558c == 2 && wVar2.f8572n) {
                itemView3.postDelayed(new p(editText2, wVar2), 300L);
            }
        }
    }
}
