package x52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderTestNumFormat;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x f420808d = new x();

    public x() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        int i16 = FinderTestNumFormat.D;
        intent.putExtra("SCENE_TEST_PAGE", 1);
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, FinderTestNumFormat.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/api/config/FinderLiveBaseConfig$FINDER_LIVE_NUMBER_RULE_TEST_PAGE$2$1", "invoke", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/api/config/FinderLiveBaseConfig$FINDER_LIVE_NUMBER_RULE_TEST_PAGE$2$1", "invoke", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
