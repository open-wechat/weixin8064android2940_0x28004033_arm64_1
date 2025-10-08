package ht;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import yt.i2;

@cv4.b
/* loaded from: classes9.dex */
public final class f extends bv4.w implements i2 {

    /* renamed from: d, reason: collision with root package name */
    public BizAudioFlutterActivity f264722d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f264723e;

    /* renamed from: f, reason: collision with root package name */
    public final List f264724f = Collections.synchronizedList(new ArrayList());

    public f() {
        Context context = a3.f181960a;
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new e(this));
        }
    }

    public final void aa(BizAudioFlutterActivity bizAudioFlutterActivity) {
        this.f264722d = bizAudioFlutterActivity;
        this.f264723e = bizAudioFlutterActivity != null ? Integer.valueOf(bizAudioFlutterActivity.getTaskId()) : null;
        m2.j("MicroMsg.BizAudioFlutterActivityManagerService", "updateCurrentBizAudioActivityInstance instance: " + bizAudioFlutterActivity + ", taskId: " + this.f264723e, null);
    }
}
