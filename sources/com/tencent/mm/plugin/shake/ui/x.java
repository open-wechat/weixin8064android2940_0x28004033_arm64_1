package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class x {

    /* renamed from: a */
    public ImageView f152588a;

    /* renamed from: b */
    public TextView f152589b;

    /* renamed from: c */
    public View f152590c;

    /* renamed from: d */
    public TextView f152591d;

    /* renamed from: e */
    public ImageView f152592e;

    /* renamed from: f */
    public TextView f152593f;

    /* renamed from: g */
    public TextView f152594g;

    /* renamed from: h */
    public ImageView f152595h;

    /* renamed from: i */
    public TextView f152596i;

    /* renamed from: j */
    public LinearLayout f152597j;

    /* renamed from: k */
    public TextView f152598k;

    public x(y yVar) {
    }

    public void a() {
        ImageView imageView = this.f152588a;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.f152588a.setVisibility(8);
        }
        TextView textView = this.f152589b;
        if (textView != null) {
            textView.setText("");
            this.f152589b.setVisibility(8);
        }
        TextView textView2 = this.f152591d;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ImageView imageView2 = this.f152592e;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        TextView textView3 = this.f152593f;
        if (textView3 != null) {
            textView3.setText("");
            this.f152593f.setVisibility(8);
        }
        TextView textView4 = this.f152594g;
        if (textView4 != null) {
            textView4.setVisibility(8);
            View view = this.f152590c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$ShakeItemListAdapter$ViewHolder", "clear", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$ShakeItemListAdapter$ViewHolder", "clear", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView3 = this.f152595h;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        TextView textView5 = this.f152596i;
        if (textView5 != null) {
            textView5.setText("");
            this.f152596i.setVisibility(8);
        }
    }
}
