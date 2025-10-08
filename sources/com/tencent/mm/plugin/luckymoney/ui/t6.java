package com.tencent.mm.plugin.luckymoney.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes10.dex */
public class t6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f138825d;

    /* renamed from: e, reason: collision with root package name */
    public int f138826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138827f;

    public t6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        this.f138827f = luckyMoneyMyRecordUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f138825d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f138825d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        CheckedTextView checkedTextView = (CheckedTextView) LayoutInflater.from(this.f138827f.getContext()).inflate(R.layout.f45608d70, viewGroup, false);
        checkedTextView.setText((String) this.f138825d.get(i16));
        if (i16 == this.f138826e) {
            checkedTextView.setChecked(true);
        } else {
            checkedTextView.setChecked(false);
        }
        return checkedTextView;
    }
}
