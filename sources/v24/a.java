package v24;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.t6;
import com.tencent.mm.ui.contact.f1;
import java.util.ArrayList;
import nt0.n8;
import vr.v1;
import yv0.w;

/* loaded from: classes7.dex */
public class a implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final Context f377920d;

    /* renamed from: e */
    public final n f377921e;

    /* renamed from: f */
    public final boolean f377922f;

    public a(Context context, n nVar, boolean z16) {
        this.f377922f = false;
        this.f377920d = context;
        this.f377921e = nVar;
        this.f377922f = z16;
    }

    public static void a(Context context, q6 q6Var, String str, boolean z16) {
        boolean z17;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.FConversationOnItemClickListener", "dealOnClick fail, talker is null", null);
            return;
        }
        w.aa().g1(str);
        t6 t6VarS0 = w.da().S0(str);
        if (t6VarS0 != null && t6VarS0.field_isSend == 1 && t6VarS0.field_type == 1) {
            z17 = true;
        } else {
            t6VarS0 = w.da().d1(str);
            z17 = false;
        }
        if (t6VarS0 == null) {
            m2.e("MicroMsg.FConversationOnItemClickListener", "onItemClick, lastRecvFmsg is null, talker = ".concat(str), null);
            return;
        }
        m2.j("MicroMsg.FConversationOnItemClickListener", "isforceHideReply = " + z17, null);
        if (t6VarS0.field_type != 0) {
            b(context, q6Var, t6VarS0, z16, z17);
            return;
        }
        b8 b8VarP3 = ((k8) n8.b().v()).P3(t6VarS0.field_msgContent);
        if (b8VarP3.f183259a.length() <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("Contact_ShowFMessageList", true);
        bundle.putInt("Contact_Source_FMessage", b8VarP3.f183265g);
        d3 d3VarN = ((o3) n8.b().r()).n(b8VarP3.f183259a, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.a(context, d3VarN, b8VarP3, true, true, bundle, "");
            return;
        }
        if (b8VarP3.f183268j > 0) {
            if (x8.K0(b8VarP3.f183270l) && x8.K0(b8VarP3.f183269k) && !x8.K0(b8VarP3.f183260b)) {
                bundle.putString("Contact_QQNick", b8VarP3.f183260b);
            }
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.b(context, b8VarP3, true, true, bundle);
            return;
        }
        if (x8.K0(b8VarP3.f183266h) && x8.K0(b8VarP3.f183267i)) {
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.b(context, b8VarP3, true, true, bundle);
            return;
        }
        rz0.a aVarH = nz0.k.aa().h(b8VarP3.f183266h);
        if ((aVarH != null && aVarH.e() != null && aVarH.e().length() > 0) || ((aVarH = nz0.k.aa().h(b8VarP3.f183267i)) != null && aVarH.e() != null && aVarH.e().length() > 0)) {
            if (aVarH.i() == null || aVarH.i().length() <= 0) {
                aVarH.f350853h = b8VarP3.f183259a;
                aVarH.O = 128;
                if (nz0.k.aa().i(aVarH.e(), aVarH) == -1) {
                    m2.e("MicroMsg.FConversationOnItemClickListener", "update mobile contact username failed", null);
                    return;
                }
            }
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.b(context, b8VarP3, true, true, bundle);
            return;
        }
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.b(context, b8VarP3, true, true, bundle);
        } else {
            ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
            f1.a(context, d3VarN, b8VarP3, true, true, bundle, "");
        }
        m2.e("MicroMsg.FConversationOnItemClickListener", "error : this is not the mobile contact, MD5 = " + b8VarP3.f183266h + " fullMD5:" + b8VarP3.f183267i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r19, com.tencent.mm.storage.q6 r20, com.tencent.mm.storage.t6 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v24.a.b(android.content.Context, com.tencent.mm.storage.q6, com.tencent.mm.storage.t6, boolean, boolean):void");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FConversationOnItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (this.f377922f) {
            i16 -= 2;
        }
        q6 q6Var = (q6) this.f377921e.getItem(i16);
        if (q6Var != null) {
            a(this.f377920d, q6Var, q6Var.field_talker, false);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FConversationOnItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            m2.e("MicroMsg.FConversationOnItemClickListener", "onItemClick, item is null, pos = " + i16, null);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FConversationOnItemClickListener", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
