package com.tencent.mm.ui.widget.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes6.dex */
public class ViewTitleWithAnimation extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f198139d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f198140e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f198141f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f198142g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f198143h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f198144i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f198145m;

    /* renamed from: n, reason: collision with root package name */
    public View f198146n;

    public ViewTitleWithAnimation(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LayoutInflater.from(context).inflate(R.layout.f44338nr, this);
        this.f198139d = (TextView) findViewById(R.id.oqh);
        this.f198146n = findViewById(R.id.ofq);
        this.f198140e = (ImageView) findViewById(R.id.hlr);
        this.f198141f = (TextView) findViewById(R.id.f43630oq0);
        this.f198142g = (TextView) findViewById(R.id.omm);
        this.f198143h = (ImageView) findViewById(R.id.hmo);
        this.f198144i = (TextView) findViewById(R.id.omn);
        this.f198145m = (ViewGroup) findViewById(R.id.hw8);
    }

    public ImageView getIconImageView() {
        return this.f198140e;
    }

    public void setCompanyText(String str) {
        if (x8.K0(str)) {
            this.f198142g.setVisibility(8);
        } else {
            this.f198142g.setVisibility(0);
            this.f198142g.setText(str);
        }
    }

    public void setSubTitle(String str) {
        this.f198141f.setText(str);
    }

    public void setTitle(String str) {
        this.f198139d.setText(str);
    }

    public void setTopPaddingVisibility(int i16) {
        View view = this.f198146n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/bottomsheet/ViewTitleWithAnimation", "setTopPaddingVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/widget/bottomsheet/ViewTitleWithAnimation", "setTopPaddingVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public ViewTitleWithAnimation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public ViewTitleWithAnimation(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
