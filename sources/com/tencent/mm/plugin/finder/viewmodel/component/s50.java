package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(AppCompatActivity appCompatActivity) {
        super(0);
        this.f127732d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = com.tencent.mm.ui.ad.b(this.f127732d).inflate(R.layout.air, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nep);
        if (textView != null) {
            textView.setTag(Float.valueOf(0.5f));
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.neq);
        if (textView2 != null) {
            textView2.setTag(Float.valueOf(1.0f));
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.ner);
        if (textView3 != null) {
            textView3.setTag(Float.valueOf(1.25f));
        }
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.nes);
        if (textView4 != null) {
            textView4.setTag(Float.valueOf(1.5f));
        }
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.net);
        if (textView5 != null) {
            textView5.setTag(Float.valueOf(2.0f));
        }
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.rb9);
        if (textView6 != null) {
            textView6.setTag(Float.valueOf(3.0f));
        }
        return viewInflate;
    }
}
