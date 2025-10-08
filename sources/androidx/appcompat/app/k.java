package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class k {
    public TextView A;
    public TextView B;
    public View C;
    public ListAdapter D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f5010J;
    public final boolean K;
    public final Handler L;

    /* renamed from: a, reason: collision with root package name */
    public final Context f5011a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f5012b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f5013c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5014d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f5015e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f5016f;

    /* renamed from: g, reason: collision with root package name */
    public ListView f5017g;

    /* renamed from: h, reason: collision with root package name */
    public View f5018h;

    /* renamed from: i, reason: collision with root package name */
    public int f5019i;

    /* renamed from: k, reason: collision with root package name */
    public Button f5021k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f5022l;

    /* renamed from: m, reason: collision with root package name */
    public Message f5023m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f5024n;

    /* renamed from: o, reason: collision with root package name */
    public Button f5025o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f5026p;

    /* renamed from: q, reason: collision with root package name */
    public Message f5027q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f5028r;

    /* renamed from: s, reason: collision with root package name */
    public Button f5029s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f5030t;

    /* renamed from: u, reason: collision with root package name */
    public Message f5031u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f5032v;

    /* renamed from: w, reason: collision with root package name */
    public NestedScrollView f5033w;

    /* renamed from: y, reason: collision with root package name */
    public Drawable f5035y;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f5036z;

    /* renamed from: j, reason: collision with root package name */
    public boolean f5020j = false;

    /* renamed from: x, reason: collision with root package name */
    public int f5034x = 0;
    public int E = -1;
    public final View.OnClickListener M = new d(this);

    public k(Context context, i0 i0Var, Window window) {
        this.f5011a = context;
        this.f5012b = i0Var;
        this.f5013c = window;
        this.L = new i(i0Var);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, g0.a.f234460f, R.attr.f34932ad, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.G = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.H = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.I = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f5010J = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.K = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f5014d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        i0Var.v(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public final void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public final ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void d(int i16, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.L.obtainMessage(i16, onClickListener);
        }
        if (i16 == -3) {
            this.f5030t = charSequence;
            this.f5031u = message;
            this.f5032v = drawable;
        } else if (i16 == -2) {
            this.f5026p = charSequence;
            this.f5027q = message;
            this.f5028r = drawable;
        } else {
            if (i16 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f5022l = charSequence;
            this.f5023m = message;
            this.f5024n = drawable;
        }
    }
}
