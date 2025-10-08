package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.gx0;

/* loaded from: classes.dex */
public final class v9 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f104816d = new ArrayList();

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public gx0 getItem(int i16) {
        boolean z16 = false;
        if (i16 >= 0 && i16 < this.f104816d.size()) {
            z16 = true;
        }
        if (!z16) {
            return new gx0();
        }
        Object obj = this.f104816d.get(i16);
        kotlin.jvm.internal.o.d(obj);
        return (gx0) obj;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f104816d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        String headUrl;
        kotlin.jvm.internal.o.g(parent, "parent");
        if (view == null) {
            view = View.inflate(parent.getContext(), R.layout.aqe, null);
            view.setTag(new u9(this, view));
        }
        Object tag = view.getTag();
        u9 u9Var = tag instanceof u9 ? (u9) tag : null;
        if (u9Var != null) {
            gx0 item = getItem(i16);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarL = p1Var.l();
            FinderContact finderContact = (FinderContact) item.getCustom(0);
            if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
                headUrl = "";
            }
            dVarL.c(new oe2.w(headUrl, null, 2, null), u9Var.f104780d, p1Var.h(oe2.o1.f319033o));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            TextView textView = u9Var.f104781e;
            Context context = textView.getContext();
            md2.j4 j4Var = md2.j4.f304079a;
            FinderContact finderContact2 = (FinderContact) item.getCustom(0);
            String username = finderContact2 != null ? finderContact2.getUsername() : null;
            FinderContact finderContact3 = (FinderContact) item.getCustom(0);
            String strP = j4Var.p(username, finderContact3 != null ? finderContact3.getNickname() : null, false);
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strP));
        }
        return view;
    }
}
