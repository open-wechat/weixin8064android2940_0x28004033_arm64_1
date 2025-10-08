package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f100447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f100448b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f100449c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f100450d;

    public b(sf2.j5 j5Var, d dVar, int i16, View view) {
        this.f100447a = j5Var;
        this.f100448b = dVar;
        this.f100449c = i16;
        this.f100450d = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r7) throws org.json.JSONException {
        /*
            r6 = this;
            com.tencent.mm.modelbase.f r7 = (com.tencent.mm.modelbase.f) r7
            r0 = 0
            if (r7 == 0) goto L6d
            int r1 = r7.f66520a
            if (r1 != 0) goto L6e
            int r1 = r7.f66521b
            if (r1 != 0) goto L6e
            com.tencent.mm.protobuf.f r1 = r7.f66523d
            wq4.wz0 r1 = (wq4.wz0) r1
            r2 = 2
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderObject r1 = (com.tencent.mm.protocal.protobuf.FinderObject) r1
            sf2.j5 r3 = r6.f100447a
            if (r1 == 0) goto L26
            r4 = r3
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r4
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = r4.getFeedObject()
            r4.setFeedObject(r1)
        L26:
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r3.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r1.getFeedObject()
            wq4.zd2 r1 = r1.getObject_extend()
            r4 = 0
            if (r1 == 0) goto L49
            r5 = 44
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r5)
            wq4.bz3 r1 = (wq4.bz3) r1
            if (r1 == 0) goto L49
            boolean r1 = r1.getBoolean(r2)
            r2 = 1
            if (r1 != r2) goto L49
            goto L4a
        L49:
            r2 = r4
        L4a:
            com.tencent.mm.plugin.finder.feed.d r1 = r6.f100448b
            if (r2 == 0) goto L5d
            java.lang.String r2 = r1.f100661w
            java.lang.String r4 = "[checkLiveStatusAndEnterTimeLine] live end v1"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            int r0 = r6.f100449c
            android.view.View r2 = r6.f100450d
            r1.Q(r3, r0, r2)
            goto L6e
        L5d:
            java.lang.String r2 = r1.f100661w
            java.lang.String r3 = "[checkLiveStatusAndEnterTimeLine] live end v2"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            r0 = 2131762452(0x7f101d14, float:1.9155981E38)
            com.tencent.mm.ui.MMActivity r1 = r1.f101159d
            tw4.e1.i(r1, r0, r4)
            goto L6e
        L6d:
            r7 = r0
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b.call(java.lang.Object):java.lang.Object");
    }
}
