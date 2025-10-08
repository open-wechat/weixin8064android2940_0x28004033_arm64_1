package lk4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public class q extends BaseAdapter {

    /* renamed from: f */
    public static final String f298606f = vj0.b.D() + "Game/HvMenu/";

    /* renamed from: d */
    public g4 f298607d;

    /* renamed from: e */
    public final Context f298608e;

    public q(Context context) {
        this.f298608e = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        g4 g4Var = this.f298607d;
        if (g4Var == null) {
            return 0;
        }
        return g4Var.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (h4) ((ArrayList) this.f298607d.f367632d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f298608e).inflate(R.layout.bh0, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.h5n);
        h4 h4Var = (h4) ((ArrayList) this.f298607d.f367632d).get(i16);
        if (h4Var == null || h4Var.f367654g == -1) {
            viewInflate.setTag(null);
        } else {
            String string = h4Var.getTitle().toString();
            if (x8.K0(string)) {
                viewInflate.setTag(null);
            } else {
                String[] strArrSplit = string.split("__", 2);
                if (strArrSplit.length == 1) {
                    textView.setText(strArrSplit[0]);
                } else {
                    textView.setText(strArrSplit[0]);
                    String str = strArrSplit[1];
                    if (str.startsWith("http")) {
                        String str2 = f298606f + rj.k.g(str.getBytes());
                        wu0.f fVar = new wu0.f();
                        fVar.f417281b = true;
                        fVar.f417285f = str2;
                        vu0.a.b().h(str, imageView, fVar.a());
                    } else {
                        imageView.setImageResource(a3.f181964e.getIdentifier(str, "drawable", a3.f181961b));
                    }
                }
                viewInflate.setTag(h4Var);
            }
        }
        return viewInflate;
    }
}
