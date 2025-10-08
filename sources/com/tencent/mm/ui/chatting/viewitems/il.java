package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class il implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lf0.g f191505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f191506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f191507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f191508g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f191509h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191510i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f191511m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191512n;

    public il(ChattingItemDyeingTemplate chattingItemDyeingTemplate, lf0.g gVar, Map map, String str, String str2, int i16, com.tencent.mm.storage.i8 i8Var, int i17) {
        this.f191512n = chattingItemDyeingTemplate;
        this.f191505d = gVar;
        this.f191506e = map;
        this.f191507f = str;
        this.f191508g = str2;
        this.f191509h = i16;
        this.f191510i = i8Var;
        this.f191511m = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lf0.g gVar = this.f191505d;
        if (gVar != null) {
            String strOptString = gVar.optString("feedID");
            String strOptString2 = gVar.optString("nonceID");
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191512n;
            ((dz0.w6) f5Var).vb(chattingItemDyeingTemplate.f190419s.g(), strOptString, strOptString2, false, 16, qb0.g0.bf(2));
            this.f191512n.d1(5, this.f191506e, this.f191507f, strOptString, this.f191508g);
            if (this.f191509h == 1) {
                ct.f190774a.a(this.f191510i, Integer.valueOf(this.f191511m));
            }
            ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, (gt) view.getTag(), this.f191506e);
            chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$55", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
