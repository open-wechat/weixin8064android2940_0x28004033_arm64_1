package r75;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.core.provider.AccProviderFactory;
import com.tencent.mm.kiss.widget.textview.StaticTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s9;
import com.tencent.mm.ui.base.MMVerticalTextView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.view.x2c.X2CMergeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class g implements e0 {

    /* renamed from: d */
    public static final int f343033d = m2.g();

    /* renamed from: a */
    public int f343034a;

    /* renamed from: b */
    public int f343035b;

    /* renamed from: c */
    public List f343036c;

    public View b(Context ctx, ViewGroup parent, boolean z16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewC = c(ctx);
        if (viewC == null) {
            return null;
        }
        if (viewC instanceof X2CMergeView) {
            ArrayList<View> arrayList = new ArrayList();
            X2CMergeView x2CMergeView = (X2CMergeView) viewC;
            int childCount = x2CMergeView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = x2CMergeView.getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                arrayList.add(childAt);
            }
            x2CMergeView.removeAllViews();
            for (View view : arrayList) {
                p0 p0Var = q0.f343063a;
                ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = parent.generateLayoutParams(q0.f343066d);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.d(layoutParamsGenerateLayoutParams);
                if (layoutParams != null) {
                    layoutParamsGenerateLayoutParams.width = layoutParams.width;
                    layoutParamsGenerateLayoutParams.height = layoutParams.height;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (layoutParamsGenerateLayoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParamsGenerateLayoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.rightMargin = marginLayoutParams2.rightMargin;
                    marginLayoutParams.topMargin = marginLayoutParams2.topMargin;
                    marginLayoutParams.leftMargin = marginLayoutParams2.leftMargin;
                    marginLayoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
                    marginLayoutParams.setMarginStart(marginLayoutParams2.getMarginStart());
                    marginLayoutParams.setMarginEnd(marginLayoutParams2.getMarginEnd());
                }
                parent.addView(viewC);
            }
        } else {
            p0 p0Var2 = q0.f343063a;
            viewC.setLayoutParams(parent.generateLayoutParams(q0.f343066d));
            Object tag = viewC.getTag(R.id.psd);
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) tag;
            ViewGroup.LayoutParams layoutParams3 = viewC.getLayoutParams();
            kotlin.jvm.internal.o.f(layoutParams3, "getLayoutParams(...)");
            layoutParams3.width = layoutParams2.width;
            layoutParams3.height = layoutParams2.height;
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (layoutParams3 instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams3.rightMargin = marginLayoutParams4.rightMargin;
                marginLayoutParams3.topMargin = marginLayoutParams4.topMargin;
                marginLayoutParams3.leftMargin = marginLayoutParams4.leftMargin;
                marginLayoutParams3.bottomMargin = marginLayoutParams4.bottomMargin;
                marginLayoutParams3.setMarginStart(marginLayoutParams4.getMarginStart());
                marginLayoutParams3.setMarginEnd(marginLayoutParams4.getMarginEnd());
            }
            if (z16) {
                parent.addView(viewC);
            }
        }
        return viewC;
    }

    public abstract View c(Context context);

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Context ctx, View view, String name, boolean z16, int i16) {
        List list;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(name, "name");
        if (view != 0) {
            m(ctx, view, name);
            if (view instanceof a0) {
                ((a0) view).onFinishInflate();
            }
            if (z16) {
                view.setTag(R.id.tz3, Integer.valueOf(getLayoutId()));
                AccProviderFactory.INSTANCE.onInflateRootAsync(view);
            }
        }
        if (f343033d > 1 || !l() || kotlin.jvm.internal.o.b(name, "include") || (list = this.f343036c) == null) {
            return;
        }
        ((ArrayList) list).add(new c(this, name, d.f343021e, 0L, i16, 4, null));
    }

    public View e(Context ctx, AttributeSet attributeSet, String name, int i16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(attributeSet, "attributeSet");
        kotlin.jvm.internal.o.g(name, "name");
        return f(ctx, attributeSet, name, i16);
    }

    public abstract View f(Context context, AttributeSet attributeSet, String str, int i16);

    public final void g(Context ctx, View view, String name, int i16) {
        List list;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(name, "name");
        if (view != null) {
            m(ctx, view, name);
        }
        if (f343033d > 1 || kotlin.jvm.internal.o.b(name, "include") || (list = this.f343036c) == null) {
            return;
        }
        ((ArrayList) list).add(new c(this, name, d.f343021e, 0L, i16, 4, null));
    }

    public final View h(Context ctx, String name, int i16) {
        List list;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(name, "name");
        if (f343033d <= 1 && l() && (list = this.f343036c) != null) {
            ((ArrayList) list).add(new c(this, name, null, 0L, i16, 6, null));
        }
        d0 d0VarA = q0.f343063a.b().a();
        View viewC = d0VarA != null ? ((q1) d0VarA).c(ctx, name) : null;
        if (viewC != null && kotlin.jvm.internal.o.b(viewC.getTag(R.id.psb), 1)) {
            this.f343034a++;
        }
        return viewC;
    }

    public final AttributeSet i() {
        p0 p0Var = q0.f343063a;
        return q0.f343066d;
    }

    public abstract String j();

    public final float k(Context context, int i16) {
        float fQ = is4.a.q(context);
        return ((!oj.M(fQ, is4.a.u(context)) && !oj.M(fQ, is4.a.v(context))) || i16 == 1690268602 || i16 == -771693267 || i16 == 200122345 || i16 == 999067519 || i16 == -472572735 || i16 == -602931483 || i16 == -1992485345 || i16 == 1262601901 || i16 == 295445588) ? fQ : is4.a.t(context);
    }

    public final boolean l() {
        return kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Context ctx, View view, String str) {
        lw4.h hVar = lw4.h.f301234a;
        int iHashCode = str.hashCode();
        if (iHashCode == -938935918 || iHashCode == 2001146706 || iHashCode == 1666676343 || iHashCode == 1601505219 || iHashCode == 776382189 || iHashCode == 1125864064 || iHashCode == -307023012 || iHashCode == 742575657 || iHashCode == -1455429095 || iHashCode == 1690268602 || iHashCode == 913567 || iHashCode == -472572735 || iHashCode == 295445588 || iHashCode == -720637559 || iHashCode == 625619963 || iHashCode == -124208923 || iHashCode == 310672300 || iHashCode == 1524180521 || iHashCode == -1299757303 || iHashCode == -527895810 || iHashCode == -1374364899 || iHashCode == 132421285 || iHashCode == 418111674 || iHashCode == 540561289 || iHashCode == 1079639440 || iHashCode == 2077030397 || iHashCode == 2076872964 || iHashCode == -771693267 || iHashCode == 200122345 || iHashCode == 999067519 || iHashCode == -1489232690 || iHashCode == -1259604263 || iHashCode == -1601904316 || iHashCode == 1226216429 || iHashCode == 960005444 || iHashCode == -1568925917 || iHashCode == -251296369 || iHashCode == 687897231 || iHashCode == -602931483 || iHashCode == -1992485345 || iHashCode == 1262601901 || iHashCode == -455447493 || iHashCode == 1215740217 || iHashCode == -978427796 || iHashCode == -602460368 || iHashCode == -529817397 || iHashCode == -1880646591) {
            kotlin.jvm.internal.o.g(ctx, "ctx");
            kotlin.jvm.internal.o.g(view, "view");
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                float lineSpacingMultiplier = textView.getLineSpacingMultiplier();
                float lineSpacingExtra = textView.getLineSpacingExtra();
                if (lineSpacingMultiplier < 1.1d) {
                    if (lineSpacingExtra == 0.0f) {
                        textView.setLineSpacing(0.0f, 1.1f);
                    }
                }
            } else if (view instanceof MMNeat7extView) {
                MMNeat7extView mMNeat7extView = (MMNeat7extView) view;
                if (mMNeat7extView.getLineSpacingMultiplier() < 1.1d) {
                    mMNeat7extView.k(0.0f, 1.1f);
                }
            } else if (view instanceof StaticTextView) {
                StaticTextView staticTextView = (StaticTextView) view;
                float lineSpacingMultiplier2 = staticTextView.getLineSpacingMultiplier();
                float lineSpacingExtra2 = staticTextView.getLineSpacingExtra();
                if (lineSpacingMultiplier2 < 1.1d) {
                    if (lineSpacingExtra2 == 0.0f) {
                        staticTextView.e(0.0f, 1.1f);
                    }
                }
            }
            if (kotlin.jvm.internal.o.b(view.getTag(R.id.pse), 1)) {
                return;
            }
            float fK = k(ctx, iHashCode);
            if (iHashCode == -938935918 || iHashCode == 1690268602 || iHashCode == 960005444 || iHashCode == 2076872964 || iHashCode == -251296369) {
                TextView textView2 = (TextView) view;
                float textSize = (textView2.getTextSize() * fK) / is4.a.g(ctx);
                textView2.setTextSize(1, textSize);
                if (iHashCode == -251296369) {
                    androidx.core.widget.a0.b(textView2, 1, (int) textSize, 1, 1);
                }
            } else if (iHashCode == 2001146706 || iHashCode == 687897231) {
                Button button = (Button) view;
                float textSize2 = (button.getTextSize() * fK) / is4.a.g(ctx);
                button.setTextSize(1, textSize2);
                if (iHashCode == 687897231) {
                    androidx.core.widget.a0.b(button, 1, (int) textSize2, 1, 1);
                }
            } else if (iHashCode == 1666676343 || iHashCode == 913567 || iHashCode == -720637559 || iHashCode == -124208923 || iHashCode == 132421285 || iHashCode == 310672300 || iHashCode == 1524180521 || iHashCode == -1489232690 || iHashCode == 625619963 || iHashCode == -978427796 || iHashCode == -1880646591 || iHashCode == -602460368 || iHashCode == -529817397) {
                EditText editText = (EditText) view;
                editText.setTextSize(1, (editText.getTextSize() * fK) / is4.a.g(ctx));
            } else if (iHashCode == -602931483 || iHashCode == -1992485345 || iHashCode == 1262601901) {
                d55.g gVar = (d55.g) view;
                gVar.setTextSize(1, (gVar.getTextSize() * fK) / is4.a.g(ctx));
            } else if (iHashCode == 1601505219) {
                CheckBox checkBox = (CheckBox) view;
                checkBox.setTextSize(1, (checkBox.getTextSize() * fK) / is4.a.g(ctx));
            } else if (iHashCode == -472572735) {
                MMNeat7extView mMNeat7extView2 = (MMNeat7extView) view;
                mMNeat7extView2.l(1, (mMNeat7extView2.getTextSize() * fK) / is4.a.g(ctx));
            } else if (iHashCode == -1568925917) {
                MMVerticalTextView mMVerticalTextView = (MMVerticalTextView) view;
                mMVerticalTextView.setTextSize(mMVerticalTextView.getTextSize() * fK);
            } else if (iHashCode == 295445588) {
                MMCollapsibleTextView mMCollapsibleTextView = (MMCollapsibleTextView) view;
                mMCollapsibleTextView.K(1, (mMCollapsibleTextView.getTextSize() * fK) / is4.a.g(ctx));
            } else if (view instanceof TextView) {
                TextView textView3 = (TextView) view;
                textView3.setTextSize(1, (textView3.getTextSize() * fK) / is4.a.g(ctx));
            }
            t05.c.f360109a.a(view, 1);
        }
    }

    public final void n() {
        List list;
        if (f343033d > 1 || !l() || (list = this.f343036c) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((c) it.next());
        }
        List listT0 = ph5.n0.T0(arrayList);
        List list2 = this.f343036c;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
        ((rd5.t0) rd5.t0.f344539d).g(new f(listT0, this));
    }

    public final void o() {
        this.f343034a = 0;
        this.f343035b = 0;
        if (f343033d > 1 || !l()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f343036c = arrayList;
        arrayList.add(new c(this, "ViewCreate", null, 0L, 0, 14, null));
    }

    public final int p(Context ctx, View view, String name, String value, int i16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(value, "value");
        if (i16 == 0) {
            return Color.parseColor(value);
        }
        g0 g0VarC = q0.f343063a.b().c();
        if (g0VarC == null) {
            return is4.a.d(ctx, i16);
        }
        i1 i1Var = (i1) g0VarC;
        Object objA = i1Var.a(i16);
        if (objA != null) {
            Integer num = objA instanceof Integer ? (Integer) objA : null;
            if (num != null) {
                int iIntValue = num.intValue();
                this.f343035b++;
                return iIntValue;
            }
        }
        int iD = is4.a.d(ctx, i16);
        i1Var.b(i16, Integer.valueOf(iD));
        return iD;
    }

    public final int q(Context ctx, View view, String name, int i16, float f16, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        if (i17 == 0) {
            return w(TypedValue.applyDimension(i16, f16, ctx.getResources().getDisplayMetrics()));
        }
        p0 p0Var = q0.f343063a;
        g0 g0VarC = p0Var.b().c();
        if (g0VarC == null) {
            return w(TypedValue.applyDimension(0, ctx.getResources().getDimension(i17), ctx.getResources().getDisplayMetrics()));
        }
        Object objA = ((i1) g0VarC).a(i17);
        if (objA != null) {
            Float f17 = objA instanceof Float ? (Float) objA : null;
            if (f17 != null) {
                float fFloatValue = f17.floatValue();
                this.f343035b++;
                return w(TypedValue.applyDimension(0, fFloatValue, ctx.getResources().getDisplayMetrics()));
            }
        }
        float dimension = ctx.getResources().getDimension(i17);
        g0 g0VarC2 = p0Var.b().c();
        if (g0VarC2 != null) {
            ((i1) g0VarC2).b(i17, Float.valueOf(dimension));
        }
        return w(TypedValue.applyDimension(0, dimension, ctx.getResources().getDisplayMetrics()));
    }

    public final Drawable r(Context ctx, View view, String name, String value, int i16) {
        Drawable drawableNewDrawable;
        Drawable drawableNewDrawable2;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(value, "value");
        if (wk5.i0.w(value, "#", false) || wk5.i0.w(value, "@color/", false) || wk5.i0.w(value, "@android:color/", false)) {
            return new ColorDrawable(p(ctx, view, name, value, i16));
        }
        if (i16 == 0) {
            return null;
        }
        g0 g0VarC = q0.f343063a.b().c();
        if (g0VarC == null) {
            return is4.a.i(ctx, i16);
        }
        i1 i1Var = (i1) g0VarC;
        Object objA = i1Var.a(i16);
        if (objA != null) {
            Drawable drawable = objA instanceof Drawable ? (Drawable) objA : null;
            if (drawable != null) {
                this.f343035b++;
                Drawable.ConstantState constantState = drawable.getConstantState();
                return (constantState == null || (drawableNewDrawable2 = constantState.newDrawable()) == null) ? is4.a.i(ctx, i16) : drawableNewDrawable2;
            }
        }
        Drawable drawableI = is4.a.i(ctx, i16);
        Drawable.ConstantState constantState2 = drawableI.getConstantState();
        if (constantState2 != null && (drawableNewDrawable = constantState2.newDrawable()) != null) {
            i1Var.b(i16, drawableNewDrawable);
        }
        return drawableI;
    }

    public final int s(Context ctx, View view, String name, int i16, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        if (i17 == 0) {
            return i16;
        }
        g0 g0VarC = q0.f343063a.b().c();
        if (g0VarC == null) {
            return ctx.getResources().getInteger(i17);
        }
        i1 i1Var = (i1) g0VarC;
        Object objA = i1Var.a(i17);
        if (objA != null) {
            Integer num = objA instanceof Integer ? (Integer) objA : null;
            if (num != null) {
                return num.intValue();
            }
        }
        int integer = ctx.getResources().getInteger(i17);
        i1Var.b(i17, Integer.valueOf(integer));
        return integer;
    }

    public final String t(Context ctx, View view, String name, String value, int i16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(value, "value");
        if (i16 == 0) {
            if (TextUtils.isEmpty(value)) {
                return value;
            }
            String strE = s9.e(value);
            kotlin.jvm.internal.o.f(strE, "translate(...)");
            return strE;
        }
        g0 g0VarC = q0.f343063a.b().c();
        if (g0VarC == null) {
            String string = ctx.getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        i1 i1Var = (i1) g0VarC;
        Object objA = i1Var.a(i16);
        if (objA != null) {
            String str = objA instanceof String ? (String) objA : null;
            if (str != null) {
                this.f343035b++;
                return str;
            }
        }
        String string2 = ctx.getString(i16);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        i1Var.b(i16, string2);
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float u(android.content.Context r2, android.view.View r3, java.lang.String r4, int r5, float r6, int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r1 = this;
            java.lang.String r5 = "ctx"
            kotlin.jvm.internal.o.g(r2, r5)
            java.lang.String r5 = "view"
            kotlin.jvm.internal.o.g(r3, r5)
            java.lang.String r5 = "name"
            kotlin.jvm.internal.o.g(r4, r5)
            if (r7 != 0) goto L12
            return r6
        L12:
            r5 = 2131323889(0x7f096bf1, float:1.826647E38)
            r6 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r3.setTag(r5, r0)
            int r3 = r4.hashCode()
            float r3 = r1.k(r2, r3)
            r75.p0 r4 = r75.q0.f343063a
            r75.f0 r5 = r4.b()
            r75.g0 r5 = r5.c()
            if (r5 == 0) goto L74
            r75.i1 r5 = (r75.i1) r5
            java.lang.Object r5 = r5.a(r7)
            if (r5 == 0) goto L53
            boolean r0 = r5 instanceof java.lang.Float
            if (r0 == 0) goto L40
            java.lang.Float r5 = (java.lang.Float) r5
            goto L41
        L40:
            r5 = 0
        L41:
            if (r5 == 0) goto L53
            float r4 = r5.floatValue()
            int r5 = r1.f343035b
            int r5 = r5 + r6
            r1.f343035b = r5
            float r3 = r3 * r4
            float r2 = is4.a.g(r2)
        L51:
            float r3 = r3 / r2
            return r3
        L53:
            android.content.res.Resources r5 = r2.getResources()
            float r5 = r5.getDimension(r7)
            r75.f0 r4 = r4.b()
            r75.g0 r4 = r4.c()
            if (r4 == 0) goto L6e
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            r75.i1 r4 = (r75.i1) r4
            r4.b(r7, r6)
        L6e:
            float r3 = r3 * r5
            float r2 = is4.a.g(r2)
            goto L51
        L74:
            android.content.res.Resources r4 = r2.getResources()
            float r4 = r4.getDimension(r7)
            float r3 = r3 * r4
            float r2 = is4.a.g(r2)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: r75.g.u(android.content.Context, android.view.View, java.lang.String, int, float, int):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Typeface v(android.content.Context r3, android.view.View r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r2 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r3 = "view"
            kotlin.jvm.internal.o.g(r4, r3)
            java.lang.String r3 = "name"
            kotlin.jvm.internal.o.g(r5, r3)
            java.lang.String r3 = "textStyleStr"
            kotlin.jvm.internal.o.g(r6, r3)
            java.lang.String r3 = "fontFamilyStr"
            kotlin.jvm.internal.o.g(r7, r3)
            java.lang.String r3 = "typeFaceStr"
            kotlin.jvm.internal.o.g(r8, r3)
            int r3 = r6.hashCode()
            r4 = -1178781136(0xffffffffb9bd3a30, float:-3.6092242E-4)
            java.lang.String r5 = "italic"
            java.lang.String r0 = "bold"
            r1 = 0
            if (r3 == r4) goto L49
            r4 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r3 == r4) goto L40
            r4 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r3 == r4) goto L37
            goto L4f
        L37:
            boolean r3 = r6.equals(r0)
            if (r3 != 0) goto L3e
            goto L4f
        L3e:
            r1 = 1
            goto L5e
        L40:
            java.lang.String r3 = "normal"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5e
            goto L4f
        L49:
            boolean r3 = r6.equals(r5)
            if (r3 != 0) goto L5d
        L4f:
            boolean r3 = wk5.n0.y(r6, r0, r1)
            if (r3 == 0) goto L5e
            boolean r3 = wk5.n0.y(r6, r5, r1)
            if (r3 == 0) goto L5e
            r1 = 3
            goto L5e
        L5d:
            r1 = 2
        L5e:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            java.lang.String r4 = "create(...)"
            if (r3 != 0) goto L6e
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r7, r1)
            kotlin.jvm.internal.o.f(r3, r4)
            return r3
        L6e:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r3 != 0) goto Lb5
            int r3 = r8.hashCode()
            r5 = -1431958525(0xffffffffaaa60c03, float:-2.9495858E-13)
            if (r3 == r5) goto La0
            r5 = 3522707(0x35c093, float:4.936364E-39)
            if (r3 == r5) goto L94
            r5 = 109326717(0x684317d, float:4.97256E-35)
            if (r3 == r5) goto L88
            goto La8
        L88:
            java.lang.String r3 = "serif"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L91
            goto La8
        L91:
            android.graphics.Typeface r3 = android.graphics.Typeface.SERIF
            goto Lad
        L94:
            java.lang.String r3 = "sans"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L9d
            goto La8
        L9d:
            android.graphics.Typeface r3 = android.graphics.Typeface.SANS_SERIF
            goto Lad
        La0:
            java.lang.String r3 = "monospace"
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto Lab
        La8:
            android.graphics.Typeface r3 = android.graphics.Typeface.DEFAULT
            goto Lad
        Lab:
            android.graphics.Typeface r3 = android.graphics.Typeface.MONOSPACE
        Lad:
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r1)
            kotlin.jvm.internal.o.f(r3, r4)
            return r3
        Lb5:
            android.graphics.Typeface r3 = android.graphics.Typeface.defaultFromStyle(r1)
            java.lang.String r4 = "defaultFromStyle(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r75.g.v(android.content.Context, android.view.View, java.lang.String, java.lang.String, java.lang.String, java.lang.String):android.graphics.Typeface");
    }

    public final int w(float f16) {
        if (f16 < 1.0f && f16 >= 0.0f) {
            f16 = 1.0f;
        }
        return (int) f16;
    }
}
