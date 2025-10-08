package x24;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchResultUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;
import vj.j;
import wq4.i70;
import wq4.ok5;
import wq4.sj5;

/* loaded from: classes7.dex */
public class p extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f419559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactSearchResultUI f419560e;

    public p(ContactSearchResultUI contactSearchResultUI, Context context) {
        this.f419560e = contactSearchResultUI;
        this.f419559d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ContactSearchResultUI contactSearchResultUI = this.f419560e;
        return contactSearchResultUI.f162520f.size() + contactSearchResultUI.f162521g.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        r rVar;
        View viewInflate;
        String str;
        Context context = this.f419559d;
        if (view == null) {
            viewInflate = View.inflate(context, R.layout.ciy, null);
            rVar = new r();
            rVar.f419564b = (ImageView) viewInflate.findViewById(R.id.a9n);
            rVar.f419565c = (TextView) viewInflate.findViewById(R.id.kbg);
            rVar.f419567e = viewInflate.findViewById(R.id.f43681ox2);
            rVar.f419566d = (TextView) viewInflate.findViewById(R.id.hed);
            rVar.f419568f = viewInflate.findViewById(R.id.f40105aj3);
            viewInflate.setTag(rVar);
        } else {
            rVar = (r) view.getTag();
            viewInflate = view;
        }
        ContactSearchResultUI contactSearchResultUI = this.f419560e;
        if (i16 >= contactSearchResultUI.f162520f.size()) {
            ok5 ok5Var = (ok5) contactSearchResultUI.f162521g.get(i16 - contactSearchResultUI.f162520f.size());
            rVar.f419563a = ok5Var.f406625d;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).ga(rVar.f419564b, rVar.f419563a);
            rVar.f419564b.setTag(rVar.f419563a);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(rVar.f419564b, rVar.f419563a);
            View view2 = rVar.f419567e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = rVar.f419568f;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f419566d.setText("");
            try {
                TextView textView = rVar.f419565c;
                x90.x xVar = (x90.x) n0.c(x90.x.class);
                String str2 = ok5Var.f406626e;
                float textSize = rVar.f419565c.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
            } catch (Exception unused) {
                rVar.f419565c.setText("");
            }
            return viewInflate;
        }
        sj5 sj5Var = (sj5) contactSearchResultUI.f162520f.get(i16);
        if (sj5Var == null) {
            m2.e("MicroMsg.ContactSearchResultAdapter", "shouldnot be empty", null);
            return viewInflate;
        }
        rVar.f419563a = sj5Var.f409907d.f406577d;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).ga(rVar.f419564b, rVar.f419563a);
        rVar.f419564b.setTag(rVar.f419563a);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).aa(rVar.f419564b, rVar.f419563a);
        String str3 = sj5Var.f409907d.f406577d;
        q qVar = (q) ((HashMap) contactSearchResultUI.f162522h).get(str3);
        if (qVar == null) {
            qVar = new q(null);
            ((HashMap) contactSearchResultUI.f162522h).put(str3, qVar);
            i70 i70Var = sj5Var.C;
            if (i70Var != null) {
                vj.o oVar = new vj.o();
                oVar.field_username = str3;
                oVar.field_brandFlag = i70Var.f401386d;
                oVar.field_brandIconURL = i70Var.f401389g;
                oVar.field_brandInfo = i70Var.f401388f;
                oVar.field_extInfo = i70Var.f401387e;
                j jVarJ = oVar.K0(false) != null ? oVar.K0(false).j() : null;
                if (jVarJ != null) {
                    vj.n nVarK0 = oVar.K0(false);
                    JSONObject jSONObject = nVarK0.f383188a;
                    if (jSONObject != null) {
                        nVarK0.f383210w = x8.O(jSONObject.optString("IsTrademarkProtection"), 0) == 1;
                    }
                    qVar.f419561a = nVarK0.f383210w && !x8.K0(jVarJ.f383110b);
                    qVar.f419562b = sj5Var.f409917q != 0;
                }
            }
        }
        View view4 = rVar.f419567e;
        int i17 = qVar.f419562b ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "dealVerifyInfo", "(Lcom/tencent/mm/protocal/protobuf/SearchContactItem;Lcom/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "dealVerifyInfo", "(Lcom/tencent/mm/protocal/protobuf/SearchContactItem;Lcom/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = rVar.f419568f;
        int i18 = qVar.f419561a ? 0 : 8;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i18));
        Collections.reverse(arrayList4);
        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "dealVerifyInfo", "(Lcom/tencent/mm/protocal/protobuf/SearchContactItem;Lcom/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ContactSearchResultAdapter", "dealVerifyInfo", "(Lcom/tencent/mm/protocal/protobuf/SearchContactItem;Lcom/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str4 = sj5Var.f409915o;
        boolean z16 = x8.f182599a;
        if (str4 == null) {
            str4 = "";
        }
        try {
            TextView textView2 = rVar.f419566d;
            x90.x xVar2 = (x90.x) n0.c(x90.x.class);
            float textSize2 = rVar.f419566d.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str4, textSize2));
        } catch (Exception unused2) {
            rVar.f419566d.setText("");
        }
        try {
            TextView textView3 = rVar.f419565c;
            x90.x xVar3 = (x90.x) n0.c(x90.x.class);
            if (!x8.K0(sj5Var.f409908e.f406577d)) {
                str = sj5Var.f409908e.f406577d;
            } else if (x8.K0(sj5Var.f409920t)) {
                str = sj5Var.f409907d.f406577d;
                if (str == null) {
                    str = "";
                }
            } else {
                str = sj5Var.f409920t;
            }
            float textSize3 = rVar.f419565c.getTextSize();
            ((w90.e) xVar3).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize3));
        } catch (Exception unused3) {
            rVar.f419565c.setText("");
        }
        return viewInflate;
    }
}
