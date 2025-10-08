package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.ListAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.voicesearch.VoiceSearchResultUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class a1 implements m50.j {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f193649d;

    public a1(ChatroomContactUI chatroomContactUI) {
        this.f193649d = chatroomContactUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        View view = this.f193649d.f193412h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x001c  */
    @Override // com.tencent.mm.ui.tools.j7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P4(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.a1.P4(java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        ChatroomContactUI chatroomContactUI = this.f193649d;
        chatroomContactUI.f193409e.setAdapter((ListAdapter) chatroomContactUI.f193415n);
        chatroomContactUI.f193415n.notifyDataSetChanged();
        chatroomContactUI.f193416o.y(false);
        View view = chatroomContactUI.f193412h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // m50.j
    public void g6() {
        this.f193649d.hideVKB();
    }

    @Override // m50.j
    public void h2(boolean z16, String[] strArr, long j16, int i16) {
        ChatroomContactUI chatroomContactUI = this.f193649d;
        if (z16) {
            Intent intent = new Intent(chatroomContactUI.getContext(), (Class<?>) VoiceSearchResultUI.class);
            intent.putExtra("VoiceSearchResultUI_Resultlist", strArr);
            intent.putExtra("VoiceSearchResultUI_VoiceId", j16);
            intent.putExtra("VoiceSearchResultUI_ShowType", i16);
            AppCompatActivity context = chatroomContactUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onVoiceReturn", "(Z[Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onVoiceReturn", "(Z[Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Intent intent2 = new Intent(chatroomContactUI.getContext(), (Class<?>) VoiceSearchResultUI.class);
        intent2.putExtra("VoiceSearchResultUI_Resultlist", new String[0]);
        intent2.putExtra("VoiceSearchResultUI_Error", chatroomContactUI.getContext().getString(R.string.wu));
        intent2.putExtra("VoiceSearchResultUI_VoiceId", j16);
        intent2.putExtra("VoiceSearchResultUI_ShowType", i16);
        AppCompatActivity context2 = chatroomContactUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onVoiceReturn", "(Z[Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/ui/contact/ChatroomContactUI$4", "onVoiceReturn", "(Z[Ljava/lang/String;JI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }

    @Override // m50.j
    public void y2() {
    }
}
