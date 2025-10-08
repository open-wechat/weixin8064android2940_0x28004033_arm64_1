package qv2;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class a implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ b f340466a;

    public a(b bVar) {
        this.f340466a = bVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        zc.g gVar;
        b bVar = this.f340466a;
        j jVar = bVar.f340467a;
        jVar.f340484h = i.inited;
        q qVar = jVar.f340482f;
        qVar.getClass();
        m2.j("MicroMsg.Page2JsCoreMsgDispatch", "ready", null);
        if (!qVar.f340492c) {
            qVar.f340491b = true;
            m2.j("MicroMsg.Page2JsCoreMsgDispatch", "flush", null);
            LinkedList linkedList = qVar.f340493d;
            Iterator it = linkedList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                gVar = qVar.f340490a;
                if (!zHasNext) {
                    break;
                }
                zc.e eVar = (zc.e) it.next();
                m2.j("MicroMsg.Page2JsCoreMsgDispatch", "flush event name: %s, data: %s", eVar.b(), eVar.a());
                gVar.c(eVar);
            }
            linkedList.clear();
            LinkedList linkedList2 = qVar.f340494e;
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                r rVar = (r) it5.next();
                gVar.h(String.format("WxGameJsCoreBridge.invokeEvent(%s,\"%s\")", rVar.f340495a, rVar.f340496b.toString()), null);
            }
            linkedList2.clear();
        }
        bVar.f340467a.b("inited");
    }
}
