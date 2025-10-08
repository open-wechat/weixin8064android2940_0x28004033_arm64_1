package q52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import pp2.m4;
import tw4.u7;

/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f333191a = new b0();

    /* renamed from: b, reason: collision with root package name */
    public static FinderVideoViewForTopic f333192b;

    /* renamed from: c, reason: collision with root package name */
    public static r3 f333193c;

    /* renamed from: d, reason: collision with root package name */
    public static m4 f333194d;

    /* renamed from: e, reason: collision with root package name */
    public static m4 f333195e;

    public final boolean a(String str) {
        return up4.a.b(str) && up4.a.f(str) > 0;
    }

    public final void b(Context context, boolean z16) {
        m2.j("FinderOpenRedPacketEditPageHelper", "[onFailed]", null);
        FinderVideoViewForTopic finderVideoViewForTopic = f333192b;
        if (finderVideoViewForTopic != null) {
            finderVideoViewForTopic.stop();
        }
        f333192b = null;
        r3 r3Var = f333193c;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        f333193c = null;
        if (z16) {
            u7.makeText(context, R.string.eqz, 0).show();
        }
    }

    public final void c(Context context, FinderObject finderObject, String str, int i16, int i17) {
        FinderVideoViewForTopic finderVideoViewForTopic = f333192b;
        if (finderVideoViewForTopic != null) {
            finderVideoViewForTopic.stop();
        }
        f333192b = null;
        r3 r3Var = f333193c;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        f333193c = null;
        long jB = cl2.z.b(finderObject);
        Intent intent = new Intent();
        intent.putExtra("key_feed_video_path", str);
        intent.putExtra("key_feed_video_duration_ms", jB);
        intent.putExtra("key_duration_min_limit", i16);
        intent.putExtra("key_duration_max_limit", i17);
        intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/helper/FinderOpenRedPacketEditPageHelper", "gotoEditPage", "(Landroid/content/Context;Ljava/lang/String;JII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/helper/FinderOpenRedPacketEditPageHelper", "gotoEditPage", "(Landroid/content/Context;Ljava/lang/String;JII)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
