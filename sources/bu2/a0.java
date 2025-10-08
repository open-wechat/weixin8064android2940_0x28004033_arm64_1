package bu2;

import android.content.Context;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class a0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f18016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18017b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f18018c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f18020e;

    public a0(i40.f0 f0Var, Context context, JumpInfo jumpInfo, int i16, String str) {
        this.f18016a = f0Var;
        this.f18017b = context;
        this.f18018c = jumpInfo;
        this.f18019d = i16;
        this.f18020e = str;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("GameChatRoom.GameChatUtils", "gamelog.util, jumpToPage, openLiteApp failed ", null);
        i40.f0 f0Var = this.f18016a;
        if (f0Var != null) {
            f0Var.fail();
        }
        y.j(this.f18017b, this.f18018c, this.f18019d, this.f18020e);
    }

    @Override // i40.f0
    public void success() {
        m2.j("GameChatRoom.GameChatUtils", "gamelog.util, jumpToPage, openLiteApp success ", null);
        i40.f0 f0Var = this.f18016a;
        if (f0Var != null) {
            f0Var.success();
        }
    }
}
