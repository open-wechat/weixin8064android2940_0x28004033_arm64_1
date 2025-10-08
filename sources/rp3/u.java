package rp3;

import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar) {
        super(1);
        this.f347713d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(it, "");
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool);
        map2.put("plugin_poi", bool);
        map2.put("plugin_tip", bool);
        map2.put("plugin_menu", bool);
        recordConfigProviderB.f146463o = uICustomParam;
        gi3.i.f247264a.f(this.f347713d.f347718a, 0, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
        return f0.f319900a;
    }
}
