package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.n9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.r9;
import tw4.b6;
import tw4.c6;
import tw4.e6;
import tw4.f6;

/* loaded from: classes7.dex */
public class g extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final MMActivity f152512o;

    /* renamed from: p, reason: collision with root package name */
    public int f152513p;

    /* renamed from: q, reason: collision with root package name */
    public final n9 f152514q;

    /* renamed from: r, reason: collision with root package name */
    public f6 f152515r;

    /* renamed from: s, reason: collision with root package name */
    public b6 f152516s;

    /* renamed from: t, reason: collision with root package name */
    public e6 f152517t;

    /* renamed from: u, reason: collision with root package name */
    public final c6 f152518u;

    public g(Context context, n9 n9Var, int i16) {
        super(context, new m9());
        this.f152513p = -1;
        this.f152518u = MMSlideDelView.getItemStatusCallBack();
        this.f152512o = (MMActivity) context;
        this.f152513p = i16;
        this.f152514q = n9Var;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        m9 m9Var = (m9) obj;
        if (m9Var == null) {
            m9Var = new m9();
        }
        m9Var.convertFrom(cursor);
        return m9Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        f fVar;
        View view2;
        m9 m9Var = (m9) getItem(i16);
        MMActivity mMActivity = this.f152512o;
        if (view == null) {
            MMSlideDelView mMSlideDelView = (MMSlideDelView) View.inflate(mMActivity, R.layout.f44296k4, null);
            fVar = new f();
            View viewInflate = View.inflate(mMActivity, R.layout.chi, null);
            fVar.f152508c = (ImageView) viewInflate.findViewById(R.id.cfv);
            fVar.f152506a = (TextView) viewInflate.findViewById(R.id.d0q);
            fVar.f152507b = (TextView) viewInflate.findViewById(R.id.m_4);
            fVar.f152509d = mMSlideDelView.findViewById(R.id.f43186n04);
            mMSlideDelView.setView(viewInflate);
            mMSlideDelView.setPerformItemClickListener(this.f152515r);
            mMSlideDelView.setGetViewPositionCallback(this.f152516s);
            mMSlideDelView.setItemStatusCallBack(this.f152518u);
            mMSlideDelView.setEnable(false);
            mMSlideDelView.setTag(fVar);
            view2 = mMSlideDelView;
        } else {
            fVar = (f) view.getTag();
            view2 = view;
        }
        fVar.f152509d.setTag(Long.valueOf(m9Var.field_svrid));
        fVar.f152509d.setOnClickListener(new e(this));
        h8 h8VarF = h8.f(m9Var.field_content);
        TextView textView = fVar.f152506a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strB = h8VarF.b();
        float textSize = fVar.f152506a.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, strB, textSize));
        fVar.f152507b.setText(m9Var.field_sayhicontent);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(fVar.f152508c, m9Var.field_sayhiuser);
        return view2;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        int i16 = this.f152513p;
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ");
        n9 n9Var = this.f152514q;
        sb6.append(n9Var.getTableName());
        sb6.append(" where isSend = 0 ORDER BY createtime desc LIMIT ");
        sb6.append(i16);
        s(n9Var.f183653d.j(sb6.toString(), null));
        notifyDataSetChanged();
    }
}
