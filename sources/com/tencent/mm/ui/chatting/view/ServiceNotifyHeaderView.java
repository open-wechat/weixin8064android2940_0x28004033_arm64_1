package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l9;
import java.util.Map;

/* loaded from: classes7.dex */
public class ServiceNotifyHeaderView extends LinearLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f190310i = 0;

    /* renamed from: d, reason: collision with root package name */
    public TextView f190311d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f190312e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f190313f;

    /* renamed from: g, reason: collision with root package name */
    public View f190314g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f190315h;

    public ServiceNotifyHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f190315h = false;
        c();
    }

    public void a(nx4.c cVar, i8 i8Var, Map map) {
        if (i8Var != null) {
            d8 d8Var = i8Var.W1;
            if (d8Var instanceof l9) {
                b(cVar, (l9) d8Var, i8Var, map);
                return;
            }
        }
        b(cVar, null, i8Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(final nx4.c r12, com.tencent.mm.storage.l9 r13, final com.tencent.mm.storage.i8 r14, final java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView.b(nx4.c, com.tencent.mm.storage.l9, com.tencent.mm.storage.i8, java.util.Map):void");
    }

    public final void c() {
        View.inflate(getContext(), R.layout.ecy, this);
        this.f190311d = (TextView) findViewById(R.id.rte);
        this.f190312e = (TextView) findViewById(R.id.thk);
        this.f190313f = (TextView) findViewById(R.id.tho);
        this.f190314g = findViewById(R.id.u3z);
        setBackgroundResource(R.drawable.cye);
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int i16) {
        if (getChildCount() > 3 && this.f190315h) {
            if (i16 == 2) {
                i16 = 3;
            } else if (i16 == 3) {
                i16 = 2;
            }
        }
        return super.getChildAt(i16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f190315h = true;
        super.onMeasure(i16, i17);
        this.f190315h = false;
    }

    public ServiceNotifyHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f190315h = false;
        c();
    }
}
