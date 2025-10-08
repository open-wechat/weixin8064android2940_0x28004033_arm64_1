package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class w1 extends BaseAdapter {

    /* renamed from: d */
    public final List f61592d = new LinkedList();

    /* renamed from: e */
    public final /* synthetic */ DelChatroomMemberUI f61593e;

    public w1(DelChatroomMemberUI delChatroomMemberUI) {
        this.f61593e = delChatroomMemberUI;
    }

    public String a(com.tencent.mm.storage.d3 d3Var) {
        String strI0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0())) {
            String strH1 = d3Var.h1();
            com.tencent.mm.storage.e2 e2Var = this.f61593e.f60806m;
            strI0 = e2Var == null ? null : e2Var.I0(strH1);
        } else {
            strI0 = d3Var.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3Var.F0();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strI0) ? d3Var.k2() : strI0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f61592d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((LinkedList) this.f61592d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        x1 x1Var;
        DelChatroomMemberUI delChatroomMemberUI = this.f61593e;
        if (view == null) {
            view = View.inflate(delChatroomMemberUI, R.layout.sd, null);
            x1Var = new x1(delChatroomMemberUI);
            x1Var.f61612a = (ImageView) view.findViewById(R.id.bgm);
            x1Var.f61613b = (TextView) view.findViewById(R.id.bgn);
            TextView textView = (TextView) view.findViewById(R.id.bgl);
            x1Var.f61614c = textView;
            textView.setOnClickListener(new v1(this));
            view.setTag(x1Var);
        } else {
            x1Var = (x1) view.getTag();
        }
        x1Var.f61614c.setTag(Integer.valueOf(i16));
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) getItem(i16);
        String strA = a(d3Var);
        x1Var.f61613b.setText(strA);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = x1Var.f61613b.getTextSize();
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.a0.j(delChatroomMemberUI, strA, textSize);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(x1Var.f61612a, d3Var.h1());
        return view;
    }
}
