package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.vi5;

/* loaded from: classes6.dex */
public class u6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f177406d;

    public u6(v6 v6Var, LinkedList linkedList) {
        this.f177406d = linkedList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f177406d;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (vi5) this.f177406d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        t6 t6Var;
        LinkedList linkedList = this.f177406d;
        if (linkedList == null || linkedList.size() <= 0) {
            return null;
        }
        vi5 vi5Var = (vi5) linkedList.get(i16);
        if (view == null) {
            t6Var = new t6(this, null);
            viewInflate = View.inflate(viewGroup.getContext(), R.layout.f44255iv, null);
            t6Var.f177396a = (ImageView) viewInflate.findViewById(R.id.f39817w2);
            t6Var.f177397b = (TextView) viewInflate.findViewById(R.id.f39815w0);
            viewInflate.setTag(t6Var);
        } else {
            viewInflate = view;
            t6Var = (t6) view.getTag();
        }
        int i17 = vi5Var.f412559f;
        if (i17 == 1) {
            t6Var.f177396a.setImageResource(R.raw.login_auth_state_not_selected);
        } else if (i17 == 3) {
            t6Var.f177396a.setImageResource(R.raw.login_auth_state_must_select);
        } else {
            t6Var.f177396a.setImageResource(R.raw.login_auth_state_default_select);
        }
        t6Var.f177397b.setText(vi5Var.f412558e);
        ImageView imageView = t6Var.f177396a;
        imageView.setOnClickListener(new s6(this, vi5Var, imageView));
        return viewInflate;
    }
}
