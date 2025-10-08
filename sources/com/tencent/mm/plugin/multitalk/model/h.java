package com.tencent.mm.plugin.multitalk.model;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f141187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k83.j f141188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, k83.j jVar) {
        super(0);
        this.f141187d = i16;
        this.f141188e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f141187d;
        boolean z16 = i16 == 1 || i16 == 3;
        k83.j jVar = this.f141188e;
        if (z16 != jVar.f287464u) {
            jVar.f287464u = z16;
            boolean z17 = !z16;
            if (jVar.f287468y == -1) {
                Object systemService = jVar.itemView.getContext().getSystemService("layout_inflater");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.c3i, (ViewGroup) jVar.f287463t, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                if (!z17) {
                    ImageView imageView = (ImageView) viewInflate.findViewById(R.id.jwu);
                    if (imageView != null) {
                        imageView.setBackgroundResource(R.drawable.bdt);
                    }
                    TextView textView = (TextView) viewInflate.findViewById(R.id.jwv);
                    if (textView != null) {
                        textView.setText(R.string.h2s);
                    }
                    viewInflate.setRotation(90.0f);
                }
                jVar.f287468y = 4;
                jVar.k(viewInflate, jVar.itemView.getResources().getDimensionPixelSize(R.dimen.f36485c4), jVar.itemView.getResources().getDimensionPixelSize(R.dimen.f36485c4), false);
                ((rd5.t0) rd5.t0.f344539d).j(new k83.g(jVar), 3000);
            }
        }
        return oh5.f0.f319900a;
    }
}
