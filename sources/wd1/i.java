package wd1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class i extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f390669d;

    public i(ArrayList arrayList) {
        this.f390669d = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f390669d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (j) this.f390669d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        h hVar;
        ArrayList arrayList = this.f390669d;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        j jVar = (j) arrayList.get(i16);
        if (view == null) {
            hVar = new h(null);
            viewInflate = View.inflate(viewGroup.getContext(), R.layout.f44255iv, null);
            hVar.f390658a = (ImageView) viewInflate.findViewById(R.id.f39817w2);
            hVar.f390659b = (TextView) viewInflate.findViewById(R.id.f39815w0);
            viewInflate.setTag(hVar);
        } else {
            viewInflate = view;
            hVar = (h) view.getTag();
        }
        int i17 = jVar.f390676b;
        if (i17 == 1) {
            hVar.f390658a.setImageResource(R.drawable.c8r);
        } else if (i17 == 3) {
            hVar.f390658a.setImageResource(R.drawable.c8q);
        } else {
            hVar.f390658a.setImageResource(R.drawable.c8p);
        }
        hVar.f390659b.setText(jVar.f390677c);
        ImageView imageView = hVar.f390658a;
        imageView.setOnClickListener(new g(this, jVar, imageView));
        return viewInflate;
    }
}
