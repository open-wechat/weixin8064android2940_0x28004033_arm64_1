package s14;

import android.graphics.Point;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.story.proxy.StoryCaptureProxy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import e50.k;
import f50.l;
import f50.m;
import gb0.z0;
import hb0.m0;
import kotlin.jvm.internal.o;
import mu0.r;
import rg0.j1;
import vn.g1;
import vn.v1;

/* loaded from: classes10.dex */
public final class d extends r14.a {

    /* renamed from: b, reason: collision with root package name */
    public static final d f351461b = new d();

    @Override // hm0.c
    public Object d() {
        return new c(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, 0, 0, 0, 0.0f, 32767, null);
    }

    @Override // hm0.c
    public void e() {
        VideoTransPara videoPara;
        float fK;
        c cVar = (c) b();
        if (a3.q()) {
            ((z0) ((m0) n0.c(m0.class))).getClass();
            videoPara = r.Ka().hb();
        } else {
            StoryCaptureProxy storyCaptureProxy = StoryCaptureProxy.f161972g;
            if (storyCaptureProxy == null) {
                o.o("instance");
                throw null;
            }
            videoPara = storyCaptureProxy.getVideoPara();
        }
        o.g(videoPara, "<set-?>");
        cVar.f351460p = videoPara;
        VideoTransPara videoTransPara = ((c) b()).f351460p;
        ((c) b()).f351445a = videoTransPara.f66753d;
        c cVar2 = (c) b();
        int i16 = videoTransPara.f66753d;
        Point pointH = oj.h(a3.f181960a);
        cVar2.f351446b = (pointH.y * i16) / pointH.x;
        if (((c) b()).f351446b % 16 != 0) {
            c cVar3 = (c) b();
            l lVar = (l) n0.c(l.class);
            int i17 = ((c) b()).f351446b;
            ((e50.i) lVar).getClass();
            cVar3.f351446b = s63.d.a(i17);
        }
        if (((c) b()).f351445a % 16 != 0) {
            c cVar4 = (c) b();
            l lVar2 = (l) n0.c(l.class);
            int i18 = ((c) b()).f351445a;
            ((e50.i) lVar2).getClass();
            cVar4.f351445a = s63.d.a(i18);
        }
        ((c) b()).f351460p.f66753d = ((c) b()).f351445a;
        ((c) b()).f351460p.f66754e = ((c) b()).f351446b;
        ((c) b()).f351447c = videoTransPara.f66756g;
        ((c) b()).f351448d = videoTransPara.f66760n;
        ((c) b()).f351449e = videoTransPara.f66755f;
        ((c) b()).f351452h = videoTransPara.f66759m;
        ((c) b()).f351451g = videoTransPara.f66757h;
        ((c) b()).f351454j = videoTransPara.f66764r;
        ((c) b()).f351453i = videoTransPara.f66763q;
        ((c) b()).f351455k = videoTransPara.f66765s;
        ((c) b()).f351456l = videoTransPara.f66766t;
        ((c) b()).f351457m = videoTransPara.f66761o;
        c cVar5 = (c) b();
        if (a3.q()) {
            fK = x8.K(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("StoryCheckSendVideoBitrateLimit"), 1.3f);
        } else {
            ((k) ((m) n0.c(m.class))).getClass();
            fK = x8.K(CaptureMMProxy.getInstance().getDynamicConfig("StoryCheckSendVideoBitrateLimit"), 1.3f);
        }
        cVar5.f351459o = fK;
        g1 g1Var = v1.f384942j;
        if (g1Var.f384799a != -1) {
            ((c) b()).f351458n = g1Var.f384799a;
        }
        if (vs4.c.a()) {
            ((c) b()).f351458n = j1.u().d().r(y2.USERINFO_TOP_STORY_ENCODER_TYPE_INT, 2);
        }
        m2.j("MicroMsg.StoryEncodeElementConfig", "loadConfigFromVideoParam: " + b(), null);
    }
}
