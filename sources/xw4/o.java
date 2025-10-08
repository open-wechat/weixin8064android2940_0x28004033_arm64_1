package xw4;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.q9;
import com.tencent.mm.ui.r9;
import tw4.c6;

/* loaded from: classes7.dex */
public class o extends r9 {

    /* renamed from: o */
    public final MMActivity f428106o;

    /* renamed from: p */
    public final String f428107p;

    /* renamed from: q */
    public final c6 f428108q;

    /* renamed from: r */
    public wu0.g f428109r;

    public o(Context context, q9 q9Var, String str) {
        super(context, new cu0.h());
        this.f428108q = MMSlideDelView.getItemStatusCallBack();
        this.f428109r = null;
        this.f196428h = q9Var;
        this.f428106o = (MMActivity) context;
        this.f428107p = str;
        wu0.f fVar = new wu0.f();
        String str2 = cu0.r.f206087a;
        fVar.f417286g = vj.b.a(str);
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        this.f428109r = fVar.a();
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        cu0.h hVar = (cu0.h) obj;
        if (hVar == null) {
            hVar = new cu0.h();
        }
        hVar.convertFrom(cursor);
        return hVar;
    }

    @Override // com.tencent.mm.ui.r9, ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        super.g(i16, y0Var, obj);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        n nVar;
        cu0.h hVar = (cu0.h) getItem(i16);
        MMActivity mMActivity = this.f428106o;
        if (view == null) {
            nVar = new n();
            viewInflate = View.inflate(mMActivity, R.layout.a98, null);
            nVar.f428101a = (ImageView) viewInflate.findViewById(R.id.a_4);
            nVar.f428102b = (TextView) viewInflate.findViewById(R.id.k3s);
            viewInflate.setTag(nVar);
        } else {
            viewInflate = view;
            nVar = (n) view.getTag();
        }
        vu0.a.b().h(hVar.field_headImageUrl, nVar.f428101a, this.f428109r);
        nVar.f428102b.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(mMActivity, hVar.field_chatName, (int) nVar.f428102b.getTextSize()));
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        c();
        cu0.m mVarYa = x2.ya();
        mVarYa.getClass();
        s(mVarYa.f206063d.j("select * from BizChatInfo where brandUserName = '" + this.f428107p + "' and (bitFlag & 8) != 0  order by  case when length(BizChatInfo.chatNamePY) > 0 then upper(BizChatInfo.chatNamePY)  else upper(BizChatInfo.chatName) end asc,  upper(BizChatInfo.chatNamePY) asc,  upper(BizChatInfo.chatName) asc ", null));
        q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }
}
