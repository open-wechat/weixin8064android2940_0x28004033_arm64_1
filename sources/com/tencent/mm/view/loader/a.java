package com.tencent.mm.view.loader;

import android.graphics.Bitmap;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import mn0.i;
import on0.f;
import rj.j;
import xu0.o;

/* loaded from: classes9.dex */
public class a implements o {

    /* renamed from: a, reason: collision with root package name */
    public final yu0.a f200260a = new yu0.a(150);

    public a() {
        new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.view.loader.EmojiLoaderMemoryCache$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f200259d;

            {
                super(b0.f50648d);
                this.f200259d = new WeakReference(this);
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int size;
                a aVar = (a) this.f200259d.get();
                if (aVar != null) {
                    m2.e("MicroMsg.emoji.EmojiLoaderMemoryCache", "received MMTrimMemoryEvent: EmojiLoaderMemoryCache", null);
                    yu0.a aVar2 = aVar.f200260a;
                    if (aVar2 != null) {
                        Object[] objArr = new Object[1];
                        synchronized (aVar2) {
                            j jVar = aVar2.f439711a;
                            if (jVar == null) {
                                throw new NullPointerException("mData == null");
                            }
                            size = ((f) jVar).size();
                        }
                        objArr[0] = Integer.valueOf(size);
                        m2.e("MicroMsg.emoji.EmojiLoaderMemoryCache", "received MMTrimMemoryEvent: clear [defaultImageMemoryCache][%s]", objArr);
                        j jVar2 = aVar.f200260a.f439711a;
                        if (jVar2 == null) {
                            throw new NullPointerException("mData == null");
                        }
                        ((f) jVar2).c(-1);
                    }
                } else {
                    m2.j("MicroMsg.emoji.EmojiLoaderMemoryCache", "received MMTrimMemoryEvent: EmojiLoaderMemoryCache was gone", null);
                    dead();
                }
                return false;
            }
        }.alive();
    }

    @Override // xu0.o
    public void a(String str, Bitmap bitmap) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmojiLoaderMemoryCache", "[cpan] put failed. key is null.", null);
        } else if (bitmap == null) {
            m2.s("MicroMsg.emoji.EmojiLoaderMemoryCache", "[cpan] put failed.value is null.", null);
        } else {
            this.f200260a.a(str, bitmap);
        }
    }

    @Override // xu0.o
    public void clear() {
        Map mapL;
        synchronized (this) {
            yu0.a aVar = this.f200260a;
            if (aVar != null) {
                synchronized (aVar) {
                    j jVar = aVar.f439711a;
                    if (jVar == null) {
                        throw new NullPointerException("mData == null");
                    }
                    mapL = ((i) jVar).l();
                }
                if (!mapL.isEmpty() && mapL.size() > 0) {
                    Iterator it = mapL.entrySet().iterator();
                    while (it.hasNext()) {
                        Bitmap bitmap = (Bitmap) ((Map.Entry) it.next()).getValue();
                        if (bitmap != null && !bitmap.isRecycled()) {
                            m2.j("MicroMsg.emoji.EmojiLoaderMemoryCache", "recycle bitmap:%s, not need", bitmap.toString());
                        }
                    }
                }
                j jVar2 = this.f200260a.f439711a;
                if (jVar2 == null) {
                    throw new NullPointerException("mData == null");
                }
                ((f) jVar2).c(-1);
            }
        }
    }

    @Override // xu0.o
    public Bitmap get(String str) {
        if (x8.K0(str)) {
            return null;
        }
        j jVar = this.f200260a.f439711a;
        if (jVar != null) {
            return (Bitmap) ((f) jVar).get(str);
        }
        throw new NullPointerException("mData == null");
    }

    @Override // xu0.o
    public void remove(String str) {
        j jVar = this.f200260a.f439711a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        ((f) jVar).remove(str);
    }
}
