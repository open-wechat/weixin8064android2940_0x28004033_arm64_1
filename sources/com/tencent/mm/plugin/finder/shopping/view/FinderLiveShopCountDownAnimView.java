package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.d0;
import ph5.n0;
import uk2.i3;
import wq4.cx1;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveShopCountDownAnimView;", "Landroid/widget/FrameLayout;", "Lwq4/cx1;", "animInfo", "Loh5/f0;", "setViewBg", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShopCountDownAnimView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f118853d;

    /* renamed from: e, reason: collision with root package name */
    public final View f118854e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f118855f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f118856g;

    /* renamed from: h, reason: collision with root package name */
    public final MMPAGView f118857h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f118858i;

    /* renamed from: m, reason: collision with root package name */
    public q2 f118859m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShopCountDownAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f118853d = "FinderLiveShopCountDownAnimView";
        this.f118854e = LayoutInflater.from(getContext()).inflate(R.layout.dos, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.cut);
        TextView textView = (TextView) viewFindViewById;
        o.d(textView);
        sj.a(textView);
        o.f(viewFindViewById, "also(...)");
        this.f118855f = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cjm);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118856g = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.r_f);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118857h = (MMPAGView) viewFindViewById3;
        this.f118858i = y0.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x02c5, code lost:
    
        if (r1 != r14) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b4 A[PHI: r15
  0x01b4: PHI (r15v3 int) = (r15v1 int), (r15v4 int) binds: [B:55:0x01b1, B:49:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0282 A[PHI: r0 r14 r15
  0x0282: PHI (r0v7 com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView) = 
  (r0v6 com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView)
  (r0v14 com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView)
 binds: [B:73:0x027f, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0282: PHI (r14v14 uh5.a) = (r14v12 uh5.a), (r14v20 uh5.a) binds: [B:73:0x027f, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x0282: PHI (r15v8 int) = (r15v7 int), (r15v12 int) binds: [B:73:0x027f, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView r36, long r37, wq4.cx1 r39, java.lang.String r40, kotlin.coroutines.Continuation r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView.a(com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView, long, wq4.cx1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setViewBg(cx1 cx1Var) {
        int color;
        float fA = lk.a(getContext(), 16);
        LinkedList list = cx1Var.getList(0);
        int size = list.size();
        String str = this.f118853d;
        if (size < 3) {
            m2.e(str, "less than 3 colors", null);
            return;
        }
        List<String> listSubList = list.subList(0, 3);
        o.f(listSubList, "subList(...)");
        ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
        for (String str2 : listSubList) {
            o.d(str2);
            try {
                color = Color.parseColor(i3.f373753a.C(str2));
            } catch (Throwable th6) {
                m2.n(str, th6, "", new Object[0]);
                color = Color.parseColor("#CCFF6146");
            }
            arrayList.add(Integer.valueOf(color));
        }
        int[] iArrP0 = n0.P0(arrayList);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{fA, fA, 0.0f, 0.0f, 0.0f, 0.0f, fA, fA});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(iArrP0);
        gradientDrawable.setGradientCenter(0.7f, 0.5f);
        setBackground(gradientDrawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r15, wq4.cx1 r17, java.lang.String r18) {
        /*
            r14 = this;
            r7 = r14
            r4 = r17
            r5 = r18
            java.lang.String r0 = "animInfo"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.o.g(r5, r0)
            kotlinx.coroutines.q2 r0 = r7.f118859m
            if (r0 == 0) goto L1b
            boolean r0 = r0.a()
            r1 = 1
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r0 = 0
            java.lang.String r2 = r7.f118853d
            if (r1 == 0) goto L27
            java.lang.String r1 = "on new anim, but last anim hasn't finished yet"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r0)
            return
        L27:
            zk2.z r1 = zk2.z.f445886a
            r3 = 5
            com.tencent.mm.protobuf.f r3 = r4.getCustom(r3)
            wq4.wv1 r3 = (wq4.wv1) r3
            r8 = r15
            boolean r1 = r1.c(r8, r3, r5)
            if (r1 != 0) goto L52
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "on new anim "
            r1.<init>(r3)
            org.json.JSONObject r3 = r17.toJSON()
            r1.append(r3)
            java.lang.String r3 = ", but anim info is invalid"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r0)
            return
        L52:
            kotlinx.coroutines.x0 r10 = r7.f118858i
            r11 = 0
            r12 = 0
            zk2.f0 r13 = new zk2.f0
            r6 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r0.<init>(r1, r2, r4, r5, r6)
            r0 = 3
            r1 = 0
            r8 = r10
            r9 = r11
            r10 = r12
            r11 = r13
            r12 = r0
            r13 = r1
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r8, r9, r10, r11, r12, r13)
            r7.f118859m = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopCountDownAnimView.b(long, wq4.cx1, java.lang.String):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q2 q2Var = this.f118859m;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        setVisibility(8);
    }
}
