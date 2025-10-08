package com.tencent.mm.plugin.finder.video;

import a74.b;
import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import b42.a;
import b74.s;
import bv4.n0;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.u80;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import dj2.h;
import dz0.w6;
import fn2.l;
import fn2.y;
import j42.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oe2.s4;
import oh5.g;
import oh5.n;
import org.chromium.base.BaseSwitches;
import pp2.f5;
import pp2.k4;
import pp2.ma;
import rd5.t0;
import sb5.d;
import sb5.f;
import sb5.k;
import sb5.m;
import sf2.d3;
import sf2.e;
import sf2.j5;
import sf2.r1;
import to2.h2;
import to2.i2;
import wq4.cf2;
import wq4.q04;
import wq4.v72;
import x61.x0;
import xm2.a7;
import xm2.b6;
import xm2.d6;
import xm2.e6;
import xm2.f6;
import xm2.h6;
import xm2.ha;
import xm2.i5;
import xm2.ia;
import xm2.j9;
import xm2.ja;
import xm2.k6;
import xm2.l6;
import xm2.m4;
import xm2.m6;
import xm2.n5;
import xm2.o5;
import xm2.o9;
import xm2.oa;
import xm2.pa;
import xm2.q6;
import xm2.r6;
import xm2.s5;
import xm2.t;
import xm2.t6;
import xm2.u;
import xm2.u6;
import xm2.u8;
import xm2.v6;
import xm2.v8;
import xm2.w8;
import xm2.y5;
import xm2.y6;
import xm2.y8;
import xm2.z6;
import y00.v0;
import y64.c;
import y64.f0;

