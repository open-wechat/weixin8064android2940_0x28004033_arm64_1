package x50;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.pluginsdk.model.app.t4;
import da3.h2;
import gl.b8;
import wq4.i72;
import y50.q0;

@cv4.b
/* loaded from: classes9.dex */
public final class m0 extends bv4.w implements q0 {
    public void aa(Context context, String str, String str2, String str3, String str4, iv0.r wrapper, i72 i72Var, t4 t4Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wrapper, "wrapper");
        h2.f209469a.b(context, str, str2, str3, str4, wrapper, i72Var, t4Var);
    }

    public b8 da(Activity activity) {
        String stringExtra;
        kotlin.jvm.internal.o.g(activity, "activity");
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ != null) {
            return aVarZ;
        }
        if (activity.getIntent().hasExtra("db_music_id")) {
            stringExtra = activity.getIntent().getStringExtra("db_music_id");
            kotlin.jvm.internal.o.d(stringExtra);
        } else {
            stringExtra = "";
        }
        return !TextUtils.isEmpty(stringExtra) ? ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).A(stringExtra) : aVarZ;
    }
}
