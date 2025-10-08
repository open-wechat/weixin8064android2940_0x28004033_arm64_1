package hp1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes10.dex */
public class b extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f263867d;

    /* renamed from: e, reason: collision with root package name */
    public final List f263868e = new ArrayList();

    public b(Context context) {
        this.f263867d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f263868e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f263868e).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f263867d;
        if (view == null) {
            view = ad.b(context).inflate(R.layout.f44742z1, viewGroup, false);
            view.setTag(new a(view));
        }
        ep1.g gVar = (ep1.g) ((ArrayList) this.f263868e).get(i16);
        a aVar = (a) view.getTag();
        aVar.f263854a.setText(new SimpleDateFormat(context.getString(R.string.b9i)).format(new Date(gVar.f222747c * 1000)));
        aVar.f263855b.setText(ep1.d0.b(gVar.f222749e));
        boolean zK0 = x8.K0(gVar.f222748d);
        TextView textView = aVar.f263856c;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setText(gVar.f222748d);
            textView.setVisibility(0);
        }
        return view;
    }
}
