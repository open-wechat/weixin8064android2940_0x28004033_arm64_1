package vz2;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f387498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f387499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f387500f;

    public e(i iVar, String str, int i16) {
        this.f387500f = iVar;
        this.f387498d = str;
        this.f387499e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f387500f;
        ((ConcurrentHashMap) iVar.f387510e).remove(this.f387498d + "_" + Integer.toString(this.f387499e));
        Iterator it = ((ConcurrentHashMap) iVar.f387510e).entrySet().iterator();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (it.hasNext()) {
            long j16 = jCurrentTimeMillis - ((f) ((Map.Entry) it.next()).getValue()).f387502b;
            if (j16 < 0 || j16 > 3600000) {
                it.remove();
            }
        }
    }
}
