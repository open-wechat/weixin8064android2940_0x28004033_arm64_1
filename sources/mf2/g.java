package mf2;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.pa;
import java.util.ArrayList;
import oe2.o1;
import oe2.p1;
import wq4.a82;

/* loaded from: classes2.dex */
public final class g extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f304778d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f304779e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f304780f;

    public g(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f304778d = context;
        this.f304779e = new ArrayList();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f304779e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        Object obj = this.f304779e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (a82) obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        String headUrl;
        Activity activity = this.f304778d;
        if (view == null) {
            view = View.inflate(activity, R.layout.agt, null);
            view.setTag(new e());
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI.MemberFansListAdapter.FansViewHolder");
        e eVar = (e) tag;
        View viewFindViewById = view.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        eVar.f304769a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        eVar.f304770b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ag6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        Object obj = this.f304779e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        a82 a82Var = (a82) obj;
        FinderContact finderContact = a82Var.f394520d;
        if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
            headUrl = "";
        }
        boolean z16 = x8.f182599a;
        p1 p1Var = p1.f319052a;
        fj0.d dVarL = p1Var.l();
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        ImageView imageView = eVar.f304769a;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("avatarIv");
            throw null;
        }
        dVarL.c(wVar, imageView, p1Var.h(o1.f319033o));
        TextView textView = eVar.f304770b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("nicknameTv");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        FinderContact finderContact2 = a82Var.f394520d;
        String username = finderContact2 != null ? finderContact2.getUsername() : null;
        FinderContact finderContact3 = a82Var.f394520d;
        String strQ4 = pa.q4(paVar, username, finderContact3 != null ? finderContact3.getNickname() : null, false, 4, null);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, strQ4));
        View viewFindViewById4 = view.findViewById(R.id.ds5);
        viewFindViewById4.setOnClickListener(new f(this, viewFindViewById4, i16));
        return view;
    }
}
