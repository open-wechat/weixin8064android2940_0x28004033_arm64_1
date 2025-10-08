package xw4;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;
import com.tencent.mm.ui.bizchat.BizChatAtSomeoneUI;
import com.tencent.mm.ui.r9;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class e extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final String[] f428023o;

    /* renamed from: p, reason: collision with root package name */
    public final List f428024p;

    /* renamed from: q, reason: collision with root package name */
    public final cu0.h f428025q;

    /* renamed from: r, reason: collision with root package name */
    public String f428026r;

    /* renamed from: s, reason: collision with root package name */
    public wu0.g f428027s;

    public e(Context context, cu0.a0 a0Var, cu0.h hVar, String[] strArr, List list) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, a0Var);
        this.f428027s = null;
        this.f428025q = hVar;
        this.f428023o = strArr;
        this.f428024p = list;
        wu0.f fVar = new wu0.f();
        fVar.f417286g = cu0.r.k(hVar.field_brandUserName);
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        this.f428027s = fVar.a();
        com.tencent.mm.sdk.platformtools.x.G0(context.getResources().getDrawable(R.raw.at_all_avater));
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        cu0.a0 a0Var = new cu0.a0();
        a0Var.convertFrom(cursor);
        return a0Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        f fVar;
        if (view == null) {
            view = View.inflate(this.f196425e, R.layout.f44251iq, null);
            fVar = new f(null);
            fVar.f428049a = (MaskLayout) view.findViewById(R.id.a5y);
            fVar.f428050b = (TextView) view.findViewById(R.id.a5z);
            view.setTag(fVar);
        } else {
            fVar = (f) view.getTag();
        }
        if (i16 == 0 && BizChatAtSomeoneUI.f186295p) {
            fVar.getClass();
            throw null;
        }
        cu0.a0 a0Var = (cu0.a0) getItem(i16 - (BizChatAtSomeoneUI.f186295p ? 1 : 0));
        fVar.f428050b.setTextColor(is4.a.e(this.f196425e, R.color.f36248yk));
        vu0.a.b().h(a0Var.field_headImageUrl, (ImageView) fVar.f428049a.getContentView(), this.f428027s);
        fVar.f428049a.setMaskDrawable(null);
        String str = a0Var.field_userId;
        cu0.h hVar = this.f428025q;
        String strE0 = hVar != null ? hVar.E0(str) : null;
        TextView textView = fVar.f428050b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f196425e;
        float textSize = fVar.f428050b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strE0, textSize));
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public int m() {
        return BizChatAtSomeoneUI.f186295p ? 1 : 0;
    }

    @Override // com.tencent.mm.ui.r9
    public /* bridge */ /* synthetic */ Object n() {
        return null;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public boolean p(int i16) {
        return false;
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        String string;
        String str;
        c();
        cu0.d0 d0VarBa = x2.Ba();
        String str2 = this.f428026r;
        d0VarBa.getClass();
        StringBuilder sb6 = new StringBuilder("select *  from BizChatUserInfo where ");
        String[] strArr = this.f428023o;
        String str3 = "";
        if (strArr == null || strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb7 = new StringBuilder(" 1=1 ");
            List list = this.f428024p;
            if (list == null || list.size() <= 0) {
                str = "";
            } else {
                Iterator it = list.iterator();
                str = "";
                while (it.hasNext()) {
                    str = str + " and userId != '" + ((String) it.next()) + "'";
                }
            }
            sb7.append(str);
            sb7.append(" and userId in(");
            for (int i16 = 0; i16 < strArr.length; i16++) {
                if (i16 > 0) {
                    sb7.append(" , ");
                }
                sb7.append(" '");
                sb7.append(strArr[i16]);
                sb7.append("' ");
            }
            sb7.append(" )");
            string = sb7.toString();
        }
        sb6.append(string);
        if (str2 != null && !str2.equals("")) {
            str3 = " and (userName like '%" + str2 + "%' )";
        }
        sb6.append(str3);
        sb6.append(" order by  case when length(BizChatUserInfo.userNamePY) > 0 then upper(BizChatUserInfo.userNamePY)  else upper(BizChatUserInfo.userName) end asc,  upper(BizChatUserInfo.userNamePY) asc,  upper(BizChatUserInfo.userName) asc ");
        s(d0VarBa.f206022e.j(sb6.toString(), null));
        notifyDataSetChanged();
    }
}
