package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMListPopupWindow;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public abstract class jb implements AdapterView.OnItemClickListener, View.OnKeyListener, ViewTreeObserver.OnGlobalLayoutListener, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public MMListPopupWindow f197184d;

    /* renamed from: e */
    public final Context f197185e;

    /* renamed from: f */
    public final View f197186f;

    /* renamed from: g */
    public final int f197187g;

    /* renamed from: h */
    public final BaseAdapter f197188h;

    /* renamed from: i */
    public ViewTreeObserver f197189i;

    /* renamed from: m */
    public ViewGroup f197190m;

    /* renamed from: n */
    public boolean f197191n = false;

    /* renamed from: o */
    public int f197192o = R.style.fi;

    /* renamed from: p */
    public boolean f197193p = false;

    public jb(Context context) throws Resources.NotFoundException {
        this.f197185e = context;
        Resources resources = context.getResources();
        this.f197187g = Math.min((resources.getDisplayMetrics().widthPixels * 4) / 5, resources.getDimensionPixelSize(R.dimen.id));
        if (context instanceof Activity) {
            ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView();
            if (viewGroup.getChildCount() > 0) {
                this.f197186f = viewGroup.getChildAt(0);
            } else {
                this.f197186f = viewGroup;
            }
        }
        com.tencent.mm.sdk.platformtools.j.d(context, 1.0f);
        resources.getDimensionPixelSize(R.dimen.i_);
        resources.getDimensionPixelSize(R.dimen.b1);
        com.tencent.mm.sdk.platformtools.j.d(context, 36.0f);
        this.f197188h = b();
    }

    public void a() {
        if (c()) {
            this.f197184d.a();
        }
    }

    public abstract BaseAdapter b();

    public boolean c() {
        MMListPopupWindow mMListPopupWindow = this.f197184d;
        return mMListPopupWindow != null && mMListPopupWindow.f185879g.isShowing();
    }

    public boolean d() throws Resources.NotFoundException {
        int iD;
        Rect rect = new Rect();
        Context context = this.f197185e;
        if (context instanceof AppCompatActivity) {
            iD = ((AppCompatActivity) context).getSupportActionBar().l();
        } else {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            iD = displayMetrics.widthPixels > displayMetrics.heightPixels ? com.tencent.mm.sdk.platformtools.j.d(context, 40.0f) : com.tencent.mm.sdk.platformtools.j.d(context, 49.0f);
        }
        int iE = lk.e(context, R.dimen.dv);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int height = activity.getWindow().getDecorView().getHeight();
            int[] iArr = new int[2];
            activity.getWindow().getDecorView().getLocationOnScreen(iArr);
            iD = (height - rect.height() < 0 || iArr[1] <= 200) ? iD + rect.top : iD + (height - rect.height());
        }
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        this.f197193p = displayMetrics2.widthPixels > displayMetrics2.heightPixels;
        if (this.f197184d == null) {
            this.f197184d = new MMListPopupWindow(context, null, 0);
        }
        this.f197184d.f185879g.setOnDismissListener(this);
        MMListPopupWindow mMListPopupWindow = this.f197184d;
        mMListPopupWindow.f185890r = this;
        BaseAdapter baseAdapter = this.f197188h;
        mMListPopupWindow.b(baseAdapter);
        MMListPopupWindow mMListPopupWindow2 = this.f197184d;
        mMListPopupWindow2.f185893u = true;
        mMListPopupWindow2.f185879g.setFocusable(true);
        this.f197184d.f185879g.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.ccd));
        this.f197184d.f185879g.setAnimationStyle(this.f197192o);
        MMListPopupWindow mMListPopupWindow3 = this.f197184d;
        mMListPopupWindow3.f185884l = iE;
        View view = this.f197186f;
        mMListPopupWindow3.f185889q = view;
        if (view != null) {
            boolean z16 = this.f197189i == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f197189i = viewTreeObserver;
            if (z16) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
            }
        }
        MMListPopupWindow mMListPopupWindow4 = this.f197184d;
        mMListPopupWindow4.f185885m = iD;
        mMListPopupWindow4.f185886n = true;
        mMListPopupWindow4.f185894v = this.f197191n;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = baseAdapter.getCount();
        View view2 = null;
        int iMax = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < count; i17++) {
            int itemViewType = baseAdapter.getItemViewType(i17);
            if (itemViewType != i16) {
                view2 = null;
                i16 = itemViewType;
            }
            if (this.f197190m == null) {
                this.f197190m = new FrameLayout(context);
            }
            view2 = baseAdapter.getView(i17, view2, this.f197190m);
            view2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view2.getMeasuredWidth());
        }
        mMListPopupWindow4.c(Math.min(iMax, this.f197187g));
        this.f197184d.f185879g.setInputMethodMode(2);
        this.f197184d.d();
        this.f197184d.f185881i.setOnKeyListener(this);
        this.f197184d.f185881i.setSelector(new ColorDrawable(context.getResources().getColor(R.color.a9e)));
        this.f197184d.f185881i.setDividerHeight(0);
        this.f197184d.f185881i.setVerticalScrollBarEnabled(true);
        this.f197184d.f185881i.setHorizontalScrollBarEnabled(false);
        return true;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f197189i;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f197189i = this.f197186f.getViewTreeObserver();
            }
            this.f197189i.removeGlobalOnLayoutListener(this);
            this.f197189i = null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        c();
        View view = this.f197186f;
        view.isShown();
        if (c()) {
            if (!view.isShown()) {
                a();
                return;
            }
            if (c()) {
                boolean z16 = this.f197193p;
                DisplayMetrics displayMetrics = this.f197185e.getResources().getDisplayMetrics();
                if (z16 != (displayMetrics.widthPixels > displayMetrics.heightPixels)) {
                    this.f197184d.a();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/SubMenuHelperBase", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (keyEvent.getAction() != 1 || i16 != 82) {
            ie0.a.i(false, this, "com/tencent/mm/ui/tools/SubMenuHelperBase", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        a();
        ie0.a.i(true, this, "com/tencent/mm/ui/tools/SubMenuHelperBase", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return true;
    }
}
