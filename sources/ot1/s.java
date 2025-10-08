package ot1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.j4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.gg0;

/* loaded from: classes10.dex */
public class s extends pt1.b {

    /* renamed from: i, reason: collision with root package name */
    public final Context f322292i;

    /* renamed from: m, reason: collision with root package name */
    public final int f322293m;

    /* renamed from: n, reason: collision with root package name */
    public int f322294n;

    /* renamed from: o, reason: collision with root package name */
    public final int f322295o;

    /* renamed from: p, reason: collision with root package name */
    public final int f322296p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f322297q;

    /* renamed from: r, reason: collision with root package name */
    public q f322298r;

    /* renamed from: s, reason: collision with root package name */
    public HashMap f322299s;

    public s(Context context, boolean z16) throws Resources.NotFoundException {
        super(context);
        this.f322293m = 3;
        this.f322294n = 0;
        this.f322292i = context;
        this.f322297q = z16;
        context.getResources().getDimensionPixelSize(R.dimen.i_);
        this.f322295o = context.getResources().getDimensionPixelSize(R.dimen.f36384j);
        this.f322296p = (int) ((is4.a.B(context) - (context.getResources().getDimensionPixelSize(R.dimen.f37177vn) * 3)) / (3 + 1.0f));
    }

    @Override // pt1.b
    public int c() {
        return 0;
    }

    @Override // pt1.b
    public int f() {
        return this.f322294n;
    }

    @Override // pt1.b
    public boolean g(int i16) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    @Override // pt1.b, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getCount() {
        /*
            r4 = this;
            boolean r0 = r4.f322297q
            r1 = 0
            int r2 = r4.f322293m
            if (r0 == 0) goto L2d
            int r0 = r4.f322294n
            if (r0 != 0) goto Lc
            return r1
        Lc:
            if (r0 <= 0) goto L20
            int r0 = r4.t()
            int r1 = r4.f322294n
            if (r0 <= r1) goto L20
            float r0 = (float) r1
            float r1 = (float) r2
            float r0 = r0 / r1
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
        L1e:
            int r0 = (int) r0
            return r0
        L20:
            int r0 = r4.t()
            float r0 = (float) r0
            float r1 = (float) r2
            float r0 = r0 / r1
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
            goto L1e
        L2d:
            int r0 = r4.t()
            int r3 = r4.f322294n
            if (r0 > r3) goto L36
            goto L40
        L36:
            int r0 = r0 - r3
            float r0 = (float) r0
            float r1 = (float) r2
            float r0 = r0 / r1
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
            int r1 = (int) r0
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ot1.s.getCount():int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // pt1.b, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        ?? linearLayout;
        r rVar;
        int i17 = this.f322293m;
        Context context = this.f322292i;
        if (view == null || view.getTag() == null) {
            linearLayout = new LinearLayout(context);
            AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, -2);
            linearLayout.setBackgroundResource(R.drawable.f38936b84);
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setPadding(0, 0, 0, this.f322295o);
            rVar = new r(this);
            rVar.f322291a = linearLayout;
            linearLayout.setTag(rVar);
            for (int i18 = 0; i18 < i17; i18++) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = this.f322296p;
                rVar.f322291a.addView(new d(context, R.layout.a7x).f322259c, i18, layoutParams2);
            }
        } else {
            rVar = (r) view.getTag();
            linearLayout = view;
        }
        for (int i19 = 0; i19 < i17; i19++) {
            int i26 = (this.f322297q ? i16 * i17 : (i16 * i17) + this.f322294n) + i19;
            View childAt = rVar.f322291a.getChildAt(i19);
            d dVar = new d(context, childAt);
            childAt.setOnClickListener(new p(this, dVar, i26));
            pt1.i item = getItem(i26);
            if (i26 > t() - 1 || item == null) {
                childAt.setClickable(false);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                dVar.f322262f.setBackgroundDrawable(null);
            } else {
                if (this.f322299s == null) {
                    this.f322299s = new HashMap();
                }
                if (this.f322299s.containsValue(dVar)) {
                    this.f322299s.remove(dVar.f322258b);
                }
                dVar.f322258b = d(item);
                this.f322299s.put(d(item), dVar);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(childAt, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                dVar.f322261e.setText(item.f330603b.f399873f);
                vu0.a aVarB = vu0.a.b();
                gg0 gg0Var = item.f330603b;
                String str = gg0Var.f399872e;
                aVarB.h(str, dVar.f322260d, cu1.f.b(gg0Var.f399871d, str));
                dVar.f322262f.setBackgroundResource(R.drawable.emoji_grid_item_fg);
                childAt.setClickable(true);
                u(dVar, item.f330607f);
            }
        }
        return linearLayout;
    }

    @Override // pt1.b
    public View j(int i16, View view, ViewGroup viewGroup) {
        return null;
    }

    @Override // pt1.b
    public int k() {
        return 0;
    }

    @Override // pt1.b
    public c l(Context context, View view) {
        return null;
    }

    @Override // pt1.b
    public void o(int i16) {
    }

    @Override // pt1.b
    public void p(int i16) {
        this.f322294n = i16;
    }

    @Override // pt1.b
    public void q(int i16) {
    }

    @Override // pt1.b
    public void s(String str, int i16) throws Resources.NotFoundException {
        HashMap map = this.f322299s;
        if (map == null) {
            m2.s("MicroMsg.emoji.EmojiStoreV2PersonAdapter", "updateStatus mCacheHolder is nulll.", null);
            return;
        }
        d dVar = (d) map.get(str);
        pt1.i iVarG = this.f330588e.g(str);
        if (iVarG != null) {
            n(iVarG, str, i16);
        }
        if (iVarG != null && this.f330588e != null && iVarG.f330607f == -1) {
            m2.j("MicroMsg.emoji.EmojiStoreV2PersonAdapter", "force refresh status", null);
            pt1.f fVar = this.f330588e;
            boolean z16 = fVar.f330597g;
            j4 j4Var = (j4) fVar.f330595e.get(str);
            HashMap map2 = this.f330588e.f330596f;
            iVarG.b(z16, j4Var, map2 == null ? false : map2.containsKey(str));
        }
        if (dVar == null) {
            m2.s("MicroMsg.emoji.EmojiStoreV2PersonAdapter", "updateStatus viewHolder is nulll.", null);
        } else {
            u(dVar, i16);
        }
    }

    public int t() {
        if (!this.f322297q) {
            return super.getCount();
        }
        int i16 = this.f322294n;
        if (i16 == 0) {
            return 0;
        }
        if (i16 > 0) {
            int count = super.getCount();
            int i17 = this.f322294n;
            if (count > i17) {
                return i17;
            }
        }
        return super.getCount();
    }

    public final void u(d dVar, int i16) throws Resources.NotFoundException {
        Context context = this.f330587d;
        if (i16 != 7) {
            dVar.f322261e.setTextColor(context.getResources().getColor(R.color.a0c));
            dVar.f322261e.setCompoundDrawables(null, null, null, null);
            m2.s("MicroMsg.emoji.EmojiStoreV2PersonAdapter", "unknow product status:%d", Integer.valueOf(i16));
        } else {
            dVar.f322261e.setTextColor(context.getResources().getColor(R.color.t_));
            Drawable drawable = context.getResources().getDrawable(R.raw.emoji_download_finish);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            dVar.f322261e.setCompoundDrawables(null, null, drawable, null);
        }
    }
}
