package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import androidx.lifecycle.l0;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import c71.d1;
import c71.r1;
import c71.z1;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoDownLoadMgr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f implements d1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78704a;

    /* renamed from: b */
    public final /* synthetic */ g f78705b;

    public f(g gVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, final r1 r1Var) {
        this.f78705b = gVar;
        this.f78704a = lVar;
        final y lifecycleOwner = lVar.getLifecycleOwner();
        if (lifecycleOwner != null) {
            x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.f$$a
                @Override // java.lang.Runnable
                public final void run() {
                    f fVar = this.f78706d;
                    fVar.getClass();
                    lifecycleOwner.getLifecycle().a(new x(fVar, r1Var, this) { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.JsApiLoadVideoResource$1$1

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ r1 f78681d;

                        /* renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ d1 f78682e;

                        {
                            this.f78681d = r1Var;
                            this.f78682e = d1Var;
                        }

                        @l0(androidx.lifecycle.m.ON_DESTROY)
                        public void onDestroyed() {
                            d1 d1Var;
                            ((z1) this.f78681d).getClass();
                            try {
                                if (AppBrandVideoDownLoadMgr.f78606d == null || (d1Var = this.f78682e) == null) {
                                    return;
                                }
                                Iterator it = new LinkedList(((ConcurrentHashMap) AppBrandVideoDownLoadMgr.f78605c).values()).iterator();
                                while (it.hasNext()) {
                                    c71.a aVar = (c71.a) it.next();
                                    if (d1Var == aVar.f19923e) {
                                        aVar.f19923e = null;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            });
        }
    }

    public void a(String str, String str2) {
        m2.j("MicroMsg.JsApiLoadVideoResource", "leonlad downloadVideo onPreLoadSucc save_path = %s, url = %s", str2, str);
        this.f78705b.getClass();
        HashMap map = new HashMap();
        map.put("resource", str);
        String string = new JSONObject(map).toString();
        l71.m mVar = new l71.m();
        mVar.p(this.f78704a);
        mVar.r(string);
        mVar.m();
    }
}
