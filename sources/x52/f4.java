package x52;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f4 f420200d = new f4();

    public f4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(com.tencent.mm.plugin.appbrand.jsapi.pay.h0.CTRL_INDEX, "\u4e3b\u64ad\u5f00\u64ad\u5f31\u7f51\u6d4b\u901f\u9608\u503c", null);
        aVar.a("FINDER_LIVE_ANCHOR_NET_SPEED_TEST_THRESHOLD", ph5.c0.i(60, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.pay.h0.CTRL_INDEX), 6000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)), ph5.c0.i("60kbps", "680kbps", "6000kbps", "60000kbps"));
        return aVar;
    }
}
