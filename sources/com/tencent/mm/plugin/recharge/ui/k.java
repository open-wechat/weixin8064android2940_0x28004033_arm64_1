package com.tencent.mm.plugin.recharge.ui;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class k extends BaseAdapter implements Filterable {

    /* renamed from: d */
    public List f145977d = new ArrayList();

    /* renamed from: e */
    public boolean f145978e = false;

    /* renamed from: f */
    public List f145979f;

    /* renamed from: g */
    public j f145980g;

    /* renamed from: h */
    public String f145981h;

    /* renamed from: i */
    public final /* synthetic */ MallEditText f145982i;

    public k(MallEditText mallEditText, a aVar) {
        this.f145982i = mallEditText;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public synchronized ih3.a getItem(int i16) {
        if (!this.f145978e) {
            if (i16 >= this.f145977d.size()) {
                return null;
            }
            return (ih3.a) this.f145977d.get(i16);
        }
        if (i16 == 0) {
            return null;
        }
        if (i16 > this.f145977d.size()) {
            return null;
        }
        return (ih3.a) this.f145977d.get(i16 - 1);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f145978e) {
            return this.f145977d.size() + 2;
        }
        if (this.f145977d.size() > 0) {
            return this.f145977d.size() + 1;
        }
        return 0;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f145980g == null) {
            this.f145980g = new j(this, null);
        }
        return this.f145980g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (!this.f145978e) {
            return i16 < this.f145977d.size() ? 0 : 1;
        }
        if (i16 == 0) {
            return 2;
        }
        return i16 <= this.f145977d.size() ? 0 : 3;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        m mVar;
        int itemViewType = getItemViewType(i16);
        MallEditText mallEditText = this.f145982i;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                View viewInflate = View.inflate(mallEditText.getContext(), R.layout.cco, null);
                viewInflate.setOnClickListener(new e(this));
                return viewInflate;
            }
            if (itemViewType == 2) {
                View viewInflate2 = View.inflate(mallEditText.getContext(), R.layout.ccm, null);
                viewInflate2.setOnClickListener(new d(this));
                return viewInflate2;
            }
            if (itemViewType != 3) {
                return view;
            }
            View viewInflate3 = View.inflate(mallEditText.getContext(), R.layout.cco, null);
            ((TextView) viewInflate3).setText(R.string.gsm);
            viewInflate3.setOnClickListener(new f(this));
            return viewInflate3;
        }
        if (view == null) {
            view = View.inflate(mallEditText.getContext(), R.layout.ccn, null);
            mVar = new m(mallEditText, null);
            mVar.f145985a = (TextView) view.findViewById(R.id.j9z);
            mVar.f145986b = (TextView) view.findViewById(R.id.j9y);
            view.setTag(mVar);
        } else {
            mVar = (m) view.getTag();
        }
        ih3.a item = getItem(i16);
        if (item == null || mVar == null || mVar.f145985a == null || mVar.f145986b == null) {
            return view;
        }
        String strB = ih3.b.b(item.f270049a);
        if (ih3.a.f270047f.equals(item.f270053e)) {
            mVar.f145985a.setText(strB);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB);
            for (int i17 : item.f270053e) {
                if (i17 >= 0) {
                    if (i17 >= 7) {
                        i17 += 2;
                    } else if (i17 >= 3) {
                        i17++;
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), i17, i17 + 1, 34);
                }
            }
            mVar.f145985a.setText(spannableStringBuilder);
        }
        String str = item.f270050b;
        if (str == null || x8.K0(str.trim())) {
            mVar.f145986b.setText("");
        } else {
            mVar.f145986b.setText(mallEditText.getResources().getString(R.string.gsx, item.f270050b));
        }
        view.setBackgroundResource(R.drawable.q2);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }
}
