package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.r9;
import tw4.b6;
import tw4.c6;
import tw4.e6;
import tw4.f6;

/* loaded from: classes7.dex */
public class n1 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final MMActivity f143359o;

    /* renamed from: p, reason: collision with root package name */
    public int f143360p;

    /* renamed from: q, reason: collision with root package name */
    public final x7 f143361q;

    /* renamed from: r, reason: collision with root package name */
    public f6 f143362r;

    /* renamed from: s, reason: collision with root package name */
    public b6 f143363s;

    /* renamed from: t, reason: collision with root package name */
    public e6 f143364t;

    /* renamed from: u, reason: collision with root package name */
    public final c6 f143365u;

    public n1(NearbySayHiListUI nearbySayHiListUI, Context context, x7 x7Var, int i16) {
        super(context, new w7());
        this.f143360p = -1;
        this.f143365u = MMSlideDelView.getItemStatusCallBack();
        this.f143359o = (MMActivity) context;
        this.f143360p = i16;
        this.f143361q = x7Var;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        w7 w7Var = (w7) obj;
        if (w7Var == null) {
            w7Var = new w7();
        }
        w7Var.convertFrom(cursor);
        return w7Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View view2;
        m1 m1Var;
        w7 w7Var = (w7) getItem(i16);
        MMActivity mMActivity = this.f143359o;
        if (view == null) {
            m1Var = new m1(this);
            MMSlideDelView mMSlideDelView = (MMSlideDelView) View.inflate(mMActivity, R.layout.f44296k4, null);
            View viewInflate = View.inflate(mMActivity, R.layout.chi, null);
            m1Var.f143356c = (ImageView) viewInflate.findViewById(R.id.cfv);
            m1Var.f143354a = (TextView) viewInflate.findViewById(R.id.d0q);
            m1Var.f143355b = (TextView) viewInflate.findViewById(R.id.m_4);
            m1Var.f143357d = mMSlideDelView.findViewById(R.id.f43186n04);
            mMSlideDelView.setView(viewInflate);
            mMSlideDelView.setPerformItemClickListener(this.f143362r);
            mMSlideDelView.setGetViewPositionCallback(this.f143363s);
            mMSlideDelView.setItemStatusCallBack(this.f143365u);
            mMSlideDelView.setEnable(false);
            mMSlideDelView.setTag(m1Var);
            view2 = mMSlideDelView;
        } else {
            view2 = view;
            m1Var = (m1) view.getTag();
        }
        String str = w7Var.field_flag != 0 ? h8.f(w7Var.field_content).f183437c : w7Var.field_talker;
        TextView textView = m1Var.f143354a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = m1Var.f143354a.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, str, textSize));
        TextView textView2 = m1Var.f143355b;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        String str2 = w7Var.field_sayhicontent;
        float textSize2 = m1Var.f143355b.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, str2, textSize2));
        m1Var.f143357d.setTag(Long.valueOf(w7Var.field_svrid));
        m1Var.f143357d.setOnClickListener(new l1(this));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(m1Var.f143356c, w7Var.field_sayhiuser);
        return view2;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        boolean zC = oo4.a.c();
        x7 x7Var = this.f143361q;
        if (zC) {
            int i16 = this.f143360p;
            s(x7Var.f183896d.j("SELECT a.* FROM (" + ("SELECT sayhiencryptuser,max(createtime) createtime FROM " + x7Var.getTableName() + " where isSend = 0 GROUP BY sayhiencryptuser LIMIT " + i16) + ") b left join " + x7Var.getTableName() + " a on b.sayhiencryptuser=a.sayhiencryptuser and b.createtime=a.createtime where a.isSend = 0 ORDER BY a.createtime desc LIMIT " + i16, null));
        } else {
            s(x7Var.f183896d.j("SELECT * FROM " + x7Var.getTableName() + " where isSend = 0 ORDER BY createtime desc LIMIT " + this.f143360p, null));
        }
        notifyDataSetChanged();
    }
}
