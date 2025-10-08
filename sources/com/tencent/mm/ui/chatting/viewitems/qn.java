package com.tencent.mm.ui.chatting.viewitems;

import android.widget.AbsListView;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes7.dex */
public class qn implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192195e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f192196f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l14.z f192197g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192198h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f192199i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vn f192200m;

    public qn(vn vnVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, boolean z16, l14.z zVar, rn0.q qVar, g0 g0Var) {
        this.f192200m = vnVar;
        this.f192194d = cVar;
        this.f192195e = i8Var;
        this.f192196f = z16;
        this.f192197g = zVar;
        this.f192198h = qVar;
        this.f192199i = g0Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        String str;
        l14.z zVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i17 == 0) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        vn vnVar = this.f192200m;
        vnVar.f192906t.getFirstVisiblePosition();
        vnVar.f192906t.getLastVisiblePosition();
        jz.n nVar = (jz.n) bv4.n0.c(jz.n.class);
        nx4.c cVar = this.f192194d;
        Set setAa = ((iz.f) nVar).aa(cVar.g());
        com.tencent.mm.storage.i8 i8Var = this.f192195e;
        if (!setAa.contains(String.valueOf(i8Var.getMsgId()))) {
            boolean z16 = this.f192196f;
            rn0.q qVar = this.f192198h;
            if (z16 || (zVar = this.f192197g) == null || com.tencent.mm.sdk.platformtools.x8.K0(zVar.f295140b)) {
                str = null;
            } else {
                if (vnVar.Z(qVar.C0, zVar.f295142d)) {
                    ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
                    return;
                }
                str = zVar.f295140b;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemHardDeviceMsg", "onScroll: report iconId:%s, position:%s", str, Integer.valueOf(this.f192199i.getAdapterPosition()));
                ql3.f.INSTANCE.c(13168, 43, 0, Integer.valueOf(Integer.parseInt(qVar.f347468q0)), str);
                ((iz.f) ((jz.n) bv4.n0.c(jz.n.class))).aa(cVar.g()).add(String.valueOf(i8Var.getMsgId()));
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemHardDeviceMsg$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
