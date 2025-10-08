package androidx.viewpager.widget;

import android.graphics.Rect;
import android.view.View;
import g4.n0;
import g4.o1;
import g4.v2;

/* loaded from: classes12.dex */
public class i implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f8120a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f8121b;

    public i(ViewPager viewPager) {
        this.f8121b = viewPager;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) {
        v2 v2VarI = o1.i(view, v2Var);
        if (v2VarI.f235962a.n()) {
            return v2VarI;
        }
        int iC = v2VarI.c();
        Rect rect = this.f8120a;
        rect.left = iC;
        rect.top = v2VarI.e();
        rect.right = v2VarI.d();
        rect.bottom = v2VarI.b();
        ViewPager viewPager = this.f8121b;
        int childCount = viewPager.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            v2 v2VarB = o1.b(viewPager.getChildAt(i16), v2VarI);
            rect.left = Math.min(v2VarB.c(), rect.left);
            rect.top = Math.min(v2VarB.e(), rect.top);
            rect.right = Math.min(v2VarB.d(), rect.right);
            rect.bottom = Math.min(v2VarB.b(), rect.bottom);
        }
        return v2VarI.f(rect.left, rect.top, rect.right, rect.bottom);
    }
}
