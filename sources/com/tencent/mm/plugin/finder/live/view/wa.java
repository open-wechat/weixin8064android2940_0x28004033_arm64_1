package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class wa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ab f110364d;

    /* renamed from: e */
    public final /* synthetic */ int f110365e;

    /* renamed from: f */
    public final /* synthetic */ int f110366f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(ab abVar, int i16, int i17) {
        super(0);
        this.f110364d = abVar;
        this.f110365e = i16;
        this.f110366f = i17;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string;
        ab abVar = this.f110364d;
        TextView textView = abVar.N;
        if (textView != null) {
            Context context = abVar.f111497e;
            int i16 = this.f110365e;
            String str = "";
            if (i16 == 4) {
                string = context.getResources().getString(R.string.e8u);
            } else if (i16 == 7) {
                string = context.getResources().getString(R.string.e8x);
            } else if (i16 == 15) {
                string = context.getResources().getString(R.string.e8v);
            } else if (i16 != 999) {
                switch (i16) {
                    case 18:
                        string = context.getResources().getString(R.string.m3o);
                        break;
                    case 19:
                        string = context.getResources().getString(R.string.m5r);
                        break;
                    case 20:
                        string = context.getResources().getString(R.string.fba);
                        break;
                    default:
                        string = "";
                        break;
                }
            } else {
                string = context.getResources().getString(R.string.e8w);
            }
            kotlin.jvm.internal.o.d(string);
            if (string.length() > 0) {
                int i17 = this.f110366f;
                if (i17 > 0) {
                    str = string + " (" + i17 + ')';
                } else {
                    str = string;
                }
            }
            textView.setText(str);
        }
        return oh5.f0.f319900a;
    }
}
