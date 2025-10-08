package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.vl4;

/* loaded from: classes6.dex */
public final class r2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f176643d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f176644e;

    /* renamed from: f, reason: collision with root package name */
    public final wu0.f f176645f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f176646g;

    /* renamed from: h, reason: collision with root package name */
    public int f176647h;

    public r2(Context context, LinkedList linkedList, int i16) {
        this.f176646g = context;
        this.f176644e = LayoutInflater.from(context);
        this.f176643d = linkedList;
        if (linkedList == null) {
            this.f176643d = new LinkedList();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "LoginAvatarListAdapter avatars size:%d", Integer.valueOf(this.f176643d.size()));
        wu0.f fVar = new wu0.f();
        this.f176645f = fVar;
        fVar.f417294o = R.raw.native_oauth_default_head_img;
        fVar.f417299t = true;
        fVar.f417300u = context.getResources().getDimension(R.dimen.a9h);
        this.f176647h = i16;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public vl4 getItem(int i16) {
        LinkedList linkedList = this.f176643d;
        if (linkedList == null || i16 < 0 || i16 >= linkedList.size()) {
            return null;
        }
        return (vl4) linkedList.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f176643d;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        q2 q2Var;
        vl4 item = getItem(i16);
        if (item == null) {
            return view;
        }
        if (view == null) {
            q2Var = new q2(null);
            viewInflate = this.f176644e.inflate(R.layout.f44259j1, (ViewGroup) null, false);
            q2Var.f176606a = (ImageView) viewInflate.findViewById(R.id.a_1);
            q2Var.f176607b = (TextView) viewInflate.findViewById(R.id.a_f);
            q2Var.f176608c = (TextView) viewInflate.findViewById(R.id.a9v);
            q2Var.f176609d = (ImageView) viewInflate.findViewById(R.id.a_i);
            viewInflate.setTag(q2Var);
        } else {
            viewInflate = view;
            q2Var = (q2) view.getTag();
        }
        TextView textView = q2Var.f176607b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = item.f412616e;
        float textSize = q2Var.f176607b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this.f176646g, str, textSize));
        vu0.a.b().h(item.f412617f, q2Var.f176606a, this.f176645f.a());
        String str2 = item.f412618g;
        if (str2 != null) {
            q2Var.f176608c.setText(str2);
            q2Var.f176608c.setVisibility(0);
        } else {
            q2Var.f176608c.setVisibility(8);
        }
        if (item.f412615d == this.f176647h) {
            q2Var.f176609d.setVisibility(0);
        } else {
            q2Var.f176609d.setVisibility(4);
        }
        return viewInflate;
    }
}
