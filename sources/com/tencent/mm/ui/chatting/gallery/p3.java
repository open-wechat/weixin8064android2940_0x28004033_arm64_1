package com.tencent.mm.ui.chatting.gallery;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f189242a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f189243b = false;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f189244c = new ArrayList();

    public p3(m3 m3Var) {
    }

    public void a(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGallerySelectedHandle", "add : %s", Long.valueOf(i8Var.getMsgId()));
        ArrayList arrayList = this.f189242a;
        arrayList.remove(i8Var);
        arrayList.remove(c(i8Var.getMsgId()));
        arrayList.add(i8Var);
        Iterator it = this.f189244c.iterator();
        while (it.hasNext()) {
            ((o3) it.next()).o0(i8Var, true);
        }
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGallerySelectedHandle", "clear..", null);
        this.f189242a.clear();
        Iterator it = this.f189244c.iterator();
        while (it.hasNext()) {
            ((o3) it.next()).clear();
        }
    }

    public com.tencent.mm.storage.i8 c(long j16) {
        Iterator it = this.f189242a.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            if (i8Var.getMsgId() == j16) {
                return i8Var;
            }
        }
        return null;
    }

    public boolean d(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        Iterator it = this.f189242a.iterator();
        while (it.hasNext()) {
            if (((com.tencent.mm.storage.i8) it.next()).getMsgId() == i8Var.getMsgId()) {
                return true;
            }
        }
        return false;
    }

    public void e(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGallerySelectedHandle", "remove : %s", Long.valueOf(i8Var.getMsgId()));
        ArrayList arrayList = this.f189242a;
        arrayList.remove(i8Var);
        arrayList.remove(c(i8Var.getMsgId()));
        Iterator it = this.f189244c.iterator();
        while (it.hasNext()) {
            ((o3) it.next()).o0(i8Var, false);
        }
    }

    public int f() {
        return this.f189242a.size();
    }
}
