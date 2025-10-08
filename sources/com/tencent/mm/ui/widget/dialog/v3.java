package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import tw4.d5;

/* loaded from: classes2.dex */
public abstract class v3 {
    public static d5 a(Activity activity, int i16, int i17, int i18, String str, int i19, View.OnClickListener onClickListener, PopupWindow.OnDismissListener onDismissListener, View.OnClickListener onClickListener2) throws Resources.NotFoundException {
        View viewInflate = View.inflate(activity, R.layout.d1b, null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.af8);
        if (i16 == 1) {
            linearLayout.setBackgroundResource(R.drawable.b78);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.obb);
        textView.setText(str);
        textView.setOnClickListener(onClickListener);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.ob_);
        if (i17 == 0) {
            weImageView.setVisibility(8);
            int iA = lk.a(activity, 16);
            textView.setPadding(iA, 0, iA, 0);
        } else {
            weImageView.setImageResource(i17);
            weImageView.setIconColor(i18);
        }
        d5 d5Var = new d5(viewInflate);
        d5Var.setWidth(-1);
        d5Var.setHeight(-2);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iJ = rect.top;
        int iA2 = nk.a(activity);
        if (iJ == 0) {
            iJ = nk.j(activity);
        }
        d5Var.showAtLocation(activity.getWindow().getDecorView(), 48, 0, iJ + iA2);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.oba);
        if (i19 == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(i19);
        }
        imageView.setOnClickListener(new u3(d5Var, onClickListener2));
        if (onDismissListener != null) {
            d5Var.setOnDismissListener(onDismissListener);
        }
        return d5Var;
    }

    public static d5 b(Activity activity, int i16, int i17, int i18, String str, long j16) throws Resources.NotFoundException {
        View viewInflate = View.inflate(activity, i16, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obb);
        textView.setText(str);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.ob_);
        if (i17 == 0) {
            weImageView.setVisibility(8);
            int iA = lk.a(activity, 16);
            textView.setPadding(iA, 0, iA, 0);
        } else {
            weImageView.setImageResource(i17);
            weImageView.setIconColor(i18);
        }
        d5 d5Var = new d5(viewInflate);
        d5Var.setWidth(-1);
        d5Var.setHeight(-2);
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iJ = rect.top;
        int iA2 = nk.a(activity);
        if (iJ == 0) {
            iJ = nk.j(activity);
        }
        d5Var.showAtLocation(activity.getWindow().getDecorView(), 48, 0, iJ + iA2);
        if (j16 > 0) {
            new t3(d5Var).sendEmptyMessageDelayed(0, j16);
        }
        return d5Var;
    }
}
