package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class pn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f192095d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l14.z f192097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f192098g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192099h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ vn f192100i;

    public pn(vn vnVar, rn0.q qVar, l14.z zVar, boolean z16, nx4.c cVar) {
        this.f192100i = vnVar;
        this.f192096e = qVar;
        this.f192097f = zVar;
        this.f192098g = z16;
        this.f192099h = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (System.currentTimeMillis() - this.f192095d <= 2000) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f192095d = System.currentTimeMillis();
        rn0.q qVar = this.f192096e;
        if (qVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemHardDeviceMsg", "onClick: content is null", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        l14.z zVar = this.f192097f;
        if (zVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemHardDeviceMsg", "onClick: finalSportsAppMsgContent == null", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = this.f192098g;
        nx4.c cVar = this.f192099h;
        if (z16) {
            ew1.g.f224358a.b(cVar.g(), zVar.f295150l, zVar.f295151m, zVar.f295152n, zVar.f295153o);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHardDeviceMsg", "onClick: setTextStatusLl", null);
            int i16 = qVar.C0;
            String str = zVar.f295142d;
            vn vnVar = this.f192100i;
            if (vnVar.Z(i16, str)) {
                tw4.u7.i(cVar.g(), cVar.g().getString(R.string.c4z), R.raw.icons_outlined_info);
            } else {
                int i17 = Integer.parseInt(qVar.f347468q0);
                ql3.f.INSTANCE.c(13168, 44, 0, Integer.valueOf(i17), zVar.f295140b);
                String str2 = zVar.f295140b;
                String str3 = zVar.f295141c;
                int i18 = Integer.parseInt(qVar.f347468q0);
                if (!TextUtils.isEmpty(str2)) {
                    ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
                    Activity context = vnVar.f192905s.g();
                    tn tnVar = new tn(vnVar, str2, i18, str3);
                    ((ia0.f1) k0Var).getClass();
                    kotlin.jvm.internal.o.g(context, "context");
                    if (str2 != null) {
                        t54.c cVar2 = new t54.c(str2, 1);
                        com.tencent.mm.ui.widget.dialog.r3 r3VarO = tw4.e1.O(context, context.getString(R.string.f46439vx), 3, context.getString(R.string.f46439vx), false, true, new ia0.e1(cVar2));
                        kotlin.jvm.internal.o.f(r3VarO, "showProgressDlg(...)");
                        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                        kotlin.jvm.internal.o.f(s1VarD, "getNetSceneQueue(...)");
                        z44.a.a(s1VarD, cVar2, null, new ia0.d1(cVar2, tnVar, r3VarO));
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
