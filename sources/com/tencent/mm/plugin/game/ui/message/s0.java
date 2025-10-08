package com.tencent.mm.plugin.game.ui.message;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class s0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f133178d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f133179e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f133180f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f133181g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f133182h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f133183i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f133184m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f133185n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f133186o;

    /* renamed from: p, reason: collision with root package name */
    public final View f133187p;

    /* renamed from: q, reason: collision with root package name */
    public final View f133188q;

    /* renamed from: r, reason: collision with root package name */
    public final View f133189r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ t0 f133190s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, View view) {
        super(view);
        this.f133190s = t0Var;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.jsy);
        this.f133178d = viewGroup;
        ImageView imageView = (ImageView) view.findViewById(R.id.h6y);
        this.f133179e = imageView;
        TextView textView = (TextView) view.findViewById(R.id.kbq);
        this.f133180f = textView;
        this.f133181g = (TextView) view.findViewById(R.id.jry);
        this.f133182h = (TextView) view.findViewById(R.id.m4i);
        this.f133183i = (ImageView) view.findViewById(R.id.f42956m45);
        this.f133184m = (TextView) view.findViewById(R.id.f40569ci2);
        this.f133185n = (TextView) view.findViewById(R.id.o7z);
        this.f133186o = (TextView) view.findViewById(R.id.nec);
        this.f133187p = view.findViewById(R.id.gnm);
        this.f133188q = view.findViewById(R.id.k9p);
        this.f133189r = view.findViewById(R.id.ilo);
        viewGroup.setOnLongClickListener(t0Var.Y1);
        j1 j1Var = t0Var.Y1;
        viewGroup.setOnClickListener(j1Var);
        imageView.setOnLongClickListener(j1Var);
        imageView.setOnClickListener(j1Var);
        textView.setOnLongClickListener(j1Var);
        textView.setOnClickListener(j1Var);
    }
}
