package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class f extends BaseAdapter {

    /* renamed from: d */
    public final String[] f69514d;

    /* renamed from: e */
    public final LayoutInflater f69515e;

    /* renamed from: f */
    public final Drawable f69516f;

    /* renamed from: g */
    public final Context f69517g;

    /* renamed from: h */
    public final View.OnTouchListener f69518h = new e(this);

    public f(Context context, String[] strArr) throws Resources.NotFoundException {
        this.f69516f = null;
        this.f69514d = strArr;
        this.f69517g = context;
        this.f69515e = LayoutInflater.from(context);
        Drawable drawable = context.getResources().getDrawable(R.drawable.bnd);
        this.f69516f = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f69514d.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f69514d[i16];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0043  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            r8 = this;
            r11 = 2131297121(0x7f090361, float:1.8212178E38)
            r0 = 0
            if (r10 != 0) goto L16
            android.view.LayoutInflater r10 = r8.f69515e
            r1 = 2131493066(0x7f0c00ca, float:1.8609602E38)
            android.view.View r10 = r10.inflate(r1, r0)
            android.view.View r11 = r10.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            goto L1c
        L16:
            android.view.View r11 = r10.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
        L1c:
            android.view.View$OnTouchListener r1 = r8.f69518h
            r10.setOnTouchListener(r1)
            r1 = 0
            r2 = 1
            if (r9 != 0) goto L27
            r3 = r2
            goto L28
        L27:
            r3 = r1
        L28:
            java.lang.String[] r4 = r8.f69514d
            r5 = 25
            r6 = 10
            if (r3 == 0) goto L43
            int r3 = r4.length
            int r3 = r3 - r2
            if (r9 != r3) goto L36
            r3 = r2
            goto L37
        L36:
            r3 = r1
        L37:
            if (r3 == 0) goto L43
            r11.setPadding(r5, r1, r5, r6)
            r11.setCompoundDrawablePadding(r1)
            r11.setCompoundDrawables(r0, r0, r0, r0)
            goto L71
        L43:
            if (r9 != 0) goto L47
            r3 = r2
            goto L48
        L47:
            r3 = r1
        L48:
            android.graphics.drawable.Drawable r7 = r8.f69516f
            if (r3 == 0) goto L56
            r11.setPadding(r5, r1, r6, r6)
            r11.setCompoundDrawablePadding(r6)
            r11.setCompoundDrawables(r0, r0, r7, r0)
            goto L71
        L56:
            int r3 = r4.length
            int r3 = r3 - r2
            if (r9 != r3) goto L5b
            goto L5c
        L5b:
            r2 = r1
        L5c:
            if (r2 == 0) goto L68
            r11.setPadding(r1, r1, r5, r6)
            r11.setCompoundDrawablePadding(r1)
            r11.setCompoundDrawables(r0, r0, r0, r0)
            goto L71
        L68:
            r11.setPadding(r1, r1, r6, r6)
            r11.setCompoundDrawablePadding(r6)
            r11.setCompoundDrawables(r0, r0, r7, r0)
        L71:
            r9 = r4[r9]
            r11.setText(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.f.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
