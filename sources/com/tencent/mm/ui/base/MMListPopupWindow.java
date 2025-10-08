package com.tencent.mm.ui.base;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.ok;
import tw4.a4;
import tw4.b4;
import tw4.c4;
import tw4.d4;
import tw4.d5;
import tw4.x3;
import tw4.y3;
import tw4.z3;

/* loaded from: classes12.dex */
public class MMListPopupWindow {

    /* renamed from: a */
    public final d4 f185873a;

    /* renamed from: b */
    public final c4 f185874b;

    /* renamed from: c */
    public final b4 f185875c;

    /* renamed from: d */
    public final z3 f185876d;

    /* renamed from: e */
    public final int f185877e;

    /* renamed from: f */
    public final Context f185878f;

    /* renamed from: g */
    public final d5 f185879g;

    /* renamed from: h */
    public ListAdapter f185880h;

    /* renamed from: i */
    public y3 f185881i;

    /* renamed from: j */
    public int f185882j;

    /* renamed from: k */
    public int f185883k;

    /* renamed from: l */
    public int f185884l;

    /* renamed from: m */
    public int f185885m;

    /* renamed from: n */
    public boolean f185886n;

    /* renamed from: o */
    public boolean f185887o;

    /* renamed from: p */
    public DataSetObserver f185888p;

    /* renamed from: q */
    public View f185889q;

    /* renamed from: r */
    public AdapterView.OnItemClickListener f185890r;

    /* renamed from: s */
    public final Handler f185891s;

    /* renamed from: t */
    public final Rect f185892t;

    /* renamed from: u */
    public boolean f185893u;

    /* renamed from: v */
    public boolean f185894v;

