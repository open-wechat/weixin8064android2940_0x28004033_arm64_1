package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class MMPageControlView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f185915d;

    /* renamed from: e, reason: collision with root package name */
    public int f185916e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f185917f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f185918g;

    /* renamed from: h, reason: collision with root package name */
    public int f185919h;

    public MMPageControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185917f = new HashMap();
        this.f185919h = R.layout.c1t;
        this.f185915d = context;
    }

    public void a(int i16) {
        removeAllViews();
        int i17 = this.f185916e;
        if (i16 >= i17) {
            return;
        }
        for (int i18 = 0; i18 < i17; i18++) {
            this.f185918g = null;
            Map map = this.f185917f;
            if (i16 == i18) {
                if (((HashMap) map).size() > i18) {
                    this.f185918g = (ImageView) ((HashMap) map).get(Integer.valueOf(i18));
                }
                if (this.f185918g == null) {
                    this.f185918g = (ImageView) View.inflate(this.f185915d, this.f185919h, null).findViewById(R.id.jmn);
                    ((HashMap) map).put(Integer.valueOf(i18), this.f185918g);
                }
                this.f185918g.setSelected(true);
            } else {
                if (((HashMap) map).size() > i18) {
                    this.f185918g = (ImageView) ((HashMap) map).get(Integer.valueOf(i18));
                }
                if (this.f185918g == null) {
                    this.f185918g = (ImageView) View.inflate(this.f185915d, this.f185919h, null).findViewById(R.id.jmn);
                    ((HashMap) map).put(Integer.valueOf(i18), this.f185918g);
                }
                this.f185918g.setSelected(false);
            }
            if (i18 == 0) {
                this.f185918g.setPadding(0, 0, 0, 0);
            }
            addView(this.f185918g);
        }
    }

    public int getCount() {
        return this.f185916e;
    }

    public void setIndicatorLayoutRes(int i16) {
        this.f185919h = i16;
    }

    public void setPage(int i16) {
        a(i16);
    }
}
