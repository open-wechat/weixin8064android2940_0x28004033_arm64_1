package com.tencent.mm.xeffect.effect;

import android.content.res.AssetManager;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.xeffect.XEffectLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.q;
import qa5.k;
import ra5.b;
import ra5.e;
import ra5.g;
import ra5.m;
import ra5.y;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001eJ\u0019\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082 J)\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0082 J)\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0082 J\t\u0010\u0012\u001a\u00020\u0002H\u0082 J\u0019\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0082 J\u0019\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0082 J\u0019\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0082 J\u0011\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 J\u0019\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0082 J\u0011\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 \u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/xeffect/effect/EffectManager;", "", "", "ptr", "", "type", "nCreateEffect", "", ConstantsKinda.INTENT_LITEAPP_PATH, "nCreateEffectPath", "", "bytes", "length", "nCreateEffectBinary", "Landroid/content/res/AssetManager;", "asset", "assetPath", "nCreateEffectAsset", "nInit", "effectPtr", "nAddEffect", "effectId", "Loh5/f0;", "nBringToFront", "nRemoveEffect", "nProfileData", "Lcom/tencent/mm/xeffect/effect/IStickerDecoderFactory;", "factory", "nSetDecoderFactory", "nDestroy", "ra5/g", "renderlib_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class EffectManager {

    /* renamed from: c */
    public static final g f201426c = new g(null);

    /* renamed from: a */
    public final long f201427a;

    /* renamed from: b */
    public final LinkedList f201428b = new LinkedList();

    static {
        k.a("xlabeffect");
        k.a("pag");
        e eVar = new e();
        if (k.f334117a) {
            nSetDefaultFactory(new StickerDecoderFactoryWrapper(eVar));
        }
    }

    public EffectManager() {
        boolean z16 = k.f334117a;
        this.f201427a = k.f334117a ? nInit() : 0L;
    }

    private final native long nAddEffect(long ptr, long effectPtr);

    private final native void nBringToFront(long j16, long j17);

    private final native long nCreateEffect(long ptr, int type);

    private final native long nCreateEffectAsset(long ptr, int type, AssetManager asset, String assetPath);

    private final native long nCreateEffectBinary(long ptr, int type, byte[] bytes, long length);

    private final native long nCreateEffectPath(long ptr, int type, String str);

    private final native void nDestroy(long j16);

    private final native long nInit();

    private final native long nProfileData(long ptr);

    private final native void nRemoveEffect(long j16, long j17);

    private final native void nSetDecoderFactory(long j16, IStickerDecoderFactory iStickerDecoderFactory);

    public static final native void nSetDefaultFactory(IStickerDecoderFactory iStickerDecoderFactory);

    public final b b() {
        y yVarG = g(ra5.k.BlurEffect);
        if (yVarG == null) {
            throw new q("null cannot be cast to non-null type com.tencent.mm.xeffect.effect.BlurEffect");
        }
        b bVar = (b) yVarG;
        c(bVar);
        return bVar;
    }

    public final y c(y yVar) {
        if (yVar != null) {
            long j16 = this.f201427a;
            if (j16 != 0) {
                long jNAddEffect = nAddEffect(j16, yVar.f343886c);
                yVar.f343884a = jNAddEffect;
                XEffectLog.f201425a.i("EffectManager", "addEffect ptr:" + yVar.f343886c + ", effectId:" + jNAddEffect, new Object[0]);
                synchronized (this.f201428b) {
                    this.f201428b.add(yVar);
                }
            }
        }
        return yVar;
    }

    public final m d() {
        y yVarG = g(ra5.k.GradientBlurEffect);
        if (yVarG == null) {
            throw new q("null cannot be cast to non-null type com.tencent.mm.xeffect.effect.GradientBlurEffect");
        }
        m mVar = (m) yVarG;
        mVar.d(20.0f);
        c(mVar);
        return mVar;
    }

    public final void e(long j16) {
        if (this.f201427a == 0) {
            return;
        }
        synchronized (this.f201428b) {
            Iterator it = this.f201428b.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else {
                    if (((y) it.next()).f343884a == j16) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if (i16 >= 0) {
                Object objRemove = this.f201428b.remove(i16);
                o.c(objRemove, "effectList.removeAt(index)");
                this.f201428b.add((y) objRemove);
            }
            nBringToFront(this.f201427a, j16);
        }
    }

    public final void f() {
        if (this.f201427a == 0) {
            return;
        }
        synchronized (this.f201428b) {
            for (y yVar : this.f201428b) {
                nRemoveEffect(this.f201427a, yVar.f343884a);
                yVar.f343884a = 0L;
            }
            this.f201428b.clear();
        }
    }

    public final y g(ra5.k type) {
        o.h(type, "type");
        long j16 = this.f201427a;
        g gVar = f201426c;
        return j16 == 0 ? g.a(gVar, 0L, type) : g.a(gVar, nCreateEffect(j16, type.ordinal()), type);
    }

    public final y h(ra5.k type, AssetManager asset, String assetPath) {
        o.h(type, "type");
        o.h(asset, "asset");
        o.h(assetPath, "assetPath");
        long j16 = this.f201427a;
        g gVar = f201426c;
        return j16 == 0 ? g.a(gVar, 0L, type) : g.a(gVar, nCreateEffectAsset(j16, type.ordinal(), asset, assetPath), type);
    }

    public final y i(ra5.k type, String path) {
        o.h(type, "type");
        o.h(path, "path");
        long j16 = this.f201427a;
        g gVar = f201426c;
        return j16 == 0 ? g.a(gVar, 0L, type) : g.a(gVar, nCreateEffectPath(j16, type.ordinal(), path), type);
    }

    public final y j(ra5.k type, byte[] bytes) {
        o.h(type, "type");
        o.h(bytes, "bytes");
        long j16 = this.f201427a;
        g gVar = f201426c;
        if (j16 == 0) {
            return g.a(gVar, 0L, type);
        }
        long jNCreateEffectBinary = nCreateEffectBinary(j16, type.ordinal(), bytes, bytes.length);
        y yVarA = g.a(gVar, jNCreateEffectBinary, type);
        XEffectLog.f201425a.i("EffectManager", "create effect binary ptr:" + jNCreateEffectBinary + ", type:" + type + ", " + bytes.length, new Object[0]);
        return yVarA;
    }

    public final void k() {
        f();
        long j16 = this.f201427a;
        if (j16 == 0) {
            return;
        }
        nDestroy(j16);
    }

    public final y l(long j16) {
        Object next;
        Iterator it = this.f201428b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((y) next).f343884a == j16) {
                break;
            }
        }
        return (y) next;
    }

    public final EffectProfileData m() {
        long j16 = this.f201427a;
        return j16 == 0 ? new EffectProfileData(0L) : new EffectProfileData(nProfileData(j16));
    }

    public final void n(long j16) {
        if (this.f201427a == 0) {
            return;
        }
        synchronized (this.f201428b) {
            Iterator it = this.f201428b.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else {
                    if (((y) it.next()).f343884a == j16) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if (i16 >= 0) {
                XEffectLog.f201425a.i("EffectManager", "removeEffect ptr:" + ((y) this.f201428b.get(i16)).f343886c + ", effectId:" + j16, new Object[0]);
                ((y) this.f201428b.get(i16)).f343884a = 0L;
                this.f201428b.remove(i16);
            }
            nRemoveEffect(this.f201427a, j16);
        }
    }

    public final void o(y yVar) {
        if (this.f201427a == 0 || yVar == null) {
            return;
        }
        synchronized (this.f201428b) {
            this.f201428b.remove(yVar);
            nRemoveEffect(this.f201427a, yVar.f343884a);
        }
    }

    public final void p(ra5.k type) {
        o.h(type, "type");
        synchronized (this.f201428b) {
            LinkedList linkedList = this.f201428b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList) {
                if (((y) obj).c() == type) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o((y) it.next());
            }
        }
    }

    public final void q(IStickerDecoderFactory factory) {
        o.h(factory, "factory");
        long j16 = this.f201427a;
        if (j16 == 0) {
            return;
        }
        nSetDecoderFactory(j16, new StickerDecoderFactoryWrapper(factory));
    }

    public EffectManager(long j16, i iVar) {
        this.f201427a = j16;
    }
}
