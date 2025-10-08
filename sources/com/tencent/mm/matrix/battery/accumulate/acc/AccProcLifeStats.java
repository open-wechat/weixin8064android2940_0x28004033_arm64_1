package com.tencent.mm.matrix.battery.accumulate.acc;

import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dh.f2;
import dh.i2;
import dh.j2;
import hl0.a;
import hl0.a0;
import hl0.b;
import hl0.b0;
import hl0.c;
import hl0.c0;
import hl0.e;
import hl0.e0;
import hl0.f;
import hl0.m;
import hl0.n;
import hl0.p;
import hl0.q;
import hl0.r;
import hl0.s;
import hl0.t;
import hl0.u;
import hl0.v;
import hl0.w;
import hl0.x;
import hl0.y;
import hl0.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ki5.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ph5.r0;
import wq4.b4;

@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0003\b\u009a\u0001\b\u0007\u0018\u0000 \u00d3\u00012\u00020\u0001:\u0006\u00d4\u0001\u00d5\u0001\u00d6\u0001B\t\u00a2\u0006\u0006\b\u00d1\u0001\u0010\u00d2\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0005J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\rJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0002J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001dJ\u0016\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0007J\u0016\u0010)\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007J\u001a\u0010,\u001a\u00020\u00052\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*J\u001a\u0010-\u001a\u00020\u00052\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*J\u000e\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.J\u000e\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020.J\u0016\u00105\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0007J0\u0010:\u001a\u0002092\u0006\u0010\b\u001a\u00020\u00072\u0018\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0007060\r2\u0006\u00108\u001a\u00020\u001dJ(\u0010<\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0007060\rJ\u0010\u0010?\u001a\u00020\u00052\u0006\u0010>\u001a\u00020=H\u0007J\u000e\u0010A\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u0007J\u000e\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0007R\"\u0010D\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010J\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\"\u0010M\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bM\u0010E\u001a\u0004\bN\u0010G\"\u0004\bO\u0010IR\"\u0010P\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010G\"\u0004\bR\u0010IR\"\u0010S\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bS\u0010E\u001a\u0004\bT\u0010G\"\u0004\bU\u0010IR\"\u0010V\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bV\u0010E\u001a\u0004\bW\u0010G\"\u0004\bX\u0010IR\"\u0010Y\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bY\u0010E\u001a\u0004\bZ\u0010G\"\u0004\b[\u0010IR\"\u0010\\\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010E\u001a\u0004\b]\u0010G\"\u0004\b^\u0010IR\"\u0010_\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010E\u001a\u0004\b`\u0010G\"\u0004\ba\u0010IR\"\u0010b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bb\u0010E\u001a\u0004\bc\u0010G\"\u0004\bd\u0010IR.\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070*8F@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010k\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bk\u0010E\u001a\u0004\bl\u0010G\"\u0004\bm\u0010IR\"\u0010n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bn\u0010E\u001a\u0004\bo\u0010G\"\u0004\bp\u0010IR\"\u0010q\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010E\u001a\u0004\br\u0010G\"\u0004\bs\u0010IR.\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00070*8F@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bt\u0010f\u001a\u0004\bu\u0010h\"\u0004\bv\u0010jR\"\u0010w\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bw\u0010E\u001a\u0004\bx\u0010G\"\u0004\by\u0010IR\"\u0010z\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\bz\u0010E\u001a\u0004\b{\u0010G\"\u0004\b|\u0010IR\"\u0010}\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b}\u0010E\u001a\u0004\b~\u0010G\"\u0004\b\u007f\u0010IR&\u0010\u0080\u0001\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u0080\u0001\u0010E\u001a\u0005\b\u0081\u0001\u0010G\"\u0005\b\u0082\u0001\u0010IR8\u0010\u0083\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u0083\u0001\u0010f\u001a\u0005\b\u0084\u0001\u0010h\"\u0005\b\u0085\u0001\u0010jR&\u0010\u0086\u0001\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u0086\u0001\u0010E\u001a\u0005\b\u0087\u0001\u0010G\"\u0005\b\u0088\u0001\u0010IR&\u0010\u0089\u0001\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u0089\u0001\u0010E\u001a\u0005\b\u008a\u0001\u0010G\"\u0005\b\u008b\u0001\u0010IR&\u0010\u008c\u0001\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u008c\u0001\u0010E\u001a\u0005\b\u008d\u0001\u0010G\"\u0005\b\u008e\u0001\u0010IR&\u0010\u008f\u0001\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u008f\u0001\u0010E\u001a\u0005\b\u0090\u0001\u0010G\"\u0005\b\u0091\u0001\u0010IR5\u0010\u0092\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007068F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R2\u0010\u0098\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u0098\u0001\u0010f\u001a\u0005\b\u0099\u0001\u0010h\"\u0005\b\u009a\u0001\u0010jR2\u0010\u009b\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u009b\u0001\u0010f\u001a\u0005\b\u009c\u0001\u0010h\"\u0005\b\u009d\u0001\u0010jR/\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001\"\u0006\b\u00a2\u0001\u0010\u00a3\u0001R/\u0010\u00a4\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00a4\u0001\u0010\u009f\u0001\u001a\u0006\b\u00a5\u0001\u0010\u00a1\u0001\"\u0006\b\u00a6\u0001\u0010\u00a3\u0001R2\u0010\u00a7\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u00a7\u0001\u0010f\u001a\u0005\b\u00a8\u0001\u0010h\"\u0005\b\u00a9\u0001\u0010jR2\u0010\u00aa\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u00aa\u0001\u0010f\u001a\u0005\b\u00ab\u0001\u0010h\"\u0005\b\u00ac\u0001\u0010jR;\u0010\u00ad\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u009f\u0001\u001a\u0006\b\u00ae\u0001\u0010\u00a1\u0001\"\u0006\b\u00af\u0001\u0010\u00a3\u0001R;\u0010\u00b0\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00b0\u0001\u0010\u009f\u0001\u001a\u0006\b\u00b1\u0001\u0010\u00a1\u0001\"\u0006\b\u00b2\u0001\u0010\u00a3\u0001R2\u0010\u00b3\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u00b3\u0001\u0010f\u001a\u0005\b\u00b4\u0001\u0010h\"\u0005\b\u00b5\u0001\u0010jR2\u0010\u00b6\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00020*8F@\u0006X\u0087\u000e\u00a2\u0006\u0015\n\u0005\b\u00b6\u0001\u0010f\u001a\u0005\b\u00b7\u0001\u0010h\"\u0005\b\u00b8\u0001\u0010jR;\u0010\u00b9\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00b9\u0001\u0010\u009f\u0001\u001a\u0006\b\u00ba\u0001\u0010\u00a1\u0001\"\u0006\b\u00bb\u0001\u0010\u00a3\u0001R;\u0010\u00bc\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00bc\u0001\u0010\u009f\u0001\u001a\u0006\b\u00bd\u0001\u0010\u00a1\u0001\"\u0006\b\u00be\u0001\u0010\u00a3\u0001R;\u0010\u00bf\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00bf\u0001\u0010\u009f\u0001\u001a\u0006\b\u00c0\u0001\u0010\u00a1\u0001\"\u0006\b\u00c1\u0001\u0010\u00a3\u0001R;\u0010\u00c2\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00c2\u0001\u0010\u009f\u0001\u001a\u0006\b\u00c3\u0001\u0010\u00a1\u0001\"\u0006\b\u00c4\u0001\u0010\u00a3\u0001R;\u0010\u00c5\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007060\r8F@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0006\b\u00c5\u0001\u0010\u009f\u0001\u001a\u0006\b\u00c6\u0001\u0010\u00a1\u0001\"\u0006\b\u00c7\u0001\u0010\u00a3\u0001R7\u0010\u00c8\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0007\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c8\u0001\u0010\u0093\u0001\u001a\u0006\b\u00c9\u0001\u0010\u0095\u0001\"\u0006\b\u00ca\u0001\u0010\u0097\u0001R7\u0010\u00cb\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0007\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00cb\u0001\u0010\u0093\u0001\u001a\u0006\b\u00cc\u0001\u0010\u0095\u0001\"\u0006\b\u00cd\u0001\u0010\u0097\u0001R7\u0010\u00ce\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0007\u0018\u0001068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ce\u0001\u0010\u0093\u0001\u001a\u0006\b\u00cf\u0001\u0010\u0095\u0001\"\u0006\b\u00d0\u0001\u0010\u0097\u0001\u00a8\u0006\u00d7\u0001"}, d2 = {"Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "", "getCurrVer", "getSize", "Loh5/f0;", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "", "duringMs", "collectBgMs", "cost", "collectStartUpCost", "archiveStartUpCosts", "", "getArchivedStartUpCosts", "collectRecycleCost", "deltas", "collectMainStandBy", "from", "collectRecycleCount", "count", "collectCheckAliveCount", "Lwq4/b4;", "addMsg", "collectAddMsg", "costMs", "collectPushStartUpCost", "collectNotifyDispatchCost", "collectMsgNotifyCost", "", TPReportKeys.PlayerStep.PLAYER_REASON, "collectMsgNotifyAttribution", "action", "collectPullUp", "abort", "collectRecycleAbort", "retry", "waitMs", "collectRecycleAbortCost", "dispatchCostMs", "handleCostMs", "collectVoipInviteCost", "", "netScenes", "collectRunningNetScene", "collectWaitingNetScene", "", "fg", "collectAppExpStat", "available", "collectNetworkStatus", "status", "currMs", "collectMarsStatus", "Loh5/l;", "statList", "currStat", "Ldh/i2;", "figureTimeOptions", "boundedList", "figureNetworkLostMs", "", "appExitInfo", "collectExitInfo", "exitInfoTimestamp", "collectExitTime", "hibernateMs", "collectHibernateTime", "accBgCount", "J", "getAccBgCount", "()J", "setAccBgCount", "(J)V", "accBgAvgDuringMs", "getAccBgAvgDuringMs", "setAccBgAvgDuringMs", "accDeepBgCount", "getAccDeepBgCount", "setAccDeepBgCount", "accBgMs", "getAccBgMs", "setAccBgMs", "accFgMs", "getAccFgMs", "setAccFgMs", "accMainProcStandbyMs", "getAccMainProcStandbyMs", "setAccMainProcStandbyMs", "accStartsCount", "getAccStartsCount", "setAccStartsCount", "accDeadCount", "getAccDeadCount", "setAccDeadCount", "accDeadDuringMs", "getAccDeadDuringMs", "setAccDeadDuringMs", "accContinuousRecycleCount", "getAccContinuousRecycleCount", "setAccContinuousRecycleCount", "accRecycleGroup", "Ljava/util/Map;", "getAccRecycleGroup", "()Ljava/util/Map;", "setAccRecycleGroup", "(Ljava/util/Map;)V", "accCheckAliveCount", "getAccCheckAliveCount", "setAccCheckAliveCount", "accExitCount", "getAccExitCount", "setAccExitCount", "accExitDuringMs", "getAccExitDuringMs", "setAccExitDuringMs", "accExitGroup", "getAccExitGroup", "setAccExitGroup", "accMainProcStandByCount", "getAccMainProcStandByCount", "setAccMainProcStandByCount", "accMainProcStandByMsgCount", "getAccMainProcStandByMsgCount", "setAccMainProcStandByMsgCount", "accMainProcStandByVoipCount", "getAccMainProcStandByVoipCount", "setAccMainProcStandByVoipCount", "accAllVoipCount", "getAccAllVoipCount", "setAccAllVoipCount", "accMainProcStandByAddNsgGroup", "getAccMainProcStandByAddNsgGroup", "setAccMainProcStandByAddNsgGroup", "accPushStartUpCount", "getAccPushStartUpCount", "setAccPushStartUpCount", "accPushStartUpAvgCostMs", "getAccPushStartUpAvgCostMs", "setAccPushStartUpAvgCostMs", "accNotifyDispatchCount", "getAccNotifyDispatchCount", "setAccNotifyDispatchCount", "accNotifyDispatchAvgCostMs", "getAccNotifyDispatchAvgCostMs", "setAccNotifyDispatchAvgCostMs", "accMsgNotifyCost", "Loh5/l;", "getAccMsgNotifyCost", "()Loh5/l;", "setAccMsgNotifyCost", "(Loh5/l;)V", "accMsgNotifyCostLevel", "getAccMsgNotifyCostLevel", "setAccMsgNotifyCostLevel", "accMsgNotifyAttrs", "getAccMsgNotifyAttrs", "setAccMsgNotifyAttrs", "accKernelStartUpCostList", "Ljava/util/List;", "getAccKernelStartUpCostList", "()Ljava/util/List;", "setAccKernelStartUpCostList", "(Ljava/util/List;)V", "accRecycleCostList", "getAccRecycleCostList", "setAccRecycleCostList", "accPullUpGroup", "getAccPullUpGroup", "setAccPullUpGroup", "accRecycleAbortGroup", "getAccRecycleAbortGroup", "setAccRecycleAbortGroup", "accRecycleAbortCostList", "getAccRecycleAbortCostList", "setAccRecycleAbortCostList", "accVoipInviteCostList", "getAccVoipInviteCostList", "setAccVoipInviteCostList", "accNetRunningGroup", "getAccNetRunningGroup", "setAccNetRunningGroup", "accNetWaitingGroup", "getAccNetWaitingGroup", "setAccNetWaitingGroup", "accAppExpFgStat", "getAccAppExpFgStat", "setAccAppExpFgStat", "accNetworkState", "getAccNetworkState", "setAccNetworkState", "accMarsState", "getAccMarsState", "setAccMarsState", "accProcSate", "getAccProcSate", "setAccProcSate", "accHibernateList", "getAccHibernateList", "setAccHibernateList", "lastAppExpFgState", "getLastAppExpFgState", "setLastAppExpFgState", "lastNetworkState", "getLastNetworkState", "setLastNetworkState", "lastMarsState", "getLastMarsState", "setLastMarsState", "<init>", "()V", "Companion", "hl0/b", "PairIntLongList", "PairLongLongList", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AccProcLifeStats extends FlattParcelable {
    private static final String TAG = "MicroMsg.proc.AccProcLifeStats";
    private static boolean hasInit;

    @FlattProperty(index = 19, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accAllVoipCount;

    @FlattProperty(index = 2, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBgAvgDuringMs;

    @FlattProperty(index = 1, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBgCount;

    @FlattProperty(index = 4, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBgMs;

    @FlattProperty(index = 12, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accCheckAliveCount;

    @FlattProperty(index = 10, type = long.class, workProc = FlattProperty.PROC_MM)
    private long accContinuousRecycleCount;

    @FlattProperty(index = 8, type = long.class, workProc = FlattProperty.PROC_MM)
    private long accDeadCount;

    @FlattProperty(index = 9, type = long.class, workProc = FlattProperty.PROC_MM)
    private long accDeadDuringMs;

    @FlattProperty(index = 3, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accDeepBgCount;

    @FlattProperty(index = 13, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accExitCount;

    @FlattProperty(index = 14, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accExitDuringMs;

    @FlattProperty(index = 5, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accFgMs;

    @FlattProperty(index = 16, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accMainProcStandByCount;

    @FlattProperty(index = 17, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accMainProcStandByMsgCount;

    @FlattProperty(index = 18, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accMainProcStandByVoipCount;

    @FlattProperty(index = 6, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accMainProcStandbyMs;

    @FlattProperty(index = 24, type = long.class, workProc = FlattProperty.PROC_MM)
    private long accNotifyDispatchAvgCostMs;

    @FlattProperty(index = 23, type = long.class, workProc = FlattProperty.PROC_MM)
    private long accNotifyDispatchCount;

    @FlattProperty(index = 22, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accPushStartUpAvgCostMs;

    @FlattProperty(index = 21, type = long.class, workProc = FlattProperty.PROC_PUSH)
    private long accPushStartUpCount;

    @FlattProperty(index = 7, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accStartsCount;
    private l lastAppExpFgState;
    private l lastMarsState;
    private l lastNetworkState;
    public static final b Companion = new b(null);
    public static final Parcelable.Creator<AccProcLifeStats> CREATOR = new a();

    @FlattProperty(index = 11, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<Integer, Long> accRecycleGroup = new LinkedHashMap();

    @FlattProperty(index = 15, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, Long> accExitGroup = new LinkedHashMap();

    @FlattProperty(index = 20, type = Map.class, workProc = FlattProperty.PROC_PUSH)
    private Map<String, ? extends List<Long>> accMainProcStandByAddNsgGroup = new LinkedHashMap();

    @FlattProperty(index = 25, type = PairIntLongList.PairIntLong.class, workProc = FlattProperty.PROC_MM)
    private l accMsgNotifyCost = new l(0, 0L);

    @FlattProperty(index = 26, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<Integer, Integer> accMsgNotifyCostLevel = new LinkedHashMap();

    @FlattProperty(index = 27, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<String, Integer> accMsgNotifyAttrs = new LinkedHashMap();

    @FlattProperty(index = 28, type = List.class, workProc = FlattProperty.PROC_MM)
    private List<Long> accKernelStartUpCostList = new ArrayList();

    @FlattProperty(index = 29, type = List.class, workProc = FlattProperty.PROC_MM)
    private List<Long> accRecycleCostList = new ArrayList();

    @FlattProperty(index = 30, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<String, Integer> accPullUpGroup = new LinkedHashMap();

    @FlattProperty(index = 31, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<String, Integer> accRecycleAbortGroup = new LinkedHashMap();

    @FlattProperty(index = 32, type = PairIntLongList.class, workProc = FlattProperty.PROC_MM)
    private List<l> accRecycleAbortCostList = new ArrayList();

    @FlattProperty(index = 33, type = PairLongLongList.class, workProc = FlattProperty.PROC_MM)
    private List<l> accVoipInviteCostList = new ArrayList();

    @FlattProperty(index = 34, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<String, Integer> accNetRunningGroup = new LinkedHashMap();

    @FlattProperty(index = 35, type = Map.class, workProc = FlattProperty.PROC_MM)
    private Map<String, Integer> accNetWaitingGroup = new LinkedHashMap();

    @FlattProperty(index = 36, type = PairLongLongList.class, workProc = FlattProperty.PROC_PUSH)
    private List<l> accAppExpFgStat = new ArrayList();

    @FlattProperty(index = 37, type = PairLongLongList.class, workProc = FlattProperty.PROC_PUSH)
    private List<l> accNetworkState = new ArrayList();

    @FlattProperty(index = 38, type = PairLongLongList.class, workProc = FlattProperty.PROC_PUSH)
    private List<l> accMarsState = new ArrayList();

    @FlattProperty(index = 39, type = PairLongLongList.class, workProc = FlattProperty.PROC_PUSH)
    private List<l> accProcSate = new ArrayList();

    @FlattProperty(index = 40, type = PairLongLongList.class, workProc = FlattProperty.PROC_PUSH)
    private List<l> accHibernateList = new ArrayList();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairIntLongList;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedList;", "Lki5/d;", "Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairIntLongList$PairIntLong;", "itemType", "<init>", "()V", "PairIntLong", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
    public static final class PairIntLongList extends FlattProperty.TypedList {

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairIntLongList$PairIntLong;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedPair;", "Lki5/d;", "", "firstType", "", "secondType", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
        public static class PairIntLong extends FlattProperty.TypedPair {
            @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair
            public d firstType() {
                return i0.a(Integer.TYPE);
            }

            @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair
            public d secondType() {
                return i0.a(Long.TYPE);
            }
        }

        @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedList
        public d itemType() {
            return i0.a(PairIntLong.class);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairLongLongList;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedList;", "Lki5/d;", "Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairLongLongList$PairLongLong;", "itemType", "<init>", "()V", "PairLongLong", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
    public static final class PairLongLongList extends FlattProperty.TypedList {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/matrix/battery/accumulate/acc/AccProcLifeStats$PairLongLongList$PairLongLong;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedPair;", "Lki5/d;", "", "firstType", "secondType", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
        public static class PairLongLong extends FlattProperty.TypedPair {
            @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair
            public d firstType() {
                return i0.a(Long.TYPE);
            }

            @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedPair
            public d secondType() {
                return i0.a(Long.TYPE);
            }
        }

        @Override // com.tencent.matrix.battery.accumulate.persist.FlattProperty.TypedList
        public d itemType() {
            return i0.a(PairLongLong.class);
        }
    }

    public final void archiveStartUpCosts() {
        if (!getAccKernelStartUpCostList().isEmpty()) {
            List listQ0 = n0.Q0(getAccKernelStartUpCostList());
            m2.j(TAG, "#archiveStartUpCosts, size=" + listQ0.size() + ", avg=" + n0.K(listQ0), null);
            r4 r4VarG = r4.G();
            ArrayList arrayList = new ArrayList(d0.q(listQ0, 10));
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            r4VarG.B("battery-accstats-last-kernel-startup-costs", n0.V0(arrayList));
        }
    }

    public final void collectAddMsg(b4 addMsg) {
        o.g(addMsg, "addMsg");
        lock(new c(addMsg, this));
    }

    public final void collectAppExpStat(boolean z16) {
        lock(new hl0.d(z16, this));
    }

    public final void collectBgMs(long j16) {
        lock(new e(j16, this));
    }

    public final void collectCheckAliveCount(long j16) {
        lock(new f(this, j16));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x02b7, code lost:
    
        if (ph5.c0.i(3, 6, 11).contains(java.lang.Integer.valueOf(r13.getStatus())) != false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x02bf, code lost:
    
        if (r13.getStatus() == 0) goto L316;
     */
    /* JADX WARN: Removed duplicated region for block: B:302:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void collectExitInfo(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats.collectExitInfo(java.lang.Object):void");
    }

    public final void collectExitTime(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        lock(new hl0.l(jCurrentTimeMillis - j16, this, j16, jCurrentTimeMillis));
    }

    public final void collectHibernateTime(long j16) {
        lock(new m(j16, this));
    }

    public final void collectMainStandBy(long j16) {
        lock(new n(this, j16));
    }

    public final void collectMarsStatus(int i16, long j16) {
        lock(new hl0.o(i16, this, j16));
    }

    public final void collectMsgNotifyAttribution(String reason) {
        o.g(reason, "reason");
        lock(new p(this, reason));
    }

    public final void collectMsgNotifyCost(long j16) {
        lock(new q(j16, this));
    }

    public final void collectNetworkStatus(boolean z16) {
        lock(new r(z16, this));
    }

    public final void collectNotifyDispatchCost(long j16) {
        lock(new s(j16, this));
    }

    public final void collectPullUp(String action) {
        o.g(action, "action");
        lock(new t(this, action));
    }

    public final void collectPushStartUpCost(long j16) {
        lock(new u(j16, this));
    }

    public final void collectRecycleAbort(String abort) {
        o.g(abort, "abort");
        lock(new v(this, abort));
    }

    public final void collectRecycleAbortCost(int i16, long j16) {
        lock(new w(this, i16, j16));
    }

    public final void collectRecycleCost(long j16) {
        lock(new x(j16, this));
    }

    public final void collectRecycleCount(int i16) {
        lock(new y(this, i16));
    }

    public final void collectRunningNetScene(Map<String, Integer> netScenes) {
        o.g(netScenes, "netScenes");
        lock(new z(netScenes, this));
    }

    public final void collectStartUpCost(long j16) {
        m2.j(TAG, "#collectStartUpCost: " + j16, null);
        lock(new a0(j16, this));
    }

    public final void collectVoipInviteCost(long j16, long j17) {
        lock(new b0(j16, j17, this));
    }

    public final void collectWaitingNetScene(Map<String, Integer> netScenes) {
        o.g(netScenes, "netScenes");
        lock(new c0(netScenes, this));
    }

    public final long figureNetworkLostMs(long duringMs, List<l> boundedList) {
        o.g(boundedList, "boundedList");
        i2 i2VarFigureTimeOptions = figureTimeOptions(duringMs, boundedList, w4.s(a3.f181960a) ? "1" : "0");
        return fi5.d.c(i2VarFigureTimeOptions.f211375a * (i2VarFigureTimeOptions.a("0") / 100.0f));
    }

    public final i2 figureTimeOptions(long duringMs, List<l> statList, String currStat) {
        o.g(statList, "statList");
        o.g(currStat, "currStat");
        ArrayList<l> arrayList = new ArrayList(statList);
        arrayList.add(new l(currStat, Long.valueOf(System.currentTimeMillis())));
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        for (l lVar : arrayList) {
            arrayList2.add(new f2((String) lVar.f319907d, ((Number) lVar.f319908e).longValue()));
        }
        return j2.a(n0.Q0(n0.v0(arrayList2)), duringMs, 60000L, new hl0.d0(currStat));
    }

    public final long getAccAllVoipCount() {
        return this.accAllVoipCount;
    }

    public final List<l> getAccAppExpFgStat() {
        return safe(this.accAppExpFgStat);
    }

    public final long getAccBgAvgDuringMs() {
        return this.accBgAvgDuringMs;
    }

    public final long getAccBgCount() {
        return this.accBgCount;
    }

    public final long getAccBgMs() {
        return this.accBgMs;
    }

    public final long getAccCheckAliveCount() {
        return this.accCheckAliveCount;
    }

    public final long getAccContinuousRecycleCount() {
        return this.accContinuousRecycleCount;
    }

    public final long getAccDeadCount() {
        return this.accDeadCount;
    }

    public final long getAccDeadDuringMs() {
        return this.accDeadDuringMs;
    }

    public final long getAccDeepBgCount() {
        return this.accDeepBgCount;
    }

    public final long getAccExitCount() {
        return this.accExitCount;
    }

    public final long getAccExitDuringMs() {
        return this.accExitDuringMs;
    }

    public final Map<String, Long> getAccExitGroup() {
        return safe(this.accExitGroup);
    }

    public final long getAccFgMs() {
        return this.accFgMs;
    }

    public final List<l> getAccHibernateList() {
        return safe(this.accHibernateList);
    }

    public final List<Long> getAccKernelStartUpCostList() {
        return safe(this.accKernelStartUpCostList);
    }

    public final Map<String, List<Long>> getAccMainProcStandByAddNsgGroup() {
        return safe(this.accMainProcStandByAddNsgGroup);
    }

    public final long getAccMainProcStandByCount() {
        return this.accMainProcStandByCount;
    }

    public final long getAccMainProcStandByMsgCount() {
        return this.accMainProcStandByMsgCount;
    }

    public final long getAccMainProcStandByVoipCount() {
        return this.accMainProcStandByVoipCount;
    }

    public final long getAccMainProcStandbyMs() {
        return this.accMainProcStandbyMs;
    }

    public final List<l> getAccMarsState() {
        return safe(this.accMarsState);
    }

    public final Map<String, Integer> getAccMsgNotifyAttrs() {
        return safe(this.accMsgNotifyAttrs);
    }

    public final l getAccMsgNotifyCost() {
        if (this.accMsgNotifyCost == null) {
            this.accMsgNotifyCost = new l(0, 0L);
        }
        return this.accMsgNotifyCost;
    }

    public final Map<Integer, Integer> getAccMsgNotifyCostLevel() {
        return safe(this.accMsgNotifyCostLevel);
    }

    public final Map<String, Integer> getAccNetRunningGroup() {
        return safe(this.accNetRunningGroup);
    }

    public final Map<String, Integer> getAccNetWaitingGroup() {
        return safe(this.accNetWaitingGroup);
    }

    public final List<l> getAccNetworkState() {
        return safe(this.accNetworkState);
    }

    public final long getAccNotifyDispatchAvgCostMs() {
        return this.accNotifyDispatchAvgCostMs;
    }

    public final long getAccNotifyDispatchCount() {
        return this.accNotifyDispatchCount;
    }

    public final List<l> getAccProcSate() {
        return safe(this.accProcSate);
    }

    public final Map<String, Integer> getAccPullUpGroup() {
        return safe(this.accPullUpGroup);
    }

    public final long getAccPushStartUpAvgCostMs() {
        return this.accPushStartUpAvgCostMs;
    }

    public final long getAccPushStartUpCount() {
        return this.accPushStartUpCount;
    }

    public final List<l> getAccRecycleAbortCostList() {
        return safe(this.accRecycleAbortCostList);
    }

    public final Map<String, Integer> getAccRecycleAbortGroup() {
        return safe(this.accRecycleAbortGroup);
    }

    public final List<Long> getAccRecycleCostList() {
        return safe(this.accRecycleCostList);
    }

    public final Map<Integer, Long> getAccRecycleGroup() {
        return safe(this.accRecycleGroup);
    }

    public final long getAccStartsCount() {
        return this.accStartsCount;
    }

    public final List<l> getAccVoipInviteCostList() {
        return safe(this.accVoipInviteCostList);
    }

    public final List<Long> getArchivedStartUpCosts() {
        Set<String> setV = r4.G().v("battery-accstats-last-kernel-startup-costs", r0.f327433d);
        try {
            o.d(setV);
            ArrayList arrayList = new ArrayList(d0.q(setV, 10));
            for (String str : setV) {
                o.d(str);
                arrayList.add(Long.valueOf(Long.parseLong(str)));
            }
            return n0.Q0(arrayList);
        } catch (Exception unused) {
            return p0.f327427d;
        }
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getCurrVer() {
        return 34;
    }

    public final l getLastAppExpFgState() {
        return this.lastAppExpFgState;
    }

    public final l getLastMarsState() {
        return this.lastMarsState;
    }

    public final l getLastNetworkState() {
        return this.lastNetworkState;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getSize() {
        return 40;
    }

    public final void init() {
        if (hasInit) {
            throw new IllegalStateException("Has already init!");
        }
        m2.j(TAG, "#init", null);
        hasInit = true;
        lock(new e0(this));
    }

    public final void setAccAllVoipCount(long j16) {
        this.accAllVoipCount = j16;
    }

    public final void setAccAppExpFgStat(List<l> list) {
        o.g(list, "<set-?>");
        this.accAppExpFgStat = list;
    }

    public final void setAccBgAvgDuringMs(long j16) {
        this.accBgAvgDuringMs = j16;
    }

    public final void setAccBgCount(long j16) {
        this.accBgCount = j16;
    }

    public final void setAccBgMs(long j16) {
        this.accBgMs = j16;
    }

    public final void setAccCheckAliveCount(long j16) {
        this.accCheckAliveCount = j16;
    }

    public final void setAccContinuousRecycleCount(long j16) {
        this.accContinuousRecycleCount = j16;
    }

    public final void setAccDeadCount(long j16) {
        this.accDeadCount = j16;
    }

    public final void setAccDeadDuringMs(long j16) {
        this.accDeadDuringMs = j16;
    }

    public final void setAccDeepBgCount(long j16) {
        this.accDeepBgCount = j16;
    }

    public final void setAccExitCount(long j16) {
        this.accExitCount = j16;
    }

    public final void setAccExitDuringMs(long j16) {
        this.accExitDuringMs = j16;
    }

    public final void setAccExitGroup(Map<String, Long> map) {
        o.g(map, "<set-?>");
        this.accExitGroup = map;
    }

    public final void setAccFgMs(long j16) {
        this.accFgMs = j16;
    }

    public final void setAccHibernateList(List<l> list) {
        o.g(list, "<set-?>");
        this.accHibernateList = list;
    }

    public final void setAccKernelStartUpCostList(List<Long> list) {
        o.g(list, "<set-?>");
        this.accKernelStartUpCostList = list;
    }

    public final void setAccMainProcStandByAddNsgGroup(Map<String, ? extends List<Long>> map) {
        o.g(map, "<set-?>");
        this.accMainProcStandByAddNsgGroup = map;
    }

    public final void setAccMainProcStandByCount(long j16) {
        this.accMainProcStandByCount = j16;
    }

    public final void setAccMainProcStandByMsgCount(long j16) {
        this.accMainProcStandByMsgCount = j16;
    }

    public final void setAccMainProcStandByVoipCount(long j16) {
        this.accMainProcStandByVoipCount = j16;
    }

    public final void setAccMainProcStandbyMs(long j16) {
        this.accMainProcStandbyMs = j16;
    }

    public final void setAccMarsState(List<l> list) {
        o.g(list, "<set-?>");
        this.accMarsState = list;
    }

    public final void setAccMsgNotifyAttrs(Map<String, Integer> map) {
        o.g(map, "<set-?>");
        this.accMsgNotifyAttrs = map;
    }

    public final void setAccMsgNotifyCost(l lVar) {
        o.g(lVar, "<set-?>");
        this.accMsgNotifyCost = lVar;
    }

    public final void setAccMsgNotifyCostLevel(Map<Integer, Integer> map) {
        o.g(map, "<set-?>");
        this.accMsgNotifyCostLevel = map;
    }

    public final void setAccNetRunningGroup(Map<String, Integer> map) {
        o.g(map, "<set-?>");
        this.accNetRunningGroup = map;
    }

    public final void setAccNetWaitingGroup(Map<String, Integer> map) {
        o.g(map, "<set-?>");
        this.accNetWaitingGroup = map;
    }

    public final void setAccNetworkState(List<l> list) {
        o.g(list, "<set-?>");
        this.accNetworkState = list;
    }

    public final void setAccNotifyDispatchAvgCostMs(long j16) {
        this.accNotifyDispatchAvgCostMs = j16;
    }

    public final void setAccNotifyDispatchCount(long j16) {
        this.accNotifyDispatchCount = j16;
    }

    public final void setAccProcSate(List<l> list) {
        o.g(list, "<set-?>");
        this.accProcSate = list;
    }

    public final void setAccPullUpGroup(Map<String, Integer> map) {
        o.g(map, "<set-?>");
        this.accPullUpGroup = map;
    }

    public final void setAccPushStartUpAvgCostMs(long j16) {
        this.accPushStartUpAvgCostMs = j16;
    }

    public final void setAccPushStartUpCount(long j16) {
        this.accPushStartUpCount = j16;
    }

    public final void setAccRecycleAbortCostList(List<l> list) {
        o.g(list, "<set-?>");
        this.accRecycleAbortCostList = list;
    }

    public final void setAccRecycleAbortGroup(Map<String, Integer> map) {
        o.g(map, "<set-?>");
        this.accRecycleAbortGroup = map;
    }

    public final void setAccRecycleCostList(List<Long> list) {
        o.g(list, "<set-?>");
        this.accRecycleCostList = list;
    }

    public final void setAccRecycleGroup(Map<Integer, Long> map) {
        o.g(map, "<set-?>");
        this.accRecycleGroup = map;
    }

    public final void setAccStartsCount(long j16) {
        this.accStartsCount = j16;
    }

    public final void setAccVoipInviteCostList(List<l> list) {
        o.g(list, "<set-?>");
        this.accVoipInviteCostList = list;
    }

    public final void setLastAppExpFgState(l lVar) {
        this.lastAppExpFgState = lVar;
    }

    public final void setLastMarsState(l lVar) {
        this.lastMarsState = lVar;
    }

    public final void setLastNetworkState(l lVar) {
        this.lastNetworkState = lVar;
    }
}
