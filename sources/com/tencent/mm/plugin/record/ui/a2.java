package com.tencent.mm.plugin.record.ui;

import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class a2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f146124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f146125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146126f;

    public a2(RecordMsgImageUI recordMsgImageUI, List list, List list2) {
        this.f146126f = recordMsgImageUI;
        this.f146124d = list;
        this.f146125e = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        this.f146126f.f146100s.o(null);
        g4Var.clear();
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f146124d;
            if (i16 >= list.size()) {
                return;
            }
            g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f146125e.get(i16));
            i16++;
        }
    }
}
