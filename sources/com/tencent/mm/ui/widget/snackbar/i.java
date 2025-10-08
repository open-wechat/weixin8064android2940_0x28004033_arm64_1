package com.tencent.mm.ui.widget.snackbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a */
    public SnackContainer f199060a;

    /* renamed from: b */
    public View f199061b;

    /* renamed from: c */
    public h f199062c;

    /* renamed from: d */
    public final Handler f199063d = new Handler();

    /* renamed from: e */
    public final View.OnClickListener f199064e = new c(this);

    public i(Activity activity, int i16) {
        View viewFindViewById = activity.findViewById(R.id.content);
        LayoutInflater layoutInflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        layoutInflater.inflate(com.tencent.mm.R.layout.coa, viewGroup);
        a(viewGroup, layoutInflater.inflate(com.tencent.mm.R.layout.cob, viewGroup, false), i16, activity);
    }

    public final void a(ViewGroup viewGroup, View view, int i16, Context context) {
        if (viewGroup == null) {
            return;
        }
        SnackContainer snackContainer = (SnackContainer) viewGroup.findViewById(com.tencent.mm.R.id.n19);
        this.f199060a = snackContainer;
        if (snackContainer == null) {
            this.f199060a = new SnackContainer(viewGroup);
        }
        this.f199061b = view;
        if (i16 == 36) {
            this.f199060a.setOnTouchListener(new e(this));
        }
        ((TextView) view.findViewById(com.tencent.mm.R.id.n18)).setOnClickListener(this.f199064e);
        boolean zF = nk.f(context);
        int iC = nk.c(context);
        kk.c("MicroMsg.SnackBar", "snackbar:isNavBarVisibility : %B,navBarHeightd:%d", Boolean.valueOf(zF), Integer.valueOf(iC));
        int i17 = ((Activity) context).getWindow().getAttributes().flags;
        boolean z16 = i17 == (((-134217729) & i17) | 134217728);
        kk.c("MicroMsg.SnackBar", "snackbar:isNavBarTranslucent : %B", Boolean.valueOf(z16));
        if (z16 && zF) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(com.tencent.mm.R.id.n17);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
            marginLayoutParams.bottomMargin = iC;
            linearLayout.setLayoutParams(marginLayoutParams);
        }
    }

    public i(Context context, View view, int i16) {
        if (view == null && (context instanceof Activity)) {
            view = ((Activity) context).findViewById(R.id.content);
        }
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        ViewGroup viewGroup = (ViewGroup) view;
        layoutInflater.inflate(com.tencent.mm.R.layout.coa, viewGroup);
        a(viewGroup, layoutInflater.inflate(com.tencent.mm.R.layout.cob, viewGroup, false), i16, context);
    }
}
