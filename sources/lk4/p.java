package lk4;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class p extends i0 {

    /* renamed from: f, reason: collision with root package name */
    public final Context f298605f;

    public p(Context context) {
        super(context, R.style.f49748hg);
        v(1);
        this.f298605f = context;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setLayout(-1, -1);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        super.setContentView(w(i16, null, null));
    }

    public final View w(int i16, View view, ViewGroup.LayoutParams layoutParams) {
        Window window = getWindow();
        Context context = this.f298605f;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            window.setGravity(5);
            window.setWindowAnimations(R.style.f50028ot);
        } else {
            window.setGravity(80);
            window.setWindowAnimations(R.style.f49604dp);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.f45206bh3, (ViewGroup) null);
        View viewFindViewById = viewGroup.findViewById(R.id.ohv);
        if (i16 != 0 && view == null) {
            view = getLayoutInflater().inflate(i16, viewGroup, false);
        }
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        FrameLayout frameLayout = displayMetrics2.widthPixels > displayMetrics2.heightPixels ? (FrameLayout) viewGroup.findViewById(R.id.jhe) : (FrameLayout) viewGroup.findViewById(R.id.jhc);
        frameLayout.setVisibility(0);
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(android.R.attr.windowCloseOnTouchOutside, typedValue, true) && typedValue.data != 0) {
            viewFindViewById.setOnClickListener(new o(this));
        }
        return viewGroup;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(w(0, view, null));
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(w(0, view, layoutParams));
    }
}
