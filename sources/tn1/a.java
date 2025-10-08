package tn1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import rn1.f;

/* loaded from: classes9.dex */
public class a extends HashSet {

    /* renamed from: d, reason: collision with root package name */
    public final b f365979d;

    public a(b bVar) {
        this.f365979d = bVar;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public synchronized boolean add(Object obj) {
        boolean zAdd;
        zAdd = super.add(obj);
        d();
        return zAdd;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        super.clear();
        synchronized (this) {
            rn1.a aVar = (rn1.a) this.f365979d;
            aVar.getClass();
            m2.j("MicroMsg.CDNDownloadClient", "notify clear", null);
            f fVar = aVar.f347551a;
            f.a(fVar);
            m2.j("MicroMsg.CDNDownloadClient", "stopCheckProcessActiveTimer", null);
            fVar.f347564m.d();
        }
    }

    public final synchronized void d() {
        rn1.a aVar = (rn1.a) this.f365979d;
        aVar.getClass();
        m2.j("MicroMsg.CDNDownloadClient", "notify add", null);
        f fVar = aVar.f347551a;
        fVar.b();
        m2.j("MicroMsg.CDNDownloadClient", "startCheckProcessActiveTimer", null);
        fVar.f347564m.c(20000L, 20000L);
    }

    public final synchronized void e() {
        rn1.a aVar = (rn1.a) this.f365979d;
        aVar.getClass();
        m2.j("MicroMsg.CDNDownloadClient", "notify remove", null);
        f fVar = aVar.f347551a;
        if (((HashSet) fVar.f347561g).size() == 0) {
            f.a(fVar);
            m2.j("MicroMsg.CDNDownloadClient", "stopCheckProcessActiveTimer", null);
            fVar.f347564m.d();
        }
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public synchronized boolean remove(Object obj) {
        boolean zRemove;
        zRemove = super.remove(obj);
        e();
        return zRemove;
    }
}
