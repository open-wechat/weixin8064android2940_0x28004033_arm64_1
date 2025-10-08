package p64;

import ah0.v;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ej;
import dl.s2;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.o;
import p64.g;
import p64.h;

/* loaded from: classes10.dex */
public abstract class i {

    /* renamed from: a */
    public static final boolean f325343a;

    /* renamed from: b */
    public static final IListener f325344b;

    /* renamed from: c */
    public static final IListener f325345c;

    static {
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        f325343a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_icon_resource_switch_and, v55.y.RepairerConfig_TextStatus_UseOldIconStrategy_Int, 0) == 1;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f325344b = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.util.IStatusIconHelperKt$checkResUpdateCacheFileEventIListener$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
                o.g(event, "event");
                s2 s2Var = event.f51400g;
                if (s2Var.f214046a != 86 || s2Var.f214047b != 2) {
                    return false;
                }
                m2.j("MicroMsg.TextStatus.StatusIconHelper", "checkResUpdateCacheFileEvent " + s2Var.f214048c, null);
                v.N("TextStatusThread", new g(event));
                return false;
            }
        };
        f325345c = new IListener<LocalCheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.util.IStatusIconHelperKt$localCheckResUpdateCacheFileEventIListener$1
            {
                this.__eventId = 1381597624;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LocalCheckResUpdateCacheFileEvent event = (LocalCheckResUpdateCacheFileEvent) iEvent;
                o.g(event, "event");
                ej ejVar = event.f51827g;
                if (ejVar.f212721a != 86 || ejVar.f212722b != 2) {
                    return false;
                }
                m2.j("MicroMsg.TextStatus.StatusIconHelper", "localCheckResUpdateCacheFileEvent " + ejVar.f212723c, null);
                v.N("TextStatusThread", new h(event));
                return false;
            }
        };
    }

    public static final f a() {
        return f325343a ? y.f325504a : f0.f325331a;
    }
}
