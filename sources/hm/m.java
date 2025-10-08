package hm;

import android.content.Intent;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f263277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f263279f;

    public m(MMFragmentActivity mMFragmentActivity, String str, String str2) {
        this.f263277d = mMFragmentActivity;
        this.f263278e = str;
        this.f263279f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = new Intent();
        intent.setClassName(this.f263277d, "com.tencent.mm.chatroom.ui.ChatRoomOpenErrorInfoUI");
        intent.putExtra("key_error_title", this.f263278e);
        intent.putExtra("key_error_content", this.f263279f);
        MMFragmentActivity mMFragmentActivity = this.f263277d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/chatroom/api/ChatRoomOpenService$doCheckAppBindChatRoom$2$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFragmentActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFragmentActivity, "com/tencent/mm/chatroom/api/ChatRoomOpenService$doCheckAppBindChatRoom$2$3", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
