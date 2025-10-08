package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.View;
import com.tencent.mm.ui.transmit.SelectNoSupportUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class j7 implements View.OnDragListener {

    /* renamed from: d */
    public final /* synthetic */ k7 f187574d;

    public j7(k7 k7Var) {
        this.f187574d = k7Var;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        String str;
        k7 k7Var = this.f187574d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(dragEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "android/view/View$OnDragListener", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", this, array);
        boolean z16 = false;
        try {
            int action = dragEvent.getAction();
            if (action == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "ACTION_DRAG_STARTED", null);
            } else if (action == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "ACTION_DRAG_LOCATION", null);
            } else if (action == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "ACTION_DROP", null);
                ClipData clipData = dragEvent.getClipData();
                Activity activityG = k7Var.f187649d.f186947d.g();
                int i16 = s3.h.f351581c;
                DragAndDropPermissions dragAndDropPermissionsB = g4.q.b(activityG, dragEvent);
                g4.r rVar = dragAndDropPermissionsB != null ? new g4.r(dragAndDropPermissionsB) : null;
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    if (itemCount > 9) {
                        Intent intent = new Intent();
                        intent.setClass(k7Var.f187649d.f186947d.g(), SelectNoSupportUI.class);
                        intent.putExtra("sharePictureTo", "friend");
                        intent.addFlags(268435456).addFlags(67108864);
                        nx4.c cVar = k7Var.f187649d.f186947d;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent);
                        Collections.reverse(arrayList2);
                        ie0.a.d(cVar, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        cVar.W((Intent) arrayList2.get(0));
                        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "android/view/View$OnDragListener", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z");
                        return true;
                    }
                    for (int i17 = 0; i17 < itemCount; i17++) {
                        ClipData.Item itemAt = clipData.getItemAt(i17);
                        if (itemAt == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.DragDropComponent", "item == null", null);
                        } else if (itemAt.getUri() != null) {
                            com.tencent.mm.pluginsdk.ui.tools.h7 h7Var = new com.tencent.mm.pluginsdk.ui.tools.h7(k7Var.f187649d.f186947d.g(), itemAt.getUri());
                            int i18 = h7Var.f181223b;
                            if (i18 == 0 || (str = h7Var.f181222a) == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.DragDropComponent", "get file path failed", null);
                            } else if (i18 == 3) {
                                ((ug) ((hx4.m1) k7Var.f187649d.f186947d.f315255c.a(hx4.m1.class))).k0(nt0.w1.a(str, k7Var.f187649d.f186947d.v(), true) ? 1 : 0, 0, 0, str);
                            } else if (i18 != 4) {
                                ((f) ((hx4.b) k7Var.f187649d.f186947d.f315255c.a(hx4.b.class))).i0(h7Var);
                            } else {
                                Intent intent2 = new Intent();
                                intent2.setData(itemAt.getUri());
                                ((mk) ((hx4.d2) k7Var.f187649d.f186947d.f315255c.a(hx4.d2.class))).l0(intent2, k7Var.f187649d.f186947d.v());
                            }
                        } else if (itemAt.getText() != null && itemAt.getText().length() > 0) {
                            ((ch) ((hx4.t1) k7Var.f187649d.f186947d.f315255c.a(hx4.t1.class))).k0(itemAt.getText().toString());
                        }
                    }
                }
                if (rVar != null) {
                    g4.q.a(rVar.f235939a);
                }
            } else if (action == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "ACTION_DRAG_ENDED", null);
            } else {
                if (action != 5) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.DragDropComponent", "Unknown action type received by OnDragListener.", null);
                    ie0.a.i(z16, this, "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "android/view/View$OnDragListener", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z");
                    return z16;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.DragDropComponent", "ACTION_DRAG_ENTERED", null);
            }
            z16 = true;
            ie0.a.i(z16, this, "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "android/view/View$OnDragListener", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z");
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.DragDropComponent", th6, "initDragDropEvent", new Object[0]);
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/component/DragDropComponent$1$1", "android/view/View$OnDragListener", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z");
            return false;
        }
    }
}
