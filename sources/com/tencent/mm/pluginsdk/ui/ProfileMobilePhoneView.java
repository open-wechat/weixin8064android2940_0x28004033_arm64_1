package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ProfileMobilePhoneView extends ProfileItemView {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f179526o = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f179527e;

    /* renamed from: f, reason: collision with root package name */
    public String f179528f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f179529g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f179530h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f179531i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f179532m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnClickListener f179533n;

    public ProfileMobilePhoneView(Context context, View.OnClickListener onClickListener) {
        super(context, null);
        this.f179533n = onClickListener;
        this.f179530h = context;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public void a() {
        this.f179531i = (TextView) findViewById(R.id.ku7);
        this.f179532m = (LinearLayout) findViewById(R.id.ku6);
        for (int i16 = 0; i16 < 5; i16++) {
            this.f179532m.getChildAt(i16).setOnClickListener(new p2(this));
        }
    }

    public boolean b() {
        int i16;
        TextView textView = this.f179531i;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = is4.a.h(getContext(), R.dimen.f36598f7);
            this.f179531i.setLayoutParams(layoutParams);
        }
        if (this.f179532m == null) {
            return false;
        }
        if (x8.K0(this.f179527e) || !x8.Q0(this.f179527e).booleanValue()) {
            String str = this.f179527e;
            if (str != null && !x8.Q0(str).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProfileMobilePhoneView", "mobile format is error----%s", this.f179527e);
            }
            i16 = 0;
        } else {
            View childAt = this.f179532m.getChildAt(0);
            if (childAt != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) childAt).setText(this.f179527e);
            }
            i16 = 1;
        }
        int i17 = i16;
        if (!x8.K0(this.f179528f)) {
            String[] strArrC = com.tencent.mm.contact.a.c(this.f179525d, this.f179528f);
            this.f179529g = strArrC;
            if (strArrC != null) {
                setVisibility(0);
                while (i16 < this.f179529g.length + i17) {
                    View childAt2 = this.f179532m.getChildAt(i16);
                    if (childAt2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(childAt2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(childAt2, "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ((TextView) childAt2).setText(this.f179529g[i16 - i17]);
                    }
                    i16++;
                }
            }
        }
        while (i16 < 5) {
            View childAt3 = this.f179532m.getChildAt(i16);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(childAt3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(childAt3, "com/tencent/mm/pluginsdk/ui/ProfileMobilePhoneView", "refreshUI", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i16++;
        }
        if (i17 != 1 && x8.K0(this.f179528f)) {
            setVisibility(8);
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public int getLayout() {
        return R.layout.f45381cb1;
    }

    public ProfileMobilePhoneView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProfileMobilePhoneView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179530h = context;
    }
}
