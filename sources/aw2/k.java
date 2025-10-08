package aw2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import i40.f0;

/* loaded from: classes9.dex */
public class k implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f10112a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10113b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f10114c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f10115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10116e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10117f;

    public k(Bundle bundle, Context context, f0 f0Var, JumpInfo jumpInfo, int i16, String str) {
        this.f10112a = bundle;
        this.f10113b = context;
        this.f10114c = f0Var;
        this.f10115d = jumpInfo;
        this.f10116e = i16;
        this.f10117f = str;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.GameCenterUtil", "gamelog.util, jumpToPage, openLiteApp failed ", null);
        f0 f0Var = this.f10114c;
        if (f0Var != null) {
            f0Var.fail();
        }
        f.x(this.f10113b, this.f10115d, this.f10116e, this.f10117f);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.GameCenterUtil", "gamelog.util, jumpToPage, openLiteApp success ", null);
        Bundle bundle = this.f10112a;
        String string = bundle.getString("pageOrientation");
        if (bundle.getBoolean("isHalfScreen") && "portrait".equals(string)) {
            Context context = this.f10113b;
            if (context instanceof MMActivity) {
                m2.j("MicroMsg.GameCenterUtil", "gamelog.util, halfScreen forcePortrait", null);
                ((MMActivity) context).setRequestedOrientation(1);
            }
        }
        f0 f0Var = this.f10114c;
        if (f0Var != null) {
            f0Var.success();
        }
    }
}
