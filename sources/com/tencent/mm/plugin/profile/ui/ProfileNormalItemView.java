package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ProfileItemView;
import yi.t;

/* loaded from: classes.dex */
public class ProfileNormalItemView extends ProfileItemView {

    /* renamed from: e, reason: collision with root package name */
    public String f145012e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f145013f;

    /* renamed from: g, reason: collision with root package name */
    public View.OnClickListener f145014g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f145015h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145016i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f145017m;

    /* renamed from: n, reason: collision with root package name */
    public View f145018n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f145019o;

    public ProfileNormalItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f145015h = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f437020f);
        this.f145012e = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public void a() {
        this.f145016i = (TextView) findViewById(R.id.cep);
        this.f145017m = (TextView) findViewById(R.id.ceo);
        this.f145018n = findViewById(R.id.m38);
        this.f145019o = (LinearLayout) findViewById(R.id.tpr);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public int getLayout() {
        return R.layout.f45383cb3;
    }

    public ProfileNormalItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f145015h = false;
    }
}
