package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class gl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f191111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f191113f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f191114g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f191115h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f191116i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f191117m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f191118n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191119o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f191120p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f191121q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f191122r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f191123s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f191124t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191125u;

    public gl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, String str2, Map map, String str3, int i16, int i17, String str4, int i18, com.tencent.mm.storage.i8 i8Var, int i19, String str5, int i26, String str6, String str7) {
        this.f191125u = chattingItemDyeingTemplate;
        this.f191111d = str;
        this.f191112e = str2;
        this.f191113f = map;
        this.f191114g = str3;
        this.f191115h = i16;
        this.f191116i = i17;
        this.f191117m = str4;
        this.f191118n = i18;
        this.f191119o = i8Var;
        this.f191120p = i19;
        this.f191121q = str5;
        this.f191122r = i26;
        this.f191123s = str6;
        this.f191124t = str7;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        String str = this.f191111d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on app brand(%s) button1 click", str);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(gtVar.f180291a.P0());
        sb6.append(":");
        sb6.append(gtVar.f191144b);
        sb6.append(":");
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191125u;
        sb6.append(chattingItemDyeingTemplate.f190419s.v());
        sb6.append(":");
        String str2 = this.f191112e;
        sb6.append(str2);
        appBrandStatObject.f82714g = sb6.toString();
        String str3 = this.f191114g + ".ecs_jump_info";
        Map map = this.f191113f;
        String str4 = (String) map.get(str3);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str4 == null) {
            str4 = "";
        }
        if (TextUtils.isEmpty(str4)) {
            if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(gtVar.f191144b)) {
                appBrandStatObject.f82713f = ChattingItemDyeingTemplate.Z(str2);
                ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(chattingItemDyeingTemplate.f190419s.g(), this.f191111d, null, this.f191115h, this.f191116i, this.f191117m, appBrandStatObject);
            } else {
                appBrandStatObject.f82713f = 1043;
                this.f191125u.X0(gtVar.f191144b, this.f191111d, this.f191115h, this.f191116i, this.f191117m, appBrandStatObject);
            }
        } else {
            ChattingItemDyeingTemplate.l0(chattingItemDyeingTemplate, str4);
        }
        if (this.f191118n == 1) {
            ct.f190774a.a(this.f191119o, Integer.valueOf(this.f191120p));
        }
        chattingItemDyeingTemplate.p0(9, chattingItemDyeingTemplate.I, chattingItemDyeingTemplate.H);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str5 = chattingItemDyeingTemplate.H;
        String str6 = this.f191121q;
        Integer numValueOf = Integer.valueOf(this.f191122r);
        Integer numValueOf2 = Integer.valueOf(chattingItemDyeingTemplate.P);
        String str7 = chattingItemDyeingTemplate.N;
        Integer numValueOf3 = Integer.valueOf(ChattingItemDyeingTemplate.O0(map));
        Integer numValueOf4 = Integer.valueOf(chattingItemDyeingTemplate.M0());
        rw0.c cVar = chattingItemDyeingTemplate.X;
        g0Var.c(11608, str5, str6, numValueOf, numValueOf2, str7, numValueOf3, numValueOf4, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
        this.f191125u.d1(5, this.f191113f, this.f191123s, "", this.f191124t);
        chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), str);
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, map);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$53", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
