package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.BrandTmplExposeReportStruct;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class tl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rt f192723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192724e;

    public tl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, rt rtVar) {
        this.f192724e = chattingItemDyeingTemplate;
        this.f192723d = rtVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        final com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) view.getTag(R.id.k8v);
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "on more view click, but msg is null.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192724e;
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, i8Var, mapC, 4);
        }
        String str = (String) mapC.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        final String str2 = str;
        boolean zFa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str2);
        BrandTmplExposeReportStruct brandTmplExposeReportStruct = new BrandTmplExposeReportStruct();
        brandTmplExposeReportStruct.f52740d = 1L;
        brandTmplExposeReportStruct.f52741e = System.currentTimeMillis();
        brandTmplExposeReportStruct.f52742f = brandTmplExposeReportStruct.b(gl.d4.COL_USERNAME, str2, true);
        brandTmplExposeReportStruct.f52743g = brandTmplExposeReportStruct.b("templateId", chattingItemDyeingTemplate.H, true);
        brandTmplExposeReportStruct.f52744h = brandTmplExposeReportStruct.b("templateTitle", chattingItemDyeingTemplate.N, true);
        brandTmplExposeReportStruct.f52745i = brandTmplExposeReportStruct.b("templateContent", chattingItemDyeingTemplate.X.f350274f, true);
        brandTmplExposeReportStruct.f52747k = brandTmplExposeReportStruct.b("objectType", pi.b(str2), true);
        brandTmplExposeReportStruct.k();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view.getContext(), 1, false);
        chattingItemDyeingTemplate.Y = i1Var;
        i1Var.f198455e = new com.tencent.mm.ui.widget.dialog.z0() { // from class: com.tencent.mm.ui.chatting.viewitems.tl$$a
            @Override // com.tencent.mm.ui.widget.dialog.z0
            public final void onShow() {
                tl tlVar = this.f192725a;
                tlVar.getClass();
                tlVar.f192724e.g1(17, i8Var.V0(), str2);
            }
        };
        i1Var.f198461i = new ul(this, i8Var, mapC);
        i1Var.f198469q = new vl(this, i8Var, view, mapC, str2, zFa);
        i1Var.A = new wl(this, str2, i8Var, mapC);
        i1Var.u();
        chattingItemDyeingTemplate.g1(4, i8Var.V0(), str2);
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 5, i8Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
