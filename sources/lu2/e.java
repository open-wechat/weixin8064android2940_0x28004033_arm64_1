package lu2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.game.chatroom.view.GameChatEmojiView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes9.dex */
public final class e extends x {
    public View Z;

    /* renamed from: l1, reason: collision with root package name */
    public final e f300633l1;

    /* renamed from: p0, reason: collision with root package name */
    public GameChatEmojiView f300634p0;

    /* renamed from: x0, reason: collision with root package name */
    public String f300635x0;

    /* renamed from: y0, reason: collision with root package name */
    public IEmojiInfo f300636y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f300633l1 = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    @Override // lu2.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack r7) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.e.j(com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack):void");
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        if (this.Z == null) {
            View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.beo, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            this.Z = viewInflate;
            this.f300634p0 = (GameChatEmojiView) viewInflate.findViewById(R.id.f41590gj2);
        }
        View view = this.Z;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("bodyView");
        throw null;
    }

    @Override // lu2.x
    public void v(View view) {
        IEmojiInfo iEmojiInfo;
        String str = this.f300635x0;
        boolean z16 = false;
        if ((str == null || str.length() == 0) || (iEmojiInfo = this.f300636y0) == null) {
            return;
        }
        if (iEmojiInfo != null && ((EmojiInfo) iEmojiInfo).k()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        Context context = this.f300710g;
        if (zIsTeenMode) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            return;
        }
        String str2 = this.f300635x0;
        if (str2 == null) {
            str2 = "";
        }
        vj.u uVar = new vj.u(str2, this.f300636y0);
        uVar.f383171b = true;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            m2.e("GameChatRoom.GameChatItemEmojiVH", "unable to get emoticon liteapp feature service", null);
        } else {
            ((t3) p6Var).aa(context, uVar);
        }
    }
}
