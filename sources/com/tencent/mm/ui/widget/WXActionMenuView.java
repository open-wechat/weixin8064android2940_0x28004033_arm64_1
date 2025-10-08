package com.tencent.mm.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.f;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import y45.w3;
import y45.x3;

/* loaded from: classes6.dex */
public class WXActionMenuView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f198089r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f198090d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f198091e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f198092f;

    /* renamed from: g, reason: collision with root package name */
    public View f198093g;

    /* renamed from: h, reason: collision with root package name */
    public MenuItem f198094h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f198095i;

    /* renamed from: m, reason: collision with root package name */
    public int f198096m;

    /* renamed from: n, reason: collision with root package name */
    public x3 f198097n;

    /* renamed from: o, reason: collision with root package name */
    public Activity f198098o;

    /* renamed from: p, reason: collision with root package name */
    public final float f198099p;

    /* renamed from: q, reason: collision with root package name */
    public w3 f198100q;

    public WXActionMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getShowAsAction() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = this.f198094h.getClass().getDeclaredField("mShowAsAction");
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(this.f198094h)).intValue();
        } catch (Exception unused) {
            return 2;
        }
    }

    private void setMenuBackgroundColor(int i16) {
        View view = this.f198093g;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
    }

    private void setMenuBackgroundDrawble(Drawable drawable) {
        View view = this.f198093g;
        if (view == null || drawable == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
    }

    public final void a(Activity activity, MenuItem menuItem, w3 w3Var, x3 x3Var) {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        TextView textView3;
        ImageView imageView2;
        this.f198098o = activity;
        this.f198097n = x3Var;
        this.f198100q = w3Var;
        m2.j("MicroMsg.WXActionMenuView", "buildMMActionMenuView, menuCustomParam: %s.", w3Var);
        m2.j("MicroMsg.WXActionMenuView", "initialize : itemData: %s.", menuItem);
        this.f198094h = menuItem;
        this.f198100q.getClass();
        this.f198096m = (int) ((32 * this.f198099p) + 0.5f);
        this.f198100q.getClass();
        setMenuBackgroundColor(0);
        this.f198100q.getClass();
        setMenuBackgroundDrawble(null);
        this.f198100q.getClass();
        setMenuTitleTextColor(-1);
        this.f198100q.getClass();
        setMenuTitleTextSize(-1.0f);
        this.f198100q.getClass();
        this.f198100q.getClass();
        setIcon(menuItem.getIcon());
        setTitle(menuItem.getTitle());
        setId(menuItem.getItemId());
        setVisibility(menuItem.isVisible() ? 0 : 8);
        setEnabled(menuItem.isEnabled());
        menuItem.hasSubMenu();
        if (this.f198094h == null) {
            m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction, mItemData is null", null);
            return;
        }
        View view = this.f198093g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int showAsAction = getShowAsAction();
        m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction, showAsAction: %s.", Integer.valueOf(showAsAction));
        if ((showAsAction & 2) == 2 || (showAsAction & 1) == 1 || (showAsAction & 8) == 8) {
            if (this.f198094h.getIcon() != null && (imageView = this.f198092f) != null) {
                imageView.setVisibility(0);
                TextView textView4 = this.f198091e;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is menuTitle gone, menuIcon show.", null);
                return;
            }
            if (this.f198094h.getTitle() != null && (textView = this.f198091e) != null) {
                textView.setVisibility(0);
                ImageView imageView3 = this.f198092f;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is menuTitle show, menuIcon gone.", null);
                return;
            }
            ImageView imageView4 = this.f198092f;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            TextView textView5 = this.f198091e;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            View view2 = this.f198093g;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is all gone", null);
            return;
        }
        if ((showAsAction & 4) == 4 || (showAsAction & 0) == 0) {
            ImageView imageView5 = this.f198092f;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            if (this.f198094h.getTitle() != null && (textView2 = this.f198091e) != null) {
                textView2.setVisibility(0);
                ImageView imageView6 = this.f198092f;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
            }
            m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is menuTitle show, menuIcon gone.", null);
            return;
        }
        if (this.f198094h.getIcon() != null && (imageView2 = this.f198092f) != null) {
            imageView2.setVisibility(0);
            TextView textView6 = this.f198091e;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is menuTitle gone, menuIcon show.", null);
            return;
        }
        if (this.f198094h.getTitle() != null && (textView3 = this.f198091e) != null) {
            textView3.setVisibility(0);
            ImageView imageView7 = this.f198092f;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is menuTitle show, menuIcon gone.", null);
            return;
        }
        ImageView imageView8 = this.f198092f;
        if (imageView8 != null) {
            imageView8.setVisibility(8);
        }
        TextView textView7 = this.f198091e;
        if (textView7 != null) {
            textView7.setVisibility(8);
        }
        View view3 = this.f198093g;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/widget/WXActionMenuView", "adapterMenuShowAsAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m2.j("MicroMsg.WXActionMenuView", "adapterMenuShowAsAction is all gone", null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        x3 x3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/WXActionMenuView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == this.f198093g && (x3Var = this.f198097n) != null) {
            x3Var.a(this.f198098o, this.f198094h);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/WXActionMenuView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void setIcon(Drawable drawable) {
        this.f198095i = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i16 = this.f198096m;
            if (intrinsicWidth > i16) {
                intrinsicHeight = (int) (intrinsicHeight * (i16 / intrinsicWidth));
                intrinsicWidth = i16;
            }
            if (intrinsicHeight > i16) {
                intrinsicWidth = (int) (intrinsicWidth * (i16 / intrinsicHeight));
            } else {
                i16 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i16);
        }
        setMenuIcon(drawable);
    }

    public void setMenuIcon(Drawable drawable) {
        ImageView imageView = this.f198092f;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setMenuTitleText(CharSequence charSequence) {
        TextView textView = this.f198091e;
        if (textView != null) {
            textView.setText(charSequence);
            this.f198091e.setContentDescription(charSequence);
        }
        if (x8.J0(charSequence) || x8.K0(charSequence.toString()) || charSequence.toString().contains(getContext().getResources().getString(R.string.f46903ba5))) {
            return;
        }
        this.f198092f.setContentDescription(((Object) charSequence) + getContext().getResources().getString(R.string.f46903ba5));
    }

    public void setMenuTitleTextColor(int i16) {
        TextView textView = this.f198091e;
        if (textView == null || i16 <= 0) {
            return;
        }
        textView.setTextColor(i16);
    }

    public void setMenuTitleTextSize(float f16) {
        TextView textView = this.f198091e;
        if (textView == null || f16 <= 0.0f) {
            return;
        }
        textView.setTextSize(f16);
    }

    public void setTitle(CharSequence charSequence) {
        setMenuTitleText(charSequence);
    }

    public WXActionMenuView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f198091e = null;
        this.f198092f = null;
        Resources resources = context.getResources();
        this.f198090d = context;
        float f16 = resources.getDisplayMetrics().density;
        this.f198099p = f16;
        this.f198096m = (int) ((f16 * 32.0f) + 0.5f);
        m2.j("MicroMsg.WXActionMenuView", "mMaxIconSize : %s, mDefaultNormalActionbarHeight: %s.", Integer.valueOf(this.f198096m), Integer.valueOf(eo.a.b((Activity) context, (int) context.getResources().getDimension(context.getResources().getConfiguration().orientation == 2 ? R.dimen.f36437ax : R.dimen.f36438ay))));
        setOnClickListener(this);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44008bd, this);
        this.f198093g = viewInflate;
        if (viewInflate.getLayoutParams() != null) {
            this.f198093g.getLayoutParams().width = -2;
            this.f198093g.getLayoutParams().height = -1;
        } else {
            this.f198093g.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        }
        this.f198091e = (TextView) findViewById(R.id.jgj);
        this.f198092f = (ImageView) findViewById(R.id.jgr);
        f.b(this.f198091e, R.dimen.f36376b);
    }
}
