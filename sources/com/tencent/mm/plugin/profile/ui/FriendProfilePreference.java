package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.repairer.config.remark.RepairerConfigFriendPermissionFold;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.sj;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import qy1.d;
import wk5.n0;
import yf3.j7;
import yf3.k7;
import yf3.l7;
import yf3.m7;
import yf3.o7;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\b\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/FriendProfilePreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FriendProfilePreference extends Preference {
    public final Context K;
    public LinearLayout L;
    public final List M;
    public boolean N;
    public TextView P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendProfilePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.M = new ArrayList();
        this.K = context;
        this.G = R.layout.byv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        String string;
        Context context;
        LinearLayout linearLayout;
        o.g(view, "view");
        super.F(view);
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        if (textView != null) {
            textView.setText(this.f186184h);
        }
        if (textView != null) {
            sj.b(textView);
        }
        TextView textView2 = this.P;
        if (textView2 != null && (linearLayout = this.L) != null) {
            linearLayout.removeView(textView2);
        }
        Iterator it = this.M.iterator();
        byte b16 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            string = null;
            f0 f0Var = null;
            context = this.K;
            if (!zHasNext) {
                break;
            }
            o7 o7Var = (o7) it.next();
            CharSequence charSequence = o7Var.f435799i;
            byte b17 = charSequence == null || n0.K(charSequence);
            Drawable drawable = o7Var.f435797g;
            if (b17 == true && drawable == null) {
                View view2 = o7Var.f435792b;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view3 = o7Var.f435792b;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view3, "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                o7Var.f435793c.setText(is4.a.r(context, o7Var.f435791a));
                ImageView imageView = o7Var.f435796f;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    imageView.setVisibility(0);
                    f0Var = f0.f319900a;
                }
                if (f0Var == null) {
                    imageView.setVisibility(8);
                }
                imageView.setOnClickListener(new k7(o7Var));
                CharSequence charSequence2 = o7Var.f435799i;
                TextView textView3 = o7Var.f435794d;
                textView3.setText(charSequence2);
                boolean z16 = o7Var.f435800j == 1;
                SnsMethodCalculate.markStartTimeMs("setSingleLine", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
                textView3.setSingleLine(z16);
                SnsMethodCalculate.markEndTimeMs("setSingleLine", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
                textView3.setMaxLines(o7Var.f435800j);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setOnTouchListener(new w0());
                di5.a aVar = o7Var.f435801k;
                if (aVar != null) {
                    TextView textView4 = o7Var.f435795e;
                    if (textView4.getVisibility() == 8) {
                        textView4.setVisibility(4);
                        textView4.setOnTouchListener(new w0());
                        m7 m7Var = new m7(aVar);
                        String strR = is4.a.r(view.getContext(), R.string.n_9);
                        SpannableString spannableString = new SpannableString(strR);
                        spannableString.setSpan(m7Var, 0, strR.length(), 17);
                        textView4.setText(spannableString);
                    }
                    textView3.post(new l7(o7Var));
                }
                LinearLayout linearLayout2 = this.L;
                if (linearLayout2 != null) {
                    View view4 = o7Var.f435792b;
                    if (view4.getParent() == null) {
                        linearLayout2.addView(view4);
                    }
                }
                b16 = true;
            }
        }
        if (b16 == true) {
            return;
        }
        if (this.P == null) {
            TextView textView5 = new TextView(context);
            textView5.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            int i16 = d.g().c(new RepairerConfigFriendPermissionFold()) == 2 ? 1 : 0;
            if (this.N) {
                i16 += 2;
            }
            if (i16 == 0) {
                string = textView5.getContext().getString(R.string.nua);
            } else if (i16 == 1) {
                string = textView5.getContext().getString(R.string.nud);
            } else if (i16 == 2) {
                string = textView5.getContext().getString(R.string.nub);
            } else if (i16 == 3) {
                string = textView5.getContext().getString(R.string.nuc);
            }
            textView5.setText(string);
            textView5.setTextSize(0, is4.a.h(textView5.getContext(), R.dimen.f36736j4));
            int color = textView5.getContext().getColor(R.color.f35361a84);
            SnsMethodCalculate.markStartTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
            textView5.setTextColor(color);
            SnsMethodCalculate.markEndTimeMs("setTextColor", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
            this.P = textView5;
        }
        LinearLayout linearLayout3 = this.L;
        if (linearLayout3 != null) {
            linearLayout3.addView(this.P);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup parent) {
        o.g(parent, "parent");
        View viewG = super.G(parent);
        Object systemService = this.K.getSystemService("layout_inflater");
        o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ViewGroup viewGroup = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup.removeAllViews();
        ((LayoutInflater) systemService).inflate(R.layout.f44788e11, viewGroup);
        this.L = (LinearLayout) viewG.findViewById(R.id.tsx);
        return viewG;
    }

    public final void T(int i16, CharSequence charSequence, int i17, di5.a aVar, boolean z16) {
        Object next;
        List list = this.M;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((o7) next).f435791a == i16) {
                    break;
                }
            }
        }
        o7 o7Var = (o7) next;
        if (o7Var != null) {
            o7Var.f435799i = charSequence;
            o7Var.f435800j = i17;
            return;
        }
        Context context = this.f186180d;
        Object systemService = context.getSystemService("layout_inflater");
        o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.f44789e12, (ViewGroup) null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "createItem", "(ILjava/lang/CharSequence;ILkotlin/jvm/functions/Function0;Z)Lcom/tencent/mm/plugin/profile/ui/ItemView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewInflate, "com/tencent/mm/plugin/profile/ui/FriendProfilePreference", "createItem", "(ILjava/lang/CharSequence;ILkotlin/jvm/functions/Function0;Z)Lcom/tencent/mm/plugin/profile/ui/ItemView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) viewInflate.findViewById(R.id.snr);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = is4.a.h(context, R.dimen.f36598f7);
        textView.setLayoutParams(layoutParams);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.sno);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.snq);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.snp);
        o.d(textView2);
        o.d(textView3);
        o.d(imageView);
        ((ArrayList) list).add(new o7(i16, viewInflate, textView, textView2, textView3, imageView, null, j7.f435662d, charSequence, i17, aVar, z16));
    }

    public final void V(int i16, CharSequence charSequence, boolean z16) {
        T(i16, charSequence, z16 ? 1 : Integer.MAX_VALUE, null, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendProfilePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.M = new ArrayList();
        this.K = context;
        this.G = R.layout.byv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendProfilePreference(Context context) {
        super(context);
        o.g(context, "context");
        this.M = new ArrayList();
        this.K = context;
        this.G = R.layout.byv;
    }
}
