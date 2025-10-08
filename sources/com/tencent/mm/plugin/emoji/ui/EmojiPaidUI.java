package com.tencent.mm.plugin.emoji.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.t4;
import tw4.u7;
import wq4.gg0;

/* loaded from: classes10.dex */
public class EmojiPaidUI extends BaseEmojiStoreUI {
    public static final /* synthetic */ int L = 0;

    /* renamed from: J, reason: collision with root package name */
    public float f92414J;
    public float K;

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void M6(du1.l lVar) {
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void O6(boolean z16, com.tencent.mm.plugin.emoji.model.v vVar, boolean z17, boolean z18) {
        pt1.b bVar;
        if (vVar != null && z16 && (bVar = this.f92278n) != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new pt1.a(bVar, vVar));
        }
        if (this.f92278n != null && vVar != null && vVar.f92223a > 0) {
            View view = this.f92280p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "updateView", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "updateView", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92277m.setVisibility(0);
            return;
        }
        View view2 = this.f92280p;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "updateView", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "updateView", "(Lcom/tencent/mm/plugin/emoji/model/EmotionListReqModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92281q.setText(R.string.bww);
        this.f92277m.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int P6() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int S6(byte[] bArr) {
        return this.f92289y;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int T6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int U6() {
        return 6;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void Z6() {
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public pt1.b c7() {
        return new ot1.g(getContext());
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bwx);
        if (nt0.w1.z()) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new k2(this));
        }
        super.initView();
        View view = this.f92280p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiPaidUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92277m.setVisibility(8);
        this.f92277m.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiPaidUI$$a
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view2, final int i16, long j16) throws Resources.NotFoundException {
                int i17 = EmojiPaidUI.L;
                final EmojiPaidUI emojiPaidUI = this.f92415d;
                if (i16 < 0) {
                    emojiPaidUI.getClass();
                } else if (i16 < emojiPaidUI.f92278n.getCount()) {
                    final gg0 gg0Var = emojiPaidUI.f92278n.getItem(i16).f330603b;
                    view2.getLocationInWindow(new int[2]);
                    new o55.r(emojiPaidUI).h(view2, new View.OnCreateContextMenuListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiPaidUI$$b
                        @Override // android.view.View.OnCreateContextMenuListener
                        public final void onCreateContextMenu(ContextMenu contextMenu, View view3, ContextMenu.ContextMenuInfo contextMenuInfo) {
                            int i18 = EmojiPaidUI.L;
                            EmojiPaidUI emojiPaidUI2 = emojiPaidUI;
                            emojiPaidUI2.getClass();
                            ((tw4.g4) contextMenu).c(0, 1, 0, emojiPaidUI2.getString(R.string.f46338t0), R.raw.icons_outlined_delete);
                        }
                    }, new t4() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiPaidUI$$c
                        @Override // tw4.t4
                        public final void onMMMenuItemSelected(MenuItem menuItem, int i18) {
                            int i19 = EmojiPaidUI.L;
                            final EmojiPaidUI emojiPaidUI2 = emojiPaidUI;
                            emojiPaidUI2.getClass();
                            if (menuItem.getItemId() == 1) {
                                String string = emojiPaidUI2.getString(R.string.bxh);
                                String string2 = emojiPaidUI2.getString(R.string.f46338t0);
                                String string3 = emojiPaidUI2.getString(R.string.f46319sg);
                                final int i26 = i16;
                                final gg0 gg0Var2 = gg0Var;
                                tw4.e1.A(emojiPaidUI2, string, "", string2, string3, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiPaidUI$$d
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i27) {
                                        int i28 = EmojiPaidUI.L;
                                        final EmojiPaidUI emojiPaidUI3 = emojiPaidUI2;
                                        final com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(emojiPaidUI3, emojiPaidUI3.getString(R.string.bvs), true, 0, null);
                                        final gg0 gg0Var3 = gg0Var2;
                                        String productId = gg0Var3.f399871d;
                                        kotlin.jvm.internal.o.g(productId, "productId");
                                        ma5.g gVarJ = new du1.a(productId, 1).j();
                                        gVarJ.m(emojiPaidUI3);
                                        final int i29 = i26;
                                        gVarJ.K(new a65.a() { // from class: com.tencent.mm.plugin.emoji.ui.EmojiPaidUI$$e
                                            @Override // a65.a
                                            public final Object call(Object obj) {
                                                int i36;
                                                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                                                int i37 = EmojiPaidUI.L;
                                                EmojiPaidUI emojiPaidUI4 = emojiPaidUI3;
                                                emojiPaidUI4.getClass();
                                                int i38 = fVar.f66520a;
                                                int i39 = fVar.f66521b;
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiPaidUI", "delete %s, errType:%s, errCode:%s", gg0Var3.f399871d, Integer.valueOf(i38), Integer.valueOf(i39));
                                                r3VarG.dismiss();
                                                if (i38 != 0 || i39 != 0) {
                                                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(emojiPaidUI4);
                                                    r1Var.g(emojiPaidUI4.getString(R.string.bxg));
                                                    r1Var.a(true);
                                                    r1Var.m(R.string.f46478x1);
                                                    r1Var.o();
                                                    return null;
                                                }
                                                com.tencent.mm.plugin.emoji.model.v vVar = emojiPaidUI4.f92290z;
                                                if (vVar != null) {
                                                    List list = vVar.f92224b;
                                                    if (list != null && (i36 = i29) >= 0 && list.size() > i36) {
                                                        vVar.f92224b.remove(i36);
                                                    }
                                                    emojiPaidUI4.O6(true, emojiPaidUI4.f92290z, false, false);
                                                }
                                                u7.h(emojiPaidUI4, emojiPaidUI4.getString(R.string.bxf));
                                                return null;
                                            }
                                        });
                                    }
                                }, null, R.color.f35461ch);
                            }
                        }
                    }, (int) emojiPaidUI.f92414J, (int) emojiPaidUI.K);
                    return true;
                }
                return false;
            }
        });
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        int intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiPaidUI", "onActivityResult . requestCode:" + i16 + "  resultCode:" + i17, null);
        ProgressDialog progressDialog = this.f92287w;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f92287w.dismiss();
        }
        if (intent != null) {
            intExtra = intent.getIntExtra("key_err_code", 0);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiPaidUI", "errCode:" + intExtra, null);
            stringExtra = intent.getStringExtra("key_err_msg");
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiPaidUI", "errMsg:" + stringExtra, null);
        } else {
            stringExtra = "";
            intExtra = 0;
        }
        if (i17 != -1) {
            co.a.makeText(this, R.string.bxp, 0).show();
            return;
        }
        if (intent == null || intExtra != 0) {
            co.a.makeText(this, stringExtra, 0).show();
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_response_product_ids");
        if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
            co.a.makeText(this, stringExtra, 0).show();
            return;
        }
        this.f92286v = null;
        this.f92283s = -1;
        g7(false, false);
        rg0.j1.u().d().w(208900, Boolean.TRUE);
        co.a.makeText(this, R.string.bxq, 0).show();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 4, "", "", "", 10, 10);
        this.f92277m.setOnTouchListener(new j2(this));
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (str == null || !str.equals("event_update_group")) {
            return;
        }
        s sVar = this.f92317f;
        if (sVar != null) {
            sVar.removeMessages(131074);
        }
        s sVar2 = this.f92317f;
        if (sVar2 != null) {
            sVar2.sendEmptyMessageDelayed(131074, 50);
        }
    }
}
