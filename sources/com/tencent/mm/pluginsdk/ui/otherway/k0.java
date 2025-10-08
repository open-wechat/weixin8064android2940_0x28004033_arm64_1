package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tw4.d5;

/* loaded from: classes6.dex */
public final class k0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final a f180540e;

    /* renamed from: f, reason: collision with root package name */
    public final y60.g f180541f;

    /* renamed from: g, reason: collision with root package name */
    public d5 f180542g;

    /* renamed from: h, reason: collision with root package name */
    public final j0 f180543h = new j0(this);

    public k0(a aVar, y60.g gVar) {
        this.f180540e = aVar;
        this.f180541f = gVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44862e20;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        oh5.f0 f0Var;
        String str;
        oh5.f0 f0Var2;
        String str2;
        u data = (u) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        ej.m mVar = data.f180586o;
        TextView textView = (TextView) holder.n(R.id.suz);
        textView.setVisibility(0);
        Context context = holder.f20431e;
        if (mVar == null || (string = mVar.f221727c) == null) {
            string = context.getString(R.string.f48573o33);
        }
        textView.setText(string);
        TextView textView2 = (TextView) holder.n(R.id.hbm);
        if (textView2 != null) {
            textView2.setVisibility(0);
            textView2.setText(context.getString(R.string.f48572o32));
        }
        TextView textView3 = (TextView) holder.n(R.id.e1t);
        ImageView imageView = (ImageView) holder.n(R.id.e1s);
        ej.m mVar2 = data.f180586o;
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        if (mVar2 != null) {
            textView3.setText(mVar2.f221726b);
            v vVar = data.f180578d;
            if (vVar == null || (str2 = vVar.f180594g) == null) {
                f0Var2 = null;
            } else {
                l0 l0Var = m0.f180548e;
                kotlin.jvm.internal.o.d(imageView);
                l0.c(l0Var, str2, imageView, 0.0f, 4, null);
                f0Var2 = f0Var3;
            }
            if (f0Var2 == null) {
                m2.e("MicroMsg.OpenWayAdLineItemConvert", "onBindViewHolder iconUrl is null", null);
            }
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.OpenWayAdLineItemConvert", "onBindViewHolder adInfo is null", null);
        }
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.hbn);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new h0(this, linearLayout, data, holder, mVar));
            linearLayout.post(new i0(linearLayout));
        }
        if (mVar == null || (str = mVar.f221725a) == null) {
            f0Var3 = null;
        } else {
            bv4.m mVarC = bv4.n0.c(ej.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ej.i.Bg((ej.i) mVarC, str, dj.e0.f211823e, null, 4, null);
        }
        if (f0Var3 == null) {
            m2.e("MicroMsg.OpenWayAdLineItemConvert", "ad expose report adInfo is null", null);
        }
    }
}
