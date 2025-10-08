package it0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ jt0.a f272369d;

    /* renamed from: e */
    public final /* synthetic */ String f272370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(jt0.a aVar, String str) {
        super(0);
        this.f272369d = aVar;
        this.f272370e = str;
    }

    /* JADX WARN: Finally extract failed */
    public static final boolean a(String str, jt0.a aVar, String str2, jt0.a aVar2) {
        ReentrantReadWriteLock.ReadLock lock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        boolean zInsert;
        jt0.b bVar = b.f272372b;
        String field_mediaId = aVar2.field_mediaId;
        o.f(field_mediaId, "field_mediaId");
        int i16 = 0;
        if (bVar.O0(field_mediaId)) {
            ReentrantReadWriteLock reentrantReadWriteLock = b.f272374d;
            lock = reentrantReadWriteLock.readLock();
            readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i17 = 0; i17 < readHoldCount; i17++) {
                lock.unlock();
            }
            writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                zInsert = b.f272372b.R0(aVar2);
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
                m2.j("Finder.MediaCacheLogic", str2 + " update " + zInsert + " mediaId:" + str + " cache:" + aVar, null);
            } catch (Throwable th6) {
                throw th6;
            }
        } else {
            ReentrantReadWriteLock reentrantReadWriteLock2 = b.f272374d;
            lock = reentrantReadWriteLock2.readLock();
            readHoldCount = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int i18 = 0; i18 < readHoldCount; i18++) {
                lock.unlock();
            }
            writeLock = reentrantReadWriteLock2.writeLock();
            writeLock.lock();
            try {
                zInsert = b.f272372b.insert(aVar2);
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
                m2.j("Finder.MediaCacheLogic", str2 + " insert " + zInsert + " mediaId:" + str + " cache:" + aVar, null);
            } finally {
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
            }
        }
        return zInsert;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f272370e;
        jt0.a aVar = this.f272369d;
        if (aVar != null) {
            a(str, aVar, "syncMemoryCacheToDB from cache", aVar);
        } else {
            jt0.a aVar2 = (jt0.a) b.f272373c.get(str);
            if (aVar2 != null) {
                a(str, aVar, "syncMemoryCacheToDB from id", aVar2);
            } else {
                m2.s("Finder.MediaCacheLogic", "syncMemoryCacheToDB noting for cache mediaId:" + str + " cache:" + aVar, null);
            }
        }
        return f0.f319900a;
    }
}
