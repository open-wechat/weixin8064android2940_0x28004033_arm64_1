package b24;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import dl.hw;
import java.util.Map;
import kotlin.jvm.internal.q;
import oh5.f0;
import v14.w;

/* loaded from: classes4.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsPermissionNotifyEvent f11338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SnsPermissionNotifyEvent snsPermissionNotifyEvent) {
        super(0);
        this.f11338d = snsPermissionNotifyEvent;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SnsPermissionNotifyEvent snsPermissionNotifyEvent = this.f11338d;
        if ((snsPermissionNotifyEvent != null ? snsPermissionNotifyEvent.f52167g : null) != null) {
            hw hwVar = snsPermissionNotifyEvent.f52167g;
            if (hwVar.f213091a && !TextUtils.isEmpty(hwVar.f213092b)) {
                o oVar = o.f11344d;
                hw hwVar2 = snsPermissionNotifyEvent.f52167g;
                if (!oVar.c(hwVar2.f213092b)) {
                    if (hwVar2.f213093c) {
                        e24.g gVarG = w.f377876t.g();
                        String username = hwVar2.f213092b;
                        kotlin.jvm.internal.o.f(username, "username");
                        e24.f fVarX0 = gVarG.x0(username);
                        Map map = o.f11345e;
                        kotlin.jvm.internal.o.f(map, "access$getUserStateMap$p(...)");
                        map.put(hwVar2.f213092b, fVarX0);
                    } else {
                        o.f11345e.remove(hwVar2.f213092b);
                    }
                    o.a(oVar);
                }
            }
        }
        return f0.f319900a;
    }
}
