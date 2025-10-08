package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import w90.e;
import x90.x;

/* loaded from: classes.dex */
public class BankRemitDetailItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f147191d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f147192e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f147193f;

    public BankRemitDetailItemView(Context context, boolean z16) {
        super(context);
        this.f147193f = false;
        this.f147193f = z16;
        a();
    }

    public final void a() {
        if (this.f147193f) {
            View.inflate(getContext(), R.layout.f44283jr, this);
        } else {
            View.inflate(getContext(), R.layout.f44282jq, this);
        }
        this.f147191d = (TextView) findViewById(R.id.axa);
        this.f147192e = (TextView) findViewById(R.id.ax_);
    }

    public void b(int i16, CharSequence charSequence) {
        c(getContext().getString(i16), charSequence, false);
    }

    public void c(String str, CharSequence charSequence, boolean z16) {
        this.f147191d.setText(str);
        if (!z16) {
            this.f147192e.setText(charSequence);
            return;
        }
        TextView textView = this.f147192e;
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        float textSize = this.f147192e.getTextSize();
        ((e) xVar).getClass();
        textView.setText(a0.j(context, charSequence, textSize));
    }

    public BankRemitDetailItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f147193f = false;
        a();
    }

    public BankRemitDetailItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f147193f = false;
        a();
    }
}
