package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

/* loaded from: classes9.dex */
public class r3 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightSettingsUI f140617d;

    public r3(SightSettingsUI sightSettingsUI) {
        this.f140617d = sightSettingsUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f140617d.i.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f140617d.i.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        String str;
        TextView textView = new TextView(this.f140617d);
        t3 t3Var = (t3) getItem(i16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(t3Var.f140627a);
        sb6.append("->:");
        int iIntValue = ((Integer) t3Var.f140631e.g.get(t3Var.f140630d, 0)).intValue();
        int i17 = 0;
        while (true) {
            int[] iArr = t3Var.f140629c;
            int length = iArr.length;
            String[] strArr = t3Var.f140628b;
            if (i17 >= length) {
                str = strArr[0];
                break;
            }
            if (iIntValue == iArr[i17] && i17 < strArr.length) {
                str = strArr[i17];
                break;
            }
            i17++;
        }
        sb6.append(str);
        textView.setText(sb6.toString());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setHeight(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50));
        if (i16 % 2 == 1) {
            textView.setBackgroundColor(Color.parseColor("#e2efda"));
        }
        textView.setOnClickListener(new q3(this, t3Var));
        return textView;
    }
}
