package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes10.dex */
public final class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f181336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f181337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f181338f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f181339g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181340h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONArray f181341i;

    public n2(List list, boolean z16, List list2, com.tencent.mm.ui.widget.dialog.c4 c4Var, FileSelectorUI fileSelectorUI, JSONArray jSONArray) {
        this.f181336d = list;
        this.f181337e = z16;
        this.f181338f = list2;
        this.f181339g = c4Var;
        this.f181340h = fileSelectorUI;
        this.f181341i = jSONArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.vfs.r7 r7Var = com.tencent.mm.vfs.q7.f199827a;
        com.tencent.mm.vfs.r6 r6VarI0 = vj0.b.i0("share_file_temp");
        List list2 = this.f181336d;
        int size = list2.size();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            list = this.f181338f;
            if (i17 >= size) {
                break;
            }
            if (this.f181337e || !wk5.i0.x((String) list2.get(i17), "content://", false, 2, null)) {
                arrayList.add(list2.get(i17));
            } else {
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(r6VarI0, String.valueOf(i17));
                if (!r6Var.m()) {
                    r6Var.H();
                }
                com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(r6Var, (String) list.get(i17));
                if (com.tencent.mm.vfs.w6.d((String) list2.get(i17), r6Var2.o(), false) < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "copy file fail, " + ((String) list2.get(i17)) + " -> " + r6Var2.o(), null);
                    arrayList.add(list2.get(i17));
                } else {
                    arrayList.add(r6Var2.o());
                }
            }
            i17++;
        }
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.f181339g;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        Intent intent = new Intent();
        intent.putStringArrayListExtra("selected_file_lst", arrayList);
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        intent.putStringArrayListExtra("selected_file_title_lst", (ArrayList) list);
        FileSelectorUI fileSelectorUI = this.f181340h;
        intent.putExtra("GalleryUI_ToUser", fileSelectorUI.f180931f);
        fileSelectorUI.setResult(-1, intent);
        fileSelectorUI.f180942t.f181060a.f57268d = 1L;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("file_selected_info", this.f181341i.toString());
        int i18 = fileSelectorUI.f180945w;
        if (i18 != 1) {
            if (i18 == 2) {
                i16 = 1;
            } else if (i18 == 3) {
                i16 = 2;
            } else if (i18 == 4) {
                i16 = 3;
            }
        }
        lVarArr[1] = new oh5.l("send_file_tab", Integer.valueOf(i16));
        lVarArr[2] = new oh5.l("view_id", "send_file_confirm_button");
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 28579);
        fileSelectorUI.finish();
    }
}
