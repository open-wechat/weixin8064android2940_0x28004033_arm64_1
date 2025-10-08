package com.tencent.mm.ui;

import android.widget.CheckBox;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class wh implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ CheckBox f197849a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f197850b;

    /* renamed from: c */
    public final /* synthetic */ SingleChatInfoUI f197851c;

    public wh(SingleChatInfoUI singleChatInfoUI, CheckBox checkBox, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f197851c = singleChatInfoUI;
        this.f197849a = checkBox;
        this.f197850b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Throwable {
        CheckBox checkBox = this.f197849a;
        boolean zIsChecked = checkBox.isChecked();
        SingleChatInfoUI singleChatInfoUI = this.f197851c;
        if (zIsChecked) {
            ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).ma(singleChatInfoUI.f185487o);
            singleChatInfoUI.N6("yuanbao_msg_clear_meta_storage_open", null);
        } else {
            boolean z16 = SingleChatInfoUI.f185479y;
            singleChatInfoUI.N6("yuanbao_msg_clear_meta_storage_close", null);
        }
        if (com.tencent.mm.storage.d3.x4(singleChatInfoUI.f185487o)) {
            ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).sa(singleChatInfoUI.f185487o, 158);
        }
        SingleChatInfoUI.M6(singleChatInfoUI);
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String str = singleChatInfoUI.f185487o;
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 16);
        this.f197850b.z();
        HashMap map = new HashMap();
        map.put("if_meta_storage_clean", Integer.valueOf(checkBox.isChecked() ? 1 : 0));
        singleChatInfoUI.N6("yuanbao_msg_clear_suc", map);
    }
}
