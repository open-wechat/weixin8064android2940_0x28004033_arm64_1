package w52;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import md2.n4;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a */
    public final Context f389040a;

    /* renamed from: b */
    public final n4 f389041b;

    /* renamed from: c */
    public final v1 f389042c;

    /* renamed from: d */
    public final View f389043d;

    /* renamed from: e */
    public final RelativeLayout f389044e;

    /* renamed from: f */
    public final FrameLayout f389045f;

    /* renamed from: g */
    public final View f389046g;

    /* renamed from: h */
    public final WeImageView f389047h;

    /* renamed from: i */
    public final FrameLayout f389048i;

    /* renamed from: j */
    public final TextView f389049j;

    /* renamed from: k */
    public final TextView f389050k;

    /* renamed from: l */
    public final TextView f389051l;

    /* renamed from: m */
    public final FrameLayout f389052m;

    /* renamed from: n */
    public final TextView f389053n;

    /* renamed from: o */
    public final View f389054o;

    /* renamed from: p */
    public final View f389055p;

    /* renamed from: q */
    public final View f389056q;

    /* renamed from: r */
    public di5.a f389057r;

    /* renamed from: s */
    public di5.a f389058s;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(android.content.Context r10, boolean r11, md2.n4 r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w52.g.<init>(android.content.Context, boolean, md2.n4, boolean):void");
    }

    public final boolean a() {
        return this.f389040a.getResources().getConfiguration().orientation == 2;
    }

    public final void b(int i16) {
        View view;
        this.f389044e.setVisibility(i16);
        if (i16 != 0 || (view = this.f389054o) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(Drawable drawable) {
        this.f389043d.setBackground(drawable);
    }

    public final void d(String title) {
        o.g(title, "title");
        boolean z16 = title.length() == 0;
        TextView textView = this.f389049j;
        if (z16) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(title);
        textView.setVisibility(0);
        this.f389050k.setVisibility(8);
        this.f389051l.setVisibility(8);
    }

    public final void e(String mainTitle, String secondTitle) {
        o.g(mainTitle, "mainTitle");
        o.g(secondTitle, "secondTitle");
        boolean z16 = mainTitle.length() == 0;
        TextView textView = this.f389051l;
        TextView textView2 = this.f389050k;
        if (!z16) {
            if (!(secondTitle.length() == 0)) {
                textView2.setText(mainTitle);
                textView2.setVisibility(0);
                textView.setText(secondTitle);
                textView.setVisibility(0);
                this.f389049j.setVisibility(8);
                return;
            }
        }
        textView2.setVisibility(8);
        textView.setVisibility(8);
    }

    public final void f(int i16) {
        RelativeLayout relativeLayout = this.f389044e;
        int i17 = relativeLayout.getVisibility() == 0 ? relativeLayout.getLayoutParams().height : this.f389054o.getLayoutParams().height;
        v1 v1Var = this.f389042c;
        BottomSheetBehavior bottomSheetBehavior = v1Var.f198627r;
        if (bottomSheetBehavior != null && i16 > 0) {
            bottomSheetBehavior.A(i16 + i17);
            bottomSheetBehavior.B(3);
        }
        v1Var.q();
    }
}
