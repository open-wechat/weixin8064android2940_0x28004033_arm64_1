package qn1;

import com.tencent.mm.sdk.platformtools.m2;
import dm.g;
import dm.k;
import dm.l;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f338163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f338164f;

    public c(d dVar, String str, g gVar) {
        this.f338164f = dVar;
        this.f338162d = str;
        this.f338163e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f338164f.f338168f;
        String str = this.f338162d;
        l lVar = (l) concurrentHashMap.get(str);
        if (lVar == null) {
            m2.e("MicroMsg.CdnDownloadNativeService", " task in jni get info failed mediaid:%s", str);
            return;
        }
        k kVar = lVar.X;
        if (kVar != null) {
            kVar.y(str, this.f338163e);
        }
    }
}
