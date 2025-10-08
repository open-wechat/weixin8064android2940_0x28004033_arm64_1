package oi2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import wq4.ul2;

/* loaded from: classes10.dex */
public final class e extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ i f319964d;

    public e(i iVar) {
        this.f319964d = iVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        g gVar = g.f319966a;
        return g.f319967b.getList(0).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        g gVar = g.f319966a;
        Object obj = g.f319967b.getList(0).get(i16);
        o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        h hVar;
        i iVar = this.f319964d;
        if (view == null) {
            o.d(viewGroup);
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.b4p, viewGroup, false);
            hVar = new h(iVar);
            View viewFindViewById = view.findViewById(R.id.ci2);
            o.f(viewFindViewById, "findViewById(...)");
            hVar.f319969a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.bzh);
            o.f(viewFindViewById2, "findViewById(...)");
            hVar.f319970b = (ImageView) viewFindViewById2;
            hVar.f319971c = view.findViewById(R.id.g1v);
            view.setTag(hVar);
        } else {
            Object tag = view.getTag();
            o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.order.search.FinderOrderSearchHistoryLogic.HistoryItemHolder");
            hVar = (h) tag;
        }
        g gVar = g.f319966a;
        String string = ((ul2) g.f319967b.getList(0).get(i16)).getString(1);
        TextView textView = hVar.f319969a;
        if (textView == null) {
            o.o("contentTV");
            throw null;
        }
        textView.setText(string);
        ImageView imageView = hVar.f319970b;
        if (imageView == null) {
            o.o("closeIV");
            throw null;
        }
        imageView.setOnClickListener(new d(i16, iVar));
        View view2 = hVar.f319971c;
        if (view2 != null) {
            view2.setTag(R.id.e7a, string);
        }
        return view;
    }
}
