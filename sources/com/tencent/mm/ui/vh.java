package com.tencent.mm.ui;

import android.widget.CheckBox;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class vh implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f197772a;

    /* renamed from: b */
    public final /* synthetic */ CheckBox f197773b;

    /* renamed from: c */
    public final /* synthetic */ SingleChatInfoUI f197774c;

    public vh(SingleChatInfoUI singleChatInfoUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, CheckBox checkBox) {
        this.f197774c = singleChatInfoUI;
        this.f197772a = o3Var;
        this.f197773b = checkBox;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f197772a.z();
        HashMap map = new HashMap();
        map.put("if_meta_storage_clean", Integer.valueOf(this.f197773b.isChecked() ? 1 : 0));
        boolean z16 = SingleChatInfoUI.f185479y;
        this.f197774c.N6("yuanbao_msg_clear_cancel", map);
    }
}
