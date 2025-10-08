package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class xk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f193050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f193051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f193052f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f193053g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f193054h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f193055i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Map f193056m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193057n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f193058o;

    public xk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, String str2, int i16, int i17, String str3, String str4, Map map, com.tencent.mm.storage.i8 i8Var) {
        this.f193058o = chattingItemDyeingTemplate;
        this.f193050d = str;
        this.f193051e = str2;
        this.f193052f = i16;
        this.f193053g = i17;
        this.f193054h = str3;
        this.f193055i = str4;
        this.f193056m = map;
        this.f193057n = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$47", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on app brand(%s) button1 click", this.f193050d);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(gtVar.f180291a.P0());
        sb6.append(":");
        sb6.append(gtVar.f191144b);
        sb6.append(":");
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f193058o;
        sb6.append(chattingItemDyeingTemplate.f190419s.v());
        sb6.append(":");
        String str = this.f193051e;
        sb6.append(str);
        appBrandStatObject.f82714g = sb6.toString();
        if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(gtVar.f191144b)) {
            appBrandStatObject.f82713f = ChattingItemDyeingTemplate.Z(str);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(chattingItemDyeingTemplate.f190419s.g(), this.f193050d, null, this.f193052f, this.f193053g, this.f193054h, appBrandStatObject);
        } else {
            appBrandStatObject.f82713f = 1043;
            this.f193058o.X0(gtVar.f191144b, this.f193050d, this.f193052f, this.f193053g, this.f193054h, appBrandStatObject);
        }
        chattingItemDyeingTemplate.p0(9, chattingItemDyeingTemplate.I, chattingItemDyeingTemplate.H);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str2 = chattingItemDyeingTemplate.H;
        String str3 = this.f193055i;
        Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
        String str4 = chattingItemDyeingTemplate.N;
        Map map = this.f193056m;
        Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(map));
        Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
        rw0.c cVar = chattingItemDyeingTemplate.X;
        g0Var.c(11608, str2, str3, 1, numValueOf, str4, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 7, gtVar.f180291a);
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, this.f193057n, map, 3);
        }
        chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$47", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
