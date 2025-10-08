package il3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f270821d;

    /* renamed from: e, reason: collision with root package name */
    public final List f270822e;

    public a(Context context, List datas) {
        o.g(context, "context");
        o.g(datas, "datas");
        this.f270821d = context;
        this.f270822e = datas;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f270822e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f270822e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f270821d;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.cfi, (ViewGroup) null);
        }
        TextView textView = view != null ? (TextView) view.findViewById(R.id.oko) : null;
        if (textView != null) {
            textView.setText((String) this.f270822e.get(i16));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.height = (int) ((100.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
            textView.setLayoutParams(layoutParams2);
            if (i16 % 2 == 0) {
                textView.setBackgroundColor(context.getResources().getColor(R.color.aar));
            } else {
                textView.setBackgroundColor(context.getResources().getColor(R.color.aaw));
            }
        }
        o.d(view);
        return view;
    }
}
