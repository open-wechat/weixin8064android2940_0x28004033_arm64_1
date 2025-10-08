package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qb2.ee;

/* loaded from: classes3.dex */
public final class g1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f318169d;

    /* renamed from: e */
    public final String f318170e;

    /* renamed from: f */
    public final String f318171f;

    /* renamed from: g */
    public final String f318172g;

    /* renamed from: h */
    public final String f318173h;

    /* renamed from: i */
    public final ArrayList f318174i;

    /* renamed from: m */
    public final int f318175m;

    /* renamed from: n */
    public final int f318176n;

    /* renamed from: o */
    public di5.l f318177o;

    /* renamed from: p */
    public di5.q f318178p;

    /* renamed from: q */
    public di5.l f318179q;

    /* renamed from: r */
    public int f318180r;

    /* renamed from: s */
    public boolean f318181s;

    /* renamed from: t */
    public boolean f318182t;

    /* renamed from: u */
    public boolean f318183u;

    /* renamed from: v */
    public boolean f318184v;

    /* renamed from: w */
    public di5.a f318185w;

    public g1(Context context, tb2.e liveData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f318169d = context;
        this.f318170e = "FinderLiveAnchorSingSongAddAdapter";
        this.f318171f = "save_str";
        this.f318172g = "PAY_LOAD_EMOJI_TIPS_SHOW";
        this.f318173h = "PAY_LOAD_EMOJI_TIPS_HIDE";
        this.f318174i = new ArrayList();
        this.f318175m = 100;
        this.f318176n = 30;
        this.f318180r = -1;
        this.f318181s = true;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f318174i.size();
        md2.k4.f304092a.M2(this.f318170e, "getItemCount " + size);
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.an1, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new u0(this, viewInflate);
    }

    public final boolean v(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = this.f318180r;
        if (i16 != -1) {
            ArrayList arrayList = this.f318174i;
            if (i16 <= arrayList.size() - 1) {
                int i17 = 0;
                for (Object obj : arrayList) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    ee eeVar = (ee) obj;
                    int i19 = this.f318180r;
                    if (i19 != i17 && kotlin.jvm.internal.o.b(eeVar.f334311a, ((ee) arrayList.get(i19)).f334311a)) {
                        if (eeVar.f334311a.length() > 0) {
                            tw4.u7.g(context, context.getResources().getString(R.string.efe));
                            int i26 = this.f318180r;
                            notifyItemChanged(i26, Integer.valueOf(i26));
                            return false;
                        }
                    }
                    i17 = i18;
                }
                return true;
            }
        }
        this.f318180r = -1;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0279  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(od2.u0 r27, int r28) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.g1.onBindViewHolder(od2.u0, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        u0 holder = (u0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        for (Object obj : payloads) {
            boolean z16 = obj instanceof Integer;
            EditText editText = holder.f318597h;
            if (z16 && z16 && i16 == ((Number) obj).intValue()) {
                this.f318183u = true;
                this.f318182t = true;
                editText.postDelayed(new d1(holder), 300L);
            }
            boolean z17 = obj instanceof Boolean;
            ArrayList arrayList = this.f318174i;
            if (z17 && kotlin.jvm.internal.o.b(obj, Boolean.TRUE)) {
                if (editText.hasFocus()) {
                    ee eeVar = (ee) arrayList.get(i16);
                    String string = wk5.n0.q0(editText.getEditableText().toString()).toString();
                    eeVar.getClass();
                    kotlin.jvm.internal.o.g(string, "<set-?>");
                    eeVar.f334311a = string;
                    editText.clearFocus();
                }
                di5.a aVar = this.f318185w;
                if (aVar != null) {
                    aVar.invoke();
                }
                this.f318185w = null;
            }
            boolean z18 = obj instanceof String;
            if (z18 && kotlin.jvm.internal.o.b(obj, this.f318171f)) {
                if (this.f318180r == i16) {
                    ee eeVar2 = (ee) arrayList.get(i16);
                    String string2 = wk5.n0.q0(editText.getEditableText().toString()).toString();
                    eeVar2.getClass();
                    kotlin.jvm.internal.o.g(string2, "<set-?>");
                    eeVar2.f334311a = string2;
                }
                onBindViewHolder(holder, i16);
            }
            TextView textView = holder.f318599m;
            if (z18 && kotlin.jvm.internal.o.b(obj, this.f318173h)) {
                kotlin.jvm.internal.o.f(textView, "<get-auditStatus>(...)");
                Object obj2 = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                p1.a(textView, (ee) obj2);
            }
            if (z18 && kotlin.jvm.internal.o.b(obj, this.f318172g)) {
                kotlin.jvm.internal.o.d(textView);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(textView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$SingSongAddViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongAddAdapter$SingSongAddViewHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(textView.getContext().getString(R.string.li6));
                textView.setTextColor(textView.getContext().getColor(R.color.Red_100));
            }
        }
    }
}
