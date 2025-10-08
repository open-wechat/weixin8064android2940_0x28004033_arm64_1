package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class WebViewSearchContentInputFooter extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f176915d;

    /* renamed from: e, reason: collision with root package name */
    public EditText f176916e;

    /* renamed from: f, reason: collision with root package name */
    public View f176917f;

    /* renamed from: g, reason: collision with root package name */
    public View f176918g;

    /* renamed from: h, reason: collision with root package name */
    public View f176919h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f176920i;

    /* renamed from: m, reason: collision with root package name */
    public n7 f176921m;

    public WebViewSearchContentInputFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public void a() {
        Context context = this.f176916e.getContext();
        if (context instanceof MMActivity) {
            ((MMActivity) context).hideVKB(this.f176916e);
        }
        this.f176916e.clearFocus();
        setVisibility(8);
        n7 n7Var = this.f176921m;
        if (n7Var != null) {
            n7Var.d(this);
        }
    }

    public final void b() {
        View viewInflate = View.inflate(getContext(), R.layout.d_0, this);
        this.f176916e = (EditText) viewInflate.findViewById(R.id.d98);
        this.f176917f = viewInflate.findViewById(R.id.f40426bz2);
        this.f176918g = viewInflate.findViewById(R.id.l28);
        this.f176919h = viewInflate.findViewById(R.id.f42486kb5);
        this.f176920i = (TextView) viewInflate.findViewById(R.id.hc6);
        this.f176915d = viewInflate.findViewById(R.id.hdl);
        this.f176917f.setOnClickListener(new g7(this));
        this.f176918g.setOnClickListener(new h7(this));
        this.f176919h.setOnClickListener(new i7(this));
        this.f176916e.setOnKeyListener(new j7(this));
        this.f176916e.setOnFocusChangeListener(new k7(this));
        this.f176916e.addTextChangedListener(new l7(this));
        this.f176916e.setSelectAllOnFocus(true);
        c();
    }

    public void c() {
        this.f176920i.setText("");
        this.f176918g.setEnabled(false);
        this.f176919h.setEnabled(false);
    }

    public void d(int i16, int i17, boolean z16) {
        if (z16) {
            TextView textView = this.f176920i;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i17 == 0 ? 0 : i16 + 1);
            objArr[1] = Integer.valueOf(i17);
            textView.setText(String.format("%d/%d", objArr));
            this.f176919h.setEnabled(i17 > 0);
            this.f176918g.setEnabled(i17 > 0);
        }
    }

    public String getSearchContent() {
        return this.f176916e.getText().toString();
    }

    @Override // android.view.View
    public boolean isShown() {
        return getVisibility() == 0;
    }

    public void setActionDelegate(n7 n7Var) {
        this.f176921m = n7Var;
    }

    public WebViewSearchContentInputFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b();
    }
}