@Metadata(d1 = {"\u0000\u00b2\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u00a5\u0002\u00a6\u0002\u00a7\u0002B!\b\u0016\u0012\b\u0010\u009e\u0002\u001a\u00030\u009d\u0002\u0012\n\u0010\u00a0\u0002\u001a\u0005\u0018\u00010\u009f\u0002\u00a2\u0006\u0006\b\u00a1\u0002\u0010\u00a2\u0002B*\b\u0016\u0012\b\u0010\u009e\u0002\u001a\u00030\u009d\u0002\u0012\n\u0010\u00a0\u0002\u001a\u0005\u0018\u00010\u009f\u0002\u0012\u0007\u0010\u00a3\u0002\u001a\u00020\b\u00a2\u0006\u0006\b\u00a1\u0002\u0010\u00a4\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\fH\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020\"H\u0016J\b\u0010*\u001a\u00020\fH\u0016J\b\u0010+\u001a\u00020\fH\u0016J\n\u0010-\u001a\u0004\u0018\u00010,H\u0016J\u0010\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\fH\u0016J\u0010\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\fH\u0016J\u0010\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\fH\u0016J\u0010\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\fH\u0016J\b\u00106\u001a\u00020\"H\u0016J\u0010\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\fH\u0016J\u0010\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u000209H\u0016J\u0010\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020<H\u0016J\u000e\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020?J\u0010\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BJ\u0010\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\fH\u0016J\u0010\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\fH\u0016J\u0010\u0010K\u001a\u00020\n2\u0006\u0010J\u001a\u00020IH\u0016J\u0012\u0010N\u001a\u00020\n2\b\u0010M\u001a\u0004\u0018\u00010LH\u0016J\u0010\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020OH\u0016J\u0012\u0010T\u001a\u00020\n2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016J\b\u0010U\u001a\u0004\u0018\u00010RJ\n\u0010W\u001a\u0004\u0018\u00010VH\u0016J\u0006\u0010X\u001a\u00020\u0004J\u0006\u0010Y\u001a\u00020\"J\u0006\u0010Z\u001a\u00020\"J\u000e\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020[J\u000e\u0010^\u001a\u00020\n2\u0006\u0010\\\u001a\u00020[J\n\u0010_\u001a\u0004\u0018\u00010'H\u0016R\"\u0010f\u001a\u00020`8\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bW\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010{\u001a\u0004\u0018\u00010I8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR%\u0010\u0082\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R,\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R)\u0010\u0094\u0001\u001a\u00020\f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R)\u0010\u0099\u0001\u001a\u00020\f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0093\u0001\u001a\u0006\b\u0099\u0001\u0010\u0095\u0001\"\u0006\b\u009a\u0001\u0010\u0097\u0001R!\u0010\u00a0\u0001\u001a\u00030\u009b\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R!\u0010\u00a5\u0001\u001a\u00030\u00a1\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00a2\u0001\u0010\u009d\u0001\u001a\u0006\b\u00a3\u0001\u0010\u00a4\u0001R)\u0010\u00a7\u0001\u001a\u00020\f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\b\u00a6\u0001\u0010\u0093\u0001\u001a\u0006\b\u00a7\u0001\u0010\u0095\u0001\"\u0006\b\u00a8\u0001\u0010\u0097\u0001R+\u0010\u00af\u0001\u001a\u0005\u0018\u00010\u00a9\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b}\u0010\u00aa\u0001\u001a\u0006\b\u00ab\u0001\u0010\u00ac\u0001\"\u0006\b\u00ad\u0001\u0010\u00ae\u0001R)\u0010\u00b2\u0001\u001a\u00020\f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\b\u00b0\u0001\u0010\u0093\u0001\u001a\u0006\b\u00a2\u0001\u0010\u0095\u0001\"\u0006\b\u00b1\u0001\u0010\u0097\u0001R,\u0010\u00ba\u0001\u001a\u0005\u0018\u00010\u00b3\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b4\u0001\u0010\u00b5\u0001\u001a\u0006\b\u00b6\u0001\u0010\u00b7\u0001\"\u0006\b\u00b8\u0001\u0010\u00b9\u0001R)\u0010\u00bc\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bb\u0001\u0010\u0093\u0001\u001a\u0006\b\u00bc\u0001\u0010\u0095\u0001\"\u0006\b\u00bd\u0001\u0010\u0097\u0001R,\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u00be\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bf\u0001\u0010\u00c0\u0001\u001a\u0006\b\u00c1\u0001\u0010\u00c2\u0001\"\u0006\b\u00c3\u0001\u0010\u00c4\u0001R,\u0010\u00cd\u0001\u001a\u0005\u0018\u00010\u00c6\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c7\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00c9\u0001\u0010\u00ca\u0001\"\u0006\b\u00cb\u0001\u0010\u00cc\u0001R)\u0010\u00d4\u0001\u001a\u00020[8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ce\u0001\u0010\u00cf\u0001\u001a\u0006\b\u00d0\u0001\u0010\u00d1\u0001\"\u0006\b\u00d2\u0001\u0010\u00d3\u0001R)\u0010\u00d8\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00d5\u0001\u0010\u0093\u0001\u001a\u0006\b\u00d6\u0001\u0010\u0095\u0001\"\u0006\b\u00d7\u0001\u0010\u0097\u0001R'\u0010\u00dc\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\b\u00d9\u0001\u0010}\u001a\u0005\b\u00da\u0001\u0010\u007f\"\u0006\b\u00db\u0001\u0010\u0081\u0001R)\u0010\u00e0\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00dd\u0001\u0010\u0093\u0001\u001a\u0006\b\u00de\u0001\u0010\u0095\u0001\"\u0006\b\u00df\u0001\u0010\u0097\u0001R)\u0010\u00e2\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e1\u0001\u0010\u0093\u0001\u001a\u0006\b\u00e2\u0001\u0010\u0095\u0001\"\u0006\b\u00e3\u0001\u0010\u0097\u0001R)\u0010\u00e5\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e4\u0001\u0010\u0093\u0001\u001a\u0006\b\u00e5\u0001\u0010\u0095\u0001\"\u0006\b\u00e6\u0001\u0010\u0097\u0001R,\u0010\u00ee\u0001\u001a\u0005\u0018\u00010\u00e7\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e8\u0001\u0010\u00e9\u0001\u001a\u0006\b\u00ea\u0001\u0010\u00eb\u0001\"\u0006\b\u00ec\u0001\u0010\u00ed\u0001R+\u0010\u00f5\u0001\u001a\u0004\u0018\u0001098\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\b\u00ef\u0001\u0010\u00f0\u0001\u001a\u0006\b\u00f1\u0001\u0010\u00f2\u0001\"\u0006\b\u00f3\u0001\u0010\u00f4\u0001R+\u0010M\u001a\u0005\u0018\u00010\u00f6\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f7\u0001\u0010\u00f8\u0001\u001a\u0006\b\u00f9\u0001\u0010\u00fa\u0001\"\u0006\b\u00fb\u0001\u0010\u00fc\u0001R+\u0010\u0083\u0002\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00fd\u0001\u0010\u00fe\u0001\u001a\u0006\b\u00ff\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R,\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0084\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0085\u0002\u0010\u0086\u0002\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002\"\u0006\b\u0089\u0002\u0010\u008a\u0002R)\u0010\u008d\u0002\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008c\u0002\u0010\u0093\u0001\u001a\u0006\b\u008d\u0002\u0010\u0095\u0001\"\u0006\b\u008e\u0002\u0010\u0097\u0001R)\u0010\u0092\u0002\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0093\u0001\u001a\u0006\b\u0090\u0002\u0010\u0095\u0001\"\u0006\b\u0091\u0002\u0010\u0097\u0001R)\u0010\u0098\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0093\u0002\u0010\u00b0\u0001\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002\"\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0015\u0010\u009c\u0002\u001a\u00030\u0099\u00028F\u00a2\u0006\b\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002\u00a8\u0006\u00a8\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderThumbPlayerProxy;", "Lxm2/o9;", "Landroid/widget/FrameLayout;", "Lb42/a;", "", "getProxyState", "Landroid/graphics/Bitmap;", "getCoverBitmap", "", "status", "Loh5/f0;", "setBgPrepareStatus", "", "checkRequestLayout", "setRemeasureTextureView", "Lxm2/ha;", "getVideoMediaInfo", "isFull", "setFullScreenEnjoy", "Landroid/view/Surface;", "surface", "setRenderSurface", "Lxm2/j9;", "getVideoAdapter", "Lsb5/m;", "getEventDetector", "Lsb5/k;", "getEventDetectorAdapter", "getBitmap", "getVideoMediaId", "tag", "setContextTag", "getContextTag", "getCurrentPlaySecond", "", "getCurrentPlayMs", "getVideoDuration", "getVideoDurationMs", "getVideoViewFocused", "Landroid/view/View;", "getVideoView", "getCurrentStartPlayMs", "getIsShouldPlayResume", "getIsNeverStart", "Landroid/view/ViewParent;", "getParentView", "shouldPlayResume", "setIsShouldPlayResume", "focused", "setVideoViewFocused", "isPreview", "setPreview", "isInterceptDetach", "setInterceptDetach", "getStartPlayMs", "isMute", "setMute", "Lpp2/ma;", "_callback", "setIMMVideoViewCallback", "Lcom/tencent/mm/pluginsdk/ui/k1;", "scaleType", "setScaleType", "Landroid/graphics/Rect;", "cropRect", "setCropRect", "Lxm2/m4;", "scalingInfo", "setScalingInfo", "isShow", "setIsShowBasicControls", "loop", "setLoop", "Landroid/graphics/SurfaceTexture;", "texture", "setCustomSurfaceTexture", "Lxm2/pa;", "lifecycle", "setVideoPlayLifecycle", "Lxm2/ia;", "muteListener", "setVideoMuteListener", "Laq2/a;", "videoPlayTrace", "setFinderVideoPlayTrace", "getVideoPlayTrace", "", "getPlayer", "getFTPPTag", "getPreloadStageOneSize", "getBufferDurationMs", "", "ratio", "setPlaySpeed", x0.NAME, "getPlayerView", "Ly64/c;", "g", "Ly64/c;", "()Ly64/c;", "setPlayer", "(Ly64/c;)V", "player", "La74/b;", "i", "La74/b;", "getRenderView", "()La74/b;", "setRenderView", "(La74/b;)V", "renderView", "n", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", V2TXLiveDefInner.TXLivePropertyKey.kV2SetSurface, "(Landroid/view/Surface;)V", "o", "Landroid/graphics/SurfaceTexture;", "getCurrSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "setCurrSurfaceTexture", "(Landroid/graphics/SurfaceTexture;)V", "currSurfaceTexture", "p", "I", "getCurrentPlayState", "()I", "setCurrentPlayState", "(I)V", "currentPlayState", "Ldj2/h;", "s", "Ldj2/h;", "getMediaPreloadCore$plugin_finder_release", "()Ldj2/h;", "setMediaPreloadCore$plugin_finder_release", "(Ldj2/h;)V", "mediaPreloadCore", "t", "Lxm2/ha;", "getMediaSource", "()Lxm2/ha;", "setMediaSource", "(Lxm2/ha;)V", "mediaSource", BaseSwitches.V, "Z", "isFirstStart", "()Z", "setFirstStart", "(Z)V", "w", "isBuffering", "setBuffering", "Lfn2/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Loh5/g;", "getFTPPKVReporter", "()Lfn2/a;", "fTPPKVReporter", "Lan2/a;", "B", "getFTPPLog", "()Lan2/a;", "fTPPLog", "C", "isSeeking", "setSeeking", "Landroid/util/Size;", "Landroid/util/Size;", "getVideoResolutionSize", "()Landroid/util/Size;", "setVideoResolutionSize", "(Landroid/util/Size;)V", "videoResolutionSize", "J", "setPreloadedView", "isPreloadedView", "Lxm2/ja;", "K", "Lxm2/ja;", "getOnPlayerStopListener", "()Lxm2/ja;", "setOnPlayerStopListener", "(Lxm2/ja;)V", "onPlayerStopListener", "R", "isOnlyAudio", "setOnlyAudio", "Lxm2/u;", ExifInterface.GPS_DIRECTION_TRUE, "Lxm2/u;", "getBufferProgressConsumer", "()Lxm2/u;", "setBufferProgressConsumer", "(Lxm2/u;)V", "bufferProgressConsumer", "Lxm2/t;", "U", "Lxm2/t;", "getPlayerBufferController", "()Lxm2/t;", "setPlayerBufferController", "(Lxm2/t;)V", "playerBufferController", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "F", "getPlaySpeedRatio", "()F", "setPlaySpeedRatio", "(F)V", "playSpeedRatio", ExifInterface.LONGITUDE_WEST, "getEnterSeekMode", "setEnterSeekMode", "enterSeekMode", "p0", "getCommentScene", "setCommentScene", "commentScene", "s1", "getForceMute", "setForceMute", "forceMute", "u1", "isViewFocused", "setViewFocused", "v1", "isShouldPlayResume", "setShouldPlayResume", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnSeekCompleteListener;", "y1", "Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnSeekCompleteListener;", "getOnSeekCompleteListener", "()Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnSeekCompleteListener;", "setOnSeekCompleteListener", "(Lcom/tencent/thumbplayer/api/ITPPlayerListener$IOnSeekCompleteListener;)V", "onSeekCompleteListener", "z1", "Lpp2/ma;", "getVideoViewCallback", "()Lpp2/ma;", "setVideoViewCallback", "(Lpp2/ma;)V", "videoViewCallback", "Lxm2/u8;", "A1", "Lxm2/u8;", "getLifecycle", "()Lxm2/u8;", "setLifecycle", "(Lxm2/u8;)V", "B1", "Lxm2/ia;", "getOnMuteListener", "()Lxm2/ia;", "setOnMuteListener", "(Lxm2/ia;)V", "onMuteListener", "Lxm2/oa;", "C1", "Lxm2/oa;", "getDownloadCallback", "()Lxm2/oa;", "setDownloadCallback", "(Lxm2/oa;)V", "downloadCallback", "D1", "isStartCdn", "setStartCdn", "J1", "getHasDeleteOnce", "setHasDeleteOnce", "hasDeleteOnce", "M1", "getRequestOffset", "()J", "setRequestOffset", "(J)V", "requestOffset", "Lb74/a;", "getPlayReportInfo", "()Lb74/a;", "playReportInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xm2/y5", "xm2/b6", "xm2/d6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class FinderThumbPlayerProxy extends FrameLayout implements o9, a {
    public static final HashSet R1 = new HashSet();
    public static final HashMap S1 = new HashMap();
    public static final HashSet T1 = new HashSet();

    /* renamed from: A */
    public final g fTPPKVReporter;

    /* renamed from: A1, reason: from kotlin metadata */
    public u8 lifecycle;

    /* renamed from: B, reason: from kotlin metadata */
    public final g fTPPLog;

    /* renamed from: B1, reason: from kotlin metadata */
    public ia onMuteListener;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isSeeking;

    /* renamed from: C1, reason: from kotlin metadata */
    public oa downloadCallback;
    public e4 D;

    /* renamed from: D1, reason: from kotlin metadata */
    public boolean isStartCdn;
    public e4 E;
    public Bitmap E1;
    public final q3 F;
    public long F1;
    public Runnable G;
    public long G1;
    public int H;
    public final int H1;

    /* renamed from: I, reason: from kotlin metadata */
    public Size videoResolutionSize;
    public final int I1;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean isPreloadedView;

    /* renamed from: J1, reason: from kotlin metadata */
    public boolean hasDeleteOnce;

    /* renamed from: K, reason: from kotlin metadata */
    public ja onPlayerStopListener;
    public long K1;
    public aq2.a L;
    public long L1;
    public final y5 M;

    /* renamed from: M1, reason: from kotlin metadata */
    public long requestOffset;
    public final AtomicBoolean N;
    public long N1;
    public long O1;
    public boolean P;
    public long P1;
    public boolean Q;
    public long Q1;

    /* renamed from: R, reason: from kotlin metadata */
    public boolean isOnlyAudio;
    public final b74.a S;

    /* renamed from: T */
    public u bufferProgressConsumer;

    /* renamed from: U, reason: from kotlin metadata */
    public t playerBufferController;

    /* renamed from: V */
    public float playSpeedRatio;

    /* renamed from: W */
    public boolean enterSeekMode;

    /* renamed from: d */
    public final d f122867d;

    /* renamed from: e */
    public String f122868e;

    /* renamed from: f */
    public int f122869f;

    /* renamed from: g, reason: from kotlin metadata */
    public c player;

    /* renamed from: h */
    public d6 f122871h;

    /* renamed from: i, reason: from kotlin metadata */
    public b renderView;

    /* renamed from: l1 */
    public final boolean f122873l1;

    /* renamed from: m */
    public m4 f122874m;

    /* renamed from: n, reason: from kotlin metadata */
    public Surface surface;

    /* renamed from: o, reason: from kotlin metadata */
    public SurfaceTexture currSurfaceTexture;

    /* renamed from: p, reason: from kotlin metadata */
    public volatile int currentPlayState;

    /* renamed from: p0, reason: from kotlin metadata */
    public int commentScene;

    /* renamed from: p1 */
    public long f122879p1;

    /* renamed from: q */
    public volatile boolean f122880q;

    /* renamed from: q1 */
    public o5 f122881q1;

    /* renamed from: r */
    public boolean f122882r;

    /* renamed from: r1 */
    public ConditionVariable f122883r1;

    /* renamed from: s, reason: from kotlin metadata */
    public h mediaPreloadCore;

    /* renamed from: s1, reason: from kotlin metadata */
    public boolean forceMute;

    /* renamed from: t, reason: from kotlin metadata */
    public ha mediaSource;

    /* renamed from: t1 */
    public boolean f122887t1;

    /* renamed from: u */
    public b6 f122888u;

    /* renamed from: u1, reason: from kotlin metadata */
    public boolean isViewFocused;

    /* renamed from: v */
    public boolean isFirstStart;

    /* renamed from: v1, reason: from kotlin metadata */
    public boolean isShouldPlayResume;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isBuffering;

    /* renamed from: w1 */
    public final q3 f122893w1;

    /* renamed from: x */
    public boolean f122894x;

    /* renamed from: x0 */
    public final a74.h f122895x0;

    /* renamed from: x1 */
    public int f122896x1;

    /* renamed from: y */
    public int f122897y;

    /* renamed from: y0 */
    public final boolean f122898y0;

    /* renamed from: y1, reason: from kotlin metadata */
    public ITPPlayerListener.IOnSeekCompleteListener onSeekCompleteListener;

    /* renamed from: z */
    public s f122900z;

    /* renamed from: z1, reason: from kotlin metadata */
    public ma videoViewCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderThumbPlayerProxy(Context context) {
        super(context);
        o.g(context, "context");
        this.f122867d = new d(new f(this).b());
        this.f122868e = "FTPP.FinderThumbPlayerProxy";
        this.isFirstStart = true;
        this.fTPPKVReporter = oh5.h.a(e6.f424890d);
        this.fTPPLog = oh5.h.a(f6.f424908d);
        this.F = new q3(Looper.getMainLooper());
        this.H = -1;
        this.M = new y5("", 0, "", "", 0L, 0, "", "", 0L);
        this.N = new AtomicBoolean(true);
        this.S = new b74.a();
        this.playSpeedRatio = 1.0f;
        this.commentScene = -111;
        this.f122895x0 = new a74.h(this);
        a20 a20Var = a20.f118939a;
        this.f122898y0 = ((Number) ((o32.g) ((n) a20.f119130mb).getValue()).p()).intValue() == 1;
        this.f122873l1 = ((Number) ((o32.g) ((n) a20.f119145nb).getValue()).p()).intValue() == 1;
        this.f122893w1 = new q3("tp");
        this.H1 = 3000;
        this.I1 = 3;
        this.requestOffset = -1L;
        Q();
    }

    public static void W(FinderThumbPlayerProxy finderThumbPlayerProxy, ha haVar, boolean z16, boolean z17, int i16, Object obj) {
        u8 u8Var;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareForReuseTPView");
        }
        ha haVar2 = (i16 & 1) != 0 ? null : haVar;
        boolean z18 = (i16 & 2) != 0 ? false : z16;
        boolean z19 = (i16 & 4) == 0 ? z17 : false;
        ha haVar3 = finderThumbPlayerProxy.mediaSource;
        if (haVar3 != null && (u8Var = finderThumbPlayerProxy.lifecycle) != null) {
            u8Var.i(new b74.c(haVar3.f424940f.getFeedId(), 1, SystemClock.uptimeMillis()));
        }
        finderThumbPlayerProxy.P = true;
        finderThumbPlayerProxy.onPlayerStopListener = null;
        finderThumbPlayerProxy.downloadCallback = null;
        finderThumbPlayerProxy.lifecycle = null;
        finderThumbPlayerProxy.onMuteListener = null;
        finderThumbPlayerProxy.bufferProgressConsumer = null;
        finderThumbPlayerProxy.playerBufferController = null;
        finderThumbPlayerProxy.mediaPreloadCore = null;
        finderThumbPlayerProxy.setVideoViewCallback(null);
        finderThumbPlayerProxy.animate().cancel();
        finderThumbPlayerProxy.animate().setListener(null);
        if (haVar2 != null) {
            ha aVar = z19 ? new in2.a("", haVar2.f424936b, haVar2.f424937c, haVar2.f424938d, haVar2.f424939e, haVar2.f424940f) : new in2.b(haVar2.f424935a, haVar2.f424936b, haVar2.f424937c, haVar2.f424938d, haVar2.f424939e, haVar2.f424940f);
            finderThumbPlayerProxy.mediaSource = aVar;
            b6 b6Var = finderThumbPlayerProxy.f122888u;
            if (o.b(b6Var != null ? b6Var.f424831d : null, aVar.f424937c)) {
                m2.s(finderThumbPlayerProxy.getFTPPTag(), "setVideoMediaInfo(), duplicated mediaId " + finderThumbPlayerProxy.f122888u, null);
            } else {
                ha haVar4 = finderThumbPlayerProxy.mediaSource;
                o.d(haVar4);
                ha haVar5 = finderThumbPlayerProxy.mediaSource;
                o.d(haVar5);
                finderThumbPlayerProxy.f122888u = new b6(finderThumbPlayerProxy, haVar4.f424937c, haVar5);
                m2.j(finderThumbPlayerProxy.getFTPPTag(), "setVideoMediaInfo(), init proxy " + finderThumbPlayerProxy.f122888u, null);
            }
            String strM = haVar2.f424939e.m();
            if (strM == null) {
                strM = "";
            }
            finderThumbPlayerProxy.R(strM, haVar2.f424940f);
            ha haVar6 = finderThumbPlayerProxy.mediaSource;
            o.d(haVar6);
            finderThumbPlayerProxy.S(haVar6, z18);
            b74.a aVar2 = finderThumbPlayerProxy.S;
            aVar2.k();
            ha haVar7 = finderThumbPlayerProxy.mediaSource;
            o.d(haVar7);
            String mediaId = haVar7.f424937c;
            o.g(mediaId, "mediaId");
            aVar2.f12940d = mediaId;
            aVar2.h();
        }
        m2.j(finderThumbPlayerProxy.getFTPPTag(), "prepareForReuseTPView", null);
        b6 b6Var2 = finderThumbPlayerProxy.f122888u;
        if (b6Var2 != null) {
            S1.put(b6Var2.f424831d, b6Var2.f424837m);
        }
    }

    public static final void Y(FinderThumbPlayerProxy finderThumbPlayerProxy, ha haVar, b6 b6Var, d3 mediaCache, int i16) {
        y yVarXd = ((w6) n0.c(w6.class)).xd();
        String ftpp = finderThumbPlayerProxy.getFTPPTag();
        long feedId = haVar.f424940f.getFeedId();
        String mediaId = b6Var.f424831d;
        int i17 = finderThumbPlayerProxy.commentScene;
        q04 q04Var = haVar.f424938d;
        s64.b bVar = new s64.b(i16, 2, i17, 1, q04Var != null ? q04Var.getLong(24) : 0L, finderThumbPlayerProxy.getFTPPTag(), 0, 64, null);
        yVarXd.getClass();
        o.g(ftpp, "ftpp");
        o.g(mediaId, "mediaId");
        o.g(mediaCache, "mediaCache");
        v.N("FinderNetworkFlowReport_Thread", new fn2.u(feedId, mediaId, bVar, ftpp, mediaCache, yVarXd));
    }

    public static /* synthetic */ void d0(FinderThumbPlayerProxy finderThumbPlayerProxy, fn2.f fVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCdnDownload");
        }
        if ((i16 & 1) != 0) {
            fVar = null;
        }
        finderThumbPlayerProxy.c0(fVar);
    }

    public static final void f(FinderThumbPlayerProxy finderThumbPlayerProxy, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (surfaceTexture == null) {
            m2.j(finderThumbPlayerProxy.getFTPPTag(), "handleOnSurfaceAvailable return for surfaceTexture:" + surfaceTexture, null);
            return;
        }
        if (!(finderThumbPlayerProxy.getRenderView() instanceof MMTextureViewRender)) {
            m2.j(finderThumbPlayerProxy.getFTPPTag(), "handleOnSurfaceAvailable return for textureView:" + finderThumbPlayerProxy.getRenderView(), null);
            return;
        }
        m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.handleOnSurfaceAvailable() width:" + finderThumbPlayerProxy.getWidth() + " height:" + finderThumbPlayerProxy.getHeight() + " surfaceTexture:" + surfaceTexture.hashCode() + ' ' + finderThumbPlayerProxy.getProxyState() + " surface:" + finderThumbPlayerProxy.surface + " currSurfaceTexture:" + finderThumbPlayerProxy.currSurfaceTexture, null);
        aq2.a aVar = finderThumbPlayerProxy.L;
        if (aVar != null) {
            aVar.c("onSurfaceAva");
        }
        if (finderThumbPlayerProxy.surface == null || (surfaceTexture2 = finderThumbPlayerProxy.currSurfaceTexture) == null) {
            finderThumbPlayerProxy.currSurfaceTexture = surfaceTexture;
            Surface surface = new Surface(surfaceTexture);
            finderThumbPlayerProxy.surface = surface;
            finderThumbPlayerProxy.setRenderSurface(surface);
            finderThumbPlayerProxy.U(1);
            return;
        }
        Boolean boolValueOf = Build.VERSION.SDK_INT < 26 ? Boolean.FALSE : Boolean.valueOf(surfaceTexture2.isReleased());
        String fTPPTag = finderThumbPlayerProxy.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("FTPP.handleOnSurfaceAvailable() return for surface:");
        Surface surface2 = finderThumbPlayerProxy.surface;
        sb6.append(surface2 != null ? Integer.valueOf(surface2.hashCode()) : null);
        sb6.append(" valid:");
        Surface surface3 = finderThumbPlayerProxy.surface;
        sb6.append(surface3 != null ? Boolean.valueOf(surface3.isValid()) : null);
        sb6.append(" released:");
        sb6.append(boolValueOf);
        sb6.append(" isReusing:");
        sb6.append(finderThumbPlayerProxy.P);
        m2.j(fTPPTag, sb6.toString(), null);
        b renderView = finderThumbPlayerProxy.getRenderView();
        o.e(renderView, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender");
        SurfaceTexture surfaceTexture3 = finderThumbPlayerProxy.currSurfaceTexture;
        o.d(surfaceTexture3);
        ((MMTextureViewRender) renderView).setSurfaceTexture(surfaceTexture3);
    }

    public static final void g(FinderThumbPlayerProxy finderThumbPlayerProxy, SurfaceHolder surfaceHolder) {
        m2.j(finderThumbPlayerProxy.getFTPPTag(), "FTPP.handleOnSurfaceHolderAvailable() width:" + finderThumbPlayerProxy.getWidth() + " height:" + finderThumbPlayerProxy.getHeight() + " surfaceHolder:" + surfaceHolder.hashCode() + ' ' + finderThumbPlayerProxy.getProxyState(), null);
        Surface surface = surfaceHolder.getSurface();
        finderThumbPlayerProxy.surface = surface;
        finderThumbPlayerProxy.setRenderSurface(surface);
        finderThumbPlayerProxy.U(1);
    }

    private final Bitmap getCoverBitmap() {
        if (this.E1 != null) {
            m2.j("FTPP.FinderThumbPlayerProxy", "getCoverBitmap return cache coverBitmap:" + this.E1, null);
        } else {
            try {
                ViewParent parent = getParent();
                o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ImageView imageView = (ImageView) ((ViewGroup) parent).findViewById(R.id.o77);
                Drawable drawable = imageView != null ? imageView.getDrawable() : null;
                BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        m2.j("FTPP.FinderThumbPlayerProxy", "getCoverBitmap return isRecycled" + bitmap.isRecycled(), null);
                    } else {
                        this.E1 = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), true);
                        m2.j("FTPP.FinderThumbPlayerProxy", "getCoverBitmap return new coverBitmap:" + this.E1, null);
                    }
                }
            } catch (Throwable th6) {
                m2.s("FTPP.FinderThumbPlayerProxy", "getCoverBitmap return e:" + th6, null);
            }
        }
        return this.E1;
    }

    public final fn2.a getFTPPKVReporter() {
        return (fn2.a) this.fTPPKVReporter.getValue();
    }

    public final an2.a getFTPPLog() {
        return (an2.a) this.fTPPLog.getValue();
    }

    private final String getProxyState() {
        boolean z16 = this.isViewFocused;
        float alpha = getAlpha();
        Surface surface = this.surface;
        Boolean boolValueOf = surface != null ? Boolean.valueOf(surface.isValid()) : null;
        int i16 = this.currentPlayState;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16);
        sb6.append('-');
        sb6.append(alpha);
        sb6.append('-');
        sb6.append(boolValueOf);
        sb6.append('-');
        sb6.append(i16);
        return sb6.toString();
    }

    public static final String i(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        return finderThumbPlayerProxy.getProxyState();
    }

    public static void k(FinderThumbPlayerProxy finderThumbPlayerProxy, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureFrame");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            if (!z16) {
                finderThumbPlayerProxy.getClass();
                return;
            } else if (!(finderThumbPlayerProxy.getRenderView() instanceof MMSurfaceViewRender)) {
                return;
            }
        }
        finderThumbPlayerProxy.f122895x0.a(finderThumbPlayerProxy.getRenderView(), finderThumbPlayerProxy.surface, finderThumbPlayerProxy.getCoverBitmap());
    }

    public final void setBgPrepareStatus(int i16) {
        m2.j(getFTPPTag(), "setBgPrepareStatus " + i16 + ' ' + getProxyState(), null);
        this.f122897y = i16;
    }

    @Override // xm2.o9
    /* renamed from: B, reason: from getter */
    public boolean getIsPreloadedView() {
        return this.isPreloadedView;
    }

    @Override // xm2.o9
    public y72.n C(long j16, long j17) {
        return null;
    }

    @Override // xm2.o9
    public boolean D() {
        Object next;
        sf2.d contextInStream;
        if (this.isViewFocused) {
            m2.j(getFTPPTag(), "prepareToPlay() return for isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        if (getRenderView() instanceof MMSurfaceViewRender) {
            m2.j(getFTPPTag(), "prepareToPlay() return for renderview:" + getRenderView(), null);
            return false;
        }
        m2.j(getFTPPTag(), "prepareToPlay()  " + getProxyState(), null);
        if (T()) {
            m2.j(getFTPPTag(), "prepareToPlay return " + getProxyState(), null);
            return false;
        }
        b6 b6Var = this.f122888u;
        if (b6Var != null) {
            b6Var.b();
        }
        ha haVar = this.mediaSource;
        b6 b6Var2 = this.f122888u;
        d3 d3Var = b6Var2 != null ? b6Var2.f424834g : null;
        if (haVar == null || b6Var2 == null || d3Var == null) {
            return false;
        }
        boolean zJ0 = d3Var.J0();
        String str = haVar.f424936b;
        boolean zK = com.tencent.mm.vfs.w6.k(str);
        m2.j(getFTPPTag(), "prepareToPlay() isAllCompleted:" + zJ0 + " isExist:" + zK + ' ' + getProxyState(), null);
        boolean z16 = haVar instanceof in2.a;
        String str2 = haVar.f424937c;
        if (z16) {
            Y(this, haVar, b6Var2, d3Var, 4);
            V(str2, str, 21, null);
        } else if ((haVar instanceof in2.b) && zJ0 && zK) {
            Y(this, haVar, b6Var2, d3Var, 4);
            V(str2, str, 22, null);
        } else {
            Y(this, haVar, b6Var2, d3Var, 5);
            X(str2, haVar.f424935a, 5, null);
            d0(this, null, 1, null);
            ((f0) getPlayer()).resumeDownload();
        }
        u8 u8Var = this.lifecycle;
        if (u8Var != null) {
            u8Var.t(haVar.f424938d, haVar, 0);
        }
        u uVar = this.bufferProgressConsumer;
        if (uVar != null) {
            h hVar = uVar.f425206c;
            dj2.g gVar = hVar != null ? hVar.f211922d : null;
            fj2.f fVar = gVar instanceof fj2.f ? (fj2.f) gVar : null;
            if (fVar != null) {
                Iterator it = fVar.t0().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((j5) next).getItemId() == haVar.f424940f.getFeedId()) {
                        break;
                    }
                }
                j5 j5Var = (j5) next;
                if (j5Var != null) {
                    r1 r1Var = j5Var instanceof r1 ? (r1) j5Var : null;
                    e eVar = (r1Var == null || (contextInStream = r1Var.getContextInStream()) == null) ? null : contextInStream.f355301d;
                    if (eVar != null) {
                        eVar.f355314a = true;
                    }
                    m2.j(fVar.u0(), fVar.s0("onPreRenderToFirstFrame " + w.f(haVar)), null);
                }
            }
        }
        return true;
    }

    @Override // xm2.o9
    public void E() {
        W(this, null, false, false, 7, null);
    }

    public boolean H(Integer num) {
        u uVar;
        ha haVar;
        u8 u8Var;
        int i16;
        boolean z16;
        Context context;
        Intent intent;
        oh5.f0 f0Var;
        FeedData feedData;
        String description;
        FeedData feedData2;
        String nickName;
        FeedData feedData3;
        FeedData feedData4;
        s4 s4Var;
        q04 q04VarE;
        s4 s4Var2;
        q04 q04VarE2;
        s4 s4Var3;
        v72 v72VarF;
        String string;
        s4 s4Var4;
        v72 v72VarF2;
        s4 s4Var5;
        v72 v72VarF3;
        s4 s4Var6;
        String path;
        s4 s4Var7;
        String strM;
        FeedData feedData5;
        String str;
        m2.j(getFTPPTag(), "startOrPlay() " + getProxyState(), null);
        this.S.h();
        if (!this.isViewFocused) {
            m2.j(getFTPPTag(), "startOrPlay() return for isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        aq2.a aVar = this.L;
        if (aVar != null) {
            aVar.c("startOrPlay");
        }
        if (this.isFirstStart) {
            m2.j(getFTPPTag(), "startOrPlay#startOrPlay first time to play", null);
            u8 u8Var2 = this.lifecycle;
            if (u8Var2 != null) {
                ha haVar2 = this.mediaSource;
                u8Var2.j(haVar2 != null ? haVar2.f424938d : null, this.f122900z);
            }
            ha haVar3 = this.mediaSource;
            b74.a aVar2 = this.S;
            if (haVar3 == null || (str = haVar3.f424937c) == null) {
                i16 = 0;
            } else {
                d3 d3VarC = dl2.w.c(dl2.w.f214876a, str, false, false, false, 14, null);
                aVar2.F = d3VarC.field_cacheSize;
                int i17 = 2;
                if (this.f122897y == 2) {
                    i17 = 4;
                } else if (d3VarC.J0()) {
                    i17 = 3;
                } else if (!d3VarC.O0()) {
                    i17 = d3VarC.L0() ? 1 : 0;
                }
                m2.j(getFTPPTag(), "FTPP.startOrPlay hitPreloadSize:" + d3VarC.field_cacheSize + " hitPreload:" + i17, null);
                i16 = i17;
            }
            u8 u8Var3 = this.lifecycle;
            if (u8Var3 != null) {
                ha haVar4 = this.mediaSource;
                q04 q04Var = haVar4 != null ? haVar4.f424938d : null;
                int i18 = this.f122897y;
                long feedId = (haVar4 == null || (feedData5 = haVar4.f424940f) == null) ? 0L : feedData5.getFeedId();
                ha haVar5 = this.mediaSource;
                String str2 = "";
                String str3 = (haVar5 == null || (s4Var7 = haVar5.f424939e) == null || (strM = s4Var7.m()) == null) ? "" : strM;
                ha haVar6 = this.mediaSource;
                String str4 = (haVar6 == null || (s4Var6 = haVar6.f424939e) == null || (path = s4Var6.getPath()) == null) ? "" : path;
                ha haVar7 = this.mediaSource;
                float integer = (haVar7 == null || (s4Var5 = haVar7.f424939e) == null || (v72VarF3 = s4Var5.f()) == null) ? 0.0f : v72VarF3.getInteger(6);
                ha haVar8 = this.mediaSource;
                float integer2 = (haVar8 == null || (s4Var4 = haVar8.f424939e) == null || (v72VarF2 = s4Var4.f()) == null) ? 0.0f : v72VarF2.getInteger(7);
                ha haVar9 = this.mediaSource;
                if (haVar9 != null && (s4Var3 = haVar9.f424939e) != null && (v72VarF = s4Var3.f()) != null && (string = v72VarF.getString(3)) != null) {
                    str2 = string;
                }
                ha haVar10 = this.mediaSource;
                long integer3 = (haVar10 == null || (s4Var2 = haVar10.f424939e) == null || (q04VarE2 = s4Var2.e()) == null) ? 0L : q04VarE2.getInteger(3);
                ha haVar11 = this.mediaSource;
                long integer4 = (haVar11 == null || (s4Var = haVar11.f424939e) == null || (q04VarE = s4Var.e()) == null) ? 0L : q04VarE.getInteger(7);
                ha haVar12 = this.mediaSource;
                int position = (haVar12 == null || (feedData4 = haVar12.f424940f) == null) ? 0 : feedData4.getPosition();
                ha haVar13 = this.mediaSource;
                int positionType = (haVar13 == null || (feedData3 = haVar13.f424940f) == null) ? 0 : feedData3.getPositionType();
                ha haVar14 = this.mediaSource;
                String str5 = (haVar14 == null || (feedData2 = haVar14.f424940f) == null || (nickName = feedData2.getNickName()) == null) ? "-1" : nickName;
                ha haVar15 = this.mediaSource;
                u8Var3.g(q04Var, haVar4, i18, new b74.d(feedId, str3, str4, integer, integer2, str2, integer3, integer4, position, positionType, str5, (haVar15 == null || (feedData = haVar15.f424940f) == null || (description = feedData.getDescription()) == null) ? "-1" : description, this.f122897y, i16, this.f122868e, SystemClock.uptimeMillis()));
                z16 = false;
            } else {
                z16 = false;
            }
            this.isFirstStart = z16;
            this.M.f425293e = SystemClock.elapsedRealtime();
            g0.INSTANCE.B(1505L, 252L, 1L);
            ha haVar16 = this.mediaSource;
            if (haVar16 != null) {
                u uVar2 = this.bufferProgressConsumer;
                if (uVar2 != null) {
                    uVar2.e(haVar16, "firstPlay");
                }
                y8 y8Var = ((w6) n0.c(w6.class)).X;
                if (y8Var != null) {
                    long j16 = aVar2.F;
                    c player = getPlayer();
                    String mediaId = haVar16.f424937c;
                    o.g(mediaId, "mediaId");
                    o.g(player, "player");
                    ConcurrentSkipListMap concurrentSkipListMap = y8Var.f425305a;
                    if (concurrentSkipListMap.size() > 50) {
                        concurrentSkipListMap.remove(concurrentSkipListMap.firstKey());
                    }
                    v8 v8Var = (v8) concurrentSkipListMap.get(mediaId);
                    if (v8Var != null) {
                        w8 w8Var = (w8) y8Var.f425306b.get(mediaId);
                        v8Var.f425238a = w8Var != null ? w8Var.f425259d : j16;
                        if (y8Var.a(player)) {
                            v8Var.f425240c++;
                        }
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        concurrentSkipListMap.put(mediaId, new v8(j16, 0, 0, 0));
                    }
                }
                ia iaVar = this.onMuteListener;
                FinderVideoLayout finderVideoLayout = iaVar instanceof FinderVideoLayout ? (FinderVideoLayout) iaVar : null;
                if (finderVideoLayout != null && (context = finderVideoLayout.getContext()) != null) {
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("FLOAT_BALL_KEY");
                    boolean z17 = !(stringExtra == null || stringExtra.length() == 0);
                    if (haVar16.f424940f.getPositionType() > 0 && !z17) {
                        FinderAudioVolumeController finderAudioVolumeController = (FinderAudioVolumeController) ((n) ((w6) n0.c(w6.class)).Y).getValue();
                        finderAudioVolumeController.getClass();
                        if (finderAudioVolumeController.C3() && !finderAudioVolumeController.f122719h) {
                            a20 a20Var = a20.f118939a;
                            finderAudioVolumeController.f122724p = ((Number) ((o32.g) ((n) a20.f119190qb).getValue()).p()).floatValue();
                            float fFloatValue = ((Number) ((o32.g) ((n) a20.f119220sb).getValue()).p()).floatValue();
                            finderAudioVolumeController.f122725q = fFloatValue;
                            if (finderAudioVolumeController.f122724p >= 0.0f && fFloatValue >= 0.0f) {
                                Object systemService = a3.f181960a.getSystemService("audio");
                                o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                                AudioManager audioManager = (AudioManager) systemService;
                                int streamVolume = audioManager.getStreamVolume(3);
                                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                                float f16 = streamMaxVolume;
                                finderAudioVolumeController.f122726r = streamVolume / f16;
                                boolean zB3 = finderAudioVolumeController.B3();
                                d05.u uVar3 = d05.u.f207372a;
                                if (zB3) {
                                    float f17 = FinderAudioVolumeController.f122713x;
                                    int i19 = (int) (f16 * f17);
                                    if (f17 > 0.0f) {
                                        audioManager.setStreamVolume(3, i19, 4);
                                    }
                                    float fA3 = FinderAudioVolumeController.f122715z;
                                    if (fA3 > 0.0f) {
                                        fA3 = finderAudioVolumeController.A3(FinderAudioVolumeController.f122713x, fA3);
                                    } else if (FinderAudioVolumeController.f122714y <= 0.0f) {
                                        fA3 = 1.0f;
                                    }
                                    if (fA3 > 0.0f) {
                                        o9 o9VarF3 = ((FinderVideoRecycler) ((ia0) uVar3.e(f5.class).c(ia0.class))).F3(context);
                                        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
                                        if (finderThumbPlayerProxy != null) {
                                            finderThumbPlayerProxy.setVolume(fA3);
                                        }
                                    }
                                    float f18 = FinderAudioVolumeController.f122713x;
                                    String str6 = z.f182616a;
                                    if (vs4.c.a()) {
                                        int i26 = c4.f198366n;
                                        b4 b4Var = new b4(context);
                                        b4Var.f198353c = "set  \n \u7cfb\u7edf\u97f3\u91cf:" + f18 + " \n \u5a92\u4f53\u97f3\u91cf:" + fA3;
                                        b4Var.c();
                                    }
                                    m2.j("FinderAudioVolumeController", "onFirstEnterFeedStartPlay sys:" + FinderAudioVolumeController.f122713x + " volume:" + i19 + " player:" + FinderAudioVolumeController.f122714y + " debugTarget:" + FinderAudioVolumeController.f122715z + " targetResult:" + fA3, null);
                                } else {
                                    float f19 = finderAudioVolumeController.f122726r;
                                    if (f19 > 0.0f) {
                                        float f26 = finderAudioVolumeController.f122724p;
                                        if (f26 > 0.0f && f19 > f26) {
                                            finderAudioVolumeController.f122727s = finderAudioVolumeController.A3(f19, f26);
                                            m2.j("FinderAudioVolumeController", "onFirstEnterFeedStartPlay currentVolume:" + streamVolume + " max:" + streamMaxVolume + " percent:" + finderAudioVolumeController.f122726r + " threshold:" + finderAudioVolumeController.f122724p + " speed:" + finderAudioVolumeController.f122725q + " audioGain:" + finderAudioVolumeController.f122727s, null);
                                            o9 o9VarF32 = ((FinderVideoRecycler) ((ia0) uVar3.e(f5.class).c(ia0.class))).F3(context);
                                            FinderThumbPlayerProxy finderThumbPlayerProxy2 = o9VarF32 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF32 : null;
                                            if (finderThumbPlayerProxy2 != null) {
                                                if (((Number) ((o32.g) ((n) a20.f119205rb).getValue()).p()).intValue() == 1) {
                                                    finderThumbPlayerProxy2.setVolume(finderAudioVolumeController.f122727s);
                                                } else {
                                                    finderThumbPlayerProxy2.setVolume(finderAudioVolumeController.f122724p);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ia iaVar2 = this.onMuteListener;
        FinderVideoLayout finderVideoLayout2 = iaVar2 instanceof FinderVideoLayout ? (FinderVideoLayout) iaVar2 : null;
        Context context2 = finderVideoLayout2 != null ? finderVideoLayout2.getContext() : null;
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 != null) {
            String stringExtra2 = activity2.getIntent().getStringExtra("FLOAT_BALL_KEY");
            if (!(!(stringExtra2 == null || stringExtra2.length() == 0))) {
                activity2 = null;
            }
            if (activity2 != null && (haVar = this.mediaSource) != null && (u8Var = this.lifecycle) != null) {
                u8Var.i(new b74.c(haVar.f424940f.getFeedId(), 2, SystemClock.uptimeMillis()));
            }
        }
        if (T()) {
            m2.j(getFTPPTag(), "startOrPlay() return for currentPlayState:" + this.currentPlayState, null);
            ha haVar17 = this.mediaSource;
            if (haVar17 != null && ((Number) a20.f118939a.d0().p()).intValue() == 1 && this.currentPlayState == 6 && (uVar = this.bufferProgressConsumer) != null) {
                uVar.e(haVar17, "pause2play");
            }
            U(3);
            return false;
        }
        b6 b6Var = this.f122888u;
        if (b6Var != null) {
            b6Var.b();
        }
        ha haVar18 = this.mediaSource;
        b6 b6Var2 = this.f122888u;
        d3 d3Var = b6Var2 != null ? b6Var2.f424834g : null;
        if (haVar18 == null || b6Var2 == null || d3Var == null) {
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("startOrPlay() fail,mediaSource is null=");
            sb6.append(this.mediaSource == null);
            sb6.append(", mediaCache is null=");
            b6 b6Var3 = this.f122888u;
            sb6.append((b6Var3 != null ? b6Var3.f424834g : null) == null);
            m2.e(fTPPTag, sb6.toString(), null);
            return false;
        }
        boolean zJ0 = d3Var.J0();
        boolean zK = com.tencent.mm.vfs.w6.k(haVar18.f424936b);
        m2.j(getFTPPTag(), "startOrPlay() isAllCompleted:" + zJ0 + " isExist:" + zK + ' ' + getProxyState(), null);
        fn2.f fVar = new fn2.f();
        if (haVar18 instanceof in2.a) {
            V(haVar18.f424937c, haVar18.f424936b, 41, fVar);
            return true;
        }
        if ((haVar18 instanceof in2.b) && zJ0 && zK) {
            V(haVar18.f424937c, haVar18.f424936b, 42, fVar);
            return true;
        }
        X(haVar18.f424937c, haVar18.f424935a, 5, fVar);
        c0(fVar);
        return true;
    }

    @Override // xm2.o9
    public boolean I() {
        return false;
    }

    public void K() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b M(boolean z16, String str) {
        MMTextureViewRender mMTextureViewRender;
        a0();
        if (z16) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            mMTextureViewRender = new MMTextureViewRender(context);
        } else {
            Context context2 = a3.f181960a;
            o.f(context2, "getContext(...)");
            MMSurfaceViewRender mMSurfaceViewRender = new MMSurfaceViewRender(context2);
            mMSurfaceViewRender.setSurfaceViewSwitchHelper(this.f122895x0);
            mMTextureViewRender = mMSurfaceViewRender;
        }
        mMTextureViewRender.setTagPrefix("FTPP.FinderThumbPlayerProxy");
        mMTextureViewRender.setOpaqueInfo(true);
        d6 d6Var = this.f122871h;
        if (d6Var == null) {
            o.o("playerListener");
            throw null;
        }
        mMTextureViewRender.setSurfaceListener(d6Var);
        m2.j("FTPP.FinderThumbPlayerProxy", "getRenderView " + str + " renderView:" + mMTextureViewRender + " version:" + Build.VERSION.SDK_INT, null);
        return mMTextureViewRender;
    }

    public final void N(boolean z16) {
        Runnable runnable = this.G;
        if (runnable != null) {
            this.F.removeCallbacks(runnable);
            this.G = null;
        }
        this.isBuffering = false;
        ma videoViewCallback = getVideoViewCallback();
        if (videoViewCallback != null) {
            ha haVar = this.mediaSource;
            videoViewCallback.g2("", haVar != null ? haVar.f424937c : null, z16);
        }
        ha haVar2 = this.mediaSource;
        String str = haVar2 != null ? haVar2.f424937c : null;
        if (str != null) {
            ((t0) t0.f344539d).j(new h6(str), 20L);
        }
    }

    public boolean O(String invokeSource) {
        Context context;
        ha haVar;
        FeedData feedData;
        Intent intent;
        y8 y8Var;
        Context context2;
        ha haVar2;
        FeedData feedData2;
        Intent intent2;
        y8 y8Var2;
        o.g(invokeSource, "invokeSource");
        if (this.f122880q) {
            return false;
        }
        b renderView = getRenderView();
        String stringExtra = null;
        stringExtra = null;
        String stringExtra2 = null;
        stringExtra = null;
        MMSurfaceViewRender mMSurfaceViewRender = renderView instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) renderView : null;
        if (mMSurfaceViewRender != null) {
            mMSurfaceViewRender.setAlpha(1.0f);
        }
        if (o.b(invokeSource, "startInternal")) {
            if (this.f122897y != 2) {
                m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + this.f122897y, null);
                return false;
            }
            y5 y5Var = this.M;
            y5Var.getClass();
            y5Var.f425292d = "\u9884\u6e32\u67d3";
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered rendered for " + this.f122897y, null);
            this.M.f425293e = SystemClock.elapsedRealtime() - this.M.f425293e;
            aq2.a aVar = this.L;
            if (aVar != null) {
                aVar.b("onRendered");
            }
            u8 u8Var = this.lifecycle;
            if (u8Var != null) {
                ha haVar3 = this.mediaSource;
                u8Var.C(haVar3 != null ? haVar3.f424938d : null, ((f0) getPlayer()).f432413h);
            }
            this.f122880q = true;
            ha haVar4 = this.mediaSource;
            if (haVar4 != null && (y8Var2 = ((w6) n0.c(w6.class)).X) != null) {
                y8Var2.b(haVar4.f424937c, getPlayer());
            }
            ia iaVar = this.onMuteListener;
            FinderVideoLayout finderVideoLayout = iaVar instanceof FinderVideoLayout ? (FinderVideoLayout) iaVar : null;
            if (finderVideoLayout != null && (context2 = finderVideoLayout.getContext()) != null && (haVar2 = this.mediaSource) != null && (feedData2 = haVar2.f424940f) != null) {
                Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity != null && (intent2 = activity.getIntent()) != null) {
                    stringExtra2 = intent2.getStringExtra("FLOAT_BALL_KEY");
                }
                boolean z16 = !(stringExtra2 == null || stringExtra2.length() == 0);
                if (feedData2.getPositionType() > 0 && !z16) {
                    ((FinderAudioVolumeController) ((n) ((w6) n0.c(w6.class)).Y).getValue()).E3(context2);
                }
            }
        } else {
            if (!o.b(invokeSource, "onFirstFrameRendered")) {
                m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + this.f122897y, null);
                return false;
            }
            int i16 = this.f122897y;
            if (i16 != 0) {
                if (i16 != 1) {
                    m2.s(getFTPPTag(), "FTPP.handleOnFirstFrameRendered " + invokeSource + " return for " + this.f122897y, null);
                    return false;
                }
                m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered background prepared first frame " + getProxyState(), null);
                setBgPrepareStatus(2);
                u8 u8Var2 = this.lifecycle;
                if (u8Var2 != null) {
                    ha haVar5 = this.mediaSource;
                    u8Var2.d(haVar5 != null ? haVar5.f424938d : null);
                }
                u8 u8Var3 = this.lifecycle;
                if (u8Var3 == null) {
                    return false;
                }
                ha haVar6 = this.mediaSource;
                u8Var3.p(haVar6 != null ? haVar6.f424938d : null, haVar6, 0);
                return false;
            }
            m2.j(getFTPPTag(), "FTPP.handleOnFirstFrameRendered onFirstFrameRendered " + getProxyState(), null);
            this.M.f425293e = SystemClock.elapsedRealtime() - this.M.f425293e;
            u8 u8Var4 = this.lifecycle;
            if (u8Var4 != null) {
                ha haVar7 = this.mediaSource;
                u8Var4.C(haVar7 != null ? haVar7.f424938d : null, ((f0) getPlayer()).f432413h);
            }
            this.f122880q = true;
            ha haVar8 = this.mediaSource;
            if (haVar8 != null && (y8Var = ((w6) n0.c(w6.class)).X) != null) {
                y8Var.b(haVar8.f424937c, getPlayer());
            }
            ia iaVar2 = this.onMuteListener;
            FinderVideoLayout finderVideoLayout2 = iaVar2 instanceof FinderVideoLayout ? (FinderVideoLayout) iaVar2 : null;
            if (finderVideoLayout2 != null && (context = finderVideoLayout2.getContext()) != null && (haVar = this.mediaSource) != null && (feedData = haVar.f424940f) != null) {
                Activity activity2 = context instanceof Activity ? (Activity) context : null;
                if (activity2 != null && (intent = activity2.getIntent()) != null) {
                    stringExtra = intent.getStringExtra("FLOAT_BALL_KEY");
                }
                boolean z17 = !(stringExtra == null || stringExtra.length() == 0);
                if (feedData.getPositionType() > 0 && !z17) {
                    ((FinderAudioVolumeController) ((n) ((w6) n0.c(w6.class)).Y).getValue()).E3(context);
                }
            }
        }
        return true;
    }

    public void P() {
        b renderView = getRenderView();
        MMSurfaceViewRender mMSurfaceViewRender = renderView instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) renderView : null;
        if (mMSurfaceViewRender != null) {
            mMSurfaceViewRender.setAlpha(1.0f);
        }
        b renderView2 = getRenderView();
        MMSurfaceViewRender mMSurfaceViewRender2 = renderView2 instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) renderView2 : null;
        if (mMSurfaceViewRender2 != null) {
            mMSurfaceViewRender2.post(new k6(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x035d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q() {
        /*
            Method dump skipped, instructions count: 945
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy.Q():void");
    }

    public final void R(String str, FeedData feedData) {
        b6 b6Var = this.f122888u;
        Integer numValueOf = b6Var != null ? Integer.valueOf(b6Var.hashCode()) : null;
        String strValueOf = String.valueOf(hashCode());
        int iHashCode = getPlayer().hashCode();
        boolean z16 = this.isViewFocused;
        float alpha = getAlpha();
        Surface surface = this.surface;
        Boolean boolValueOf = surface != null ? Boolean.valueOf(surface.isValid()) : null;
        int i16 = this.currentPlayState;
        int position = feedData.getPosition();
        String strT = v.t(feedData.getFeedId());
        String description = feedData.getDescription();
        String nickName = feedData.getNickName();
        a74.h hVar = this.f122895x0;
        String logTag = this.f122868e;
        hVar.getClass();
        o.g(logTag, "logTag");
        hVar.f1493f = true;
        hVar.f1489b = logTag.concat(".MMSurfaceViewSwitchHelper");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(position);
        sb6.append('.');
        Boolean bool = boolValueOf;
        sb6.append(w.k(description, 0, 0, 3, null));
        sb6.append('.');
        sb6.append(w.k(strValueOf, 0, 0, 3, null));
        this.f122868e = sb6.toString();
        getRenderView().setTagPrefix(this.f122868e);
        y5 y5Var = this.M;
        y5Var.getClass();
        o.g(str, "<set-?>");
        y5Var.f425289a = str;
        this.M.f425290b = position;
        u uVar = this.bufferProgressConsumer;
        if (uVar != null) {
            String tag = this.f122868e;
            o.g(tag, "tag");
            uVar.f425212i = tag;
        }
        m2.j(this.f122868e, "initFTPPTag pos:" + position + " mediaId:" + str + " feedId:" + strT + " nickName:" + nickName + " description:" + description + " viewFocus:" + z16 + "loaderProxyHashCode:" + numValueOf + " finderThumbPlayerProxyHashCode:" + strValueOf + " playerHashCode:" + iHashCode + " viewFocus:" + this.isViewFocused + " viewAlpha:" + alpha + " surfaceIsValid:" + bool + " playerState:" + i16, null);
    }

    public final void S(ha haVar, boolean z16) {
        oh5.o oVarDa;
        if (getRenderView() instanceof View) {
            Object renderView = getRenderView();
            o.e(renderView, "null cannot be cast to non-null type android.view.View");
            if (((View) renderView).getParent() != null) {
                Object renderView2 = getRenderView();
                o.e(renderView2, "null cannot be cast to non-null type android.view.View");
                removeView((View) renderView2);
            }
        }
        if (z16 || this.isPreloadedView) {
            setRenderView(getRenderView() instanceof MMTextureViewRender ? getRenderView() : M(true, "initRenderView#TextureView"));
            b renderView3 = getRenderView();
            MMTextureViewRender mMTextureViewRender = renderView3 instanceof MMTextureViewRender ? (MMTextureViewRender) renderView3 : null;
            if (mMTextureViewRender != null) {
                mMTextureViewRender.setPreloadMode(this.isPreloadedView);
            }
        } else {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((n) a20.f119141n7).getValue()).p()).intValue() == 2) {
                int iC = haVar.f424939e.c();
                setRenderView(iC == 3 || iC == 2 ? getRenderView() instanceof MMTextureViewRender ? M(false, "initRenderView#SurfaceView") : getRenderView() : getRenderView() instanceof MMTextureViewRender ? getRenderView() : M(true, "initRenderView#TextureView"));
            }
        }
        boolean z17 = getRenderView() instanceof MMSurfaceViewRender;
        y5 y5Var = this.M;
        if (z17) {
            y5Var.getClass();
            y5Var.f425295g = "SurfaceView";
        } else {
            y5Var.getClass();
            y5Var.f425295g = "TextureView";
        }
        String strG = haVar.f424939e.g();
        y5Var.getClass();
        o.g(strG, "<set-?>");
        y5Var.f425296h = strG;
        Size size = this.videoResolutionSize;
        if (size != null) {
            oVarDa = new oh5.o(Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal()), Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()));
        } else {
            Size sizeG = cl2.z.g(haVar.f424939e.e(), this.f122887t1);
            v0 v0Var = (v0) n0.c(v0.class);
            Context context = getContext();
            o.f(context, "getContext(...)");
            oVarDa = ((dz0.w8) v0Var).da(context, sizeG.getWidth(), sizeG.getHeight());
        }
        b renderView4 = getRenderView();
        MMSurfaceViewRender mMSurfaceViewRender = renderView4 instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) renderView4 : null;
        if (mMSurfaceViewRender != null) {
            mMSurfaceViewRender.setAlpha(0.0f);
        }
        int iIntValue = ((Number) oVarDa.f319916e).intValue();
        int iIntValue2 = ((Number) oVarDa.f319917f).intValue();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Object renderView5 = getRenderView();
        o.e(renderView5, "null cannot be cast to non-null type android.view.View");
        addView((View) renderView5, layoutParams);
        getRenderView().a(iIntValue, iIntValue2);
        p();
        m2.j(getFTPPTag(), "initRenderView renderView:" + getRenderView() + " isLongVideo:false containerWidth:" + iIntValue + " containerHeight:" + iIntValue2 + ' ' + getProxyState(), null);
    }

    public final boolean T() {
        switch (this.currentPlayState) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public final boolean U(int i16) {
        boolean z16;
        m2.j(getFTPPTag(), "playWithSource() source=" + i16 + ' ' + getProxyState() + ' ', null);
        if (!this.isViewFocused) {
            m2.j(getFTPPTag(), "playWithSource() return for isViewFocused:" + this.isViewFocused, null);
            return false;
        }
        switch (this.currentPlayState) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z16 = true;
                break;
            default:
                z16 = false;
                break;
        }
        if (!z16) {
            m2.j(getFTPPTag(), "playWithSource() return for currentState:" + this.currentPlayState, null);
            return false;
        }
        boolean zIsPlaying = isPlaying();
        if (zIsPlaying && i16 != -1) {
            m2.j(getFTPPTag(), "playWithSource() return for isPlaying:" + zIsPlaying, null);
            return false;
        }
        fn2.f fVar = new fn2.f();
        int i17 = this.currentPlayState;
        if (!(i17 == 4 || i17 == 5 || i17 == 6 || i17 == 7)) {
            if (!(this.currentPlayState == 3)) {
                Z(0, fVar);
            }
        } else if (this.isOnlyAudio) {
            e0(fVar);
        } else {
            Surface surface = this.surface;
            if (surface != null) {
                if ((surface.isValid() ? surface : null) != null) {
                    e0(fVar);
                }
            }
        }
        c0(fVar);
        ((f0) getPlayer()).resumeDownload();
        return true;
    }

    public final void V(String mediaId, String str, int i16, fn2.f fVar) {
        if (TextUtils.isEmpty(str)) {
            m2.s(getFTPPTag(), "prepareCacheFile(), return for online url:" + str, null);
            return;
        }
        y5 y5Var = this.M;
        y5Var.getClass();
        y5Var.f425292d = "\u9884\u52a0\u8f7d\u5b8c\u6210";
        u uVar = this.bufferProgressConsumer;
        if (uVar != null) {
            uVar.f425213j = true;
        }
        String strI = com.tencent.mm.vfs.w6.i(str, false);
        m2.j(getFTPPTag(), "prepareCacheFile(), cache file:" + strI + ", isExists:" + com.tencent.mm.vfs.w6.k(strI) + ' ' + getProxyState(), null);
        f0 f0Var = (f0) getPlayer();
        f0Var.getClass();
        o.g(mediaId, "mediaId");
        f0Var.f432414i = mediaId;
        ((f0) getPlayer()).setDataSource(strI);
        l(2);
        Z(i16, fVar);
    }

    public final boolean X(String mediaId, String str, int i16, fn2.f fVar) {
        s4 s4Var;
        boolean z16 = false;
        if (TextUtils.isEmpty(str)) {
            m2.s(getFTPPTag(), "prepareOnlineUrl(), return for online url:" + str + "  " + getProxyState(), null);
            return false;
        }
        m2.j(getFTPPTag(), "prepareOnlineUrl(), online url:" + str + "  " + getProxyState(), null);
        TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
        builder.fileId(mediaId);
        ha haVar = this.mediaSource;
        if (haVar != null && (s4Var = haVar.f424939e) != null && s4Var.d()) {
            z16 = true;
        }
        if (z16) {
            builder.downloadParam(new TPDownloadParamData(18));
        } else {
            builder.downloadParam(new TPDownloadParamData(11));
        }
        f0 f0Var = (f0) getPlayer();
        f0Var.getClass();
        o.g(mediaId, "mediaId");
        f0Var.f432414i = mediaId;
        ((f0) getPlayer()).setVideoInfo(builder.build());
        ((f0) getPlayer()).setDataSource(str);
        l(2);
        return Z(i16, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Z(int r30, fn2.f r31) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy.Z(int, fn2.f):boolean");
    }

    @Override // pp2.k4
    public boolean a(double d16, boolean z16) {
        return w(d16, z16, 1);
    }

    public final void a0() {
        m2.j(getFTPPTag(), "releaseSurface " + getProxyState() + ", isReusing = " + this.P, null);
        if (this.surface != null) {
            setRenderSurface(null);
            Surface surface = this.surface;
            if (surface != null) {
                surface.release();
            }
            this.surface = null;
            this.currSurfaceTexture = null;
        }
    }

    @Override // pp2.k4
    public void b() {
        m2.j(getFTPPTag(), "onRelease onReleaseInternal FinderThumbPlayerProxy " + hashCode() + ' ' + getProxyState(), null);
        this.f122900z = null;
        a0();
        o5 o5Var = this.f122881q1;
        if (o5Var != null) {
            o5Var.a();
        }
        this.f122881q1 = null;
        this.downloadCallback = null;
        v.N("FTPP.FinderThumbPlayerProxy", new q6(new r6(this, "onRelease")));
        R1.remove(Integer.valueOf(hashCode()));
        if (this.P) {
            S1.clear();
            T1.clear();
        }
        this.f122888u = null;
        this.onMuteListener = null;
        this.bufferProgressConsumer = null;
    }

    public final boolean b0(long j16, boolean z16, int i16) {
        if (!T()) {
            return false;
        }
        int i17 = this.currentPlayState;
        if (!(i17 == 4 || i17 == 5 || i17 == 6 || i17 == 7)) {
            return false;
        }
        m2.j(getFTPPTag(), "seekToMs " + j16 + ' ' + z16, null);
        this.isSeeking = true;
        h0 h0Var = new h0();
        ha haVar = this.mediaSource;
        String str = haVar != null ? haVar.f424937c : null;
        h0Var.f292782d = str;
        if (str != null) {
            ((t0) t0.f344539d).j(new t6(h0Var, j16), 20L);
        }
        ((f0) getPlayer()).seekTo((int) j16, i16);
        if (z16) {
            play();
        }
        return true;
    }

    @Override // pp2.k4
    public void c() {
        m2.j(getFTPPTag(), "onUIDestroy " + getProxyState(), null);
        stop();
        setVideoViewCallback(null);
    }

    public final void c0(fn2.f fVar) {
        dj2.g gVar;
        oa oaVar;
        dj2.g gVar2;
        m2.j(getFTPPTag(), "startCdnDownload()", null);
        if (this.isStartCdn) {
            m2.j(getFTPPTag(), "startCdnDownload() already start cdn " + getProxyState(), null);
            return;
        }
        b6 b6Var = this.f122888u;
        d3 d3Var = b6Var != null ? b6Var.f424834g : null;
        if (b6Var == null || d3Var == null) {
            return;
        }
        m2.j(getFTPPTag(), "startCdnDownload() " + d3Var.P0() + ' ' + getProxyState(), null);
        h hVar = this.mediaPreloadCore;
        String str = b6Var.f424831d;
        if (hVar != null && (gVar2 = hVar.f211922d) != null) {
            ((fj2.f) gVar2).v0(str, true, b6Var.f424832e.f424940f.getPosition());
        }
        if (d3Var.J0()) {
            m2.j(getFTPPTag(), "startCdnDownload() downloadFinish " + getProxyState(), null);
            return;
        }
        int i16 = 0;
        i0(false);
        boolean zContainsKey = S1.containsKey(str);
        HashSet hashSet = T1;
        boolean zContains = hashSet.contains(str);
        m2.j(getFTPPTag(), "startCdnDownload: isLongTermId = " + zContainsKey + " isLongTermView = " + this.P + " hasStartDownloadLongTermId = " + zContains, null);
        if (!zContains || this.P) {
            if (this.P) {
                m2.j(getFTPPTag(), "startCdnDownload: stopStreamDownloadTask, force stop duplicate download task", null);
                ((na0.z) ((oa0.s) n0.c(oa0.s.class))).ga().j(str, null);
            }
            if (zContainsKey) {
                if (!this.P) {
                    this.Q = true;
                }
                hashSet.add(str);
            }
            h hVar2 = this.mediaPreloadCore;
            if (hVar2 != null && (gVar = hVar2.f211922d) != null) {
                i16 = ((fj2.f) gVar).f229717g;
            }
            ((na0.z) ((oa0.s) n0.c(oa0.s.class))).ga().g(str, new u6(b6Var, i16), new v6(this, fVar, d3Var, b6Var));
        } else {
            i0(true);
        }
        this.isStartCdn = true;
        ha haVar = this.mediaSource;
        if (haVar == null || (oaVar = this.downloadCallback) == null) {
            return;
        }
        oaVar.m(haVar.f424939e);
    }

    public final void e0(fn2.f fVar) {
        boolean z16;
        m2.j(getFTPPTag(), "startInternal() " + getProxyState(), null);
        O("startInternal");
        ha haVar = this.mediaSource;
        b6 b6Var = this.f122888u;
        d3 d3Var = b6Var != null ? b6Var.f424834g : null;
        if (haVar != null && b6Var != null && d3Var != null) {
            int i16 = ((haVar instanceof in2.a) || (((z16 = haVar instanceof in2.b)) && d3Var.J0() && com.tencent.mm.vfs.w6.k(haVar.f424936b))) ? 2 : z16 ? 3 : -1;
            boolean z17 = this.isViewFocused && this.currentPlayState == 6;
            int i17 = this.commentScene;
            q04 q04Var = haVar.f424938d;
            s64.b bVar = new s64.b(i16, 1, i17, 1, q04Var != null ? q04Var.getLong(24) : 0L, getFTPPTag(), 0, 64, null);
            y yVarXd = ((w6) n0.c(w6.class)).xd();
            long feedId = haVar.f424940f.getFeedId();
            String mediaId = haVar.f424937c;
            long currentPositionMs = ((f0) getPlayer()).getCurrentPositionMs();
            long durationMs = ((f0) getPlayer()).getDurationMs();
            yVarXd.getClass();
            o.g(mediaId, "mediaId");
            v.N("FinderNetworkFlowReport_Thread", new fn2.s(yVarXd, mediaId, durationMs, d3Var, z17, bVar, feedId, fVar, currentPositionMs));
        }
        setBgPrepareStatus(0);
        aq2.a aVar = this.L;
        if (aVar != null) {
            aVar.c("start");
        }
        ((f0) getPlayer()).start();
        l(5);
        ha haVar2 = this.mediaSource;
        if (haVar2 != null) {
            f0(haVar2);
        }
        SystemClock.elapsedRealtime();
    }

    public final void f0(ha haVar) {
        e4 e4Var;
        m2.j(getFTPPTag(), "startProgressTimer " + getProxyState(), null);
        boolean z16 = false;
        if (this.D == null) {
            e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new y6(this, haVar, ((w6) n0.c(w6.class)).xd()), true);
            this.D = e4Var2;
            e4Var2.setLogging(false);
        }
        e4 e4Var3 = this.D;
        if (e4Var3 != null && e4Var3.e()) {
            z16 = true;
        }
        if (!z16 || (e4Var = this.D) == null) {
            return;
        }
        e4Var.c(0L, 20L);
    }

    public final void g0(fn2.f fVar) {
        dj2.g gVar;
        m2.j(getFTPPTag(), "stopCdnDownload()", null);
        if (!this.isStartCdn) {
            m2.j(getFTPPTag(), "stopCdnDownload() not start cdn " + getProxyState(), null);
            return;
        }
        b6 b6Var = this.f122888u;
        if (b6Var != null) {
            m2.j(getFTPPTag(), "stopCdnDownload() " + getProxyState(), null);
            h hVar = this.mediaPreloadCore;
            String str = b6Var.f424831d;
            if (hVar != null && (gVar = hVar.f211922d) != null) {
                ((fj2.f) gVar).v0(str, false, b6Var.f424832e.f424940f.getPosition());
            }
            b6Var.c(false);
            boolean zContainsKey = S1.containsKey(str);
            m2.j(getFTPPTag(), "stopCdnDownload: isLongTermId = " + zContainsKey + " isLongTermView = " + this.P + " hasStartDownloadInNormalView = " + this.Q, null);
            if (!zContainsKey || this.P || this.Q) {
                if (zContainsKey) {
                    this.Q = false;
                    T1.remove(str);
                }
                ((na0.z) ((oa0.s) n0.c(oa0.s.class))).ga().j(str, new z6(this, fVar, b6Var));
                this.isStartCdn = false;
            }
        }
    }

    @Override // xm2.o9
    public Bitmap getBitmap() {
        return getRenderView().getBitmap();
    }

    public final long getBufferDurationMs() {
        return ((f0) getPlayer()).getPlayerBufferedDurationMs() - ((f0) getPlayer()).getCurrentPositionMs();
    }

    public final u getBufferProgressConsumer() {
        return this.bufferProgressConsumer;
    }

    public final int getCommentScene() {
        return this.commentScene;
    }

    @Override // xm2.o9
    /* renamed from: getContextTag, reason: from getter */
    public int getF118012z() {
        return this.H;
    }

    public /* bridge */ /* synthetic */ ImageView getCoverImage() {
        return null;
    }

    public final SurfaceTexture getCurrSurfaceTexture() {
        return this.currSurfaceTexture;
    }

    @Override // pp2.k4
    public long getCurrentPlayMs() {
        return ((f0) getPlayer()).getCurrentPositionMs();
    }

    @Override // pp2.k4
    public int getCurrentPlaySecond() {
        return (int) (((f0) getPlayer()).getCurrentPositionMs() / 1000);
    }

    public final int getCurrentPlayState() {
        return this.currentPlayState;
    }

    @Override // pp2.k4
    public long getCurrentStartPlayMs() {
        return getStartPlayMs();
    }

    public final oa getDownloadCallback() {
        return this.downloadCallback;
    }

    public final boolean getEnterSeekMode() {
        return this.enterSeekMode;
    }

    @Override // xm2.o9
    public m getEventDetector() {
        return this;
    }

    @Override // sb5.m
    public k getEventDetectorAdapter() {
        return this.f122867d;
    }

    public final String getFTPPTag() {
        return "FTPP." + this.f122868e + '.' + this.isViewFocused;
    }

    public final boolean getForceMute() {
        return this.forceMute;
    }

    public final boolean getHasDeleteOnce() {
        return this.hasDeleteOnce;
    }

    @Override // xm2.o9
    public boolean getIsNeverStart() {
        return !T();
    }

    @Override // xm2.o9
    public boolean getIsShouldPlayResume() {
        return this.isShouldPlayResume;
    }

    public final u8 getLifecycle() {
        return this.lifecycle;
    }

    /* renamed from: getMediaPreloadCore$plugin_finder_release, reason: from getter */
    public final h getMediaPreloadCore() {
        return this.mediaPreloadCore;
    }

    public final ha getMediaSource() {
        return this.mediaSource;
    }

    public final ia getOnMuteListener() {
        return this.onMuteListener;
    }

    public final ja getOnPlayerStopListener() {
        return this.onPlayerStopListener;
    }

    public final ITPPlayerListener.IOnSeekCompleteListener getOnSeekCompleteListener() {
        return this.onSeekCompleteListener;
    }

    @Override // xm2.o9
    public ViewParent getParentView() {
        return getParent();
    }

    /* renamed from: getPlayReportInfo, reason: from getter */
    public final b74.a getS() {
        return this.S;
    }

    public final float getPlaySpeedRatio() {
        return this.playSpeedRatio;
    }

    @Override // xm2.o9
    public final c getPlayer() {
        c cVar = this.player;
        if (cVar != null) {
            return cVar;
        }
        o.o("player");
        throw null;
    }

    public final t getPlayerBufferController() {
        return this.playerBufferController;
    }

    @Override // b42.a
    public View getPlayerView() {
        return this;
    }

    public final long getPreloadStageOneSize() {
        String videoMediaId;
        v72 v72VarF;
        ha haVar = this.mediaSource;
        long integer = (haVar == null || (v72VarF = haVar.f424939e.f()) == null) ? 0L : v72VarF.getInteger(1);
        return (integer > 0 || (videoMediaId = getVideoMediaId()) == null) ? integer : dl2.w.c(dl2.w.f214876a, videoMediaId, false, false, false, 14, null).field_firstStagePreloadSize;
    }

    public final b getRenderView() {
        b bVar = this.renderView;
        if (bVar != null) {
            return bVar;
        }
        o.o("renderView");
        throw null;
    }

    public final long getRequestOffset() {
        return this.requestOffset;
    }

    public long getStartPlayMs() {
        return 0L;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    @Override // xm2.o9
    public j9 getVideoAdapter() {
        return null;
    }

    @Override // pp2.k4
    public int getVideoDuration() {
        return (int) (((f0) getPlayer()).getDurationMs() / 1000);
    }

    @Override // pp2.k4
    public long getVideoDurationMs() {
        return ((f0) getPlayer()).getDurationMs();
    }

    @Override // xm2.o9
    public String getVideoMediaId() {
        String str;
        ha haVar = this.mediaSource;
        return (haVar == null || (str = haVar.f424937c) == null) ? "" : str;
    }

    @Override // xm2.o9
    /* renamed from: getVideoMediaInfo */
    public ha getF118002p() {
        return this.mediaSource;
    }

    /* renamed from: getVideoPlayTrace, reason: from getter */
    public final aq2.a getL() {
        return this.L;
    }

    public final Size getVideoResolutionSize() {
        return this.videoResolutionSize;
    }

    @Override // pp2.k4
    public View getVideoView() {
        return this;
    }

    public ma getVideoViewCallback() {
        return this.videoViewCallback;
    }

    @Override // pp2.k4
    /* renamed from: getVideoViewFocused, reason: from getter */
    public boolean getIsViewFocused() {
        return this.isViewFocused;
    }

    @Override // xm2.o9
    public void h() {
    }

    public final void h0() {
        m2.j(getFTPPTag(), "stopProgressTimer :" + this.D + ' ' + getProxyState(), null);
        ha haVar = this.mediaSource;
        if (haVar != null) {
            v.V(new a7(this, haVar, getCurrentPlayMs(), getVideoDurationMs()));
        }
        e4 e4Var = this.D;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.E;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    public final void i0(boolean z16) {
        m2.j(getFTPPTag(), "updateIsReaStartDownloader() isReaStartDownloader:" + z16, null);
        this.N.set(z16);
    }

    @Override // b42.a
    public boolean isMute() {
        return ((f0) getPlayer()).f432407b;
    }

    @Override // pp2.k4
    public boolean isPlaying() {
        return this.currentPlayState == 5;
    }

    public void l(int i16) {
        e4 e4Var;
        m2.j(getFTPPTag(), "changePlayerState from:" + this.currentPlayState + " to:" + i16, null);
        if (i16 == 4 && this.currentPlayState != 3) {
            m2.s(getFTPPTag(), "changePlayerState from:" + this.currentPlayState + " to:" + i16 + " return for error state.", null);
            return;
        }
        this.currentPlayState = i16;
        int i17 = this.currentPlayState;
        this.S.f12943g = i17;
        if (this.mediaSource == null) {
            m2.j(getFTPPTag(), "FTPP.handlePlayerStateChange() return for null", null);
            return;
        }
        if (i17 == 5) {
            ma videoViewCallback = getVideoViewCallback();
            if (videoViewCallback != null) {
                ha haVar = this.mediaSource;
                videoViewCallback.k("", haVar != null ? haVar.f424937c : null);
            }
            u8 u8Var = this.lifecycle;
            if (u8Var != null) {
                ha haVar2 = this.mediaSource;
                u8Var.x(haVar2 != null ? haVar2.f424938d : null);
            }
            ha haVar3 = this.mediaSource;
            if (haVar3 != null) {
                f0(haVar3);
                m2.j(getFTPPTag(), "startProgressTimer " + getProxyState(), null);
                if (this.E == null) {
                    this.E = new e4("TP.MonitorTimer", (d4) new xm2.w6(this), true);
                }
                e4 e4Var2 = this.E;
                if ((e4Var2 != null && e4Var2.e()) && (e4Var = this.E) != null) {
                    e4Var.c(0L, 1000L);
                }
            }
            h0 h0Var = new h0();
            ha haVar4 = this.mediaSource;
            String str = haVar4 != null ? haVar4.f424937c : null;
            h0Var.f292782d = str;
            if (str != null) {
                ((t0) t0.f344539d).j(new l6(h0Var), 20L);
            }
        } else if (i17 == 6) {
            ma videoViewCallback2 = getVideoViewCallback();
            if (videoViewCallback2 != null) {
                ha haVar5 = this.mediaSource;
                videoViewCallback2.h("", haVar5 != null ? haVar5.f424937c : null);
            }
            b74.a aVar = this.S;
            aVar.H = this.P1;
            aVar.I = Math.max(((f0) getPlayer()).getCurrentPositionMs(), this.Q1);
            u8 u8Var2 = this.lifecycle;
            if (u8Var2 != null) {
                ha haVar6 = this.mediaSource;
                u8Var2.G(haVar6 != null ? haVar6.f424938d : null, this.S.a());
            }
            h0();
            h0 h0Var2 = new h0();
            ha haVar7 = this.mediaSource;
            String str2 = haVar7 != null ? haVar7.f424937c : null;
            h0Var2.f292782d = str2;
            if (str2 != null) {
                ((t0) t0.f344539d).j(new m6(h0Var2), 20L);
            }
        }
        if (i17 == 1 || i17 == 9) {
            m2.j(getFTPPTag(), "FTPP.handlePlayerStateChange() player stop or idle " + getProxyState(), null);
            ja jaVar = this.onPlayerStopListener;
            if (jaVar != null) {
                jaVar.a();
            }
        }
    }

    @Override // xm2.o9
    /* renamed from: m, reason: from getter */
    public boolean getF118006t() {
        return this.f122894x;
    }

    public final void p() {
        cf2 cf2Var;
        k1 k1Var;
        m4 m4Var = this.f122874m;
        oh5.f0 f0Var = null;
        if (m4Var != null && (cf2Var = m4Var.f425055a) != null) {
            if (m4Var == null || (k1Var = m4Var.f425056b) == null) {
                k1Var = k1.CROP;
            }
            setScaleType(k1Var);
            int f164505i = getRenderView().getF164505i();
            int f164506m = getRenderView().getF164506m();
            float f16 = f164506m;
            float f17 = cf2Var.getFloat(3) * f16;
            float f18 = f16 * cf2Var.getFloat(4);
            m2.j(getFTPPTag(), "checkRenderCropRect: top=" + f17 + ", bottom=" + f18 + ", renderVideoWidth=" + f164505i + ", renderVideoHeight=" + f164506m, null);
            getRenderView().setCropRect(new Rect(0, (int) f17, f164505i, (int) f18));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            getRenderView().setCropRect(new Rect());
        }
    }

    public boolean pause() {
        if (!T()) {
            m2.j(getFTPPTag(), "pause() return for state:" + this.currentPlayState, null);
            return false;
        }
        m2.j(getFTPPTag(), "pause()  " + getProxyState(), null);
        fn2.f fVar = new fn2.f();
        if (isPlaying()) {
            k(this, false, 1, null);
            ((f0) getPlayer()).pause();
            if (!(((Number) ((o32.g) ((n) a20.Ta).getValue()).p()).intValue() == 1) || !this.isViewFocused) {
                ((f0) getPlayer()).pauseDownload();
            }
            if (!this.isViewFocused) {
                N(false);
            }
            l(6);
        } else {
            if ((this.currentPlayState == 3) && !this.isViewFocused) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                stop();
                m2.j(getFTPPTag(), "pause() preparing stop cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
            }
        }
        boolean z16 = this.isViewFocused && this.currentPlayState == 6;
        ha haVar = this.mediaSource;
        if (haVar != null) {
            y yVarXd = ((w6) n0.c(w6.class)).xd();
            String mediaId = haVar.f424937c;
            b6 b6Var = this.f122888u;
            d3 d3Var = b6Var != null ? b6Var.f424834g : null;
            long currentPositionMs = ((f0) getPlayer()).getCurrentPositionMs();
            long durationMs = ((f0) getPlayer()).getDurationMs();
            yVarXd.getClass();
            o.g(mediaId, "mediaId");
            v.N("FinderNetworkFlowReport_Thread", new l(yVarXd, mediaId, z16, d3Var, currentPositionMs, durationMs, fVar));
        }
        if (!(((Number) ((o32.g) ((n) a20.Ta).getValue()).p()).intValue() == 1) || !this.isViewFocused || this.P) {
            g0(fVar);
        }
        h0();
        ha haVar2 = this.mediaSource;
        if (haVar2 != null) {
            b74.a aVar = this.S;
            aVar.H = this.P1;
            aVar.I = Math.max(((f0) getPlayer()).getCurrentPositionMs(), this.Q1);
            u8 u8Var = this.lifecycle;
            if (u8Var != null) {
                u8Var.G(haVar2.f424938d, this.S.a());
            }
        }
        return true;
    }

    @Override // pp2.k4
    public boolean play() {
        boolean zT = T();
        m2.j(getFTPPTag(), "play() isStartPlay:" + zT, null);
        return !zT ? k4.o(this, null, 1, null) : U(0);
    }

    public final void setBufferProgressConsumer(u uVar) {
        this.bufferProgressConsumer = uVar;
    }

    public final void setBuffering(boolean z16) {
        this.isBuffering = z16;
    }

    public final void setCommentScene(int i16) {
        this.commentScene = i16;
    }

    @Override // xm2.o9
    public void setContextTag(int i16) {
        this.H = i16;
    }

    public final void setCropRect(Rect cropRect) {
        o.g(cropRect, "cropRect");
        getRenderView().setCropRect(cropRect);
    }

    public final void setCurrSurfaceTexture(SurfaceTexture surfaceTexture) {
        this.currSurfaceTexture = surfaceTexture;
    }

    public final void setCurrentPlayState(int i16) {
        this.currentPlayState = i16;
    }

    @Override // pp2.k4
    public void setCustomSurfaceTexture(SurfaceTexture texture) {
        o.g(texture, "texture");
        Surface surface = new Surface(texture);
        if (!surface.isValid()) {
            m2.e(getFTPPTag(), "setCustomSurfaceTexture: surface is invalid", null);
        }
        m2.j(getFTPPTag(), "setCustomSurfaceTexture: success", null);
        this.f122882r = true;
        this.currSurfaceTexture = texture;
        this.surface = surface;
        setRenderSurface(surface);
        U(4);
    }

    public final void setDownloadCallback(oa oaVar) {
        this.downloadCallback = oaVar;
    }

    public final void setEnterSeekMode(boolean z16) {
        this.enterSeekMode = z16;
    }

    @Override // xm2.o9
    public void setFinderVideoPlayTrace(aq2.a aVar) {
        aq2.a aVar2 = this.L;
        boolean z16 = false;
        if (aVar2 != null) {
            if (!(aVar2.f8726c == 3)) {
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        this.L = aVar;
    }

    public final void setFirstStart(boolean z16) {
        this.isFirstStart = z16;
    }

    public final void setForceMute(boolean z16) {
        this.forceMute = z16;
    }

    @Override // xm2.o9
    public void setFullScreenEnjoy(boolean z16) {
        this.f122887t1 = z16;
    }

    public final void setHasDeleteOnce(boolean z16) {
        this.hasDeleteOnce = z16;
    }

    @Override // pp2.k4
    public void setIMMVideoViewCallback(ma _callback) {
        o.g(_callback, "_callback");
        setVideoViewCallback(_callback);
    }

    public void setInterceptDetach(boolean z16) {
    }

    @Override // xm2.o9
    public void setIsShouldPlayResume(boolean z16) {
        m2.j(getFTPPTag(), "setIsShouldPlayResume() " + z16 + ' ' + getProxyState(), null);
        this.isShouldPlayResume = z16;
    }

    @Override // xm2.o9
    public void setIsShowBasicControls(boolean z16) {
    }

    public final void setLifecycle(u8 u8Var) {
        this.lifecycle = u8Var;
    }

    @Override // pp2.k4
    public void setLoop(boolean z16) {
        m2.j(getFTPPTag(), "setLoop loop:" + z16, null);
        ((f0) getPlayer()).setLoopback(z16);
    }

    public final void setMediaPreloadCore$plugin_finder_release(h hVar) {
        this.mediaPreloadCore = hVar;
    }

    public final void setMediaSource(ha haVar) {
        this.mediaSource = haVar;
    }

    @Override // pp2.k4
    public void setMute(boolean z16) {
        m2.j(getFTPPTag(), "setMute: isMute=" + z16 + " isViewFocused:" + this.isViewFocused, null);
        if (!this.forceMute || z16) {
            if (this.isViewFocused) {
                this.S.N = z16 ? 1 : 0;
            }
            ((f0) getPlayer()).setOutputMute(z16);
            ia iaVar = this.onMuteListener;
            if (iaVar != null) {
                iaVar.g(z16);
            }
        }
    }

    public final void setOnMuteListener(ia iaVar) {
        this.onMuteListener = iaVar;
    }

    public final void setOnPlayerStopListener(ja jaVar) {
        this.onPlayerStopListener = jaVar;
    }

    public final void setOnSeekCompleteListener(ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        this.onSeekCompleteListener = iOnSeekCompleteListener;
    }

    public final void setOnlyAudio(boolean z16) {
        this.isOnlyAudio = z16;
    }

    public final void setPlaySpeed(float f16) {
        FeedData feedData;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("setPlaySpeed: ratio = ");
        sb6.append(f16);
        sb6.append(", mediaId = ");
        ha haVar = this.mediaSource;
        sb6.append(haVar != null ? haVar.f424937c : null);
        sb6.append(", feedId = ");
        ha haVar2 = this.mediaSource;
        sb6.append(v.t((haVar2 == null || (feedData = haVar2.f424940f) == null) ? 0L : feedData.getFeedId()));
        m2.j(fTPPTag, sb6.toString(), null);
        getPlayer().setPlaySpeedRatio(f16);
        this.playSpeedRatio = f16;
        b74.a aVar = this.S;
        if (aVar.K < f16) {
            aVar.K = f16;
        }
        u8 u8Var = this.lifecycle;
        if (u8Var != null) {
            u8Var.b(f16);
        }
        t tVar = this.playerBufferController;
        if (tVar == null || !((Boolean) ((o32.g) ((n) a20.f119101kc).getValue()).p()).booleanValue()) {
            return;
        }
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        tVar.f425188j = f16;
        m2.j("FinderBufCtr", "onSpeedChange:" + tVar.f425188j, null);
        tVar.a(tVar.f425186h, "onSpeedChange");
    }

    public final void setPlaySpeedRatio(float f16) {
        this.playSpeedRatio = f16;
    }

    public final void setPlayer(c cVar) {
        o.g(cVar, "<set-?>");
        this.player = cVar;
    }

    public final void setPlayerBufferController(t tVar) {
        this.playerBufferController = tVar;
    }

    @Override // xm2.o9
    public void setPreloadedView(boolean z16) {
        this.isPreloadedView = z16;
    }

    public void setPreview(boolean z16) {
        this.f122894x = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setRemeasureTextureView(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L1d
            a74.b r5 = r4.getRenderView()
            boolean r2 = r5 instanceof com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender
            if (r2 == 0) goto Lf
            com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender r5 = (com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender) r5
            goto L10
        Lf:
            r5 = r0
        L10:
            r2 = 1
            if (r5 == 0) goto L19
            boolean r5 = r5.isPreloadMode
            if (r5 != r2) goto L19
            r5 = r2
            goto L1a
        L19:
            r5 = r1
        L1a:
            if (r5 == 0) goto L1d
            goto L1e
        L1d:
            r2 = r1
        L1e:
            a74.b r5 = r4.getRenderView()
            boolean r3 = r5 instanceof com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender
            if (r3 == 0) goto L29
            com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender r5 = (com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender) r5
            goto L2a
        L29:
            r5 = r0
        L2a:
            if (r5 != 0) goto L2d
            goto L30
        L2d:
            r5.setPreloadMode(r1)
        L30:
            if (r2 == 0) goto L4b
            java.lang.String r5 = r4.getFTPPTag()
            java.lang.String r1 = "setRemeasureTextureView force request layout!"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r1, r0)
            a74.b r5 = r4.getRenderView()
            boolean r1 = r5 instanceof com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender
            if (r1 == 0) goto L46
            r0 = r5
            com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender r0 = (com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender) r0
        L46:
            if (r0 == 0) goto L4b
            r0.requestLayout()
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy.setRemeasureTextureView(boolean):void");
    }

    public void setRenderSurface(Surface surface) {
        ConditionVariable conditionVariable = this.f122883r1;
        if (conditionVariable != null) {
            conditionVariable.block();
        }
        o5 o5Var = this.f122881q1;
        oh5.f0 f0Var = null;
        if (o5Var != null) {
            if (surface == null) {
                ((f0) getPlayer()).setSurface(null);
                synchronized (s5.f425165g) {
                    s5 s5Var = s5.f425166h;
                    if (s5Var != null) {
                        s5Var.f425169b.post(new n5(o5Var, s5Var));
                    }
                }
            } else {
                ((f0) getPlayer()).setSurface((Surface) o5Var.f425103f.get());
                synchronized (s5.f425165g) {
                    s5 s5Var2 = s5.f425166h;
                    if (s5Var2 != null) {
                        s5Var2.f425169b.post(new i5(surface, o5Var, s5Var2));
                    }
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((f0) getPlayer()).setSurface(surface);
        }
    }

    public final void setRenderView(b bVar) {
        o.g(bVar, "<set-?>");
        this.renderView = bVar;
    }

    public final void setRequestOffset(long j16) {
        this.requestOffset = j16;
    }

    @Override // xm2.o9
    public void setScaleType(k1 scaleType) {
        o.g(scaleType, "scaleType");
        if ((scaleType == k1.COVER || scaleType == k1.CROP) && ((getContext() instanceof FinderHomeAffinityUI) || (getContext() instanceof FinderHomeUI))) {
            FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) d05.u.f207372a.e(w6.class).a(FinderVideoRecycler.class);
            finderVideoRecycler.getClass();
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            finderVideoRecycler.B3(new u80(FinderThumbPlayerProxy.class, MMSurfaceViewRender.class, f0Var));
            int i16 = f0Var.f292775d;
            if (i16 > 0) {
                m2.s(getFTPPTag(), "setScaleType fix to SCALE_TYPE_CENTER_INSIDE context:" + getContext() + " count:" + i16, null);
                getRenderView().setScaleType(1);
                return;
            }
        }
        int iOrdinal = scaleType.ordinal();
        if (iOrdinal == 2) {
            getRenderView().setScaleType(1);
        } else if (iOrdinal == 3) {
            getRenderView().setScaleType(0);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            getRenderView().setScaleType(3);
        }
    }

    public final void setScalingInfo(m4 m4Var) {
        this.f122874m = m4Var;
        p();
    }

    public final void setSeeking(boolean z16) {
        this.isSeeking = z16;
    }

    public final void setShouldPlayResume(boolean z16) {
        this.isShouldPlayResume = z16;
    }

    public final void setStartCdn(boolean z16) {
        this.isStartCdn = z16;
    }

    public final void setSurface(Surface surface) {
        this.surface = surface;
    }

    @Override // xm2.o9
    public void setVideoMuteListener(ia muteListener) {
        o.g(muteListener, "muteListener");
        this.onMuteListener = muteListener;
        if (muteListener instanceof FinderVideoLayout) {
            u uVar = this.bufferProgressConsumer;
            if (uVar != null) {
                ((FinderVideoLayout) muteListener).getPlayEventSubscriber();
                uVar.f425206c = this.mediaPreloadCore;
            }
            u uVar2 = this.bufferProgressConsumer;
            if (uVar2 != null) {
                String tag = this.f122868e;
                o.g(tag, "tag");
                uVar2.f425212i = tag;
            }
            t tVar = this.playerBufferController;
            if (tVar != null) {
                ((FinderVideoLayout) muteListener).getPlayEventSubscriber();
                h hVar = this.mediaPreloadCore;
                tVar.f425189k = hVar;
                Object obj = hVar != null ? hVar.f211922d : null;
                fj2.f fVar = obj instanceof fj2.f ? (fj2.f) obj : null;
                if (fVar == null) {
                    return;
                }
                fVar.f229730w = new xm2.s(tVar);
            }
        }
    }

    @Override // xm2.o9
    public void setVideoPlayLifecycle(pa paVar) {
        this.lifecycle = paVar instanceof u8 ? (u8) paVar : null;
    }

    public final void setVideoResolutionSize(Size size) {
        this.videoResolutionSize = size;
    }

    public void setVideoViewCallback(ma maVar) {
        this.videoViewCallback = maVar;
    }

    @Override // pp2.k4
    public void setVideoViewFocused(boolean z16) {
        u uVar;
        m2.j(getFTPPTag(), "setVideoViewFocused " + z16 + ' ' + getProxyState(), null);
        this.isViewFocused = z16;
        if (z16 || (uVar = this.bufferProgressConsumer) == null || ((Number) a20.f118939a.d0().p()).intValue() != 1) {
            return;
        }
        uVar.f425209f = false;
        uVar.f425210g = false;
    }

    public final void setViewFocused(boolean z16) {
        this.isViewFocused = z16;
    }

    public final void setVolume(float f16) {
        m2.j(getFTPPTag(), "setVolume ratio:" + f16, null);
        if (f16 <= 0.0f) {
            return;
        }
        ((f0) getPlayer()).setAudioGainRatio(f16);
    }

    public void stop() {
        fn2.f fVar;
        y8 y8Var;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j(getFTPPTag(), "stop " + getProxyState(), null);
        if (!T()) {
            m2.j(getFTPPTag(), "stop return for isStartPlay onPlayerStopListener:" + this.onPlayerStopListener + ". " + getProxyState(), null);
            ja jaVar = this.onPlayerStopListener;
            if (jaVar != null) {
                jaVar.a();
            }
        }
        ha haVar = this.mediaSource;
        if (haVar != null && (y8Var = ((w6) n0.c(w6.class)).X) != null) {
            String tag = this.f122868e;
            String mediaId = haVar.f424937c;
            o.g(tag, "tag");
            o.g(mediaId, "mediaId");
            v8 v8Var = (v8) y8Var.f425305a.remove(mediaId);
            if (v8Var != null) {
                w8 w8Var = (w8) y8Var.f425306b.remove(mediaId);
                m2.j("FinderVideoPlayMonitor", tag + " removePreloadTask " + w8Var, null);
                v8Var.f425241d = w8Var != null ? w8Var.f425256a : 0;
            } else {
                v8Var = null;
            }
            m2.j("FinderVideoPlayMonitor", tag + " removePlayTask " + v8Var, null);
            if (v8Var != null) {
                b74.a aVar = this.S;
                long j16 = v8Var.f425238a;
                int i16 = v8Var.f425239b;
                int i17 = v8Var.f425240c;
                int i18 = v8Var.f425241d;
                aVar.f12955v = j16;
                aVar.f12956w = i16;
                aVar.f12957x = i17;
                aVar.f12958y = i18;
            }
        }
        b74.a aVar2 = this.S;
        AtomicInteger atomicInteger = t.f425178n;
        aVar2.L = t.f425178n.get();
        b74.a aVar3 = this.S;
        aVar3.H = this.P1;
        aVar3.I = Math.max(((f0) getPlayer()).getCurrentPositionMs(), this.Q1);
        u8 u8Var = this.lifecycle;
        if (u8Var != null) {
            u8Var.A(this.mediaSource, this.S.a());
        }
        l(8);
        fn2.f fVar2 = new fn2.f();
        ha haVar2 = this.mediaSource;
        b6 b6Var = this.f122888u;
        d3 d3Var = b6Var != null ? b6Var.f424834g : null;
        if (haVar2 == null || b6Var == null || d3Var == null) {
            fVar = fVar2;
        } else {
            y yVarXd = ((w6) n0.c(w6.class)).xd();
            String mediaId2 = haVar2.f424937c;
            ((f0) getPlayer()).getDurationMs();
            yVarXd.getClass();
            o.g(mediaId2, "mediaId");
            v.N("FinderNetworkFlowReport_Thread", new fn2.w(yVarXd, mediaId2));
            y yVarXd2 = ((w6) n0.c(w6.class)).xd();
            String mediaId3 = haVar2.f424937c;
            b6 b6Var2 = this.f122888u;
            d3 d3Var2 = b6Var2 != null ? b6Var2.f424834g : null;
            long currentPositionMs = ((f0) getPlayer()).getCurrentPositionMs();
            long durationMs = ((f0) getPlayer()).getDurationMs();
            yVarXd2.getClass();
            o.g(mediaId3, "mediaId");
            fVar = fVar2;
            v.N("FinderNetworkFlowReport_Thread", new fn2.t(yVarXd2, mediaId3, d3Var2, currentPositionMs, durationMs, fVar));
        }
        h0();
        try {
            getPlayer().stop();
        } catch (Throwable th6) {
            m2.s("FTPP.FinderThumbPlayerProxy", "stop e:" + th6, null);
        }
        this.isSeeking = false;
        l(9);
        ((f0) getPlayer()).reset();
        l(1);
        an2.a fTPPLog = getFTPPLog();
        fTPPLog.f4636a = 0L;
        fTPPLog.f4637b = 0L;
        fTPPLog.f4638c = 0L;
        getRenderView().reset();
        this.S.k();
        this.E1 = null;
        this.f122895x0.b();
        this.mediaPreloadCore = null;
        this.videoResolutionSize = null;
        g0(fVar);
        this.isFirstStart = true;
        this.f122880q = false;
        this.isShouldPlayResume = false;
        this.G1 = 0L;
        t tVar = this.playerBufferController;
        if (tVar != null) {
            tVar.f425189k = null;
        }
        setBgPrepareStatus(0);
        m2.j(getFTPPTag(), "stop end time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    @Override // android.view.View
    public String toString() {
        return getFTPPTag();
    }

    @Override // xm2.o9
    public void u() {
        b renderView = getRenderView();
        Surface surface = this.surface;
        Bitmap coverBitmap = getCoverBitmap();
        a74.h hVar = this.f122895x0;
        hVar.a(renderView, surface, coverBitmap);
        Object renderView2 = getRenderView();
        o.e(renderView2, "null cannot be cast to non-null type android.view.View");
        hVar.e((View) renderView2);
    }

    @Override // xm2.o9
    public void v(s4 video, boolean z16, FeedData feedData) {
        ha bVar;
        o.g(video, "video");
        o.g(feedData, "feedData");
        aq2.a aVar = this.L;
        if (aVar != null) {
            aVar.c("setMediaInfo");
        }
        q04 q04VarE = video.e();
        String strM = video.m();
        if (strM == null) {
            strM = "";
        }
        R(strM, feedData);
        if (z16) {
            String string = q04VarE.getString(0);
            bVar = new in2.a("", string == null ? "" : string, video.m(), q04VarE, video, feedData);
        } else {
            bVar = new in2.b(video.getUrl(), video.getPath(), video.m(), q04VarE, video, feedData);
        }
        this.mediaSource = bVar;
        b6 b6Var = this.f122888u;
        if (o.b(b6Var != null ? b6Var.f424831d : null, bVar.f424937c)) {
            m2.s(getFTPPTag(), "setVideoMediaInfo(), duplicated mediaId " + this.f122888u, null);
        } else {
            ha haVar = this.mediaSource;
            o.d(haVar);
            ha haVar2 = this.mediaSource;
            o.d(haVar2);
            this.f122888u = new b6(this, haVar.f424937c, haVar2);
            m2.j(getFTPPTag(), "setVideoMediaInfo(), init proxy " + this.f122888u, null);
        }
        ha haVar3 = this.mediaSource;
        o.d(haVar3);
        S(haVar3, false);
        b74.a aVar2 = this.S;
        aVar2.k();
        ha haVar4 = this.mediaSource;
        o.d(haVar4);
        String mediaId = haVar4.f424937c;
        o.g(mediaId, "mediaId");
        aVar2.f12940d = mediaId;
        aVar2.h();
    }

    @Override // pp2.k4
    public boolean w(double d16, boolean z16, int i16) {
        return b0(fi5.d.c(d16 * 1000), z16, i16);
    }

    @Override // pp2.k4
    /* renamed from: x, reason: from getter */
    public boolean getF118001o() {
        return this.f122880q;
    }

    @Override // xm2.o9
    public int z() {
        FeedData feedData;
        m2.j(getFTPPTag(), "pauseWithCancel " + getProxyState(), null);
        this.S.g();
        i2 i2Var = (i2) d05.u.f207372a.e(w6.class).a(i2.class);
        ha haVar = this.mediaSource;
        h2 h2VarE3 = i2Var.E3((haVar == null || (feedData = haVar.f424940f) == null) ? 0L : feedData.getId());
        if (h2VarE3 != null) {
            h2VarE3.f366248e = getCurrentPlayMs();
            h2VarE3.f366249f = this.playSpeedRatio;
        }
        pause();
        return 0;
    }

    @Override // xm2.o9
    public Object getPlayer() {
        return getPlayer();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderThumbPlayerProxy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f122867d = new d(new f(this).b());
        this.f122868e = "FTPP.FinderThumbPlayerProxy";
        this.isFirstStart = true;
        this.fTPPKVReporter = oh5.h.a(e6.f424890d);
        this.fTPPLog = oh5.h.a(f6.f424908d);
        this.F = new q3(Looper.getMainLooper());
        this.H = -1;
        this.M = new y5("", 0, "", "", 0L, 0, "", "", 0L);
        this.N = new AtomicBoolean(true);
        this.S = new b74.a();
        this.playSpeedRatio = 1.0f;
        this.commentScene = -111;
        this.f122895x0 = new a74.h(this);
        a20 a20Var = a20.f118939a;
        this.f122898y0 = ((Number) ((o32.g) ((n) a20.f119130mb).getValue()).p()).intValue() == 1;
        this.f122873l1 = ((Number) ((o32.g) ((n) a20.f119145nb).getValue()).p()).intValue() == 1;
        this.f122893w1 = new q3("tp");
        this.H1 = 3000;
        this.I1 = 3;
        this.requestOffset = -1L;
        Q();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderThumbPlayerProxy(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f122867d = new d(new f(this).b());
        this.f122868e = "FTPP.FinderThumbPlayerProxy";
        this.isFirstStart = true;
        this.fTPPKVReporter = oh5.h.a(e6.f424890d);
        this.fTPPLog = oh5.h.a(f6.f424908d);
        this.F = new q3(Looper.getMainLooper());
        this.H = -1;
        this.M = new y5("", 0, "", "", 0L, 0, "", "", 0L);
        this.N = new AtomicBoolean(true);
        this.S = new b74.a();
        this.playSpeedRatio = 1.0f;
        this.commentScene = -111;
        this.f122895x0 = new a74.h(this);
        a20 a20Var = a20.f118939a;
        this.f122898y0 = ((Number) ((o32.g) ((n) a20.f119130mb).getValue()).p()).intValue() == 1;
        this.f122873l1 = ((Number) ((o32.g) ((n) a20.f119145nb).getValue()).p()).intValue() == 1;
        this.f122893w1 = new q3("tp");
        this.H1 = 3000;
        this.I1 = 3;
        this.requestOffset = -1L;
        Q();
    }
}
