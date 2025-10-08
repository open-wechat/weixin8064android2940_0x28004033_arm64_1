package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class s4 {

    /* renamed from: a */
    public final c0 f140982a;

    /* renamed from: b */
    public int f140983b = 0;

    /* renamed from: c */
    public int f140984c = 0;

    /* renamed from: d */
    public de5.c f140985d = null;

    /* renamed from: e */
    public de5.c f140986e = null;

    /* renamed from: f */
    public boolean f140987f = false;

    public s4(c0 c0Var) {
        this.f140982a = null;
        this.f140982a = c0Var;
    }

    public void a() {
        if (r83.j.g()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkVideoMgr", "release", null);
        try {
            synchronized (this) {
                if (this.f140987f) {
                    this.f140987f = false;
                    de5.c cVar = this.f140985d;
                    if (cVar != null) {
                        cVar.cancel(false);
                        this.f140985d = null;
                    }
                    de5.c cVar2 = this.f140986e;
                    if (cVar2 != null) {
                        cVar2.cancel(false);
                        this.f140986e = null;
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkVideoMgr", "release error:" + e16.toString(), null);
        }
    }

    public boolean b() {
        if (r83.j.g()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkVideoMgr", "startPlay", null);
        try {
            synchronized (this) {
                if (this.f140987f) {
                    return false;
                }
                this.f140987f = true;
                de5.c cVar = this.f140985d;
                if (cVar != null) {
                    cVar.cancel(false);
                    this.f140985d = null;
                }
                this.f140985d = ((rd5.t0) rd5.t0.f344539d).d(new o4(this), 0L, 10L);
                de5.c cVar2 = this.f140986e;
                if (cVar2 != null) {
                    cVar2.cancel(false);
                    this.f140986e = null;
                }
                this.f140986e = ((rd5.t0) rd5.t0.f344539d).d(new r4(this), 0L, 10L);
                return true;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkVideoMgr", "startPlay error:" + e16.toString(), null);
            return false;
        }
    }
}
