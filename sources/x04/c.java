package x04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public abstract class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public d f419324a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f419325b;

    /* renamed from: c, reason: collision with root package name */
    public final String f419326c = b();

    /* JADX WARN: Removed duplicated region for block: B:43:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object h(x04.c r17, com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x04.c.h(x04.c, com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object a(SnsPublishLivePhotoItem snsPublishLivePhotoItem, Continuation continuation);

    public abstract String b();

    public abstract long c();

    public final void d(String msg) {
        SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        o.g(msg, "msg");
        m2.j(this.f419326c, hashCode() + ' ' + msg, null);
        SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
    }

    public final void e(String msg) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        o.g(msg, "msg");
        m2.j(this.f419326c, hashCode() + ' ' + msg, null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
    }

    public d f(d chain) {
        SnsMethodCalculate.markStartTimeMs("setNextChain", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        o.g(chain, "chain");
        d dVar = this.f419324a;
        if (dVar == null || ((c) dVar).f(chain) == null) {
            this.f419324a = chain;
        }
        SnsMethodCalculate.markEndTimeMs("setNextChain", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        return this;
    }

    public Object g(SnsPublishLivePhotoItem snsPublishLivePhotoItem, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("startWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        Object objH = h(this, snsPublishLivePhotoItem, continuation);
        SnsMethodCalculate.markEndTimeMs("startWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.chain.AbsSnsPublishLivePhotoDealChain");
        return objH;
    }
}
