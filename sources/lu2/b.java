package lu2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgApp;

/* loaded from: classes9.dex */
public class b implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomMsgApp f300610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f300611b;

    public b(c cVar, ChatroomMsgApp chatroomMsgApp) {
        this.f300611b = cVar;
        this.f300610a = chatroomMsgApp;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        this.f300611b.Z.post(new a(this, bitmap));
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}
