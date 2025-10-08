package com.tencent.mm.plugin.appbrand.keylogger;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.keylogger.base.IKeyStepAnalyser$StepLogInfo;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.List;

/* loaded from: classes8.dex */
public class j extends BaseAdapter {

    /* renamed from: f, reason: collision with root package name */
    public static final SimpleDateFormat f79288f = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f79289d;

    /* renamed from: e, reason: collision with root package name */
    public List f79290e;

    public j(Context context) {
        this.f79289d = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f79290e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (y81.c) this.f79290e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        k kVar;
        if (view == null) {
            view = this.f79289d.inflate(R.layout.d3v, viewGroup, false);
            kVar = new k();
            kVar.f79291a = (TextView) view.findViewById(R.id.cql);
            view.setTag(kVar);
        } else {
            kVar = (k) view.getTag();
        }
        String str = null;
        if (((y81.c) this.f79290e.get(i16)).f432833a.isEmpty()) {
            kVar.f79291a.setText((CharSequence) null);
        } else {
            IKeyStepAnalyser$StepLogInfo iKeyStepAnalyser$StepLogInfo = (IKeyStepAnalyser$StepLogInfo) ((y81.c) this.f79290e.get(i16)).f432833a.get(0);
            if (iKeyStepAnalyser$StepLogInfo != null) {
                str = f79288f.format(Long.valueOf(iKeyStepAnalyser$StepLogInfo.f79263d));
            }
        }
        kVar.f79291a.setText(str);
        return view;
    }
}
