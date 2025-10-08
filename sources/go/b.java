package go;

import com.tencent.mm.component.api.jumper.UICustomParam;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final UICustomParam f254736a;

    public b() {
        UICustomParam uICustomParam = new UICustomParam((a) null);
        this.f254736a = uICustomParam;
        ((HashMap) uICustomParam.f61692h).put("plugin_filter", Boolean.TRUE);
    }

    public b a(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_emoji", Boolean.valueOf(z16));
        return this;
    }

    public b b(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_filter", Boolean.valueOf(z16));
        return this;
    }

    public b c(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_menu", Boolean.valueOf(z16));
        return this;
    }

    public b d(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_music", Boolean.valueOf(z16));
        return this;
    }

    public b e(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_poi", Boolean.valueOf(z16));
        return this;
    }

    public b f(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_text", Boolean.valueOf(z16));
        return this;
    }

    public b g(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_tip", Boolean.valueOf(z16));
        return this;
    }

    public b h(boolean z16) {
        ((HashMap) this.f254736a.f61692h).put("plugin_video_crop", Boolean.valueOf(z16));
        return this;
    }

    public b i(int i16, int i17, String str, int i18) {
        UICustomParam uICustomParam = this.f254736a;
        uICustomParam.f61693i = i16;
        uICustomParam.f61694m = i17;
        uICustomParam.f61696o = str;
        uICustomParam.f61695n = i18;
        return this;
    }
}
