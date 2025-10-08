package y54;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.t1;
import com.tencent.mm.sdk.platformtools.m2;
import ia0.f1;
import ja0.k0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import s44.m0;
import t54.c0;

/* loaded from: classes9.dex */
public final class c extends r {

    /* renamed from: e, reason: collision with root package name */
    public final m0 f430101e;

    /* renamed from: f, reason: collision with root package name */
    public final String f430102f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f430103g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f430104h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f430105i;

    public c(m0 m0Var, String str, ArrayList likeList, Context context, boolean z16) {
        o.g(likeList, "likeList");
        o.g(context, "context");
        this.f430101e = m0Var;
        this.f430102f = str;
        this.f430103g = likeList;
        this.f430104h = context;
        this.f430105i = z16;
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        ViewGroup.LayoutParams layoutParams;
        o.g(recyclerView, "recyclerView");
        o.g(convertView, "convertView");
        int height = recyclerView.getHeight();
        if (height != 0 && (layoutParams = convertView.getLayoutParams()) != null) {
            layoutParams.height = height - is4.a.b(recyclerView.getContext(), 1);
            convertView.setLayoutParams(layoutParams);
        }
        return new s0(convertView);
    }

    @Override // c75.r
    public int e() {
        return R.layout.dx7;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Object objM311constructorimpl;
        b item = (b) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        holder.toString();
        item.toString();
        Objects.toString(list);
        Object obj = holder.f20434h;
        t1 t1Var = obj instanceof t1 ? (t1) obj : null;
        if (t1Var != null) {
            t1Var.setTag(R.id.nwq, Integer.valueOf(i16));
        }
        if (t1Var != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                c0.f361611a.a(t1Var);
                objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(objM311constructorimpl)) {
                m2.e(t1Var.f164331h, "forceRemoveListenDBNotify: e:" + Result.m314exceptionOrNullimpl(objM311constructorimpl), null);
            }
        }
        if (t1Var != null) {
            t1Var.k(item.f430100d);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        recyclerView.toString();
        holder.toString();
        View view = holder.itemView;
        o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        k0 k0Var = (k0) n0.c(k0.class);
        Context context = recyclerView.getContext();
        String str = this.f430102f;
        ArrayList arrayList = this.f430103g;
        m0 m0Var = this.f430101e;
        Boolean boolValueOf = Boolean.valueOf(this.f430105i);
        ((f1) k0Var).getClass();
        o.g(context, "context");
        t1 t1Var = new t1(context, null, m0Var, str, arrayList, boolValueOf != null ? boolValueOf.booleanValue() : false, 2, null);
        frameLayout.addView(t1Var, 0);
        holder.f20434h = t1Var;
        ViewGroup.LayoutParams layoutParams = t1Var.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
        holder.toString();
    }
}
