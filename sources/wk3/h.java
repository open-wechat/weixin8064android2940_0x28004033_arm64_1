package wk3;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class h extends BaseAdapter implements Filterable {

    /* renamed from: d, reason: collision with root package name */
    public final List f393169d;

    /* renamed from: e, reason: collision with root package name */
    public List f393170e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List f393171f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final Context f393172g;

    /* renamed from: h, reason: collision with root package name */
    public Filter f393173h;

    public h(Context context, List list) {
        this.f393172g = context;
        this.f393169d = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f393170e.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f393173h == null) {
            this.f393173h = new f(this, null);
        }
        return this.f393173h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f393170e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f393172g;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.f44286ju, viewGroup, false);
            g gVar = new g(this, null);
            gVar.f393166a = (CdnImageView) view.findViewById(R.id.f40176az2);
            gVar.f393167b = (TextView) view.findViewById(R.id.f40178az4);
            gVar.f393168c = (TextView) view.findViewById(R.id.f40177az3);
            view.setTag(gVar);
        }
        g gVar2 = (g) view.getTag();
        TransferRecordParcel transferRecordParcel = (TransferRecordParcel) getItem(i16);
        Pair pair = (Pair) ((ArrayList) this.f393171f).get(i16);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getResources().getColor(R.color.a0c));
        SpannableString spannableString = new SpannableString(transferRecordParcel.f147169i);
        spannableString.setSpan(foregroundColorSpan, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), 18);
        gVar2.f393166a.setUrl(transferRecordParcel.f147166f);
        gVar2.f393167b.setText(spannableString);
        gVar2.f393168c.setText(context.getString(R.string.aev, transferRecordParcel.f147167g, transferRecordParcel.f147165e));
        return view;
    }
}
