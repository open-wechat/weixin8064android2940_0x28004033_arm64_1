package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class jl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f191583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f191585f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f191586g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f191587h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f191588i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f191589m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191590n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f191591o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191592p;

    public jl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, String str2, int i16, Map map, String str3, String str4, int i17, com.tencent.mm.storage.i8 i8Var, int i18) {
        this.f191592p = chattingItemDyeingTemplate;
        this.f191583d = str;
        this.f191584e = str2;
        this.f191585f = i16;
        this.f191586g = map;
        this.f191587h = str3;
        this.f191588i = str4;
        this.f191589m = i17;
        this.f191590n = i8Var;
        this.f191591o = i18;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$56", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f191583d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("key_enable_teen_mode_check", true);
            intent.putExtra("key_enable_fts_quick", true);
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191592p;
            a0.f(intent, chattingItemDyeingTemplate.f190419s.v());
            oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str2 = chattingItemDyeingTemplate.H;
            String str3 = this.f191584e;
            Integer numValueOf = Integer.valueOf(this.f191585f);
            Integer numValueOf2 = Integer.valueOf(chattingItemDyeingTemplate.P);
            String str4 = chattingItemDyeingTemplate.N;
            Map map = this.f191586g;
            Integer numValueOf3 = Integer.valueOf(ChattingItemDyeingTemplate.O0(map));
            Integer numValueOf4 = Integer.valueOf(chattingItemDyeingTemplate.M0());
            rw0.c cVar = chattingItemDyeingTemplate.X;
            g0Var.c(11608, str2, str3, numValueOf, numValueOf2, str4, numValueOf3, numValueOf4, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
            this.f191592p.d1(5, this.f191586g, this.f191587h, "", this.f191588i);
            if (this.f191589m == 1) {
                ct.f190774a.a(this.f191590n, Integer.valueOf(this.f191591o));
            }
            gt gtVar = (gt) view.getTag();
            ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, map);
            chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), gtVar.f191144b);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$56", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
