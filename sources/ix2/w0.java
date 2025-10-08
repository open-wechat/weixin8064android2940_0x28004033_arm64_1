package ix2;

import android.content.Intent;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class w0 implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f274971a;

    public w0(x0 x0Var) {
        this.f274971a = x0Var;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 3001) {
            m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "dealWithRequestCode() REQUEST_CODE_VIEW_GROUP_SOLITATIRE resultCode:%s", Integer.valueOf(i17));
            if (-1 == i17) {
                x0 x0Var = this.f274971a;
                e1 e1Var = x0Var.f274973d.f274909g;
                if (e1Var != null) {
                    ChatFooter chatFooter = ((n1) e1Var).f180115a;
                    chatFooter.A();
                    chatFooter.C0();
                    f1 f1Var = x0Var.f274973d;
                    f1Var.f274912j = "";
                    f1Var.f274920r = null;
                    f1Var.f274914l = null;
                    if (intent != null) {
                        e1 e1Var2 = f1Var.f274909g;
                        String stringExtra = intent.getStringExtra("key_group_solitatire_content");
                        ChatFooter chatFooter2 = ((n1) e1Var2).f180115a;
                        if (chatFooter2.Q != null && !x8.K0(stringExtra)) {
                            chatFooter2.Q.h(stringExtra);
                        }
                    }
                    f1Var.f274911i = true;
                }
            }
        }
    }
}
