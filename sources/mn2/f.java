package mn2;

import android.content.Context;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import y64.v;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f305955d;

    /* renamed from: e */
    public final /* synthetic */ y64.h f305956e;

    /* renamed from: f */
    public final /* synthetic */ Object f305957f;

    public f(j jVar, y64.h hVar, Object obj) {
        this.f305955d = jVar;
        this.f305956e = hVar;
        this.f305957f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f305955d;
        String str = jVar.f305969c;
        StringBuilder sb6 = new StringBuilder("create new TPTrackThumbFetcher, mediaInfo:");
        k kVar = jVar.f305967a;
        sb6.append(kVar.f305976n);
        sb6.append(", loader.isAllComplete:");
        y64.h hVar = this.f305956e;
        sb6.append(hVar != null ? hVar.f432429g : false);
        m2.j(str, sb6.toString(), null);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        v vVar = new v(context);
        jVar.f305973g = vVar;
        vVar.C(true);
        if (hVar != null) {
            v vVar2 = jVar.f305973g;
            if (vVar2 != null) {
                r64.a mediaInfo = kVar.f305976n;
                kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
                m2.j(vVar2.f432459b, "setCdnResourceLoader, loader:" + hVar.hashCode() + ", mediaId:" + hVar.f432426d + ", isMoovReady:" + hVar.f432428f, null);
                vVar2.f432463f = hVar;
                vVar2.f432461d = mediaInfo;
                vVar2.f432465h = true;
                vVar2.S(true);
                vVar2.I = true;
            }
        } else {
            v vVar3 = jVar.f305973g;
            if (vVar3 != null) {
                vVar3.B(kVar.f305976n);
            }
        }
        jVar.f305974h = hVar != null ? hVar.f432429g : false;
        v vVar4 = jVar.f305973g;
        if (vVar4 != null) {
            vVar4.f432468k = true;
        }
        if (vVar4 != null) {
            vVar4.H = true;
        }
        y64.h hVar2 = vVar4 != null ? vVar4.f432463f : null;
        if (hVar2 != null) {
            hVar2.f432432m = new c(jVar);
        }
        r64.a mediaInfo2 = kVar.f305976n;
        t tVar = jVar.f305970d;
        tVar.getClass();
        kotlin.jvm.internal.o.g(mediaInfo2, "mediaInfo");
        m2.j(tVar.f305988c, "mediaInfo:" + mediaInfo2, null);
        tVar.f305997l = mediaInfo2;
        d dVar = new d(jVar, this.f305957f);
        tVar.getClass();
        m2.j(tVar.f305988c, "setup, output size:[" + tVar.f305986a + ',' + tVar.f305987b + ']', null);
        tVar.f305992g = dVar;
        StringBuilder sb7 = new StringBuilder("TPTrackThumbRenderer@");
        sb7.append(tVar.hashCode());
        String string = sb7.toString();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(string, 0);
        handlerThreadA.start();
        tVar.f305991f = new q3(handlerThreadA.getLooper());
        tVar.f305990e = handlerThreadA;
        tVar.b(new l(tVar));
        tVar.b(new o(tVar));
        tVar.b(new p(tVar));
        tVar.b(new s(tVar));
        e eVar = new e(jVar);
        tVar.getClass();
        tVar.f306000o = eVar;
    }
}
