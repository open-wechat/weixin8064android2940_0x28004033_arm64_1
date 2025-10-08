package jh3;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class y extends BaseAdapter implements Filterable {

    /* renamed from: q */
    public static final /* synthetic */ int f280064q = 0;

    /* renamed from: f */
    public List f280067f;

    /* renamed from: g */
    public w f280068g;

    /* renamed from: h */
    public String f280069h;

    /* renamed from: i */
    public final Context f280070i;

    /* renamed from: m */
    public final AutoCompleteTextView f280071m;

    /* renamed from: n */
    public final MallFormView f280072n;

    /* renamed from: o */
    public List f280073o;

    /* renamed from: d */
    public List f280065d = new ArrayList();

    /* renamed from: e */
    public boolean f280066e = false;

    /* renamed from: p */
    public u f280074p = null;

    public y(MallFormView mallFormView, List list) {
        this.f280070i = mallFormView.getContext();
        this.f280072n = mallFormView;
        this.f280071m = (AutoCompleteTextView) mallFormView.getContentEditText();
        this.f280073o = list;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public synchronized ih3.a getItem(int i16) {
        if (!this.f280066e) {
            if (i16 >= this.f280065d.size()) {
                return null;
            }
            return (ih3.a) this.f280065d.get(i16);
        }
        if (i16 == 0) {
            return null;
        }
        if (i16 > this.f280065d.size()) {
            return null;
        }
        return (ih3.a) this.f280065d.get(i16 - 1);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f280066e) {
            return this.f280065d.size() + 2;
        }
        if (this.f280065d.size() > 0) {
            return this.f280065d.size() + 1;
        }
        return 0;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f280068g == null) {
            this.f280068g = new w(this, null);
        }
        return this.f280068g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (!this.f280066e) {
            return i16 < this.f280065d.size() ? 0 : 1;
        }
        if (i16 == 0) {
            return 2;
        }
        return i16 <= this.f280065d.size() ? 0 : 3;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        x xVar;
        ImageView imageView;
        int itemViewType = getItemViewType(i16);
        Context context = this.f280070i;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                View viewInflate = View.inflate(context, R.layout.cco, null);
                viewInflate.setOnClickListener(new s(this));
                return viewInflate;
            }
            if (itemViewType == 2) {
                View viewInflate2 = View.inflate(context, R.layout.ccm, null);
                viewInflate2.setOnClickListener(new r(this));
                return viewInflate2;
            }
            if (itemViewType != 3) {
                return view;
            }
            View viewInflate3 = View.inflate(context, R.layout.cco, null);
            ((TextView) viewInflate3.findViewById(R.id.lmv)).setText(R.string.gsm);
            viewInflate3.setOnClickListener(new t(this));
            return viewInflate3;
        }
        if (view == null) {
            view = View.inflate(context, R.layout.ccn, null);
            xVar = new x(this, null);
            xVar.f280061a = (TextView) view.findViewById(R.id.j9z);
            xVar.f280062b = (TextView) view.findViewById(R.id.j9y);
            xVar.f280063c = (ImageView) view.findViewById(R.id.ofk);
            view.setTag(xVar);
        } else {
            xVar = (x) view.getTag();
        }
        if (xVar != null && (imageView = xVar.f280063c) != null) {
            if (i16 == 0) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        ih3.a item = getItem(i16);
        if (item == null || xVar == null || xVar.f280061a == null || xVar.f280062b == null) {
            return view;
        }
        String strB = ih3.b.b(item.f270049a);
        if (ih3.a.f270047f.equals(item.f270053e)) {
            xVar.f280061a.setTextSize(16.0f);
            xVar.f280061a.setTextColor(context.getResources().getColor(R.color.tk));
            xVar.f280062b.setTextColor(context.getResources().getColor(R.color.tk));
            xVar.f280061a.setText(strB);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strB);
            for (int i17 : item.f270053e) {
                if (i17 >= 0) {
                    if (i17 >= 7) {
                        i17 += 2;
                    } else if (i17 >= 3) {
                        i17++;
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.a2h)), i17, i17 + 1, 34);
                }
            }
            xVar.f280061a.setTextSize(24.0f);
            xVar.f280061a.setTextColor(context.getResources().getColor(R.color.a0c));
            xVar.f280062b.setTextColor(context.getResources().getColor(R.color.a0c));
            xVar.f280061a.setText(spannableStringBuilder);
        }
        String str = item.f270050b;
        if (str == null || x8.K0(str.trim())) {
            if (x8.K0(item.f270051c)) {
                xVar.f280062b.setText(context.getString(R.string.kxx));
                return view;
            }
            xVar.f280062b.setText(context.getString(R.string.kxx) + context.getString(R.string.kxp, item.f270051c));
            return view;
        }
        if (x8.K0(item.f270051c)) {
            xVar.f280062b.setText(item.f270050b);
        } else {
            xVar.f280062b.setText(item.f270050b + context.getString(R.string.kxp, item.f270051c));
        }
        if (item.f270050b.equals(context.getString(R.string.kxw))) {
            xVar.f280062b.setTextColor(context.getResources().getColor(R.color.a2e));
            return view;
        }
        xVar.f280062b.setTextColor(context.getResources().getColor(R.color.a09));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }
}
