package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ProfileEditPhoneNumberView extends ProfileItemView implements x1 {

    /* renamed from: e, reason: collision with root package name */
    public String f179512e;

    /* renamed from: f, reason: collision with root package name */
    public String f179513f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f179514g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f179515h;

    /* renamed from: i, reason: collision with root package name */
    public View f179516i;

    /* renamed from: m, reason: collision with root package name */
    public n2 f179517m;

    public ProfileEditPhoneNumberView(Context context) {
        super(context, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public void a() {
        this.f179515h = (LinearLayout) findViewById(R.id.j8u);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.caw, (ViewGroup) null);
        this.f179516i = viewInflate;
        View viewFindViewById = this.f179516i.findViewById(R.id.kua);
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        viewFindViewById.setOnClickListener(new m2(this));
        this.f179515h.addView(this.f179516i, layoutParams);
    }

    public void b(String str, boolean z16, boolean z17) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cax, (ViewGroup) null);
        MMPhoneNumberEditText mMPhoneNumberEditText = (MMPhoneNumberEditText) viewInflate.findViewById(R.id.kuc);
        View viewFindViewById = viewInflate.findViewById(R.id.csb);
        View viewFindViewById2 = viewInflate.findViewById(R.id.f41963i22);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new k2(this, viewInflate));
        }
        mMPhoneNumberEditText.setHint(getResources().getString(R.string.f45808d3));
        if (z16) {
            mMPhoneNumberEditText.f179487f = true;
            Drawable drawable = mMPhoneNumberEditText.getResources().getDrawable(R.raw.info_icon);
            mMPhoneNumberEditText.f179485d = drawable;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), mMPhoneNumberEditText.f179485d.getIntrinsicHeight());
            mMPhoneNumberEditText.setFocusable(false);
            mMPhoneNumberEditText.setCompoundDrawablesWithIntrinsicBounds(mMPhoneNumberEditText.getCompoundDrawables()[0], mMPhoneNumberEditText.getCompoundDrawables()[1], mMPhoneNumberEditText.f179485d, mMPhoneNumberEditText.getCompoundDrawables()[3]);
        }
        mMPhoneNumberEditText.setCallback(this);
        mMPhoneNumberEditText.setText(str);
        mMPhoneNumberEditText.setSelection(mMPhoneNumberEditText.getText().length());
        mMPhoneNumberEditText.setBackgroundColor(getResources().getColor(R.color.a9e));
        View viewFindViewById3 = viewInflate.findViewById(R.id.kud);
        viewFindViewById3.setPadding(viewFindViewById3.getPaddingLeft(), 0, viewFindViewById3.getPaddingRight(), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        LinearLayout linearLayout = this.f179515h;
        linearLayout.addView(viewInflate, linearLayout.getChildCount() - 1, layoutParams);
        mMPhoneNumberEditText.setPadding(0, 0, 0, 0);
        if (z17) {
            mMPhoneNumberEditText.requestFocus();
            mMPhoneNumberEditText.postDelayed(new l2(this, mMPhoneNumberEditText), 100L);
        }
        n2 n2Var = this.f179517m;
        if (n2Var != null) {
            n2Var.a(mMPhoneNumberEditText);
        }
        if (viewFindViewById2 != null) {
            if (this.f179515h.getChildCount() > 5) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "addView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "addView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "addView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "addView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c(String str, boolean z16, boolean z17) {
        b(str, z16, z17);
        if (this.f179515h.getChildCount() > 5) {
            d();
        } else {
            g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        for (int i16 = 1; i16 < this.f179515h.getChildCount(); i16++) {
            this.f179515h.getChildAt(i16).clearFocus();
        }
    }

    public final void d() {
        View view = this.f179516i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "hideBottomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "hideBottomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n2 n2Var = this.f179517m;
        if (n2Var != null) {
            n2Var.c();
        }
    }

    public boolean e() {
        ArrayList<String> phoneNumberList = getPhoneNumberList();
        if (phoneNumberList == null || phoneNumberList.isEmpty()) {
            return this.f179514g != null;
        }
        if (this.f179514g == null || phoneNumberList.size() != this.f179514g.length) {
            return true;
        }
        Iterator<String> it = phoneNumberList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (!it.next().equals(this.f179514g[i16])) {
                return true;
            }
            i16++;
        }
        return false;
    }

    public boolean f() {
        View view = this.f179516i;
        return view != null && view.getVisibility() == 0;
    }

    public final void g() {
        View view = this.f179516i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "showBottomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView", "showBottomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n2 n2Var = this.f179517m;
        if (n2Var != null) {
            n2Var.c();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public int getLayout() {
        return R.layout.cay;
    }

    public ArrayList<String> getPhoneNumberList() {
        int childCount = this.f179515h.getChildCount();
        if (childCount == 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>(childCount);
        for (int i16 = 0; i16 < childCount; i16++) {
            View viewFindViewById = this.f179515h.getChildAt(i16).findViewById(R.id.kuc);
            if (viewFindViewById instanceof MMPhoneNumberEditText) {
                String string = ((MMPhoneNumberEditText) viewFindViewById).getText().toString();
                if (!x8.K0(string) && !string.trim().equals("")) {
                    arrayList.add(string);
                }
            }
        }
        if (!x8.K0(this.f179512e) && arrayList.size() > 0) {
            arrayList.remove(0);
        }
        return arrayList;
    }

    public ProfileEditPhoneNumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ProfileEditPhoneNumberView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
