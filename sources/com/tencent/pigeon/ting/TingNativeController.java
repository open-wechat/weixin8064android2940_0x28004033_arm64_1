package com.tencent.pigeon.ting;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.q;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.s;
import com.tencent.mm.plugin.appbrand.jsapi.wccoin.w;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import gl.d4;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.g;
import oh5.h;
import ph5.b0;

@Metadata(d1 = {"\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 \u00bc\u00012\u00020\u0001:\u0002\u00bc\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J2\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u00050\tH&J2\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H&J2\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H&J(\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000eH&J0\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0002H&J \u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH&J\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH&J\u0012\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H&J\"\u0010&\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u000eH&JN\u0010)\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u0004\u0012\u00020\u00050\tH&J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000eH&J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u000eH&J\u0012\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u000f\u001a\u00020\u000eH&JX\u00103\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\b\u00102\u001a\u0004\u0018\u00010\u000e2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u0004\u0012\u00020\u00050\tH&J\u0018\u00104\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000eH&J\u0018\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000eH&J,\u0010:\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u00072\b\u00108\u001a\u0004\u0018\u00010\u00072\u0006\u00109\u001a\u00020\u0002H&J\u0018\u0010;\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0002H&J*\u0010>\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010=\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H&J4\u0010@\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010=\u001a\u00020\u00022\b\u0010?\u001a\u0004\u0018\u00010\u000e2\u0006\u00109\u001a\u00020\u0002H&J\u0010\u0010A\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0007H&J\u0010\u0010B\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0007H&J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0007H&J\u0010\u0010D\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0007H&J6\u0010K\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00072\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020H2\u0006\u00109\u001a\u00020\u0002H&J\b\u0010L\u001a\u00020\u0005H&J\"\u0010M\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0004\u0012\u00020\u00050\tH&J\"\u0010O\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\n\u0012\u0004\u0012\u00020\u00050\tH&J*\u0010R\u001a\u00020\u00052\u0006\u0010P\u001a\u00020N2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\n\u0012\u0004\u0012\u00020\u00050\tH&J\b\u0010S\u001a\u00020\u0005H&J\u0012\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010T\u001a\u00020\u000eH&J \u0010X\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u0002H&J\u0018\u0010Z\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u000eH&J \u0010]\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020\u000eH&J\b\u0010^\u001a\u00020\u0005H&J\b\u0010_\u001a\u00020\u0005H&J\u0018\u0010`\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0002H&J\u0018\u0010c\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010b\u001a\u00020aH&J8\u0010f\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020\u00182\u0006\u0010e\u001a\u00020\u0002H&J\"\u0010h\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J\"\u0010i\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J\b\u0010j\u001a\u00020\u0005H&J\"\u0010k\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J\b\u0010l\u001a\u00020\u0005H&J\b\u0010m\u001a\u00020\u0002H&J\b\u0010n\u001a\u00020\u000eH&J\u0010\u0010p\u001a\u00020\u00182\u0006\u0010o\u001a\u00020\u000eH&J\u0010\u0010q\u001a\u00020\u00182\u0006\u0010o\u001a\u00020\u000eH&J\b\u0010r\u001a\u00020\u0005H&J\u0012\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u001e\u0010v\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010E2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u000e0EH&J\u0010\u0010w\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0002H&J\u0010\u0010y\u001a\u00020\u00052\u0006\u0010x\u001a\u00020\u0018H&J.\u0010{\u001a\u00020\u00052\b\u0010z\u001a\u0004\u0018\u00010\u000e2\u001a\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010 0\n\u0012\u0004\u0012\u00020\u00050\tH&J\n\u0010|\u001a\u0004\u0018\u00010 H&J,\u0010}\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010 0\n\u0012\u0004\u0012\u00020\u00050\tH&J\u0010\u0010\u007f\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u0018H&J\u0012\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010\u0080\u0001\u001a\u00020\u0002H&J\u0012\u0010\u0083\u0001\u001a\u00020\u00052\u0007\u0010\u0082\u0001\u001a\u00020\u0018H&J\t\u0010\u0084\u0001\u001a\u00020\u0018H&J\u0012\u0010\u0086\u0001\u001a\u00020\u00052\u0007\u0010\u0085\u0001\u001a\u00020\u0018H&J\u0011\u0010\u0087\u0001\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000eH&J\n\u0010\u0089\u0001\u001a\u00030\u0088\u0001H&J\u001a\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010T\u001a\u00020\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\u000eH&J\u001a\u0010\u008c\u0001\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\u000eH&J+\u0010\u008e\u0001\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e2\u0007\u0010\u008d\u0001\u001a\u00020\u0018H&J\u0011\u0010\u008d\u0001\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u000eH&J?\u0010\u0093\u0001\u001a\u00020\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u000e2\u0007\u0010\u0090\u0001\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020\u000e2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u0092\u0001\u001a\u00020\u0018H&J+\u0010\u0094\u0001\u001a\u00020\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u000e2\u0007\u0010\u0090\u0001\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020\u000eH&J\u001a\u0010\u0096\u0001\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00072\u0007\u0010\u0095\u0001\u001a\u00020\u0018H&J\u001a\u0010\u0098\u0001\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00072\u0007\u0010\u0097\u0001\u001a\u00020\u0002H&J5\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u00072\u0007\u0010\u009a\u0001\u001a\u00020\u00182\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J*\u0010\u009f\u0001\u001a\u00020\u00052\u0007\u0010\u009c\u0001\u001a\u00020\u00022\u0016\u0010\u009e\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u009d\u0001H&J5\u0010\u00a2\u0001\u001a\u00020\u00052\u0007\u0010\u00a0\u0001\u001a\u00020\u00022\u0007\u0010\u00a1\u0001\u001a\u00020\u00022\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u0004\u0012\u00020\u00050\tH&J#\u0010\u00a3\u0001\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0004\u0012\u00020\u00050\tH&J,\u0010\u00a5\u0001\u001a\u00020\u00052\u0007\u0010\u00a4\u0001\u001a\u00020\u000e2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0004\u0012\u00020\u00050\tH&J\u0012\u0010\u00a7\u0001\u001a\u00020\u00052\u0007\u0010\u00a6\u0001\u001a\u00020\u000eH&J#\u0010\u00a8\u0001\u001a\u00020\u00052\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J,\u0010\u00aa\u0001\u001a\u00020\u00052\u0007\u0010\u00a9\u0001\u001a\u00020\u00072\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J,\u0010\u00ab\u0001\u001a\u00020\u00052\u0007\u0010\u00a9\u0001\u001a\u00020\u00072\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0\n\u0012\u0004\u0012\u00020\u00050\tH&J,\u0010\u00af\u0001\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010\u00ac\u0001\u001a\u00020\u000e2\u0007\u0010\u00ad\u0001\u001a\u00020\u000e2\u0007\u0010\u00ae\u0001\u001a\u00020\u0007H&JA\u0010\u00b6\u0001\u001a\u00020\u00052\u0007\u0010\u00b0\u0001\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u00b1\u0001\u001a\u00020\u00182\u0007\u0010\u00b2\u0001\u001a\u00020\u00182\n\u0010\u00b4\u0001\u001a\u0005\u0018\u00010\u00b3\u00012\u0007\u0010\u00b5\u0001\u001a\u00020\u0018H&JA\u0010\u00b8\u0001\u001a\u00020\u00052\r\u0010\u00b7\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0E2\u0007\u0010\u00b1\u0001\u001a\u00020\u00182\u001e\u0010\f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0E0\n\u0012\u0004\u0012\u00020\u00050\tH&J\u001d\u0010\u00b9\u0001\u001a\u00020\u00052\t\u0010\u00b7\u0001\u001a\u0004\u0018\u00010\u000e2\u0007\u0010\u00b1\u0001\u001a\u00020\u0018H&J,\u0010\u00bb\u0001\u001a\u00020\u00052\u0007\u0010\u00ba\u0001\u001a\u00020\u00182\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u0004\u0012\u00020\u00050\tH&\u00a8\u0006\u00bd\u0001\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/pigeon/ting/TingNativeController;", "", "", "preloadMiniProgramType", "preloadScene", "Loh5/f0;", "preloadMiniProgram", "", "adSchemeInfo", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/tencent/pigeon/ting/TingADResult;", "callback", "openAD", "", d4.COL_USERNAME, "tabType", "requestScene", TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "followScene", "gotoFinderAccountProfile", "gotoFinderAccountProfileHalfPage", "tid", "nonceId", "", "needGetRelatedList", "sessionId", "gotoFinderDetail", "startTimeMsk", "gotoFinderDetailWithStartTime", "gotoFinderFeed", "gotoFinderLive", "Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "contactInfo", "gotoFinderMyProfileAudioTab", "userName", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "sceneNote", "gotoBusinessAccountProfile", "isCancel", "tingItemData", "followFinderAccount", "url", "gotoBusinessArticle", "goToProfile", "categoryId", "goToMusicChatroom", "Lcom/tencent/pigeon/ting/TingBrandContactInfo;", "getBrandContactInfo", "reportInfo", "finderBuffer", "followBrandAccount", "quickShareTingItem", "itemData", "quickShareCategoryItem", "commentInfo", "categoryItem", "shareScene", "shareTingItem", "shareCategoryItem", "listenItem", "listenCount", "shareTingChatRoom", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "shareTingChatRoomForward", "canShowHandOffOpenCommandItem", "sendHandOffOpenCommand", "openByOtherApp", "saveLocalFile", "", "Lcom/tencent/pigeon/ting/LyricItem;", "lyricItems", "", "beginTime", "endTime", "shareLyric", "markPlayTaskInFullScreenPlayerMode", "selectLocalImage", "Lcom/tencent/pigeon/ting/SelectLocalPhotoResult;", "selectLocalPhoto", "localPhotoResult", "Lcom/tencent/pigeon/ting/UploadLocalPhotoResult;", "uploadLocalPhoto", "openFinderAudioMinePage", "appId", "Lcom/tencent/pigeon/ting/ThirdAppInfo;", "get3rdAppInfo", "fromSource", "open3rdAppWithTingItem", "mid", "goToQQMusicPayment", ConstantsKinda.INTENT_LITEAPP_PATH, "query", "goToLiteApp", "goToShakeViewController", "gotoTingSettingPage", "goToWebPage", "Lcom/tencent/pigeon/ting/OpenWebPageInfo;", "openInfo", "openWebPage", "noReLaunch", "debugMode", "openWeApp", "Lcom/tencent/pigeon/ting/AsyncResult;", "scan", "startRecognizeSong", "stopRecognizeSong", "startVoiceInput", "stopVoiceInput", "getIdentityType", "getWxUsername", "sourceId", "hasAddedInFavDB", "deleteFavBySourceId", "hybridOpenAudioMine", "Lcom/tencent/pigeon/ting/TingUserContactInfo;", "getContactInfo", "hashUsernames", "getContactInfoFromHash", "destroyAndReopenTingMiniProgram", "isPersonalizedRecommend", "updatePersonalizedRecommend", "tipsWording", "goToCreateFinderAccount", "getFinderAccountInfo", "getFinderContactInfo", "allow", "allowRotate", "orientation", "setOnceOrientation", "value", "inPlayer", "showAudioRedDot", "show", "setShowAudioRedDot", "showHalfScreenWebView", "Lcom/tencent/pigeon/ting/TingPoiInfo;", "getPoiInfo", "scheme", "isAppInstalled", "launchApplication", "gotoAppInstallPage", "launchApplicationWithUrl", "liteAppType", WxaLiteAppInfo.KEY_PAGE, "minVer", "isTransparent", "openLiteApp", "prepareLiteApp", "isLike", "onPlayerLike", "action", "onPlayerAction", "tingBypassBuffer", "addOrRevert", "addOrRevertBlackList", "event", "", "params", "onTingCommonEvent", "minTimeInSecond", "maxTimeInSecond", b3.NAME, j3.NAME, "localFilePath", "uploadRecordFileToCdn", TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, "onCommonHalfScreenGoDetailClick", w.NAME, "param", s.NAME, q.NAME, "nickname", "headImgUrl", "listenBypassBuffer", "showFansHalfProfile", "listenItemData", "music", "cancel", "Lcom/tencent/pigeon/ting/TingStarSnapInfo;", "snapInfo", "closeTingApp", "addToStar", "listenId", "containsInStar", "updateCurrentMultiTaskId", "keepScreenOn", "setWindowKeepScreenOn", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface TingNativeController {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R#\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/ting/TingNativeController$Companion;", "", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/pigeon/ting/TingNativeController;", ProviderConstants.API_PATH, "", "messageChannelSuffix", "Loh5/f0;", "setUp", "Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Loh5/g;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "<init>", "()V", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final g codec = h.a(TingNativeController$Companion$codec$2.INSTANCE);

        private Companion() {
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, TingNativeController tingNativeController, String str, int i16, Object obj) {
            if ((i16 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, tingNativeController, str);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final TingNativeController tingNativeController, String messageChannelSuffix) {
            o.g(binaryMessenger, "binaryMessenger");
            o.g(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.preloadMiniProgram" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$1$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue2 = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.preloadMiniProgram(jLongValue, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openAD" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$2$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/TingADResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$2$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m265invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m265invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((TingADResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        tingNativeController.openAD(bArr, jLongValue, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderAccountProfile" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$3$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        long j17 = jLongValue2;
                        String str2 = (String) list.get(3);
                        Object obj5 = list.get(4);
                        if (obj5 instanceof Integer) {
                            jLongValue3 = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj5).longValue();
                        }
                        try {
                            tingNativeController.gotoFinderAccountProfile(str, j16, j17, str2, jLongValue3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderAccountProfileHalfPage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$4$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        long j17 = jLongValue2;
                        String str2 = (String) list.get(3);
                        Object obj5 = list.get(4);
                        if (obj5 instanceof Integer) {
                            jLongValue3 = ((Number) obj5).intValue();
                        } else {
                            o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue3 = ((Long) obj5).longValue();
                        }
                        try {
                            tingNativeController.gotoFinderAccountProfileHalfPage(str, j16, j17, str2, jLongValue3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderDetail" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$5$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.gotoFinderDetail(str, str2, zBooleanValue, (String) obj5);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderDetailWithStartTime" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$6$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj5;
                        Object obj6 = list.get(4);
                        if (obj6 instanceof Integer) {
                            jLongValue = ((Number) obj6).intValue();
                        } else {
                            o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj6).longValue();
                        }
                        try {
                            tingNativeController.gotoFinderDetailWithStartTime(str, str2, zBooleanValue, str3, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderFeed" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$7$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.gotoFinderFeed(str, str2, (String) obj4);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderLive" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$8$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.gotoFinderLive(str, (String) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoFinderMyProfileAudioTab" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$9$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        try {
                            tingNativeController.gotoFinderMyProfileAudioTab((TingFinderContactInfo) ((List) obj).get(0));
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoBusinessAccountProfile" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$10$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.gotoBusinessAccountProfile(str, jLongValue, (String) list.get(2));
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.followFinderAccount" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$11$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$11$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m263invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m263invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((Boolean) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        byte[] bArr = (byte[]) list.get(2);
                        Object obj4 = list.get(3);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        tingNativeController.followFinderAccount(str, zBooleanValue, bArr, jLongValue, (String) list.get(4), new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoBusinessArticle" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$12$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.gotoBusinessArticle((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToProfile" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$13$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.goToProfile((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToMusicChatroom" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$14$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.goToMusicChatroom((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getBrandContactInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$15$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(tingNativeController.getBrandContactInfo((String) obj2));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.followBrandAccount" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$16$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$16$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m264invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m264invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((Boolean) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        tingNativeController.followBrandAccount(str, zBooleanValue, jLongValue, (String) list.get(3), (String) list.get(4), (String) list.get(5), new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.quickShareTingItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$17$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.quickShareTingItem(bArr, (String) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.quickShareCategoryItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$18$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.quickShareCategoryItem(bArr, (String) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.shareTingItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$19$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        byte[] bArr2 = (byte[]) list.get(1);
                        byte[] bArr3 = (byte[]) list.get(2);
                        Object obj3 = list.get(3);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.shareTingItem(bArr, bArr2, bArr3, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.shareCategoryItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$20$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.shareCategoryItem(bArr, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.shareTingChatRoom" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$21$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        byte[] bArr2 = (byte[]) list.get(1);
                        Object obj3 = list.get(2);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj4 = list.get(3);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        try {
                            tingNativeController.shareTingChatRoom(bArr, bArr2, j16, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.shareTingChatRoomForward" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$22$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        byte[] bArr2 = (byte[]) list.get(1);
                        Object obj3 = list.get(2);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        String str = (String) list.get(3);
                        Object obj4 = list.get(4);
                        if (obj4 instanceof Integer) {
                            jLongValue2 = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj4).longValue();
                        }
                        try {
                            tingNativeController.shareTingChatRoomForward(bArr, bArr2, j16, str, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.canShowHandOffOpenCommandItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$23$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(tingNativeController.canShowHandOffOpenCommandItem((byte[]) obj2)));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.sendHandOffOpenCommand" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$24$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            tingNativeController.sendHandOffOpenCommand((byte[]) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel24.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel25 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openByOtherApp" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel25.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$25$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            tingNativeController.openByOtherApp((byte[]) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel25.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel26 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.saveLocalFile" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel26.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$26$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            tingNativeController.saveLocalFile((byte[]) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel26.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel27 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.shareLyric" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel27.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$27$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.pigeon.ting.LyricItem>");
                        List<LyricItem> list2 = (List) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue = ((Double) obj4).doubleValue();
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue2 = ((Double) obj5).doubleValue();
                        Object obj6 = list.get(4);
                        if (obj6 instanceof Integer) {
                            jLongValue = ((Number) obj6).intValue();
                        } else {
                            o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj6).longValue();
                        }
                        try {
                            tingNativeController.shareLyric(bArr, list2, dDoubleValue, dDoubleValue2, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel27.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel28 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.markPlayTaskInFullScreenPlayerMode" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel28.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$28$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.markPlayTaskInFullScreenPlayerMode();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel28.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel29 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.selectLocalImage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel29.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$29$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$29$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m266invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m266invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((byte[]) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.selectLocalImage(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel29.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel30 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.selectLocalPhoto" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel30.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$30$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/SelectLocalPhotoResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$30$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m267invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m267invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((SelectLocalPhotoResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.selectLocalPhoto(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel30.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel31 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.uploadLocalPhoto" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel31.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$31$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/UploadLocalPhotoResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$31$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m268invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m268invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((UploadLocalPhotoResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type com.tencent.pigeon.ting.SelectLocalPhotoResult");
                        tingNativeController.uploadLocalPhoto((SelectLocalPhotoResult) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel31.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel32 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openFinderAudioMinePage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel32.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$32$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.openFinderAudioMinePage();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel32.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel33 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.get3rdAppInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel33.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$33$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(tingNativeController.get3rdAppInfo((String) obj2));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel33.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel34 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.open3rdAppWithTingItem" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel34.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$34$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj3;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        try {
                            tingNativeController.open3rdAppWithTingItem(str, bArr, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel34.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel35 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToQQMusicPayment" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel35.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$35$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.goToQQMusicPayment(str, (String) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel35.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel36 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToLiteApp" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel36.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$36$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.goToLiteApp(str, str2, (String) obj4);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel36.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel37 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToShakeViewController" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel37.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$37$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.goToShakeViewController();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel37.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel38 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoTingSettingPage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel38.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$38$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.gotoTingSettingPage();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel38.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel39 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToWebPage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel39.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$39$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.goToWebPage(str, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel39.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel40 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openWebPage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel40.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$40$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type com.tencent.pigeon.ting.OpenWebPageInfo");
                        try {
                            tingNativeController.openWebPage(str, (OpenWebPageInfo) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel40.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel41 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openWeApp" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel41.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$41$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        if (obj4 instanceof Integer) {
                            jLongValue = ((Number) obj4).intValue();
                        } else {
                            o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj4).longValue();
                        }
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj5;
                        Object obj6 = list.get(4);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                        Object obj7 = list.get(5);
                        if (obj7 instanceof Integer) {
                            jLongValue2 = ((Number) obj7).intValue();
                        } else {
                            o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj7).longValue();
                        }
                        try {
                            tingNativeController.openWeApp(str, str2, jLongValue, str3, zBooleanValue, jLongValue2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel41.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel42 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.scan" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel42.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$42$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$42$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m269invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m269invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.scan(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel42.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel43 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.startRecognizeSong" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel43.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$43$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$43$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m270invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m270invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.startRecognizeSong(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel43.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel44 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.stopRecognizeSong" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel44.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$44$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.stopRecognizeSong();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel44.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel45 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.startVoiceInput" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel45.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$45$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$45$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m271invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m271invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.startVoiceInput(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel45.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel46 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.stopVoiceInput" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel46.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$46$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.stopVoiceInput();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel46.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel47 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getIdentityType" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel47.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$47$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Long.valueOf(tingNativeController.getIdentityType()));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel47.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel48 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getWxUsername" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel48.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$48$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(tingNativeController.getWxUsername());
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel48.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel49 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.hasAddedInFavDB" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel49.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$49$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(tingNativeController.hasAddedInFavDB((String) obj2)));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel49.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel50 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.deleteFavBySourceId" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel50.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$50$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(tingNativeController.deleteFavBySourceId((String) obj2)));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel50.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel51 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.hybridOpenAudioMine" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel51.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$51$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            tingNativeController.hybridOpenAudioMine();
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel51.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel52 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getContactInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel52.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$52$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(tingNativeController.getContactInfo((String) obj2));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel52.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel53 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getContactInfoFromHash" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel53.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$53$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        try {
                            listWrapError = b0.c(tingNativeController.getContactInfoFromHash((List) obj2));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel53.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel54 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.destroyAndReopenTingMiniProgram" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel54.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$54$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            tingNativeController.destroyAndReopenTingMiniProgram(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel54.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel55 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.updatePersonalizedRecommend" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel55.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$55$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.updatePersonalizedRecommend(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel55.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel56 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.goToCreateFinderAccount" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel56.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$56$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$56$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m272invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m272invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((TingFinderContactInfo) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        tingNativeController.goToCreateFinderAccount((String) ((List) obj).get(0), new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel56.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel57 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getFinderAccountInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel57.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$57$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(tingNativeController.getFinderAccountInfo());
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel57.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel58 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getFinderContactInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel58.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$58$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$58$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m273invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m273invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((TingFinderContactInfo) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        tingNativeController.getFinderContactInfo((String) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel58.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel59 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.allowRotate" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel59.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$59$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.allowRotate(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel59.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel60 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.setOnceOrientation" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel60.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$60$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            tingNativeController.setOnceOrientation(jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel60.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel61 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.inPlayer" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel61.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$61$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.inPlayer(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel61.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel62 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.showAudioRedDot" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel62.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$62$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(tingNativeController.showAudioRedDot()));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel62.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel63 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.setShowAudioRedDot" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel63.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$63$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.setShowAudioRedDot(((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel63.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel64 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.showHalfScreenWebView" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel64.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$64$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.showHalfScreenWebView((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel64.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel65 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getPoiInfo" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel65.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$65$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        try {
                            listWrapError = b0.c(tingNativeController.getPoiInfo());
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel65.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel66 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.isAppInstalled" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel66.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$66$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            listWrapError = b0.c(Boolean.valueOf(tingNativeController.isAppInstalled(str, (String) obj3)));
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel66.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel67 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.launchApplication" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel67.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$67$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.launchApplication(str, (String) obj3);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel67.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel68 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.launchApplicationWithUrl" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel68.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$68$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj4;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.launchApplicationWithUrl(str, str2, str3, ((Boolean) obj5).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel68.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel69 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.gotoAppInstallPage" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel69.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$69$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.gotoAppInstallPage((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel69.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel70 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.openLiteApp" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel70.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$70$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj4;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj5;
                        String str4 = (String) list.get(4);
                        Object obj6 = list.get(5);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.openLiteApp(j16, str, str2, str3, str4, ((Boolean) obj6).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel70.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel71 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.prepareLiteApp" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel71.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$71$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj4;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.prepareLiteApp(j16, str, str2, (String) obj5);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel71.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel72 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.onPlayerLike" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel72.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$72$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.onPlayerLike(bArr, ((Boolean) obj3).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel72.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel73 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.onPlayerAction" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel73.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$73$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        try {
                            tingNativeController.onPlayerAction(bArr, jLongValue);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel73.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel74 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.addOrRevertBlackList" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel74.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$74$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$74$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m274invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m274invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        tingNativeController.addOrRevertBlackList((byte[]) obj2, zBooleanValue, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel74.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel75 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.onTingCommonEvent" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel75.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$75$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        try {
                            tingNativeController.onTingCommonEvent(jLongValue, (Map) list.get(1));
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel75.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel76 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.startRecord" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel76.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$76$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$76$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m275invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m275invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((Boolean) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        long jLongValue2;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        if (obj2 instanceof Integer) {
                            jLongValue = ((Number) obj2).intValue();
                        } else {
                            o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj2).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue2 = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue2 = ((Long) obj3).longValue();
                        }
                        tingNativeController.startRecord(j16, jLongValue2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel76.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel77 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.stopRecord" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel77.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$77$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$77$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m276invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m276invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((byte[]) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.stopRecord(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel77.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel78 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.uploadRecordFileToCdn" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel78.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$78$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$78$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m277invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m277invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((byte[]) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        tingNativeController.uploadRecordFileToCdn((String) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel78.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel79 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.onCommonHalfScreenGoDetailClick" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel79.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$79$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        try {
                            tingNativeController.onCommonHalfScreenGoDetailClick((String) obj2);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel79.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel80 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.getWCCoinBalance" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel80.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$80$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$80$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m278invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m278invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        tingNativeController.getWCCoinBalance(new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel80.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel81 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.consumeWCCoin" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel81.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$81$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$81$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m279invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m279invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        tingNativeController.consumeWCCoin((byte[]) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel81.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel82 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.buyWCCoin" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel82.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$82$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/tencent/pigeon/ting/AsyncResult;", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$82$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m280invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m280invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((AsyncResult) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        tingNativeController.buyWCCoin((byte[]) obj2, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel82.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel83 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.showFansHalfProfile" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel83.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$83$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj3;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj4;
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.ByteArray");
                        try {
                            tingNativeController.showFansHalfProfile(str, str2, str3, (byte[]) obj5);
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel83.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel84 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.addToStar" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel84.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$84$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        long jLongValue;
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        Object obj3 = list.get(1);
                        if (obj3 instanceof Integer) {
                            jLongValue = ((Number) obj3).intValue();
                        } else {
                            o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                            jLongValue = ((Long) obj3).longValue();
                        }
                        long j16 = jLongValue;
                        Object obj4 = list.get(2);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        Object obj5 = list.get(3);
                        o.e(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                        TingStarSnapInfo tingStarSnapInfo = (TingStarSnapInfo) list.get(4);
                        Object obj6 = list.get(5);
                        o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.addToStar(bArr, j16, zBooleanValue, zBooleanValue2, tingStarSnapInfo, ((Boolean) obj6).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel84.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel85 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.containsInStar" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel85.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$85$1

                    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Result;", "", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$85$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m281invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m281invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((List) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj2 = list.get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        Object obj3 = list.get(1);
                        o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        tingNativeController.containsInStar((List) obj2, zBooleanValue, new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel85.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel86 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.updateCurrentMultiTaskId" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel86.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$86$1
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        List listWrapError;
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        String str = (String) list.get(0);
                        Object obj2 = list.get(1);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        try {
                            tingNativeController.updateCurrentMultiTaskId(str, ((Boolean) obj2).booleanValue());
                            listWrapError = b0.c(null);
                        } catch (Throwable th6) {
                            listWrapError = TingPigeonKt.wrapError(th6);
                        }
                        reply.reply(listWrapError);
                    }
                });
            } else {
                basicMessageChannel86.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel87 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.mm_auto_gen.TingNativeController.setWindowKeepScreenOn" + strConcat, getCodec());
            if (tingNativeController != null) {
                basicMessageChannel87.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$87$1

                    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "", "result", "Loh5/f0;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    /* renamed from: com.tencent.pigeon.ting.TingNativeController$Companion$setUp$87$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
                        final /* synthetic */ BasicMessageChannel.Reply<Object> $reply;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicMessageChannel.Reply<Object> reply) {
                            super(1);
                            this.$reply = reply;
                        }

                        @Override // di5.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m282invoke(((Result) obj).getValue());
                            return f0.f319900a;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m282invoke(Object obj) {
                            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
                            if (thM314exceptionOrNullimpl != null) {
                                this.$reply.reply(TingPigeonKt.wrapError(thM314exceptionOrNullimpl));
                                return;
                            }
                            if (Result.m317isFailureimpl(obj)) {
                                obj = null;
                            }
                            this.$reply.reply(TingPigeonKt.wrapResult((Boolean) obj));
                        }
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply<Object> reply) {
                        o.g(reply, "reply");
                        o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        tingNativeController.setWindowKeepScreenOn(((Boolean) obj2).booleanValue(), new AnonymousClass1(reply));
                    }
                });
            } else {
                basicMessageChannel87.setMessageHandler(null);
            }
        }
    }

    void addOrRevertBlackList(byte[] bArr, boolean z16, l lVar);

    void addToStar(byte[] bArr, long j16, boolean z16, boolean z17, TingStarSnapInfo tingStarSnapInfo, boolean z18);

    void allowRotate(boolean z16);

    void buyWCCoin(byte[] bArr, l lVar);

    boolean canShowHandOffOpenCommandItem(byte[] tingItemData);

    void consumeWCCoin(byte[] bArr, l lVar);

    void containsInStar(List<String> list, boolean z16, l lVar);

    boolean deleteFavBySourceId(String sourceId);

    void destroyAndReopenTingMiniProgram(long j16);

    void followBrandAccount(String str, boolean z16, long j16, String str2, String str3, String str4, l lVar);

    void followFinderAccount(String str, boolean z16, byte[] bArr, long j16, String str2, l lVar);

    ThirdAppInfo get3rdAppInfo(String appId);

    TingBrandContactInfo getBrandContactInfo(String username);

    TingUserContactInfo getContactInfo(String username);

    List<TingUserContactInfo> getContactInfoFromHash(List<String> hashUsernames);

    TingFinderContactInfo getFinderAccountInfo();

    void getFinderContactInfo(String str, l lVar);

    long getIdentityType();

    TingPoiInfo getPoiInfo();

    void getWCCoinBalance(l lVar);

    String getWxUsername();

    void goToCreateFinderAccount(String str, l lVar);

    void goToLiteApp(String str, String str2, String str3);

    void goToMusicChatroom(String str);

    void goToProfile(String str);

    void goToQQMusicPayment(String str, String str2);

    void goToShakeViewController();

    void goToWebPage(String str, long j16);

    void gotoAppInstallPage(String str);

    void gotoBusinessAccountProfile(String str, long j16, String str2);

    void gotoBusinessArticle(String str);

    void gotoFinderAccountProfile(String str, long j16, long j17, String str2, long j18);

    void gotoFinderAccountProfileHalfPage(String str, long j16, long j17, String str2, long j18);

    void gotoFinderDetail(String str, String str2, boolean z16, String str3);

    void gotoFinderDetailWithStartTime(String str, String str2, boolean z16, String str3, long j16);

    void gotoFinderFeed(String str, String str2, String str3);

    void gotoFinderLive(String str, String str2);

    void gotoFinderMyProfileAudioTab(TingFinderContactInfo tingFinderContactInfo);

    void gotoTingSettingPage();

    boolean hasAddedInFavDB(String sourceId);

    void hybridOpenAudioMine();

    void inPlayer(boolean z16);

    boolean isAppInstalled(String appId, String scheme);

    void launchApplication(String str, String str2);

    void launchApplicationWithUrl(String str, String str2, String str3, boolean z16);

    void markPlayTaskInFullScreenPlayerMode();

    void onCommonHalfScreenGoDetailClick(String str);

    void onPlayerAction(byte[] bArr, long j16);

    void onPlayerLike(byte[] bArr, boolean z16);

    void onTingCommonEvent(long j16, Map<String, ? extends Object> map);

    void open3rdAppWithTingItem(String str, byte[] bArr, long j16);

    void openAD(byte[] bArr, long j16, l lVar);

    void openByOtherApp(byte[] bArr);

    void openFinderAudioMinePage();

    void openLiteApp(long j16, String str, String str2, String str3, String str4, boolean z16);

    void openWeApp(String str, String str2, long j16, String str3, boolean z16, long j17);

    void openWebPage(String str, OpenWebPageInfo openWebPageInfo);

    void preloadMiniProgram(long j16, long j17);

    void prepareLiteApp(long j16, String str, String str2, String str3);

    void quickShareCategoryItem(byte[] bArr, String str);

    void quickShareTingItem(byte[] bArr, String str);

    void saveLocalFile(byte[] bArr);

    void scan(l lVar);

    void selectLocalImage(l lVar);

    void selectLocalPhoto(l lVar);

    void sendHandOffOpenCommand(byte[] bArr);

    void setOnceOrientation(long j16);

    void setShowAudioRedDot(boolean z16);

    void setWindowKeepScreenOn(boolean z16, l lVar);

    void shareCategoryItem(byte[] bArr, long j16);

    void shareLyric(byte[] bArr, List<LyricItem> list, double d16, double d17, long j16);

    void shareTingChatRoom(byte[] bArr, byte[] bArr2, long j16, long j17);

    void shareTingChatRoomForward(byte[] bArr, byte[] bArr2, long j16, String str, long j17);

    void shareTingItem(byte[] bArr, byte[] bArr2, byte[] bArr3, long j16);

    boolean showAudioRedDot();

    void showFansHalfProfile(String str, String str2, String str3, byte[] bArr);

    void showHalfScreenWebView(String str);

    void startRecognizeSong(l lVar);

    void startRecord(long j16, long j17, l lVar);

    void startVoiceInput(l lVar);

    void stopRecognizeSong();

    void stopRecord(l lVar);

    void stopVoiceInput();

    void updateCurrentMultiTaskId(String str, boolean z16);

    void updatePersonalizedRecommend(boolean z16);

    void uploadLocalPhoto(SelectLocalPhotoResult selectLocalPhotoResult, l lVar);

    void uploadRecordFileToCdn(String str, l lVar);
}
