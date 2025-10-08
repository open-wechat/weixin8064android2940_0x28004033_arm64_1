package bh3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import java.util.List;

/* loaded from: classes6.dex */
public class z0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public x0 f16166d;

    /* renamed from: e, reason: collision with root package name */
    public List f16167e = null;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CompressPreviewUI f16168f;

    public z0(CompressPreviewUI compressPreviewUI, r0 r0Var) {
        this.f16168f = compressPreviewUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public x0 getItem(int i16) {
        List list = this.f16167e;
        if (list == null || list.size() <= i16) {
            return null;
        }
        return (x0) this.f16167e.get(i16);
    }

    public String c() {
        String str;
        x0 x0Var = this.f16166d;
        if (x0Var != null && (str = x0Var.f16146c) != null) {
            if (str.length() == 0) {
                return "";
            }
            x0 x0Var2 = this.f16166d;
            int iIndexOf = x0Var2.f16144a.indexOf(x0Var2.f16146c);
            if (iIndexOf >= 0) {
                return this.f16166d.f16144a.substring(0, iIndexOf) + this.f16166d.f16146c;
            }
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f16167e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(this.f16168f.getContext(), R.layout.bvi, null);
            y0 y0Var = new y0(this, null);
            y0Var.f16154a = (ImageView) view.findViewById(R.id.e26);
            y0Var.f16155b = (TextView) view.findViewById(R.id.e2b);
            y0Var.f16156c = (TextView) view.findViewById(R.id.e2g);
            y0Var.f16157d = (ImageView) view.findViewById(R.id.e2h);
            view.setTag(y0Var);
        }
        y0 y0Var2 = (y0) view.getTag();
        x0 item = getItem(i16);
        if (i16 != 0 || c() == null) {
            y0Var2.f16154a.setImageResource(item.f16147d == 1 ? R.drawable.blm : qo4.w.b(item.f16145b));
        } else {
            y0Var2.f16154a.setImageResource(R.drawable.bll);
        }
        y0Var2.f16157d.setVisibility(item.f16149f ? 0 : 4);
        y0Var2.f16155b.setText(item.f16145b);
        y0Var2.f16156c.setText(item.f16148e);
        return view;
    }
}
