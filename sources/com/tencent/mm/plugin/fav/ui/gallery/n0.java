package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f95407a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f95408b = false;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f95409c = new ArrayList();

    public n0(k0 k0Var) {
    }

    public void a() {
        m2.j("MicroMsg.ImageGallerySelectedHandle", "clear..", null);
        this.f95407a.clear();
        Iterator it = this.f95409c.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).getClass();
        }
    }

    public j0 b(String str) {
        Iterator it = this.f95407a.iterator();
        while (it.hasNext()) {
            j0 j0Var = (j0) it.next();
            if (j0Var.f95396b.T.equals(str)) {
                return j0Var;
            }
        }
        return null;
    }
}
