package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Resources;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wq4.d9 f81539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f81540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f81541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandMenuHeader f81542g;

    public g0(AppBrandMenuHeader appBrandMenuHeader, wq4.d9 d9Var, di5.a aVar, String str) {
        this.f81542g = appBrandMenuHeader;
        this.f81539d = d9Var;
        this.f81540e = aVar;
        this.f81541f = str;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() throws Resources.NotFoundException {
        LinkedList linkedList = this.f81539d.f397230e.f414060d;
        AppBrandMenuHeader appBrandMenuHeader = this.f81542g;
        float dimension = appBrandMenuHeader.f81294e.getContext().getResources().getDimension(R.dimen.aif) * is4.a.q(appBrandMenuHeader.f81294e.getContext());
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(dimension);
        float dimensionPixelSize = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a).f196354a - appBrandMenuHeader.f81294e.getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        float fMeasureText = 0.0f;
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            String str = ((wq4.g9) linkedList.get(i16)).f399723e;
            if (str == null) {
                str = "";
            }
            fMeasureText += textPaint.measureText(str) + appBrandMenuHeader.f81294e.getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
            if (fMeasureText > dimensionPixelSize) {
                return i16;
            }
        }
        return linkedList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        ((a1) h3Var).f81335d.setText(((wq4.g9) this.f81539d.f397230e.f414060d.get(i16)).f399723e);
        h3Var.itemView.setOnClickListener(new f0(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        AppBrandMenuHeader appBrandMenuHeader = this.f81542g;
        return new a1(appBrandMenuHeader, LayoutInflater.from(appBrandMenuHeader.f81294e.getContext()).inflate(R.layout.cb_, viewGroup, false));
    }
}
