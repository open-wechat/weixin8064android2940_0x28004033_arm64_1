package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes2.dex */
public final class x extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f114106a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MegaVideoFlowLoader megaVideoFlowLoader) {
        super(megaVideoFlowLoader, false, 1, null);
        this.f114106a = megaVideoFlowLoader;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x03b3 A[Catch: all -> 0x0479, TryCatch #0 {, blocks: (B:150:0x0375, B:152:0x037b, B:153:0x0380, B:155:0x0386, B:162:0x0398, B:166:0x03a1, B:167:0x03ad, B:169:0x03b3, B:171:0x03c6, B:172:0x03ca, B:174:0x03d6, B:175:0x03db, B:177:0x03e1, B:182:0x03f0, B:180:0x03ec, B:183:0x041f, B:185:0x0426, B:186:0x0432, B:188:0x0438, B:193:0x0447, B:191:0x0443, B:158:0x0391), top: B:240:0x0375 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03d6 A[Catch: all -> 0x0479, TryCatch #0 {, blocks: (B:150:0x0375, B:152:0x037b, B:153:0x0380, B:155:0x0386, B:162:0x0398, B:166:0x03a1, B:167:0x03ad, B:169:0x03b3, B:171:0x03c6, B:172:0x03ca, B:174:0x03d6, B:175:0x03db, B:177:0x03e1, B:182:0x03f0, B:180:0x03ec, B:183:0x041f, B:185:0x0426, B:186:0x0432, B:188:0x0438, B:193:0x0447, B:191:0x0443, B:158:0x0391), top: B:240:0x0375 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x041f A[Catch: all -> 0x0479, TryCatch #0 {, blocks: (B:150:0x0375, B:152:0x037b, B:153:0x0380, B:155:0x0386, B:162:0x0398, B:166:0x03a1, B:167:0x03ad, B:169:0x03b3, B:171:0x03c6, B:172:0x03ca, B:174:0x03d6, B:175:0x03db, B:177:0x03e1, B:182:0x03f0, B:180:0x03ec, B:183:0x041f, B:185:0x0426, B:186:0x0432, B:188:0x0438, B:193:0x0447, B:191:0x0443, B:158:0x0391), top: B:240:0x0375 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0274 A[Catch: all -> 0x02ae, TryCatch #1 {, blocks: (B:68:0x01e4, B:69:0x01ed, B:71:0x01f3, B:73:0x01fb, B:74:0x01ff, B:75:0x020c, B:77:0x0212, B:79:0x021d, B:84:0x022c, B:87:0x0235, B:100:0x0298, B:102:0x02a0, B:103:0x02a9, B:90:0x0258, B:91:0x025d, B:93:0x0263, B:96:0x026e, B:99:0x0274), top: B:241:0x01e4 }] */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.x0 merge(java.util.List r23, int r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.x.merge(java.util.List, int, java.lang.Object):com.tencent.mm.plugin.finder.feed.model.internal.x0");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        return super.mergeDataAndNotify(i16, list, z16, obj);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInit(IResponse response, di5.l lVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(response, "response");
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            m2.j(this.f114106a.getF116508d(), "(Debug)mergeInit response=" + response, null);
        }
        super.mergeInit(response, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(response, "response");
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            m2.j(this.f114106a.getF116508d(), "(Debug)mergeLoadMore response=" + response, null);
        }
        super.mergeLoadMore(response, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(response, "response");
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            m2.j(this.f114106a.getF116508d(), "(Debug)mergeRefresh response=" + response, null);
        }
        super.mergeRefresh(response, lVar);
    }
}
