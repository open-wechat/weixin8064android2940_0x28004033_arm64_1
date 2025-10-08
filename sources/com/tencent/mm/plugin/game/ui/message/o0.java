package com.tencent.mm.plugin.game.ui.message;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes9.dex */
public class o0 extends h3 {
    public final View A;
    public final View B;
    public GradientDrawable C;
    public final /* synthetic */ InteractiveMsgMRecycleView D;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f133147d;

    /* renamed from: e, reason: collision with root package name */
    public final RoundCornerRelativeLayout f133148e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f133149f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f133150g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f133151h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f133152i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f133153m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f133154n;

    /* renamed from: o, reason: collision with root package name */
    public final Button f133155o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f133156p;

    /* renamed from: q, reason: collision with root package name */
    public final View f133157q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f133158r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f133159s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f133160t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f133161u;

    /* renamed from: v, reason: collision with root package name */
    public final View f133162v;

    /* renamed from: w, reason: collision with root package name */
    public final View f133163w;

    /* renamed from: x, reason: collision with root package name */
    public final View f133164x;

    /* renamed from: y, reason: collision with root package name */
    public final View f133165y;

    /* renamed from: z, reason: collision with root package name */
    public final View f133166z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(InteractiveMsgMRecycleView interactiveMsgMRecycleView, View view) {
        super(view);
        this.D = interactiveMsgMRecycleView;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.jsy);
        this.f133147d = viewGroup;
        ImageView imageView = (ImageView) view.findViewById(R.id.h6y);
        this.f133149f = imageView;
        this.f133148e = (RoundCornerRelativeLayout) view.findViewById(R.id.f41755h74);
        TextView textView = (TextView) view.findViewById(R.id.kbq);
        this.f133150g = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.gog);
        this.f133151h = textView2;
        TextView textView3 = (TextView) view.findViewById(R.id.prj);
        this.f133152i = textView3;
        this.f133153m = (TextView) view.findViewById(R.id.jry);
        this.f133154n = (ImageView) view.findViewById(R.id.f42956m45);
        this.f133155o = (Button) view.findViewById(R.id.m3p);
        this.f133157q = view.findViewById(R.id.gm6);
        this.f133164x = view.findViewById(R.id.gmc);
        this.f133166z = view.findViewById(R.id.gm8);
        this.f133165y = view.findViewById(R.id.gm7);
        this.f133156p = (TextView) view.findViewById(R.id.f40569ci2);
        this.f133159s = (TextView) view.findViewById(R.id.o7z);
        this.f133158r = (TextView) view.findViewById(R.id.f39245gc);
        this.f133160t = (TextView) view.findViewById(R.id.nec);
        this.f133161u = (TextView) view.findViewById(R.id.klt);
        this.f133163w = view.findViewById(R.id.gnm);
        this.A = view.findViewById(R.id.k9p);
        this.B = view.findViewById(R.id.ilo);
        this.f133162v = view.findViewById(R.id.gmb);
        viewGroup.setOnLongClickListener(interactiveMsgMRecycleView.f133055c2);
        viewGroup.setOnClickListener(interactiveMsgMRecycleView.f133055c2);
        imageView.setOnLongClickListener(interactiveMsgMRecycleView.f133055c2);
        imageView.setOnClickListener(interactiveMsgMRecycleView.f133055c2);
        textView.setOnLongClickListener(interactiveMsgMRecycleView.f133055c2);
        textView.setOnClickListener(interactiveMsgMRecycleView.f133055c2);
        textView2.setOnClickListener(interactiveMsgMRecycleView.f133055c2);
        textView3.setOnClickListener(interactiveMsgMRecycleView.f133055c2);
        textView2.setOnLongClickListener(interactiveMsgMRecycleView.f133055c2);
        textView3.setOnLongClickListener(interactiveMsgMRecycleView.f133055c2);
    }
}
