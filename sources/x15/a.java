package x15;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends k43.k implements v43.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public void K3(l43.k mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        String strF = mediaInfo.f();
        m2.j("MediaGallery.BaseImageEditComponent", "edit image path:" + strF + " mediaId:" + mediaInfo.getId(), null);
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strF, "");
        recordConfigProviderB.F = 0;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProviderB.f146463o = uICustomParam;
        gi3.i.f247264a.f(getActivity(), 4369, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
    }
}
