package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class ExdeviceRankChampionInfoView extends LinearLayout {

    /* renamed from: d */
    public TextView f93780d;

    /* renamed from: e */
    public ImageView f93781e;

    /* renamed from: f */
    public String f93782f;

    /* renamed from: g */
    public TextPaint f93783g;

    /* renamed from: h */
    public int f93784h;

    public ExdeviceRankChampionInfoView(Context context, AttributeSet attributeSet) {
        int dimensionPixelSize;
        super(context, attributeSet);
        this.f93784h = 0;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a_9, (ViewGroup) this, true);
        this.f93783g = new TextPaint(1);
        this.f93780d = (TextView) viewInflate.findViewById(R.id.obf);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a9n);
        this.f93781e = imageView;
        imageView.setOnClickListener(new j5(this, context));
        this.f93780d.setOnClickListener(new k5(this, context));
        try {
            try {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ee);
                this.f93784h = dimensionPixelSize;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ExdeviceRankChampionInfoView", e16, "", new Object[0]);
                if (this.f93784h <= 0) {
                }
            }
            if (dimensionPixelSize <= 0) {
                this.f93784h = 128;
            }
        } catch (Throwable th6) {
            if (this.f93784h <= 0) {
                this.f93784h = 128;
            }
            throw th6;
        }
    }

    public void a(String str) {
        this.f93782f = str;
        if (this.f93780d != null) {
            if (x8.K0(str)) {
                this.f93780d.setVisibility(8);
                this.f93780d.setText("");
            } else {
                this.f93780d.setVisibility(0);
                Context context = getContext();
                String str2 = this.f93782f;
                int i16 = this.f93784h;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = getContext();
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                String strC = nt0.x1.c(str2);
                ((w90.e) xVar).getClass();
                String string = context.getString(R.string.c2k, TextUtils.ellipsize(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, strC), this.f93783g, i16, TextUtils.TruncateAt.END));
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Context context3 = getContext();
                ((w90.e) xVar2).getClass();
                com.tencent.mm.pluginsdk.ui.span.a0.i(context3, string);
                TextView textView = this.f93780d;
                x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                Context context4 = getContext();
                float textSize = this.f93780d.getTextSize();
                ((w90.e) xVar3).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context4, string, textSize));
            }
        }
        if (this.f93781e != null) {
            if (x8.K0(str)) {
                this.f93781e.setVisibility(4);
                return;
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f93781e, str);
            this.f93781e.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        this.f93780d.setAlpha(f16);
        this.f93781e.setAlpha(f16);
    }
}
