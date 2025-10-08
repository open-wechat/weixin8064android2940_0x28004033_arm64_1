package com.tencent.mm.plugin.game.ui.message;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class a1 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f133070d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f133071e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f133072f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f133073g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f133074h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f133075i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f133076m;

    /* renamed from: n, reason: collision with root package name */
    public final View f133077n;

    /* renamed from: o, reason: collision with root package name */
    public final View f133078o;

    /* renamed from: p, reason: collision with root package name */
    public final View f133079p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c1 f133080q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, View view) {
        super(view);
        this.f133080q = c1Var;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.jsy);
        this.f133070d = viewGroup;
        ImageView imageView = (ImageView) view.findViewById(R.id.h6y);
        this.f133071e = imageView;
        TextView textView = (TextView) view.findViewById(R.id.kbq);
        this.f133072f = textView;
        this.f133073g = (ImageView) view.findViewById(R.id.bbg);
        this.f133074h = (TextView) view.findViewById(R.id.bcj);
        this.f133075i = (TextView) view.findViewById(R.id.b9f);
        this.f133076m = (TextView) view.findViewById(R.id.o7z);
        this.f133077n = view.findViewById(R.id.gnm);
        this.f133078o = view.findViewById(R.id.k9p);
        this.f133079p = view.findViewById(R.id.ilo);
        viewGroup.setOnLongClickListener(c1Var.Y1);
        j1 j1Var = c1Var.Y1;
        viewGroup.setOnClickListener(j1Var);
        imageView.setOnLongClickListener(j1Var);
        imageView.setOnClickListener(j1Var);
        textView.setOnLongClickListener(j1Var);
        textView.setOnClickListener(j1Var);
    }
}
