package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class IPCallAddressCountView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f134065d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f134066e;

    public IPCallAddressCountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.blj, this);
        this.f134065d = findViewById(R.id.cak);
        this.f134066e = (TextView) findViewById(R.id.caj);
    }

    public void setAddressCount(int i16) {
        this.f134066e.setText(getContext().getResources().getQuantityString(R.plurals.f45638b, i16, Integer.valueOf(i16)));
    }

    public IPCallAddressCountView(Context context, int i16) {
        super(context);
        a();
        setAddressCount(i16);
    }
}
