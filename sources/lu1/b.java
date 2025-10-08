package lu1;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.of0;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f300582d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f300583e;

    /* renamed from: f, reason: collision with root package name */
    public final String f300584f;

    /* renamed from: g, reason: collision with root package name */
    public int f300585g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f300586h;

    public b(Context context, LinkedList data) {
        o.g(context, "context");
        o.g(data, "data");
        this.f300582d = context;
        this.f300583e = data;
        this.f300584f = "MicroMsg.EmojiStoreV3BannerAdapter";
        new ArrayList();
        this.f300585g = 10001;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f300583e.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r14, int r15) {
        /*
            r13 = this;
            lu1.h r14 = (lu1.h) r14
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r14, r0)
            java.util.LinkedList r0 = r13.f300583e
            java.lang.Object r0 = r0.get(r15)
            com.tencent.mm.plugin.emoji.model.b r0 = (com.tencent.mm.plugin.emoji.model.b) r0
            r1 = 0
            if (r0 != 0) goto L1b
            java.lang.String r14 = r13.f300584f
            java.lang.String r15 = "BaseEmotionBanner is null."
            com.tencent.mm.sdk.platformtools.m2.e(r14, r15, r1)
            goto Lcb
        L1b:
            boolean r2 = r0.f92148c
            java.lang.String r3 = "StripUrl"
            wq4.rf0 r4 = r0.f92146a
            if (r2 == 0) goto L30
            wq4.pf0 r2 = r4.f409003d
            java.lang.String r2 = r2.f407335g
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = r4.f409005f
            com.tencent.mm.sdk.platformtools.x8.K0(r3)
            goto L43
        L30:
            wq4.of0 r2 = r0.f92147b
            wq4.pf0 r5 = r2.f406528e
            java.lang.String r5 = r5.f407335g
            kotlin.jvm.internal.o.f(r5, r3)
            wq4.gg0 r2 = r2.f406527d
            java.lang.String r2 = r2.f399871d
            java.lang.String r3 = "ProductID"
            kotlin.jvm.internal.o.f(r2, r3)
            r2 = r5
        L43:
            if (r4 == 0) goto L48
            java.lang.String r3 = r4.f409004e
            goto L49
        L48:
            r3 = r1
        L49:
            android.widget.TextView r5 = r14.f300603f
            r5.setText(r3)
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.CENTER_CROP
            com.tencent.mm.plugin.gif.MMAnimateView r5 = r14.f300602e
            r5.setScaleType(r3)
            if (r4 == 0) goto L5d
            wq4.pf0 r3 = r4.f409003d
            if (r3 == 0) goto L5d
            wq4.qf0 r1 = r3.f407337i
        L5d:
            android.widget.TextView r3 = r14.f300604g
            if (r1 == 0) goto Lab
            java.lang.String r4 = r1.f408232d
            r6 = 0
            if (r4 == 0) goto L6f
            int r4 = r4.length()
            if (r4 != 0) goto L6d
            goto L6f
        L6d:
            r4 = r6
            goto L70
        L6f:
            r4 = 1
        L70:
            if (r4 == 0) goto L73
            goto Lab
        L73:
            r3.setVisibility(r6)
            android.content.Context r4 = r13.f300582d
            r6 = 1082130432(0x40800000, float:4.0)
            int r4 = s65.x.a(r4, r6)
            float r12 = (float) r4
            java.util.LinkedList r4 = r1.f408233e
            java.lang.String r6 = "TextColorArgb"
            kotlin.jvm.internal.o.f(r4, r6)
            int r4 = r13.v(r4)
            r3.setTextColor(r4)
            java.lang.String r4 = r1.f408232d
            r3.setText(r4)
            java.util.LinkedList r1 = r1.f408235g
            java.lang.String r4 = "BgColorArgb"
            kotlin.jvm.internal.o.f(r1, r4)
            int r8 = r13.v(r1)
            ru1.e r6 = ru1.e.f349658a
            r7 = r8
            r9 = r12
            r10 = r12
            r11 = r12
            android.graphics.drawable.Drawable r1 = r6.b(r7, r8, r9, r10, r11, r12)
            r3.setBackgroundDrawable(r1)
            goto Lb0
        Lab:
            r1 = 8
            r3.setVisibility(r1)
        Lb0:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r1 != 0) goto Lc1
            fj0.a r1 = fj0.e.f229622b
            gj0.c r1 = r1.a(r2)
            gj0.b r1 = (gj0.b) r1
            r1.c(r5)
        Lc1:
            lu1.a r1 = new lu1.a
            r1.<init>(r13, r15, r0)
            android.widget.FrameLayout r14 = r14.f300601d
            r14.setOnClickListener(r1)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lu1.b.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup group, int i16) {
        o.g(group, "group");
        Context context = this.f300582d;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a8b, group, false);
        o.d(viewInflate);
        return new h(context, viewInflate);
    }

    public final int v(List list) {
        try {
            String str = (String) ((!oj.C() || list.size() < 2) ? n0.V(list) : list.get(1));
            if (!wk5.n0.e0(str, '#', false, 2, null)) {
                str = "#" + str;
            }
            return Color.parseColor(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final List w(List list, List list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                of0 of0Var = (of0) it.next();
                if ((of0Var != null ? of0Var.f406528e : null) != null && !x8.K0(of0Var.f406528e.f407335g)) {
                    linkedList.add(new com.tencent.mm.plugin.emoji.model.b(of0Var, null, false));
                }
            }
        }
        if (list2 != null) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                rf0 rf0Var = (rf0) it5.next();
                if ((rf0Var != null ? rf0Var.f409003d : null) != null && !x8.K0(rf0Var.f409003d.f407335g)) {
                    linkedList.add(new com.tencent.mm.plugin.emoji.model.b(null, rf0Var, true));
                }
            }
        }
        return linkedList;
    }

    public final void x(List newData) {
        o.g(newData, "newData");
        LinkedList linkedList = this.f300583e;
        int size = linkedList.size();
        int size2 = newData.size();
        m2.j(this.f300584f, "setBannerData: from:" + size + ", to:" + size2, null);
        int iMin = Math.min(size, size2);
        int i16 = size2 - size;
        int i17 = size - size2;
        linkedList.clear();
        linkedList.addAll(newData);
        if (i17 > 0) {
            notifyItemRangeRemoved(size2, i17);
        }
        if (i16 > 0) {
            notifyItemRangeInserted(size, i16);
        }
        if (iMin > 0) {
            notifyItemRangeChanged(0, iMin);
        }
    }
}
