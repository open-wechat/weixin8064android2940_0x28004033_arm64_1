package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class yk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f193137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f193138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f193139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193140g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f193141h;

    public yk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, String str2, Map map, com.tencent.mm.storage.i8 i8Var) {
        this.f193141h = chattingItemDyeingTemplate;
        this.f193137d = str;
        this.f193138e = str2;
        this.f193139f = map;
        this.f193140g = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f193137d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            gt gtVar = (gt) view.getTag();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("geta8key_username", this.f193138e);
            intent.putExtra("key_enable_teen_mode_check", true);
            intent.putExtra("key_enable_fts_quick", true);
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f193141h;
            a0.f(intent, chattingItemDyeingTemplate.f190419s.v());
            oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str2 = chattingItemDyeingTemplate.H;
            String str3 = this.f193138e;
            Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
            String str4 = chattingItemDyeingTemplate.N;
            Map map = this.f193139f;
            Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(map));
            Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
            rw0.c cVar = chattingItemDyeingTemplate.X;
            g0Var.c(11608, str2, str3, 1, numValueOf, str4, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
            ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 7, gtVar.f180291a);
            if (chattingItemDyeingTemplate.f190425x0) {
                ix4.l0.b(chattingItemDyeingTemplate.f190419s, this.f193140g, map, 3);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
