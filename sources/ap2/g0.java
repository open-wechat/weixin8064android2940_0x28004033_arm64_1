package ap2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import wq4.n62;
import wq4.o00;
import yc2.p0;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class g0 extends c2 {

    /* renamed from: d */
    public final ViewGroup f8522d;

    /* renamed from: e */
    public final tb2.e f8523e;

    /* renamed from: f */
    public final ArrayList f8524f;

    /* renamed from: g */
    public di5.p f8525g;

    /* renamed from: h */
    public long f8526h;

    /* renamed from: i */
    public boolean f8527i;

    /* renamed from: m */
    public boolean f8528m;

    /* renamed from: n */
    public boolean f8529n;

    public g0(ViewGroup root, tb2.e liveData) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f8522d = root;
        this.f8523e = liveData;
        this.f8524f = new ArrayList();
        this.f8527i = true;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f8524f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        d0 holder = (d0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1n, parent, false);
        ViewGroup viewGroup = this.f8522d;
        if (viewGroup.getContext().getResources().getConfiguration().orientation == 2) {
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        } else {
            ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.cn);
        }
        kotlin.jvm.internal.o.d(viewInflate);
        return new d0(this, viewInflate);
    }

    public final void v(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 3);
        n62 n62Var = ((v0) this.f8523e.a(v0.class)).O5;
        jSONObject.put("vote_id", n62Var != null ? n62Var.getString(5) : null);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434400y1, strR, 0L, null, null, null, null, null, 252, null);
        Object obj = this.f8524f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        o00 o00Var = (o00) obj;
        o00Var.set(2, 1);
        o00Var.set(3, Integer.valueOf(o00Var.getInteger(3) + 1));
        this.f8526h++;
    }

    public final void w(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 4);
        n62 n62Var = ((v0) this.f8523e.a(v0.class)).O5;
        jSONObject.put("vote_id", n62Var != null ? n62Var.getString(5) : null);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434400y1, strR, 0L, null, null, null, null, null, 252, null);
        Object obj = this.f8524f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        o00 o00Var = (o00) obj;
        o00Var.set(2, 0);
        if (o00Var.getInteger(3) > 0) {
            o00Var.set(3, Integer.valueOf(o00Var.getInteger(3) - 1));
        }
        this.f8526h--;
    }

    public final void x(LinkedList respList, long j16, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        kotlin.jvm.internal.o.g(respList, "respList");
        this.f8529n = z17;
        this.f8527i = z16;
        boolean z26 = this.f8526h != j16;
        this.f8526h = j16;
        ArrayList arrayList = this.f8524f;
        if (arrayList.size() != respList.size() || z18) {
            arrayList.clear();
            arrayList.addAll(respList);
            notifyItemRangeChanged(0, respList.size(), Boolean.TRUE);
            return;
        }
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((o00) arrayList.get(i16)).getInteger(0) != ((o00) respList.get(i16)).getInteger(0)) {
                arrayList.clear();
                arrayList.addAll(respList);
                notifyItemRangeChanged(0, respList.size(), Boolean.TRUE);
            } else {
                if (((o00) arrayList.get(i16)).getInteger(3) != ((o00) respList.get(i16)).getInteger(3) || z26) {
                    ((o00) arrayList.get(i16)).set(3, Integer.valueOf(((o00) respList.get(i16)).getInteger(3)));
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (((o00) arrayList.get(i16)).getInteger(2) != ((o00) respList.get(i16)).getInteger(2)) {
                    ((o00) arrayList.get(i16)).set(2, Integer.valueOf(((o00) respList.get(i16)).getInteger(2)));
                    z19 = true;
                }
                if (z19) {
                    notifyItemChanged(i16, Boolean.TRUE);
                }
            }
            i16 = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0072  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r17, int r18, java.util.List r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.g0.onBindViewHolder(androidx.recyclerview.widget.h3, int, java.util.List):void");
    }
}
