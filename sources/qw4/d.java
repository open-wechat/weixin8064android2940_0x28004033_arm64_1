package qw4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.c1;
import com.tencent.mm.ui.chatting.viewitems.d1;
import com.tencent.mm.ui.chatting.viewitems.f1;
import com.tencent.mm.ui.chatting.viewitems.g1;
import com.tencent.mm.ui.chatting.viewitems.h1;
import com.tencent.mm.ui.chatting.viewitems.t0;
import com.tencent.mm.ui.chatting.viewitems.x0;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.n8;
import tw4.e1;
import vt0.u0;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f340711d;

    public d(i iVar) {
        this.f340711d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/appbrand/AppBrandNoticeMoreDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        g gVar = this.f340711d.f340735u;
        if (gVar != null) {
            if (id6 == R.id.bi7) {
                f1 f1Var = (f1) gVar;
                i iVar = f1Var.f190965a;
                iVar.dismiss();
                List list = iVar.f340734t;
                StringBuilder sb6 = new StringBuilder();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar.f340720c) {
                        sb6.append(hVar.f340718a);
                        sb6.append(":");
                    }
                }
                if (sb6.length() > 0) {
                    sb6.setLength(sb6.length() - 1);
                }
                h1 h1Var = f1Var.f190973i.f191064d;
                String str = f1Var.f190967c;
                String str2 = f1Var.f190968d;
                String str3 = f1Var.f190969e;
                String string = sb6.toString();
                int i16 = f1Var.f190970f;
                String str4 = h1.D;
                h1Var.getClass();
                i1 i1Var = new i1((Context) h1Var.f191175t.g(), 1, true);
                i1Var.e(true);
                Resources resources = h1Var.f191175t.g().getResources();
                View viewInflate = LayoutInflater.from(h1Var.f191175t.g()).inflate(R.layout.sy, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
                textView.setText(String.format(resources.getString(R.string.b0m), f1Var.f190966b));
                textView.setTextSize(1, 14.0f);
                i1Var.r(viewInflate, true);
                View viewInflate2 = LayoutInflater.from(h1Var.f191175t.g()).inflate(R.layout.sx, (ViewGroup) null);
                viewInflate2.setOnClickListener(new c1(h1Var, i1Var));
                i1Var.o(viewInflate2);
                i1Var.f198461i = new d1(h1Var);
                i1Var.f198469q = new t0(h1Var, str, i16, str2, str3, string);
                i1Var.u();
            } else if (id6 == R.id.bhx || id6 == R.id.bi2) {
                f1 f1Var2 = (f1) gVar;
                f1Var2.f190965a.dismiss();
                g1 g1Var = f1Var2.f190973i;
                h1 h1Var2 = g1Var.f191064d;
                String str5 = h1.D;
                h1Var2.getClass();
                s1 s1VarE = n8.e();
                String str6 = f1Var2.f190967c;
                View view2 = f1Var2.f190971g;
                s1VarE.a(1198, new x0(h1Var2, view2, str6));
                vt0.h0 h0Var = (vt0.h0) bv4.n0.c(vt0.h0.class);
                String strJ = f1Var2.f190972h.j();
                ((vt0.a) h0Var).getClass();
                u0 u0Var = new u0(strJ);
                r3 r3VarP = e1.P(view2.getContext(), view2.getResources().getString(R.string.yv), view2.getResources().getString(R.string.zq), true, true, new com.tencent.mm.ui.chatting.viewitems.e1(f1Var2, u0Var));
                h1 h1Var3 = g1Var.f191064d;
                h1Var3.f191176u = r3VarP;
                n8.e().g(u0Var);
                g1Var.f191064d.a0(3, f1Var2.f190967c, f1Var2.f190968d, f1Var2.f190969e, null, h1.Z(h1Var3, f1Var2.f190970f));
            } else if (id6 == R.id.bhy || id6 == R.id.bi3) {
                f1 f1Var3 = (f1) gVar;
                f1Var3.f190965a.dismiss();
                i8 i8Var = f1Var3.f190972h;
                sn0.g0.g7(i8Var.V0(), i8Var.getMsgId());
            } else if (id6 == R.id.bi4) {
                f1 f1Var4 = (f1) gVar;
                f1Var4.f190965a.dismiss();
                vn0.a aVarA = vn0.a.a(f1Var4.f190972h.j());
                m2.j("MicroMsg.ChattingItemAppBrandNotifyMsg", "on app brand(%s) name click", aVarA.f384984d);
                oq4.l.j(f1Var4.f190971g.getContext(), "appbrand", ".ui.AppBrandAuthorizeUI", new Intent().putExtra("key_username", aVarA.f384984d), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/appbrand/AppBrandNoticeMoreDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
