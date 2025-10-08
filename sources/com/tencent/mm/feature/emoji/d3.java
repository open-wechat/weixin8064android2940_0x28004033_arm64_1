package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f62400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f62402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f62403g;

    public d3(r3 r3Var, String str, int i16, Context context) {
        this.f62400d = r3Var;
        this.f62401e = str;
        this.f62402f = i16;
        this.f62403g = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = this.f62402f;
        r3 r3Var = this.f62400d;
        String str = this.f62401e;
        if (itemId != 0) {
            if (itemId != 1) {
                return;
            }
            EmojiInfo emojiInfoDa = r3Var.da(str, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 3, emojiInfoDa.getMd5(), 2, emojiInfoDa.field_designerID, emojiInfoDa.field_groupId, "", Integer.valueOf(i17), "", "", emojiInfoDa.field_activityid);
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().r(this.f62403g, emojiInfoDa, 1000043, -1, true, false, null, null, null);
            return;
        }
        EmojiInfo emojiInfoDa2 = r3Var.da(str, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 1, emojiInfoDa2.getMd5(), 2, emojiInfoDa2.field_designerID, emojiInfoDa2.field_groupId, "", Integer.valueOf(i17), "", "", emojiInfoDa2.field_activityid);
        Intent intent = new Intent();
        intent.putExtra("Retr_File_Name", str);
        intent.putExtra("Retr_Msg_Type", 5);
        int i18 = MsgRetransmitUI.B1;
        intent.setClass(this.f62403g, MsgRetransmitUI.class);
        Context context = this.f62403g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/emoji/EmoticonJsApiService$showBottomSheet$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/emoji/EmoticonJsApiService$showBottomSheet$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
