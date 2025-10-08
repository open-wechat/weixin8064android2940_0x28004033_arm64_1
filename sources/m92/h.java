package m92;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import md2.k4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class h extends c2 {

    /* renamed from: d */
    public final Resources f303635d;

    /* renamed from: e */
    public final v0 f303636e;

    /* renamed from: f */
    public boolean f303637f;

    /* renamed from: g */
    public final int f303638g;

    /* renamed from: h */
    public int f303639h;

    /* renamed from: i */
    public int f303640i;

    /* renamed from: m */
    public long f303641m;

    /* renamed from: n */
    public int f303642n;

    /* renamed from: o */
    public z52.h f303643o;

    /* renamed from: p */
    public final ArrayList f303644p;

    /* renamed from: q */
    public final LinkedList f303645q;

    /* renamed from: r */
    public di5.l f303646r;

    /* renamed from: s */
    public int f303647s;

    public h(Resources resources, v0 liveCommonSlice) throws Resources.NotFoundException {
        o.g(resources, "resources");
        o.g(liveCommonSlice, "liveCommonSlice");
        this.f303635d = resources;
        this.f303636e = liveCommonSlice;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.ch);
        this.f303638g = dimensionPixelOffset;
        this.f303639h = dimensionPixelOffset;
        this.f303640i = dimensionPixelOffset;
        this.f303644p = new ArrayList();
        this.f303645q = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f303644p.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((b) this.f303644p.get(i16)).f303618b;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        String string;
        a holder = (a) h3Var;
        o.g(holder, "holder");
        boolean z16 = holder instanceof e;
        ArrayList arrayList = this.f303644p;
        if (z16) {
            e eVar = (e) holder;
            Object obj = arrayList.get(i16);
            o.f(obj, "get(...)");
            b bVar = (b) obj;
            v(eVar, i16, bVar);
            eVar.itemView.setOnClickListener(new f(this, bVar));
            return;
        }
        boolean z17 = holder instanceof c;
        Resources resources = this.f303635d;
        if (z17) {
            c cVar = (c) holder;
            cVar.itemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
            int color = resources.getColor(R.color.q4);
            TextView textView = cVar.f303622d;
            textView.setTextColor(color);
            int i17 = ((b) arrayList.get(i16)).f303619c;
            ((b) arrayList.get(i16)).getClass();
            textView.setText(resources.getString(R.string.dti, Integer.valueOf(i17 + 0)));
            return;
        }
        if (holder instanceof d) {
            d dVar = (d) holder;
            dVar.f303623d.setText(!this.f303637f ? resources.getString(R.string.nl3, Integer.valueOf(this.f303642n)) : resources.getString(R.string.nl4, Integer.valueOf(this.f303642n)));
            k4 k4Var = k4.f304092a;
            boolean zV = k4Var.v(this.f303636e.f443727d);
            TextView textView2 = dVar.f303624e;
            if (zV) {
                if (this.f303643o != null) {
                    Object[] objArr = new Object[2];
                    objArr[0] = k4Var.T(this.f303641m, 4);
                    z52.h hVar = this.f303643o;
                    objArr[1] = hVar != null ? hVar.field_name : null;
                    string = resources.getString(R.string.m3a, objArr);
                } else {
                    string = resources.getString(R.string.lj8, k4Var.T(this.f303641m, 4));
                }
                textView2.setText(string);
                return;
            }
            o.f(textView2, "<get-tvHeat>(...)");
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(textView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter", "bindHeader", "(Lcom/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter$MemberHeaderViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter", "bindHeader", "(Lcom/tencent/mm/plugin/finder/live/mic/adapter/FinderLiveMicMemberLinearAdapter$MemberHeaderViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = View.inflate(parent.getContext(), R.layout.dem, null);
            o.f(viewInflate, "inflate(...)");
            return new d(this, viewInflate);
        }
        if (i16 == 3) {
            View viewInflate2 = View.inflate(parent.getContext(), R.layout.dev, null);
            o.f(viewInflate2, "inflate(...)");
            return new c(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dew, parent, false);
        o.f(viewInflate3, "inflate(...)");
        return new e(viewInflate3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:263:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0528  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(m92.e r36, int r37, m92.b r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.h.v(m92.e, int, m92.b):void");
    }
}
