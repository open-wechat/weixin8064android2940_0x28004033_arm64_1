package ro2;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.List;
import kotlin.jvm.internal.q;
import oq4.l;
import pp2.f5;
import rg0.j1;
import tq4.lf;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f347632d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = b.f347633a;
        boolean zO = j1.u().d().o(y2.USERINFO_FINDER_WHATS_NEW_SHOWN_BOOLEAN_SYNC, false);
        if (1 == a0.f181947b) {
            m2.s("Finder.WhatNewsController", "[GET] This is GP Version, just ignore.", null);
        } else if (lf.f366630k) {
            m2.s("Finder.WhatNewsController", "[GET] This is alpha Version, just ignore.", null);
        } else {
            List list = l.f321457a;
            synchronized (l.class) {
            }
            if (k2.l()) {
                m2.j("Finder.WhatNewsController", "[GET] showFinderEntry=" + ((w6) ((f5) n0.c(f5.class))).xg() + " isShown=" + zO + " style=0 isAvailableBoot=false", null);
            } else {
                m2.s("Finder.WhatNewsController", "[GET] This is not Chinese Language , just ignore.", null);
                g0.INSTANCE.B(1305L, 20L, 1L);
            }
        }
        return Boolean.FALSE;
    }
}
