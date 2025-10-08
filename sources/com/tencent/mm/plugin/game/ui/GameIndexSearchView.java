package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

/* loaded from: classes6.dex */
public class GameIndexSearchView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132436d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f132437e;

    public GameIndexSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        this.f132436d = context;
        this.f132437e = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
