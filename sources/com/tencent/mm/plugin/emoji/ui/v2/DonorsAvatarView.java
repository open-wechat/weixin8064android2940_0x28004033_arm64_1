package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class DonorsAvatarView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f92716d;

    /* renamed from: e, reason: collision with root package name */
    public int f92717e;

    /* renamed from: f, reason: collision with root package name */
    public int f92718f;

    /* renamed from: g, reason: collision with root package name */
    public int f92719g;

    public DonorsAvatarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        setOrientation(0);
        this.f92716d = is4.a.B(getContext());
        this.f92717e = is4.a.h(getContext(), R.dimen.f37174vk);
        this.f92718f = is4.a.h(getContext(), R.dimen.f36380f);
        this.f92719g = is4.a.h(getContext(), R.dimen.i_);
        int i16 = this.f92717e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, i16);
        int i17 = this.f92718f;
        layoutParams.leftMargin = i17;
        layoutParams.rightMargin = i17;
        m2.j("MicroMsg.emoji.DonorsAvatarView", "max count:%d", Integer.valueOf((this.f92716d - (this.f92719g * 2)) / (this.f92717e + (i17 * 2))));
    }

    public DonorsAvatarView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
