package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.a2;
import vt2.r1;

/* loaded from: classes9.dex */
public class TabItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f133065d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f133066e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f133067f;

    public TabItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a2.f130288c);
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.bh8, (ViewGroup) this, true);
        this.f133066e = (TextView) findViewById(R.id.nv7);
        this.f133067f = (TextView) findViewById(R.id.nv6);
        this.f133066e.setText(string);
        if (is4.a.D(getContext())) {
            this.f133066e.setTextSize(0, is4.a.f(getContext(), R.dimen.f36613fm) * is4.a.m(getContext()));
            this.f133067f.setTextSize(0, is4.a.f(getContext(), R.dimen.f36645gi) * is4.a.m(getContext()));
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        if (!z16) {
            this.f133066e.setTextColor(getResources().getColor(R.color.f35705jj));
            return;
        }
        this.f133066e.setTextColor(getResources().getColor(R.color.a0c));
        this.f133067f.setVisibility(8);
        com.tencent.mm.plugin.game.model.i1 i1VarDa = ((com.tencent.mm.plugin.game.m1) ((r1) bv4.n0.c(r1.class))).da();
        int i16 = this.f133065d;
        com.tencent.mm.plugin.game.model.e1 e1VarI = i1VarDa.i();
        if (e1VarI != null && e1VarI.field_showType == i16) {
            i1VarDa.e();
        }
    }

    public void setShowType(int i16) {
        this.f133065d = i16;
    }

    public void setUnreadCount(int i16) {
        if (i16 <= 0) {
            this.f133067f.setVisibility(8);
            return;
        }
        this.f133067f.setVisibility(0);
        if (i16 < 100) {
            this.f133067f.setText(String.valueOf(i16));
        } else {
            this.f133067f.setText(R.string.foi);
        }
    }

    public TabItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet);
    }
}
