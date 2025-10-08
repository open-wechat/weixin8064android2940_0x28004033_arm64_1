package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.b70;
import wq4.r56;
import wq4.s56;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u000f\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView;", "Landroid/widget/RelativeLayout;", "", "curGiftId", "Loh5/f0;", "setNormalContent", "setBatchContent", "desc", "setUnLockContent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveGiftPreviewView extends RelativeLayout {

    /* renamed from: d */
    public final String f109575d;

    /* renamed from: e */
    public final View f109576e;

    /* renamed from: f */
    public final MMPAGView f109577f;

    /* renamed from: g */
    public final TextView f109578g;

    /* renamed from: h */
    public final TextView f109579h;

    /* renamed from: i */
    public final View f109580i;

    /* renamed from: m */
    public final TextView f109581m;

    /* renamed from: n */
    public MMProcessBar f109582n;

    /* renamed from: o */
    public int f109583o;

    /* renamed from: p */
    public String f109584p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftPreviewView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f109575d = "FinderLiveGiftPreviewView@" + hashCode();
        this.f109584p = "";
        View viewInflate = View.inflate(context, R.layout.asc, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109576e = viewInflate;
        View viewFindViewById = findViewById(R.id.f3p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById;
        this.f109577f = mMPAGView;
        mMPAGView.a(new f7(this));
        View viewFindViewById2 = findViewById(R.id.f3r);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109579h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f3q);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109578g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f0m);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109580i = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.kye);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109581m = (TextView) viewFindViewById5;
    }

    private final void setBatchContent(String str) {
        a(64, 64, 0);
        this.f109579h.setVisibility(8);
        z52.h hVarE = qb2.w6.f335063a.e(str);
        if (hVarE != null) {
            this.f109576e.setBackgroundResource(R.drawable.a3r);
            String string = hVarE.G0().size() == 0 ? getContext().getString(R.string.dj_) : getContext().getString(R.string.djb);
            TextView textView = this.f109578g;
            textView.setText(string);
            textView.setTextSize(1, 10.0f);
            setClickable(false);
            setEnabled(false);
        }
    }

    private final void setNormalContent(String str) {
        b70 b70VarJ0;
        r56 r56Var;
        a(64, 64, 0);
        this.f109579h.setVisibility(8);
        z52.h hVarE = qb2.w6.f335063a.e(str);
        setClickable(true);
        setEnabled(true);
        View view = this.f109576e;
        TextView textView = this.f109578g;
        if (hVarE != null && ah0.v.y(hVarE.field_flag, 8192)) {
            zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
            if ((f2Var == null || f2Var.f443769i) ? false : true) {
                view.setBackgroundResource(R.drawable.a2k);
                textView.setText(getContext().getString(R.string.ddt));
                textView.setTextSize(1, 12.0f);
                return;
            }
        }
        if (hVarE != null && hVarE.Y0()) {
            zd2.f2 f2Var2 = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
            if ((f2Var2 == null || f2Var2.f443766f) ? false : true) {
                view.setBackgroundResource(R.drawable.a2k);
                textView.setText(getContext().getString(R.string.ddt));
                textView.setTextSize(1, 12.0f);
                return;
            }
        }
        view.setBackgroundResource(R.drawable.a3s);
        textView.setText(getContext().getString(R.string.djc));
        textView.setTextSize(1, 14.0f);
        boolean z16 = hVarE != null && hVarE.d1();
        TextView textView2 = this.f109581m;
        if (z16) {
            if ((hVarE == null || (r56Var = hVarE.field_switchSkinInfo) == null || !r56Var.getBoolean(4)) ? false : true) {
                a(40, 40, 8);
                View view2 = this.f109580i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                s56 s56VarS0 = hVarE.S0();
                textView2.setText(String.valueOf((int) (s56VarS0 != null ? s56VarS0.getFloat(5) : 0.0f)));
                return;
            }
        }
        if (!((hVarE == null || (b70VarJ0 = hVarE.J0()) == null || !b70VarJ0.getBoolean(10)) ? false : true)) {
            View view3 = this.f109580i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        a(40, 40, 8);
        View view4 = this.f109580i;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/FinderLiveGiftPreviewView", "setNormalContent", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView2.setText(String.valueOf((int) hVarE.R0()));
    }

    public final void a(int i16, int i17, int i18) {
        ViewGroup.LayoutParams layoutParams = this.f109577f.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = is4.a.b(getContext(), i16);
            marginLayoutParams.height = is4.a.b(getContext(), i17);
            marginLayoutParams.topMargin = is4.a.b(getContext(), i18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "curGiftId"
            kotlin.jvm.internal.o.g(r12, r0)
            com.tencent.mm.ui.widget.MMProcessBar r0 = r11.f109582n
            if (r0 != 0) goto La
            goto Lf
        La:
            r1 = 8
            r0.setVisibility(r1)
        Lf:
            r0 = 1065353216(0x3f800000, float:1.0)
            com.tencent.mm.view.MMPAGView r1 = r11.f109577f
            r1.setAlpha(r0)
            r11.f109583o = r13
            r11.f109584p = r12
            qb2.w6 r13 = qb2.w6.f335063a
            z52.h r13 = r13.e(r12)
            r0 = 0
            if (r13 == 0) goto L26
            boolean r2 = r13.field_use_rfx_pag
            goto L27
        L26:
            r2 = r0
        L27:
            int r3 = r11.f109583o
            java.lang.String r4 = ""
            r5 = 1
            if (r3 != r5) goto L32
            r11.setBatchContent(r12)
            goto L55
        L32:
            r6 = 2
            if (r3 != r6) goto L52
            r3 = 0
            if (r13 == 0) goto L3b
            java.lang.String r6 = r13.field_description
            goto L3c
        L3b:
            r6 = r3
        L3c:
            if (r6 == 0) goto L44
            int r6 = r6.length()
            if (r6 != 0) goto L45
        L44:
            r0 = r5
        L45:
            if (r0 != 0) goto L52
            if (r13 == 0) goto L4b
            java.lang.String r3 = r13.field_description
        L4b:
            if (r3 != 0) goto L4e
            r3 = r4
        L4e:
            r11.setUnLockContent(r3)
            goto L55
        L52:
            r11.setNormalContent(r12)
        L55:
            r12 = -1
            r1.setRepeatCount(r12)
            s65.k2 r12 = s65.k2.f352543a
            s65.i2[] r12 = s65.i2.f352507d
            r1.o(r2)
            pe2.d r12 = pe2.d.f326752a
            yi.j r5 = r12.c()
            if (r13 == 0) goto L71
            java.lang.String r12 = r13.Q0()
            if (r12 != 0) goto L6f
            goto L71
        L6f:
            r6 = r12
            goto L72
        L71:
            r6 = r4
        L72:
            com.tencent.mm.view.MMPAGView r7 = r11.f109577f
            r8 = 0
            r9 = 4
            r10 = 0
            yi.j.a(r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveGiftPreviewView.b(java.lang.String, int):void");
    }

    public final void setUnLockContent(String desc) {
        kotlin.jvm.internal.o.g(desc, "desc");
        a(32, 32, 4);
        TextView textView = this.f109579h;
        textView.setVisibility(0);
        textView.setText(desc);
        this.f109576e.setBackgroundResource(R.drawable.a3s);
        textView.setTextSize(1, 12.0f);
        String string = getContext().getString(R.string.djc);
        TextView textView2 = this.f109578g;
        textView2.setText(string);
        textView2.setTextSize(1, 14.0f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
