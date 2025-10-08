package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175103f;

    public k1(y0 y0Var, String str, String str2) {
        this.f175103f = y0Var;
        this.f175101d = str;
        this.f175102e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.putExtra("scene_from", 4);
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("Retr_Msg_Type", 5);
        intent.putExtra("Retr_Msg_thumb_path", this.f175101d);
        intent.putExtra("emoji_activity_id", this.f175102e);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34630bc);
        y0 y0Var = this.f175103f;
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            oq4.l.w((MMActivity) context, ".ui.transmit.SelectConversationUI", intent, 52, y0Var);
        }
    }
}
