package vz2;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f387487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f387488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f387489f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f387490g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f387491h;

    public b(i iVar, String str, int i16, boolean z16, h hVar) {
        this.f387491h = iVar;
        this.f387487d = str;
        this.f387488e = i16;
        this.f387489f = z16;
        this.f387490g = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f387487d;
        sb6.append(str);
        sb6.append("_");
        int i16 = this.f387488e;
        sb6.append(Integer.toString(i16));
        String string = sb6.toString();
        i iVar = this.f387491h;
        boolean zContainsKey = ((ConcurrentHashMap) iVar.f387510e).containsKey(string);
        boolean z16 = this.f387489f;
        h hVar = this.f387490g;
        if (!zContainsKey) {
            iVar.a(str, z16, i16, hVar);
            return;
        }
        if (z16) {
            hVar.b(((f) ((ConcurrentHashMap) iVar.f387510e).get(string)).f387501a);
            return;
        }
        g gVar = ((f) ((ConcurrentHashMap) iVar.f387510e).get(string)).f387501a;
        g gVar2 = new g(iVar);
        gVar2.f387503a = gVar.f387503a;
        gVar2.f387504b = gVar.f387504b;
        gVar2.f387505c = gVar.f387505c;
        gVar2.f387506d = new HashMap();
        for (Map.Entry entry : gVar.f387506d.entrySet()) {
            String str2 = (String) entry.getKey();
            if (!str2.equals("uin") && !str2.equals("exportKey") && !str2.equals("exportkey")) {
                gVar2.f387506d.put(str2, (String) entry.getValue());
            }
        }
        hVar.b(gVar2);
    }
}
