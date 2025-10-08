package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.BrandTmplExposeReportStruct;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class am implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public rt f190606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190607e;

    public am(ChattingItemDyeingTemplate chattingItemDyeingTemplate, nj njVar) {
        this.f190607e = chattingItemDyeingTemplate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$BizMoreViewOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof com.tencent.mm.storage.i8)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "BizMoreViewOnClickListener#onClick, tag not msg.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$BizMoreViewOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) view.getTag();
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "BizMoreViewOnClickListener#onClick, msg null.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$BizMoreViewOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "BizMoreViewOnClickListener#onClick, values null.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$BizMoreViewOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = (String) mapC.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_show_type"), 0);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190607e;
        mw0.h hVar = chattingItemDyeingTemplate.G;
        boolean z17 = hVar.f307368b;
        boolean z18 = hVar.f307367a;
        boolean z19 = iO != 0;
        BrandTmplExposeReportStruct brandTmplExposeReportStruct = new BrandTmplExposeReportStruct();
        brandTmplExposeReportStruct.f52740d = 1L;
        brandTmplExposeReportStruct.f52741e = System.currentTimeMillis();
        brandTmplExposeReportStruct.f52742f = brandTmplExposeReportStruct.b(gl.d4.COL_USERNAME, str2, true);
        brandTmplExposeReportStruct.f52743g = brandTmplExposeReportStruct.b("templateId", chattingItemDyeingTemplate.H, true);
        brandTmplExposeReportStruct.f52744h = brandTmplExposeReportStruct.b("templateTitle", chattingItemDyeingTemplate.N, true);
        brandTmplExposeReportStruct.f52745i = brandTmplExposeReportStruct.b("templateContent", chattingItemDyeingTemplate.X.f350274f, true);
        brandTmplExposeReportStruct.f52747k = brandTmplExposeReportStruct.b("objectType", pi.b(str2), true);
        brandTmplExposeReportStruct.k();
        ChattingItemDyeingTemplate.n0(chattingItemDyeingTemplate, 4, mapC, str2);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view.getContext(), 1, false);
        i1Var.f198461i = new yl(this, str2, mapC, z19, z18, z17, view);
        i1Var.f198469q = new zl(this, view, i8Var, mapC, str2, z19, z17);
        if (((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.h.class))).j0()) {
            i1Var.r(chattingItemDyeingTemplate.s0(str2), false);
        }
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$BizMoreViewOnClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
