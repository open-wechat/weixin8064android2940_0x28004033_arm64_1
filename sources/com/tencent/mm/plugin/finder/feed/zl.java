package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import wq4.kw5;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class zl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f105455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f105456e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl(cm cmVar, IResponse iResponse) {
        super(0);
        this.f105455d = cmVar;
        this.f105456e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        kw5 kw5Var;
        int i16;
        cm cmVar = this.f105455d;
        BaseFeedLoader baseFeedLoader = cmVar.u().f103191e;
        FinderPoiFeedLoader finderPoiFeedLoader = baseFeedLoader instanceof FinderPoiFeedLoader ? (FinderPoiFeedLoader) baseFeedLoader : null;
        if (finderPoiFeedLoader != null && (kw5Var = finderPoiFeedLoader.f101673e) != null) {
            kw5Var.set(1, Float.valueOf(cmVar.f100631x));
            kw5Var.set(0, Float.valueOf(cmVar.f100632y));
            kw5Var.set(3, cmVar.f100633z);
            zw5 zw5Var = ((com.tencent.mm.plugin.finder.feed.model.p5) this.f105456e).f102392a;
            if (zw5Var == null || (i16 = zw5Var.f416448h) == 0) {
                i16 = 5;
            }
            int i17 = i16;
            RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
            int iC = qy1.d.g().c(repairerConfigLocationPoiDrawer);
            q22.d dVar = q22.d.f332549a;
            if (iC == 1 || v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1) {
                dVar.c(cmVar.f101159d, null, 11, kw5Var, (64 & 16) != 0 ? true : true, (64 & 32) != 0 ? 15 : i17, (64 & 64) != 0, (64 & 128) != 0 ? false : false);
            } else {
                dVar.b(cmVar.f101159d, kw5Var, true, false, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
