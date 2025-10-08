package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class GameDetailAutoScrollView extends LinearLayout {

    /* renamed from: d */
    public final ArrayList f132299d;

    /* renamed from: e */
    public int f132300e;

    /* renamed from: f */
    public ViewGroup f132301f;

    /* renamed from: g */
    public TextView f132302g;

    /* renamed from: h */
    public TextView f132303h;

    /* renamed from: i */
    public ViewGroup f132304i;

    /* renamed from: m */
    public TextView f132305m;

    /* renamed from: n */
    public TextView f132306n;

    /* renamed from: o */
    public final Animation f132307o;

    /* renamed from: p */
    public final Animation f132308p;

    /* renamed from: q */
    public final com.tencent.mm.sdk.platformtools.e4 f132309q;

    public GameDetailAutoScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132299d = new ArrayList();
        this.f132300e = 0;
        this.f132309q = new com.tencent.mm.sdk.platformtools.e4(new m2(this), true);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.bfb, (ViewGroup) this, false);
        this.f132301f = viewGroup;
        this.f132302g = (TextView) viewGroup.findViewById(R.id.gji);
        this.f132303h = (TextView) this.f132301f.findViewById(R.id.gjj);
        addView(this.f132301f);
        this.f132301f.setVisibility(8);
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.bfb, (ViewGroup) this, false);
        this.f132304i = viewGroup2;
        this.f132305m = (TextView) viewGroup2.findViewById(R.id.gji);
        this.f132306n = (TextView) this.f132304i.findViewById(R.id.gjj);
        addView(this.f132304i);
        this.f132304i.setVisibility(8);
        this.f132307o = AnimationUtils.loadAnimation(context, R.anim.e3);
        this.f132308p = AnimationUtils.loadAnimation(context, R.anim.eg);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f132309q.d();
    }

    public void setText(List<String> list) {
        ArrayList arrayList = this.f132299d;
        arrayList.clear();
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f132309q;
        e4Var.d();
        if (list == null || list.size() == 0 || list.size() % 2 != 0) {
            this.f132301f.setVisibility(8);
            this.f132304i.setVisibility(8);
            return;
        }
        arrayList.addAll(list);
        this.f132300e = 0;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        CharSequence charSequence = (CharSequence) arrayList.get(0);
        float textSize = this.f132302g.getTextSize();
        ((w90.e) xVar).getClass();
        this.f132302g.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, charSequence, textSize));
        this.f132303h.setText((CharSequence) arrayList.get(1));
        this.f132301f.setVisibility(0);
        this.f132304i.setVisibility(8);
        if (arrayList.size() / 2 == 1) {
            return;
        }
        e4Var.c(5000L, 5000L);
    }
}
