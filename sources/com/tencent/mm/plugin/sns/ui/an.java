package com.tencent.mm.plugin.sns.ui;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class an extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f158030d;

    public an(SnsSettingUI snsSettingUI) {
        this.f158030d = snsSettingUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        int i16 = SnsSettingUI.h;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        LinkedList linkedList = this.f158030d.f;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        int size = linkedList.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        return size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        int i17 = SnsSettingUI.h;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        LinkedList linkedList = this.f158030d.f;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        Object obj = linkedList.get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        TextView textView = new TextView(this.f158030d);
        en enVar = (en) getItem(i16);
        textView.setTag(enVar);
        textView.setText(enVar.a() + "->:" + enVar.value());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setHeight(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50));
        if (i16 % 2 == 1) {
            textView.setBackgroundColor(Color.parseColor("#e2efda"));
        }
        textView.setOnClickListener(new zm(this, enVar, textView));
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceAdapter");
        return textView;
    }
}
