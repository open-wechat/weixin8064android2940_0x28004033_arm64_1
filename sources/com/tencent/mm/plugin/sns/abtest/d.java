package com.tencent.mm.plugin.sns.abtest;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;

/* loaded from: classes4.dex */
public class d extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotInterestMenu f152815d;

    public d(NotInterestMenu notInterestMenu) {
        this.f152815d = notInterestMenu;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        int[] iArr = NotInterestMenu.f152807f;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        return 3;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        int[] iArr = NotInterestMenu.f152807f;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        Integer numValueOf = Integer.valueOf(NotInterestMenu.f152807f[i16]);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        return numValueOf;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        return j16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        if (view == null) {
            int[] iArr = NotInterestMenu.f152807f;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
            Context context = this.f152815d.f152809e;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
            view = ad.b(context).inflate(R.layout.f45361c84, viewGroup, false);
            c cVar = new c(this);
            cVar.f152814a = (TextView) view.findViewById(R.id.kdx);
            view.setTag(cVar);
        }
        TextView textView = ((c) view.getTag()).f152814a;
        int[] iArr2 = NotInterestMenu.f152807f;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu");
        textView.setText(NotInterestMenu.f152807f[i16]);
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.abtest.NotInterestMenu$NotInterestListAdapter");
        return view;
    }
}
