package ia1;

import java.util.ArrayList;
import java.util.Iterator;
import javax.net.ssl.SSLContext;

/* loaded from: classes8.dex */
public final class e0 implements w {

    /* renamed from: b */
    public final int f268728b;

    /* renamed from: c */
    public final String f268729c;

    /* renamed from: d */
    public final SSLContext f268730d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f268731e;

    /* renamed from: f */
    public final boolean f268732f;

    /* renamed from: g */
    public final ArrayList f268733g = new ArrayList();

    /* renamed from: h */
    public final ArrayList f268734h = new ArrayList();

    public e0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, boolean z16) {
        this.f268732f = false;
        this.f268731e = lVar;
        a aVar = (a) lVar.b(a.class);
        this.f268728b = aVar.f268702o;
        this.f268729c = aVar.B;
        this.f268730d = j0.p(aVar);
        this.f268732f = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r22, java.lang.String r23, java.lang.String r24, org.json.JSONObject r25, java.util.Map r26, java.util.ArrayList r27, ia1.c0 r28, java.lang.String r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia1.e0.a(int, java.lang.String, java.lang.String, org.json.JSONObject, java.util.Map, java.util.ArrayList, ia1.c0, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void b(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.f268733g) {
            Iterator it = this.f268733g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ka1.e eVar = (ka1.e) it.next();
                if (str.equals(eVar.f287935w)) {
                    this.f268733g.remove(eVar);
                    break;
                }
            }
        }
    }

    @Override // ia1.w
    public void release() {
        synchronized (this.f268733g) {
            Iterator it = this.f268733g.iterator();
            while (it.hasNext()) {
                ((ka1.e) it.next()).f287922g = false;
            }
            this.f268733g.clear();
        }
    }
}
