package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class SeeMemberRecordUI extends SelectMemberUI {
    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI
    public void R6(View view, int i16, long j16) {
        ListAdapter adapter = this.f61031e.getAdapter();
        ab abVar = this.f61037n;
        if (adapter != abVar) {
            ListAdapter adapter2 = this.f61031e.getAdapter();
            com.tencent.mm.ui.contact.d5 d5Var = this.f61036m;
            if (adapter2 == d5Var) {
                U6(d5Var.getItem(i16).f193927r);
                return;
            }
            return;
        }
        ra item = abVar.getItem(i16);
        if (item == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SeeMemberRecordUI", "item is null!", null);
            return;
        }
        com.tencent.mm.storage.d3 d3Var = item.f61503a;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SeeMemberRecordUI", "contact is null!", null);
        } else {
            U6(d3Var.h1());
        }
    }

    public final void U6(String str) {
        hideVKB();
        Intent intent = new Intent(this, (Class<?>) SelectedMemberChattingRecordUI.class);
        intent.putExtra("RoomInfo_Id", this.f61039p);
        intent.putExtra("room_member", str);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, getString(R.string.iem));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SeeMemberRecordUI", "doSeeMemberRecord", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/chatroom/ui/SeeMemberRecordUI", "doSeeMemberRecord", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.chatroom.ui.SelectMemberUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
    }
}
