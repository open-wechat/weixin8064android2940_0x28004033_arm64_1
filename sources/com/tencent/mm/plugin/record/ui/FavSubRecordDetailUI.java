package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import oh3.g3;
import vz1.g4;
import vz1.h3;
import wq4.s95;
import wq4.zk0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/record/ui/FavSubRecordDetailUI;", "Lcom/tencent/mm/plugin/record/ui/RecordMsgBaseUI;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class FavSubRecordDetailUI extends RecordMsgBaseUI {

    /* renamed from: w */
    public s95 f146044w;

    /* renamed from: x */
    public vz1.d2 f146045x;

    /* renamed from: y */
    public k2 f146046y;

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public g0 P6() {
        return new f(this, new c(this));
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String Q6() {
        LinkedList linkedList;
        zk0 zk0Var;
        s95 s95Var = this.f146044w;
        String str = (s95Var == null || (linkedList = s95Var.f409735f) == null || (zk0Var = (zk0) ph5.n0.i0(linkedList)) == null) ? null : zk0Var.D1;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String R6() {
        LinkedList linkedList;
        zk0 zk0Var;
        s95 s95Var = this.f146044w;
        String str = (s95Var == null || (linkedList = s95Var.f409735f) == null || (zk0Var = (zk0) ph5.n0.X(linkedList)) == null) ? null : zk0Var.D1;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String S6() {
        s95 s95Var = this.f146044w;
        String str = s95Var != null ? s95Var.f409733d : null;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void T6() {
        vz1.d2 d2VarA = oh3.z0.a(getIntent().getLongExtra("key_detail_info_id", -1L));
        this.f146045x = d2VarA;
        if (d2VarA == null) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("record_xml");
        if (stringExtra == null) {
            stringExtra = "";
        }
        s95 s95VarA = com.tencent.mm.pluginsdk.model.v1.a(stringExtra);
        this.f146044w = s95VarA;
        if (s95VarA == null) {
            finish();
            return;
        }
        b bVar = new b();
        bVar.f146127c = this.f146045x;
        bVar.f146120a = s95VarA != null ? s95VarA.f409735f : null;
        bVar.f146121b = new g3();
        List list = bVar.f146120a;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext() && ((zk0) it.next()).O1 == 0) {
            }
        }
        super.T6();
        this.f146048o.h(bVar);
        k2 k2Var = new k2(this, this.f146048o, bVar);
        this.f146046y = k2Var;
        this.f146048o.f146181s = k2Var;
        h3 h3VarMa = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma();
        g0 g0Var = this.f146048o;
        kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.record.ui.FavRecordAdapter");
        h3VarMa.C1(((f) g0Var).f146163x);
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void U6(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void W6() {
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        k2 k2Var = this.f146046y;
        if (k2Var != null) {
            k2Var.c();
        }
        g0 g0Var = this.f146048o;
        if (g0Var != null) {
            g0Var.a();
        }
        super.onDestroy();
    }
}
