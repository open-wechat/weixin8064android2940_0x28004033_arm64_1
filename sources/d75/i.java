package d75;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.z;
import com.tencent.mm.R;
import di5.l;
import di5.p;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i extends z {
    public h3 A;

    /* renamed from: t, reason: collision with root package name */
    public final p f208682t;

    /* renamed from: w, reason: collision with root package name */
    public Integer f208685w;

    /* renamed from: y, reason: collision with root package name */
    public Integer f208687y;

    /* renamed from: u, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f208683u = new AccelerateDecelerateInterpolator();

    /* renamed from: v, reason: collision with root package name */
    public final List f208684v = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final List f208686x = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final List f208688z = new ArrayList();

    public i(p pVar) {
        this.f208682t = pVar;
    }

    public final boolean I(h3 h3Var) {
        return (h3Var == null || h3Var.itemView.getTag(R.id.t6n) == null) ? false : true;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = (ArrayList) this.f208684v;
        arrayList.size();
        ArrayList arrayList2 = (ArrayList) this.f208688z;
        arrayList2.size();
        ArrayList arrayList3 = (ArrayList) this.f208686x;
        arrayList3.size();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            l lVar = (l) it.next();
            Integer num = this.f208685w;
            if (num != null) {
                iIntValue = num.intValue();
            }
            lVar.invoke(Integer.valueOf(iIntValue));
        }
        arrayList.clear();
        this.f208685w = null;
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        arrayList2.clear();
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            l lVar2 = (l) it6.next();
            Integer num2 = this.f208687y;
            lVar2.invoke(Integer.valueOf(num2 != null ? num2.intValue() : 0));
        }
        arrayList3.clear();
        this.f208687y = null;
        h3 h3Var = this.A;
        if ((h3Var != null ? 1 : 0) != 0 && h3Var != null) {
            View view = h3Var.itemView;
            h hVar = new h(this);
            long j16 = this.f7811e;
            WeakHashMap weakHashMap = o1.f235921a;
            x0.n(view, hVar, j16);
        }
        super.s();
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean t(h3 h3Var) {
        View view;
        View view2;
        if (h3Var != null) {
            j(h3Var);
        }
        View view3 = h3Var != null ? h3Var.itemView : null;
        int top = (h3Var == null || (view2 = h3Var.itemView) == null) ? 0 : view2.getTop();
        if (h3Var != null && (view = h3Var.itemView) != null) {
            view.getHeight();
        }
        Objects.toString(h3Var);
        Integer num = this.f208687y;
        this.f208687y = num == null ? Integer.valueOf(top) : Integer.valueOf(Math.min(top, num.intValue()));
        ((ArrayList) this.f208686x).add(new b(view3, top, this, h3Var));
        return true;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean u(h3 h3Var, h3 h3Var2, int i16, int i17, int i18, int i19) {
        I(h3Var);
        I(h3Var2);
        Objects.toString(h3Var);
        Objects.toString(h3Var2);
        return super.u(h3Var, h3Var2, i16, i17, i18, i19);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean v(h3 h3Var, int i16, int i17, int i18, int i19) {
        if (h3Var != null) {
            j(h3Var);
        }
        o.d(h3Var);
        int translationX = i18 - (i16 + ((int) h3Var.itemView.getTranslationX()));
        int translationY = i19 - (i17 + ((int) h3Var.itemView.getTranslationY()));
        View view = h3Var.itemView;
        if (translationX == 0 && translationY == 0) {
            x(h3Var);
            return false;
        }
        if (view != null) {
            view.getTop();
        }
        if (translationX != 0 && view != null) {
            view.setTranslationX(-translationX);
        }
        if (translationY != 0 && view != null) {
            view.setTranslationY(-translationY);
        }
        boolean zI = I(h3Var);
        h3Var.toString();
        if (zI) {
            this.A = h3Var;
        }
        ((ArrayList) this.f208688z).add(new e(view, translationX, translationY, this, h3Var));
        return true;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean w(h3 h3Var) {
        View view;
        View view2;
        if (h3Var != null) {
            j(h3Var);
        }
        View view3 = h3Var != null ? h3Var.itemView : null;
        int top = (h3Var == null || (view2 = h3Var.itemView) == null) ? 0 : view2.getTop();
        if (h3Var != null && (view = h3Var.itemView) != null) {
            view.getHeight();
        }
        Objects.toString(h3Var);
        Integer num = this.f208685w;
        this.f208685w = num == null ? Integer.valueOf(top) : Integer.valueOf(Math.min(top, num.intValue()));
        ((ArrayList) this.f208684v).add(new g(top, view3, this, h3Var));
        return true;
    }
}
