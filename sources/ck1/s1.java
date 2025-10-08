package ck1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizEntranceListUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.at6;

/* loaded from: classes7.dex */
public class s1 extends BaseAdapter implements ht4.o0, ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f24547d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f24548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizEntranceListUI f24549f;

    public s1(EnterpriseBizEntranceListUI enterpriseBizEntranceListUI, Context context) {
        this.f24549f = enterpriseBizEntranceListUI;
        this.f24547d = context;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseBizListAdapter", "onNotifyChange1 %d", Integer.valueOf(i16));
        x3.h(new q1(this));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f24548e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (v1) this.f24548e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        r1 r1Var;
        Context context = viewGroup.getContext();
        if (view == null) {
            r1Var = new r1(this);
            viewInflate = View.inflate(context, R.layout.f44838a91, null);
            r1Var.f24541a = (ImageView) viewInflate.findViewById(R.id.k5l);
            r1Var.f24542b = (TextView) viewInflate.findViewById(R.id.k5r);
            viewInflate.setTag(r1Var);
        } else {
            viewInflate = view;
            r1Var = (r1) view.getTag();
        }
        v1 v1Var = (v1) this.f24548e.get(i16);
        if (v1Var == null) {
            r1Var.a();
            return viewInflate;
        }
        r1Var.a();
        int paddingBottom = viewInflate.getPaddingBottom();
        int paddingTop = viewInflate.getPaddingTop();
        int paddingRight = viewInflate.getPaddingRight();
        int paddingLeft = viewInflate.getPaddingLeft();
        viewInflate.setBackgroundDrawable(is4.a.i(context, R.drawable.f38111q2));
        viewInflate.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        at6 at6Var = v1Var.f24565a;
        String str = at6Var.f395101e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        TextView textView = r1Var.f24542b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = r1Var.f24542b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        r1Var.f24542b.setVisibility(0);
        r1Var.f24541a.setVisibility(0);
        vu0.a aVarB = vu0.a.b();
        String str2 = at6Var.f395102f;
        ImageView imageView = r1Var.f24541a;
        int i17 = v1Var.f24566b;
        if (i17 == 0) {
            i17 = R.raw.default_avatar;
        }
        aVarB.h(str2, imageView, v1.a(context, i17));
        return viewInflate;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseBizListAdapter", "onNotifyChange2 %s", str);
        x3.h(new q1(this));
    }
}
