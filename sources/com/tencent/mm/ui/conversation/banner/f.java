package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f194603o;

    /* renamed from: p, reason: collision with root package name */
    public vp4.b f194604p;

    public f(Context context) {
        super(context, null);
        this.f194603o = new ArrayList();
        this.f194604p = null;
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public /* bridge */ /* synthetic */ Object d(Object obj, Cursor cursor) {
        return null;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        return this.f194603o.size();
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public Object getItem(int i16) {
        return (g) this.f194603o.get(i16);
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        h hVar;
        g gVar = (g) this.f194603o.get(i16);
        if (view == null) {
            view = View.inflate(this.f196425e, R.layout.f44088dh, null);
            hVar = new h();
            hVar.f194609a = view;
            hVar.f194610b = (Button) view.findViewById(R.id.f39366jo);
            view.setTag(hVar);
        } else {
            hVar = (h) view.getTag();
        }
        if (gVar.a(hVar) != 0) {
            return null;
        }
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        ArrayList arrayList = this.f194603o;
        arrayList.clear();
        vp4.b bVar = this.f194604p;
        if (bVar == null) {
            return;
        }
        arrayList.add(new g(bVar));
        notifyDataSetChanged();
    }
}
