package com.tencent.mm.plugin.brandservice.conversation.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.i2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.i1;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.wechat.iam.biz.u;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw.j0;
import oh5.n;
import ph5.o1;
import r53.i3;
import rg0.j1;
import rj1.z0;
import uj1.j;
import uj1.k;
import wm.v;
import xj1.e;
import xj1.g;
import xj1.h;
import yj1.f0;
import yj1.i0;
import zj1.b;
import zj1.l;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/conversation/ui/BizFansConversationListUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class BizFansConversationListUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final int f88526e = 1;

    /* renamed from: f, reason: collision with root package name */
    public BizFansConversationFragment f88527f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dyb;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        ((j0) n0.c(j0.class)).getClass();
        return o1.a(v.class);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f88526e && i17 == -1 && intent != null) {
            if (!intent.getBooleanExtra("key_remind_changed", false)) {
                intent = null;
            }
            if (intent != null) {
                BizFansConversationFragment bizFansConversationFragment = this.f88527f;
                if (bizFansConversationFragment != null) {
                    ((f0) ((n) bizFansConversationFragment.f88525w).getValue()).notifyDataSetChanged();
                } else {
                    o.o("fragment");
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        addIconOptionMenu(0, R.string.w_, R.raw.icons_outlined_more, new i0(this));
        k kVar = k.f373408a;
        u.f203017b.d(j.f373407a);
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        LinkedList linkedList = new LinkedList();
        linkedList.add("bizfansnofiticationholder@bizfansmsg");
        q3VarGa.m(linkedList);
        h hVarFa = z0.fa();
        e eVarO0 = hVarFa.O0("bizfansnofiticationholder@bizfansmsg");
        if (eVarO0.systemRowid < 0) {
            g gVar = h.f424071e;
            e eVar = new e(h.f424073g);
            String strC = u.f203017b.c();
            o.f(strC, "getPersonalCenterBizSync(...)");
            eVar.field_selfBiz = l.a(strC);
            eVar.field_sessionId = "bizfansnofiticationholder@bizfansmsg";
            eVar.field_talker = "bizfansnofiticationholder@bizfansmsg";
            eVar.field_type = 1;
            eVar.field_placedFlag = 100L;
            hVarFa.insert(eVar);
        }
        com.tencent.wechat.iam.biz.o oVar = com.tencent.wechat.iam.biz.o.f203015b;
        String strC2 = u.f203017b.c();
        o.f(strC2, "getPersonalCenterBizSync(...)");
        oVar.e(strC2, new b(eVarO0, hVarFa));
        BizFansConversationFragment bizFansConversationFragment = new BizFansConversationFragment();
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        o.f(i2VarBeginTransaction, "beginTransaction(...)");
        i2VarBeginTransaction.k(R.id.gd9, bizFansConversationFragment, null);
        i2VarBeginTransaction.f();
        this.f88527f = bizFansConversationFragment;
        com.tencent.wechat.iam.biz.o oVar2 = com.tencent.wechat.iam.biz.o.f203015b;
        String strC3 = u.f203017b.c();
        o.f(strC3, "getPersonalCenterBizSync(...)");
        oVar2.f(strC3, 1, i1.f183472b, "", zj1.h.f445215a);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setMMTitle(R.string.f46723n44);
    }
}