    public MMListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.gj);
    }

    public void a() {
        d5 d5Var = this.f185879g;
        d5Var.dismiss();
        d5Var.setContentView(null);
        this.f185881i = null;
        this.f185891s.removeCallbacks(this.f185873a);
    }

    public void b(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f185888p;
        if (dataSetObserver == null) {
            this.f185888p = new a4(this, null);
        } else {
            ListAdapter listAdapter2 = this.f185880h;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f185880h = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f185888p);
        }
        y3 y3Var = this.f185881i;
        if (y3Var != null) {
            y3Var.setAdapter(this.f185880h);
        }
    }

    public void c(int i16) {
        Drawable background = this.f185879g.getBackground();
        if (background == null) {
            this.f185883k = i16;
            return;
        }
        Rect rect = this.f185892t;
        background.getPadding(rect);
        this.f185883k = rect.left + rect.right + i16;
    }

    public void d() {
        int i16;
        View view;
        int i17;
        int i18;
        int i19;
        y3 y3Var;
        y3 y3Var2 = this.f185881i;
        d5 d5Var = this.f185879g;
        Context context = this.f185878f;
        if (y3Var2 == null) {
            y3 y3Var3 = new y3(context, !this.f185893u, null);
            this.f185881i = y3Var3;
            y3Var3.setAdapter(this.f185880h);
            this.f185881i.setOnItemClickListener(this.f185890r);
            this.f185881i.setFocusable(true);
            this.f185881i.setFocusableInTouchMode(true);
            this.f185881i.setDivider(null);
            this.f185881i.setDividerHeight(0);
            this.f185881i.setOnItemSelectedListener(new x3(this));
            this.f185881i.setOnScrollListener(this.f185875c);
            d5Var.setContentView(this.f185881i);
        }
        Drawable background = d5Var.getBackground();
        Rect rect = this.f185892t;
        if (background != null) {
            background.getPadding(rect);
            int i26 = rect.top;
            i16 = rect.bottom + i26;
            if (!this.f185886n) {
                this.f185885m = -i26;
            }
        } else {
            rect.setEmpty();
            i16 = 0;
        }
        boolean z16 = d5Var.getInputMethodMode() == 2;
        View view2 = this.f185889q;
        int i27 = this.f185885m;
        Rect rect2 = new Rect();
        view2.getWindowVisibleDisplayFrame(rect2);
        view2.getLocationOnScreen(new int[2]);
        int i28 = rect2.bottom;
        if (z16) {
            view2.getContext().getResources();
            i28 = ok.d(view2.getContext()).y;
        }
        int i29 = i28 - i27;
        if (d5Var.getBackground() != null) {
            d5Var.getBackground().getPadding(rect);
            i29 -= rect.top + rect.bottom;
        }
        if (this.f185882j != -1) {
            int i36 = this.f185883k;
            int iMakeMeasureSpec = i36 != -2 ? i36 != -1 ? View.MeasureSpec.makeMeasureSpec(i36, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            y3 y3Var4 = this.f185881i;
            i29 -= 0;
            int listPaddingTop = y3Var4.getListPaddingTop();
            int listPaddingBottom = y3Var4.getListPaddingBottom();
            int dividerHeight = y3Var4.getDividerHeight();
            Drawable divider = y3Var4.getDivider();
            ListAdapter adapter = y3Var4.getAdapter();
            if (adapter == null) {
                i29 = listPaddingTop + listPaddingBottom;
            } else {
                int measuredHeight = listPaddingTop + listPaddingBottom;
                if (dividerHeight <= 0 || divider == null) {
                    dividerHeight = 0;
                }
                int count = adapter.getCount();
                int i37 = 0;
                int i38 = 0;
                View view3 = null;
                while (true) {
                    if (i37 >= count) {
                        i29 = measuredHeight;
                        break;
                    }
                    int itemViewType = adapter.getItemViewType(i37);
                    if (itemViewType != i38) {
                        i38 = itemViewType;
                        view = null;
                    } else {
                        view = view3;
                    }
                    View view4 = adapter.getView(i37, view, y3Var4);
                    int i39 = view4 == null ? 0 : view4.getLayoutParams().height;
                    int iMakeMeasureSpec2 = i39 > 0 ? View.MeasureSpec.makeMeasureSpec(i39, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0);
                    if (view4 != null) {
                        view4.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    if (i37 > 0) {
                        measuredHeight += dividerHeight;
                    }
                    if (view4 != null) {
                        measuredHeight += view4.getMeasuredHeight();
                    }
                    if (measuredHeight >= i29) {
                        break;
                    }
                    i37++;
                    view3 = view4;
                }
            }
            i16 = i29 > 0 ? i16 + 0 : 0;
        }
        int i46 = i29 + i16;
        boolean z17 = d5Var.getInputMethodMode() == 2;
        if (d5Var.isShowing()) {
            int width = this.f185883k;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.f185889q.getWidth();
            }
            int i47 = this.f185882j;
            if (i47 == -1) {
                int i48 = z17 ? i46 : -1;
                if (z17) {
                    d5Var.setWindowLayoutMode(this.f185883k == -1 ? -1 : 0, 0);
                } else {
                    d5Var.setWindowLayoutMode(this.f185883k == -1 ? -1 : 0, -1);
                }
                i46 = i48;
            } else if (i47 != -2) {
                i46 = i47;
            }
            d5Var.update(width, i46);
            d5Var.setOutsideTouchable(!this.f185887o);
            if (this.f185894v) {
                d5Var.showAtLocation(this.f185889q, 17, 0, 0);
                return;
            } else {
                d5Var.showAtLocation(this.f185889q, 53, this.f185884l, this.f185885m);
                return;
            }
        }
        int i49 = this.f185883k;
        if (i49 == -1) {
            i18 = -1;
            i17 = -2;
        } else {
            i17 = -2;
            if (i49 == -2) {
                d5Var.setWidth(this.f185889q.getWidth());
            } else {
                d5Var.setWidth(i49);
            }
            i18 = 0;
        }
        int i56 = this.f185882j;
        if (i56 == -1) {
            i19 = -1;
        } else {
            if (i56 == i17) {
                d5Var.setHeight(i46);
            } else {
                d5Var.setHeight(i56);
            }
            i19 = 0;
        }
        d5Var.setWindowLayoutMode(i18, i19);
        d5Var.setOutsideTouchable(!this.f185887o);
        d5Var.f367600a = this.f185874b;
        if (this.f185894v) {
            d5Var.showAtLocation(this.f185889q, 17, 0, 0);
        } else {
            d5Var.showAtLocation(this.f185889q, 53, this.f185884l, this.f185885m);
        }
        this.f185881i.setSelection(-1);
        if ((!this.f185893u || this.f185881i.isInTouchMode()) && (y3Var = this.f185881i) != null) {
            y3Var.f367877d = true;
            y3Var.requestLayout();
        }
        if (this.f185893u) {
            return;
        }
        this.f185891s.post(this.f185876d);
    }

    public MMListPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        this.f185873a = new d4(this, null);
        this.f185874b = new c4(this, null);
        this.f185875c = new b4(this, null);
        this.f185876d = new z3(this, null);
        this.f185877e = Integer.MAX_VALUE;
        this.f185882j = -2;
        this.f185883k = -2;
        this.f185887o = false;
        this.f185891s = new Handler();
        this.f185892t = new Rect();
        this.f185894v = false;
        this.f185878f = context;
        d5 d5Var = new d5(context);
        this.f185879g = d5Var;
        d5Var.setInputMethodMode(1);
    }
}
