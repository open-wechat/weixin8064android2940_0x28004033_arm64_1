package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import androidx.appcompat.widget.Toolbar;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class u2 implements l0.g0 {

    /* renamed from: d */
    public l0.r f5587d;

    /* renamed from: e */
    public l0.u f5588e;

    /* renamed from: f */
    public final /* synthetic */ Toolbar f5589f;

    public u2(Toolbar toolbar) {
        this.f5589f = toolbar;
    }

    @Override // l0.g0
    public void a(l0.r rVar, boolean z16) {
    }

    @Override // l0.g0
    public void b(Context context, l0.r rVar) {
        l0.u uVar;
        l0.r rVar2 = this.f5587d;
        if (rVar2 != null && (uVar = this.f5588e) != null) {
            rVar2.d(uVar);
        }
        this.f5587d = rVar;
    }

    @Override // l0.g0
    public boolean c(l0.o0 o0Var) {
        return false;
    }

    @Override // l0.g0
    public Parcelable d() {
        return null;
    }

    @Override // l0.g0
    public void e(boolean z16) {
        if (this.f5588e != null) {
            l0.r rVar = this.f5587d;
            boolean z17 = false;
            if (rVar != null) {
                int size = rVar.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size) {
                        break;
                    }
                    if (this.f5587d.getItem(i16) == this.f5588e) {
                        z17 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (z17) {
                return;
            }
            i(this.f5587d, this.f5588e);
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public int getId() {
        return 0;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
    }

    @Override // l0.g0
    public boolean i(l0.r rVar, l0.u uVar) {
        Toolbar toolbar = this.f5589f;
        KeyEvent.Callback callback = toolbar.f5345o;
        if (callback instanceof k0.c) {
            ((k0.c) callback).a();
        }
        toolbar.removeView(toolbar.f5345o);
        toolbar.removeView(toolbar.f5344n);
        toolbar.f5345o = null;
        ArrayList arrayList = toolbar.K;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                arrayList.clear();
                this.f5588e = null;
                toolbar.requestLayout();
                uVar.I = false;
                uVar.f294982t.p(false);
                return true;
            }
            toolbar.addView((View) arrayList.get(size));
        }
    }

    @Override // l0.g0
    public boolean j(l0.r rVar, l0.u uVar) {
        Toolbar toolbar = this.f5589f;
        ImageButton imageButton = toolbar.f5344n;
        int i16 = toolbar.f5350t;
        if (imageButton == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(toolbar.getContext(), null, R.attr.km);
            toolbar.f5344n = appCompatImageButton;
            appCompatImageButton.setImageDrawable(toolbar.f5342i);
            toolbar.f5344n.setContentDescription(toolbar.f5343m);
            Toolbar.LayoutParams layoutParamsGenerateDefaultLayoutParams = toolbar.generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f4922a = (i16 & 112) | 8388611;
            layoutParamsGenerateDefaultLayoutParams.f5357b = 2;
            toolbar.f5344n.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            toolbar.f5344n.setOnClickListener(new t2(toolbar));
        }
        ViewParent parent = toolbar.f5344n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f5344n);
            }
            toolbar.addView(toolbar.f5344n);
        }
        View actionView = uVar.getActionView();
        toolbar.f5345o = actionView;
        this.f5588e = uVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f5345o);
            }
            Toolbar.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = toolbar.generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams2.f4922a = (i16 & 112) | 8388611;
            layoutParamsGenerateDefaultLayoutParams2.f5357b = 2;
            toolbar.f5345o.setLayoutParams(layoutParamsGenerateDefaultLayoutParams2);
            toolbar.addView(toolbar.f5345o);
        }
        int childCount = toolbar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            View childAt = toolbar.getChildAt(childCount);
            if (((Toolbar.LayoutParams) childAt.getLayoutParams()).f5357b != 2 && childAt != toolbar.f5337d) {
                toolbar.removeViewAt(childCount);
                toolbar.K.add(childAt);
            }
        }
        toolbar.requestLayout();
        uVar.I = true;
        uVar.f294982t.p(false);
        KeyEvent.Callback callback = toolbar.f5345o;
        if (callback instanceof k0.c) {
            ((k0.c) callback).c();
        }
        return true;
    }
}
