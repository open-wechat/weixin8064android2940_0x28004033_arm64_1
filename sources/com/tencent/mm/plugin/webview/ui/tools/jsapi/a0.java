package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f174846d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f174847e;

    static {
        a0 a0Var = new a0();
        f174846d = a0Var;
        f174847e = je.a.a(a0Var);
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Intent intent = new Intent();
        intent.putExtra("0", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "appid"));
        intent.putExtra("default_fileid", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "defaultAvatarFileId"));
        Object obj = msg.f247333a.get("editAvatarInfo");
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject != null) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, env.f247396a.getResources().getString(R.string.d4w));
            intent.putExtra("extra_is_edit_page", true);
            intent.putExtra("extra_edit_avatar_id", jSONObject.optString(gl.d4.COL_ID));
            intent.putExtra("extra_edit_frefill_avatar_name", jSONObject.optString("nickname"));
            intent.putExtra("extra_edit_frefill_avatar_icon", jSONObject.optString("avatarUrl"));
        }
        Context context = env.f247396a;
        if (context instanceof MMActivity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            oq4.l.w((MMActivity) context, ".plugin.webview.ui.tools.CreateAvatarUI", intent, f174847e, new z(env, msg));
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 490;
    }

    @Override // gj4.q2
    public String c() {
        return "createAvatar";
    }
}
