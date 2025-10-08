package com.tencent.mm.plugin.finder.video;

import a4.a;
import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.autogen.events.FinderSeekEvent;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.fl;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import d05.u;
import d05.z;
import di5.p;
import dl.ga;
import dl.zc;
import dz0.w6;
import e32.e1;
import fi5.d;
import fk2.a4;
import fk2.f3;
import fk2.g5;
import fk2.l1;
import fk2.o0;
import fk2.p1;
import fk2.x0;
import fk2.y0;
import fk2.z0;
import g42.f;
import g42.i;
import gn2.m;
import j42.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mh4.v0;
import nt0.kc;
import oe2.p4;
import oe2.s4;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.k4;
import pp2.ma;
import s.e;
import sb0.w1;
import to2.e2;
import to2.h2;
import to2.i2;
import vp2.b;
import wk5.i0;
import wq4.h24;
import wq4.q04;
import wq4.tb2;
import wq4.xe2;
import xm2.a8;
import xm2.b8;
import xm2.c8;
import xm2.d8;
import xm2.f8;
import xm2.h8;
import xm2.h9;
import xm2.i8;
import xm2.i9;
import xm2.ia;
import xm2.k9;
import xm2.l7;
import xm2.l8;
import xm2.m4;
import xm2.m7;
import xm2.m8;
import xm2.m9;
import xm2.n8;
import xm2.n9;
import xm2.o7;
import xm2.o8;
import xm2.o9;
import xm2.oa;
import xm2.p7;
import xm2.p8;
import xm2.p9;
import xm2.q7;
import xm2.q8;
import xm2.r7;
import xm2.r8;
import xm2.s7;
import xm2.s8;
import xm2.t7;
import xm2.t8;
import xm2.u7;
import xm2.u8;
import xm2.v7;
import xm2.w7;
import xm2.x7;
import xm2.y3;
import xm2.y7;

@Metadata(d1 = {"\u0000\u00e6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0006\u00e7\u0001\u009e\u0001\u00e8\u0001B!\b\u0016\u0012\b\u0010\u00e0\u0001\u001a\u00030\u00df\u0001\u0012\n\u0010\u00e2\u0001\u001a\u0005\u0018\u00010\u00e1\u0001\u00a2\u0006\u0006\b\u00e3\u0001\u0010\u00e4\u0001B*\b\u0016\u0012\b\u0010\u00e0\u0001\u001a\u00030\u00df\u0001\u0012\n\u0010\u00e2\u0001\u001a\u0005\u0018\u00010\u00e1\u0001\u0012\u0007\u0010\u00e5\u0001\u001a\u00020\u0007\u00a2\u0006\u0006\b\u00e3\u0001\u0010\u00e6\u0001J\b\u0010\b\u001a\u00020\u0007H\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0007J\u0006\u0010\u001c\u001a\u00020\u0007R\"\u0010 \u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u0010+\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R*\u00101\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010!\"\u0004\b0\u0010#R\u001b\u00105\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b7\u00104R\u001b\u0010;\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b:\u00104R\u001b\u0010>\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b=\u00104R\u001b\u0010A\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b@\u00104R\u001b\u0010D\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010&\u001a\u0004\bC\u0010!R!\u0010J\u001a\b\u0012\u0004\u0012\u00020F0E8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010&\u001a\u0004\bH\u0010IR\u001b\u0010N\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010&\u001a\u0004\bL\u0010MR\u001b\u0010Q\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010&\u001a\u0004\bP\u0010MR$\u0010Y\u001a\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010c\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bb\u0010\u001f\u001a\u0004\bc\u0010!\"\u0004\bd\u0010#R\"\u0010f\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\be\u0010\u001f\u001a\u0004\bf\u0010!\"\u0004\bg\u0010#R\"\u0010k\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010\u001f\u001a\u0004\bi\u0010!\"\u0004\bj\u0010#R$\u0010s\u001a\u0004\u0018\u00010l8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010{\u001a\u0004\u0018\u00010t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0085\u0001\u001a\u00020$8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0083\u0001\u0010&\u001a\u0005\b\u0084\u0001\u0010(R\u001e\u0010\u0088\u0001\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0086\u0001\u0010&\u001a\u0005\b\u0087\u0001\u0010(R.\u0010\u008a\u0001\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d8\u0016@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\b\u0089\u0001\u0010\u001f\u001a\u0005\b\u008a\u0001\u0010!\"\u0005\b\u008b\u0001\u0010#R&\u0010\u008f\u0001\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0015\n\u0005\b\u008c\u0001\u0010\u001f\u001a\u0005\b\u008d\u0001\u0010!\"\u0005\b\u008e\u0001\u0010#R,\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001d\u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R,\u0010\u00a5\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\b\u009f\u0001\u0010\u00a0\u0001\u001a\u0006\b\u00a1\u0001\u0010\u00a2\u0001\"\u0006\b\u00a3\u0001\u0010\u00a4\u0001R,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010\u00a6\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a7\u0001\u0010\u00a8\u0001\u001a\u0006\b\u00a9\u0001\u0010\u00aa\u0001\"\u0006\b\u00ab\u0001\u0010\u00ac\u0001R,\u0010\u00b5\u0001\u001a\u0005\u0018\u00010\u00ae\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00af\u0001\u0010\u00b0\u0001\u001a\u0006\b\u00b1\u0001\u0010\u00b2\u0001\"\u0006\b\u00b3\u0001\u0010\u00b4\u0001R,\u0010\u00bd\u0001\u001a\u0005\u0018\u00010\u00b6\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b7\u0001\u0010\u00b8\u0001\u001a\u0006\b\u00b9\u0001\u0010\u00ba\u0001\"\u0006\b\u00bb\u0001\u0010\u00bc\u0001RA\u0010\u00c5\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u001d\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u00be\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bf\u0001\u0010\u00c0\u0001\u001a\u0006\b\u00c1\u0001\u0010\u00c2\u0001\"\u0006\b\u00c3\u0001\u0010\u00c4\u0001RA\u0010\u00c9\u0001\u001a\u001a\u0012\u0004\u0012\u00020\u001d\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u00be\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c6\u0001\u0010\u00c0\u0001\u001a\u0006\b\u00c7\u0001\u0010\u00c2\u0001\"\u0006\b\u00c8\u0001\u0010\u00c4\u0001R,\u0010\u00d1\u0001\u001a\u0005\u0018\u00010\u00ca\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00cb\u0001\u0010\u00cc\u0001\u001a\u0006\b\u00cd\u0001\u0010\u00ce\u0001\"\u0006\b\u00cf\u0001\u0010\u00d0\u0001R(\u0010\u00d6\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\b\u00d2\u0001\u0010\u0086\u0001\u001a\u0005\b\u00d3\u0001\u00104\"\u0006\b\u00d4\u0001\u0010\u00d5\u0001R&\u0010\u00d8\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00d7\u0001\u0010\u001f\u001a\u0005\b\u00d8\u0001\u0010!\"\u0005\b\u00d9\u0001\u0010#R \u0010\u00de\u0001\u001a\u00030\u00da\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00db\u0001\u0010&\u001a\u0006\b\u00dc\u0001\u0010\u00dd\u0001\u00a8\u0006\u00e9\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/FinderVideoLayout;", "Landroid/widget/FrameLayout;", "Lxm2/oa;", "Lpp2/ma;", "Lxm2/ia;", "Lxm2/m9;", "Lxm2/h9;", "", "getDefaultSeekMode", "Landroid/widget/ImageView;", "getVideoImageView", "resourceId", "Loh5/f0;", "setThumbBg", "Lg42/g;", "getVideoPlayBehavior", "Lg42/i;", "getPlayEventSubscriber", "getVideoDurationSec", "", "getVideoDurationMs", "getCurrentPosSec", "getCurrentPosMs", "Landroid/graphics/Bitmap;", "getBitmap", "", "getFTPPTag", "getPlayPercent", "getMaxPlayPercent", "", "e", "Z", "isEnableShowLoading", "()Z", "setEnableShowLoading", "(Z)V", "Landroid/view/View;", "h", "Loh5/g;", "getLoading", "()Landroid/view/View;", "loading", "m", "isSelectedToPlay", "setSelectedToPlay", "value", "n", "getRequestNotPlay", "setRequestNotPlay", "requestNotPlay", "o", "getAutoSeekHeadThreshold", "()I", "autoSeekHeadThreshold", "p", "getAutoSeekTailThreshold", "autoSeekTailThreshold", "q", "getAutoSeekRollbackTime", "autoSeekRollbackTime", "r", "getAutoSeekIntervalThreshold", "autoSeekIntervalThreshold", "s", "getAutoSeekLocalInterval", "autoSeekLocalInterval", "t", "getAutoSeekIsOpen", "autoSeekIsOpen", "Ljava/util/LinkedList;", "Lxm2/p9;", "u", "getVideoCallBackList", "()Ljava/util/LinkedList;", "videoCallBackList", "w", "getMuteBtn", "()Landroid/widget/ImageView;", "muteBtn", "x", "getThumbView", "thumbView", "Lxm2/o9;", "y", "Lxm2/o9;", "getVideoView", "()Lxm2/o9;", "setVideoView", "(Lxm2/o9;)V", "videoView", "Lxm2/k9;", "z", "Lxm2/k9;", "getVideoCore", "()Lxm2/k9;", "setVideoCore", "(Lxm2/k9;)V", "videoCore", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isLongVideo", "setLongVideo", "B", "isLoop", "setLoop", "C", "getReuseSamePlayer", "setReuseSamePlayer", "reuseSamePlayer", "Lcom/tencent/mm/pluginsdk/ui/k1;", "D", "Lcom/tencent/mm/pluginsdk/ui/k1;", "getScaleType", "()Lcom/tencent/mm/pluginsdk/ui/k1;", "setScaleType", "(Lcom/tencent/mm/pluginsdk/ui/k1;)V", "scaleType", "Lxm2/m4;", ExifInterface.LONGITUDE_EAST, "Lxm2/m4;", "getScalingInfoWrapper", "()Lxm2/m4;", "setScalingInfoWrapper", "(Lxm2/m4;)V", "scalingInfoWrapper", "F", "Lxm2/ia;", "getMuteListener", "()Lxm2/ia;", "setMuteListener", "(Lxm2/ia;)V", "muteListener", "H", "getRetryBtn", "retryBtn", "I", "getVideoTypeIv", "videoTypeIv", "J", "isMute", "setMute", "K", "b", "setPreRenderFirstFrame", "isPreRenderFirstFrame", "Le32/e1;", "M", "Le32/e1;", "getBulletLifecycle", "()Le32/e1;", "setBulletLifecycle", "(Le32/e1;)V", "bulletLifecycle", "Lxm2/u8;", "N", "Lxm2/u8;", "getLifecycle", "()Lxm2/u8;", "lifecycle", "Lxm2/m7;", "P", "Lxm2/m7;", "getPlayInfo", "()Lxm2/m7;", "setPlayInfo", "(Lxm2/m7;)V", "playInfo", "Lxm2/n9;", "Q", "Lxm2/n9;", "getSeekBarLayout", "()Lxm2/n9;", "setSeekBarLayout", "(Lxm2/n9;)V", "seekBarLayout", "Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "R", "Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "getNewSeekBarLayout", "()Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;", "setNewSeekBarLayout", "(Lcom/tencent/mm/plugin/finder/video/FinderFeedNewSeekBarLayout;)V", "newSeekBarLayout", "Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", ExifInterface.LATITUDE_SOUTH, "Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", "getLongVideoSeekBar", "()Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;", "setLongVideoSeekBar", "(Lcom/tencent/mm/plugin/finder/video/FinderLongVideoPlayerSeekBar;)V", "longVideoSeekBar", "Lkotlin/Function2;", ExifInterface.GPS_DIRECTION_TRUE, "Ldi5/p;", "getVideoPauseCallback", "()Ldi5/p;", "setVideoPauseCallback", "(Ldi5/p;)V", "videoPauseCallback", "U", "getThumbShowCallback", "setThumbShowCallback", "thumbShowCallback", "Lgn2/m;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lgn2/m;", "getVideoScaleCleanHelper", "()Lgn2/m;", "setVideoScaleCleanHelper", "(Lgn2/m;)V", "videoScaleCleanHelper", ExifInterface.LONGITUDE_WEST, "getPlayAdapterPosition", "setPlayAdapterPosition", "(I)V", "playAdapterPosition", "p0", "isEnablePlay", "setEnablePlay", "Lxo2/m;", "x0", "getTeenModeTempAuthUIC", "()Lxo2/m;", "teenModeTempAuthUIC", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "xm2/l7", "xm2/n7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderVideoLayout extends FrameLayout implements oa, ma, ia, m9, h9 {

    /* renamed from: u1 */
    public static final /* synthetic */ int f122927u1 = 0;

    /* renamed from: A */
    public boolean isLongVideo;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isLoop;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean reuseSamePlayer;

    /* renamed from: D, reason: from kotlin metadata */
    public k1 scaleType;

    /* renamed from: E */
    public m4 scalingInfoWrapper;

    /* renamed from: F, reason: from kotlin metadata */
    public ia muteListener;
    public LinkedList G;

    /* renamed from: H, reason: from kotlin metadata */
    public final g retryBtn;

    /* renamed from: I, reason: from kotlin metadata */
    public final g videoTypeIv;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean isMute;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean isPreRenderFirstFrame;
    public int L;

    /* renamed from: M, reason: from kotlin metadata */
    public e1 bulletLifecycle;

    /* renamed from: N, reason: from kotlin metadata */
    public final u8 lifecycle;

    /* renamed from: P, reason: from kotlin metadata */
    public m7 playInfo;

    /* renamed from: Q, reason: from kotlin metadata */
    public n9 seekBarLayout;

    /* renamed from: R, reason: from kotlin metadata */
    public FinderFeedNewSeekBarLayout newSeekBarLayout;

    /* renamed from: S */
    public FinderLongVideoPlayerSeekBar longVideoSeekBar;

    /* renamed from: T */
    public p videoPauseCallback;

    /* renamed from: U, reason: from kotlin metadata */
    public p thumbShowCallback;

    /* renamed from: V */
    public m videoScaleCleanHelper;

    /* renamed from: W */
    public int playAdapterPosition;

    /* renamed from: d */
    public String f122929d;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isEnableShowLoading;

    /* renamed from: f */
    public ImageView f122931f;

    /* renamed from: g */
    public final i2 f122932g;

    /* renamed from: h, reason: from kotlin metadata */
    public final g loading;

    /* renamed from: i */
    public boolean f122934i;

    /* renamed from: l1 */
    public int f122935l1;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isSelectedToPlay;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean requestNotPlay;

    /* renamed from: o, reason: from kotlin metadata */
    public final g autoSeekHeadThreshold;

    /* renamed from: p, reason: from kotlin metadata */
    public final g autoSeekTailThreshold;

    /* renamed from: p0, reason: from kotlin metadata */
    public boolean isEnablePlay;

    /* renamed from: p1 */
    public long f122941p1;

    /* renamed from: q, reason: from kotlin metadata */
    public final g autoSeekRollbackTime;

    /* renamed from: q1 */
    public long f122943q1;

    /* renamed from: r, reason: from kotlin metadata */
    public final g autoSeekIntervalThreshold;

    /* renamed from: r1 */
    public long f122945r1;

    /* renamed from: s, reason: from kotlin metadata */
    public final g autoSeekLocalInterval;

    /* renamed from: s1 */
    public int f122947s1;

    /* renamed from: t, reason: from kotlin metadata */
    public final g autoSeekIsOpen;

    /* renamed from: t1 */
    public float f122949t1;

    /* renamed from: u, reason: from kotlin metadata */
    public final g videoCallBackList;

    /* renamed from: v */
    public final b f122951v;

    /* renamed from: w, reason: from kotlin metadata */
    public final g muteBtn;

    /* renamed from: x, reason: from kotlin metadata */
    public final g thumbView;

    /* renamed from: x0, reason: from kotlin metadata */
    public final g teenModeTempAuthUIC;

    /* renamed from: y, reason: from kotlin metadata */
    public o9 videoView;

    /* renamed from: y0 */
    public float f122956y0;

    /* renamed from: z, reason: from kotlin metadata */
    public k9 videoCore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setTag("Finder.VideoLayout");
        setId(R.id.e_k);
        setImportantForAccessibility(2);
        this.f122929d = "Finder.VideoLayout";
        this.isEnableShowLoading = true;
        c1 c1VarA = u.f207372a.e(w6.class).a(i2.class);
        o.f(c1VarA, "get(...)");
        this.f122932g = (i2) c1VarA;
        this.loading = h.a(new b8(this));
        this.autoSeekHeadThreshold = h.a(o7.f425108d);
        this.autoSeekTailThreshold = h.a(t7.f425201d);
        this.autoSeekRollbackTime = h.a(s7.f425175d);
        this.autoSeekIntervalThreshold = h.a(p7.f425118d);
        this.autoSeekLocalInterval = h.a(r7.f425152d);
        this.autoSeekIsOpen = h.a(q7.f425132d);
        this.videoCallBackList = h.a(s8.f425176d);
        this.f122951v = new d8(this);
        this.muteBtn = h.a(new c8(this));
        this.thumbView = h.a(new p8(this));
        this.isLoop = true;
        this.G = new LinkedList();
        this.retryBtn = h.a(new h8(this));
        this.videoTypeIv = h.a(new t8(this));
        this.lifecycle = new a8(this);
        this.isEnablePlay = true;
        this.teenModeTempAuthUIC = h.a(new o8(this));
        this.f122956y0 = -1.0f;
        this.f122935l1 = -1;
        this.f122947s1 = 1;
        this.f122949t1 = 1.0f;
    }

    public static final void Q(FinderVideoLayout finderVideoLayout, int i16, e2 e2Var) {
        o9 videoView = finderVideoLayout.getVideoView();
        if (videoView != null) {
            if (!(!(videoView instanceof FinderFluentVideoView))) {
                videoView = null;
            }
            if (videoView != null) {
                float fA = a.a(e2Var.f366204d / 1000.0f, 0.0f, i16 - 1.0f);
                if (finderVideoLayout.t((long) fA, e2Var.f366206f, "onVideoPlay") == l7.f425040e) {
                    if (e2Var.f366202b == finderVideoLayout.L) {
                        int currentPlaySecond = videoView.getCurrentPlaySecond();
                        m2.j(finderVideoLayout.getFTPPTag(), "onVideoPlay: auto seek silently, feedId = " + v.t(e2Var.f366201a) + ", seekTime = " + fA + ", currentPlay=" + currentPlaySecond, null);
                        n9 n9Var = finderVideoLayout.seekBarLayout;
                        if (n9Var != null) {
                            n9Var.setProgress(e2Var.f366203c);
                        }
                        videoView.w(fA, !finderVideoLayout.I(), 3);
                        e1 e1Var = finderVideoLayout.bulletLifecycle;
                        if (e1Var != null) {
                            e1Var.a((int) fA);
                        }
                        m7 playInfo = finderVideoLayout.getPlayInfo();
                        if (playInfo != null) {
                            m7 m7Var = playInfo.f425067g ? playInfo : null;
                            if (m7Var != null) {
                                g42.g videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior();
                                FeedData feedData = m7Var.f425061a;
                                if (videoPlayBehavior != null) {
                                    long expectId = feedData.getExpectId();
                                    p4 p4Var = m7Var.f425063c;
                                    ((g42.h) videoPlayBehavior).b(expectId, p4Var.f319079e, currentPlaySecond, (int) fA, p4Var);
                                }
                                finderVideoLayout.T(feedData.getExpectId(), videoView.getVideoMediaId(), currentPlaySecond, (int) fA);
                            }
                        }
                    }
                }
            }
        }
        e1 e1Var2 = finderVideoLayout.bulletLifecycle;
        if (e1Var2 != null) {
            e1Var2.r();
        }
    }

    public static void Z(FinderVideoLayout finderVideoLayout, long j16, int i16, float f16, boolean z16, ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener, int i17, Object obj) {
        int i18 = (i17 & 2) != 0 ? 1 : i16;
        float f17 = (i17 & 4) != 0 ? 1.0f : f16;
        boolean z17 = (i17 & 8) != 0 ? true : z16;
        ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener2 = (i17 & 16) != 0 ? null : iOnSeekCompleteListener;
        finderVideoLayout.getClass();
        v.V(new i8(finderVideoLayout, j16, z17, i18, f17, iOnSeekCompleteListener2));
    }

    private final int getAutoSeekHeadThreshold() {
        return ((Number) this.autoSeekHeadThreshold.getValue()).intValue();
    }

    private final int getAutoSeekIntervalThreshold() {
        return ((Number) this.autoSeekIntervalThreshold.getValue()).intValue();
    }

    private final boolean getAutoSeekIsOpen() {
        return ((Boolean) this.autoSeekIsOpen.getValue()).booleanValue();
    }

    private final int getAutoSeekLocalInterval() {
        return ((Number) this.autoSeekLocalInterval.getValue()).intValue();
    }

    private final int getAutoSeekRollbackTime() {
        return ((Number) this.autoSeekRollbackTime.getValue()).intValue();
    }

    private final int getAutoSeekTailThreshold() {
        return ((Number) this.autoSeekTailThreshold.getValue()).intValue();
    }

    public final int getDefaultSeekMode() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((n) a20.f119125m6).getValue()).p()).intValue() == 1 ? 3 : 2;
    }

    public final View getLoading() {
        Object value = this.loading.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final ImageView getMuteBtn() {
        Object value = this.muteBtn.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final xo2.m getTeenModeTempAuthUIC() {
        return (xo2.m) this.teenModeTempAuthUIC.getValue();
    }

    public final ImageView getThumbView() {
        Object value = this.thumbView.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final LinkedList<p9> getVideoCallBackList() {
        return (LinkedList) this.videoCallBackList.getValue();
    }

    private final ImageView getVideoImageView() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getCoverImage();
        }
        return null;
    }

    private final View getVideoTypeIv() {
        Object value = this.videoTypeIv.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void v(com.tencent.mm.plugin.finder.video.FinderVideoLayout r35, int r36, com.tencent.mm.plugin.finder.storage.FeedData r37, xm2.n9 r38, int r39, boolean r40, di5.p r41, di5.p r42, boolean r43, boolean r44, com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout r45, int r46, java.lang.Object r47) {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.v(com.tencent.mm.plugin.finder.video.FinderVideoLayout, int, com.tencent.mm.plugin.finder.storage.FeedData, xm2.n9, int, boolean, di5.p, di5.p, boolean, boolean, com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout, int, java.lang.Object):void");
    }

    public static final void w(n9 n9Var, FinderVideoLayout finderVideoLayout, int i16) {
        if (n9Var != null) {
            n9Var.p(true);
        }
        if (n9Var != null) {
            n9Var.setProgress(i16);
        }
        finderVideoLayout.a0(true);
        if (n9Var != null) {
            n9.j(n9Var, null, false, 3, null);
        }
        m7 playInfo = finderVideoLayout.getPlayInfo();
        if (playInfo != null) {
            playInfo.f425068h = true;
        }
        if (n9Var != null) {
            n9Var.setVisibility(0);
        }
    }

    public final p4 A(long j16, String str, q04 q04Var) {
        p4 p4VarC = ej2.h.f221756a.c(j16, q04Var, false);
        m2.j(getFTPPTag(), "[findBestVideo] feedId=" + v.t(j16) + " mediaId=" + str + " videoFlag=" + p4VarC.g(), null);
        return p4VarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b2  */
    @Override // xm2.oa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(int r12, int r13, oe2.s4 r14) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.B(int, int, oe2.s4):void");
    }

    public final void C(p4 p4Var, FeedData feedData, String str) {
        String string;
        String strValueOf = String.valueOf(hashCode());
        int position = feedData.getPosition();
        q04 q04Var = p4Var.f319079e;
        if (q04Var == null || (string = q04Var.getString(9)) == null) {
            string = "";
        }
        String strT = v.t(feedData.getFeedId());
        String description = feedData.getDescription();
        String nickName = feedData.getNickName();
        String str2 = "FVLT." + position + '.' + w.k(description, 0, 0, 3, null) + '.' + w.k(strValueOf, 0, 0, 3, null);
        this.f122929d = str2;
        m2.j(str2, "initFTPPTag from " + str + " pos:" + position + " mediaId:" + string + " feedId:" + strT + " nickName:" + nickName + " description:" + description + " finderVideoLayoutHashCode:" + strValueOf, null);
    }

    @Override // xm2.oa
    public void D(int i16, s4 video, dm.g gVar) {
        g42.g videoPlayBehavior;
        o.g(video, "video");
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onFinishDownload] ret=");
        sb6.append(i16);
        sb6.append(" videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" FinderVideo=");
        sb6.append(video);
        m2.j(fTPPTag, sb6.toString(), null);
        x();
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            m7 m7Var = playInfo.f425067g ? playInfo : null;
            if (m7Var != null && (videoPlayBehavior = getVideoPlayBehavior()) != null) {
                long expectId = m7Var.f425061a.getExpectId();
                p4 p4Var = m7Var.f425063c;
                q04 q04Var = p4Var.f319079e;
                f fVar = new f(14);
                fVar.f236018f = q04Var;
                fVar.f236022j = expectId;
                fVar.f236030r = i16;
                fVar.f236019g = p4Var;
                fVar.f236029q = gVar;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
        if (i16 < 0) {
            X(new l8(this));
        }
    }

    public final void E(FinderLongVideoPlayerSeekBar seekBar) {
        o.g(seekBar, "seekBar");
        seekBar.setVisibility(0);
        seekBar.setPlayBtnOnClickListener(new x7(seekBar, this));
        o9 videoView = getVideoView();
        seekBar.setVideoTotalTime(videoView != null ? videoView.getVideoDuration() : 0);
        seekBar.setIsPlay(true);
        seekBar.setIplaySeekCallback(new y7(seekBar, this));
        setOnTouchListener(new y3(this, seekBar));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        FeedData feedData;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onVideoEnded] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        m2.j(fTPPTag, sb6.toString(), null);
        n9 n9Var = this.seekBarLayout;
        if (n9Var != null) {
            n9Var.onVideoEnded();
        }
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.longVideoSeekBar;
        if (finderLongVideoPlayerSeekBar != null) {
            finderLongVideoPlayerSeekBar.onVideoEnded();
        }
        m7 playInfo = getPlayInfo();
        if (playInfo == null || (feedData = playInfo.f425061a) == null) {
            return;
        }
        this.f122932g.I3(feedData.getExpectId());
    }

    public final boolean G() {
        m mVar = this.videoScaleCleanHelper;
        return mVar != null && mVar.f254687c;
    }

    public final boolean H() {
        n9 n9Var = this.seekBarLayout;
        return n9Var != null && n9Var.getF122924q1();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0050  */
    @Override // com.tencent.mm.pluginsdk.ui.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H5(java.lang.String r6, java.lang.String r7, java.lang.Boolean r8) {
        /*
            r5 = this;
            boolean r8 = r8.booleanValue()
            java.lang.String r0 = r5.getFTPPTag()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[onVideoWaiting] videoView="
            r1.<init>(r2)
            xm2.o9 r2 = r5.getVideoView()
            r3 = 0
            if (r2 == 0) goto L1f
            int r2 = r2.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L20
        L1f:
            r2 = r3
        L20:
            r1.append(r2)
            java.lang.String r2 = " mediaId="
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = " thumbVisible="
            r1.append(r7)
            android.widget.ImageView r7 = r5.getThumbView()
            int r7 = r7.getVisibility()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r3)
            xm2.o9 r7 = r5.getVideoView()
            if (r7 == 0) goto L50
            boolean r7 = r7.getIsViewFocused()
            r0 = 1
            if (r7 != r0) goto L50
            goto L51
        L50:
            r0 = 0
        L51:
            if (r0 != 0) goto L55
            if (r6 != 0) goto L90
        L55:
            xm2.k8 r6 = new xm2.k8
            r6.<init>(r5)
            r5.X(r6)
            xm2.m7 r6 = r5.getPlayInfo()
            if (r6 == 0) goto L90
            boolean r7 = r6.f425067g
            if (r7 == 0) goto L68
            r3 = r6
        L68:
            if (r3 == 0) goto L90
            g42.g r6 = r5.getVideoPlayBehavior()
            if (r6 == 0) goto L90
            com.tencent.mm.plugin.finder.storage.FeedData r7 = r3.f425061a
            long r0 = r7.getExpectId()
            oe2.p4 r7 = r3.f425063c
            wq4.q04 r2 = r7.f319079e
            g42.h r6 = (g42.h) r6
            g42.f r3 = new g42.f
            r4 = 9
            r3.<init>(r4)
            r3.f236022j = r0
            r3.f236018f = r2
            r3.f236019g = r7
            r3.A = r8
            g42.i r6 = r6.f236039a
            r6.a(r3)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.H5(java.lang.String, java.lang.String, java.lang.Boolean):void");
    }

    public final boolean I() {
        m7 playInfo = getPlayInfo();
        return playInfo != null && playInfo.f425068h;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onGetVideoSize] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        sb6.append(" width=");
        sb6.append(i16);
        sb6.append(" height=");
        sb6.append(i17);
        m2.j(fTPPTag, sb6.toString(), null);
    }

    public final boolean K() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.isPlaying();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.L(boolean, boolean):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        g42.g videoPlayBehavior;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onError] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        sb6.append(" errorMsg=");
        sb6.append(str3);
        sb6.append(" what=");
        sb6.append(i16);
        sb6.append(" extra=");
        sb6.append(i17);
        m2.j(fTPPTag, sb6.toString(), null);
        n9 n9Var = this.seekBarLayout;
        if (n9Var != null) {
            n9Var.setVisibility(8);
        }
        X(new l8(this));
        ((f3) n0.c(f3.class)).getClass();
        if (i16 == -21020) {
            ql3.f.INSTANCE.idkeyStat(1298, 10, 1L, false);
        } else if (i16 == -21009) {
            ql3.f.INSTANCE.idkeyStat(1298, 9, 1L, false);
        } else if (i16 == -10012) {
            ql3.f.INSTANCE.idkeyStat(1298, 7, 1L, false);
        } else if (i16 == -10004) {
            ql3.f.INSTANCE.idkeyStat(1298, 8, 1L, false);
        } else if (i16 == -1010) {
            ql3.f.INSTANCE.idkeyStat(1298, 4, 1L, false);
        } else if (i16 == -1007) {
            ql3.f.INSTANCE.idkeyStat(1298, 5, 1L, false);
        } else if (i16 == -1004) {
            ql3.f.INSTANCE.idkeyStat(1298, 6, 1L, false);
        } else if (i16 == 416) {
            ql3.f.INSTANCE.idkeyStat(1298, 15, 1L, false);
        } else if (i16 == 502) {
            ql3.f.INSTANCE.idkeyStat(1298, 14, 1L, false);
        } else if (i16 != 503) {
            switch (i16) {
                case 403:
                    ql3.f.INSTANCE.idkeyStat(1298, 12, 1L, false);
                    break;
                case 404:
                    ql3.f.INSTANCE.idkeyStat(1298, 11, 1L, false);
                    break;
                case 405:
                    ql3.f.INSTANCE.idkeyStat(1298, 16, 1L, false);
                    break;
                default:
                    ql3.f.INSTANCE.idkeyStat(1298, 255, 1L, false);
                    break;
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1298, 13, 1L, false);
        }
        m7 playInfo = getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
            return;
        }
        long expectId = playInfo.f425061a.getExpectId();
        q04 q04Var = playInfo.f425063c.f319079e;
        f fVar = new f(18);
        fVar.f236018f = q04Var;
        fVar.f236022j = expectId;
        fVar.f236030r = i16;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    public final void N() {
        L(false, true);
    }

    public void O() {
        m7 playInfo = getPlayInfo();
        boolean z16 = false;
        if (playInfo != null) {
            playInfo.f425071k = !(getVideoView() != null ? r3.isPlaying() : false);
        }
        if (((Number) a20.f118939a.n0().p()).intValue() == 0) {
            o9 videoView = getVideoView();
            if (videoView != null) {
                videoView.pause();
            }
            m7 playInfo2 = getPlayInfo();
            if (playInfo2 != null && !playInfo2.f425068h) {
                z16 = true;
            }
            if (z16) {
                a0(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x033f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(float r20) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.P(float):void");
    }

    public final void R() {
        m7 playInfo;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onViewRecycled] ");
        m7 playInfo2 = getPlayInfo();
        sb6.append(playInfo2 != null ? playInfo2.f425062b : null);
        m2.j(fTPPTag, sb6.toString(), null);
        m7 playInfo3 = getPlayInfo();
        if (playInfo3 != null && playInfo3.f425068h) {
            m7 playInfo4 = getPlayInfo();
            if ((playInfo4 != null && playInfo4.f425067g) && (playInfo = getPlayInfo()) != null) {
                i2 i2Var = this.f122932g;
                long feedId = playInfo.f425061a.getFeedId();
                int i16 = this.L;
                n9 n9Var = this.seekBarLayout;
                int f122923p1 = n9Var != null ? n9Var.getF122923p1() : 0;
                o9 videoView = getVideoView();
                long currentPlayMs = videoView != null ? videoView.getCurrentPlayMs() : 0L;
                o9 videoView2 = getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                i2Var.J3(feedId, i16, f122923p1, currentPlayMs, finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getPlaySpeedRatio() : 1.0f);
            }
        }
        f(true);
        this.isEnablePlay = true;
    }

    public final void S(o9 o9Var, p4 p4Var, boolean z16, FeedData feedData) {
        o0 o0VarN3;
        C(p4Var, feedData, "prepare");
        o9Var.setFullScreenEnjoy(this.f122934i);
        boolean z17 = o9Var instanceof FinderThumbPlayerProxy;
        f0 f0Var = null;
        if (z17) {
            FinderThumbPlayerProxy finderThumbPlayerProxy = (FinderThumbPlayerProxy) o9Var;
            finderThumbPlayerProxy.setMediaPreloadCore$plugin_finder_release(getVideoCore().s());
            finderThumbPlayerProxy.setDownloadCallback(this);
            this.isLongVideo = this.isLongVideo;
            Context context = getContext();
            o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar != null && (o0VarN3 = jzVar.N3(-1)) != null && ((o0VarN3 instanceof a4) || (o0VarN3 instanceof x0))) {
                finderThumbPlayerProxy.setCommentScene(o0VarN3.f230518h.getInteger(5));
            }
            m4 m4Var = this.scalingInfoWrapper;
            if (m4Var != null) {
                finderThumbPlayerProxy.setScalingInfo(m4Var);
            }
        }
        if (this.f122934i && (o9Var instanceof FinderCropVideoView)) {
            FinderCropVideoView finderCropVideoView = (FinderCropVideoView) o9Var;
            finderCropVideoView.setVideoRootWidth(getWidth());
            finderCropVideoView.setVideoRootHeight(getHeight());
        }
        if (o9Var.getIsPreloadedView()) {
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = z17 ? (FinderThumbPlayerProxy) o9Var : null;
            if (finderThumbPlayerProxy2 != null) {
                a20 a20Var = a20.f118939a;
                finderThumbPlayerProxy2.setRemeasureTextureView(((Number) ((o32.g) ((n) a20.B5).getValue()).p()).intValue() == 1);
            }
        } else {
            o9Var.v(p4Var, z16, feedData);
        }
        o9Var.setIMMVideoViewCallback(this);
        if (o9Var instanceof i9) {
            ((i9) o9Var).setFullscreen(this.f122934i);
        }
        boolean z18 = o9Var instanceof pp2.l7;
        if (z18) {
            ((FinderLivePlayView) ((pp2.l7) o9Var)).isSupportPauseResume = true;
        }
        k1 k1Var = this.scaleType;
        if (k1Var != null) {
            o9Var.setScaleType(k1Var);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            boolean z19 = this.f122934i;
            if (z19 && z18) {
                o9Var.setScaleType(k1.CONTAIN);
                ((FinderLivePlayView) ((pp2.l7) o9Var)).f122831m = true;
            } else {
                k1 k1Var2 = k1.COVER;
                if (z18 || z19 || !z17) {
                    o9Var.setScaleType(k1Var2);
                } else {
                    o9Var.setScaleType(k1.CROP);
                }
            }
        }
        if (!this.f122934i) {
            q04 q04Var = p4Var.f319079e;
            if (q04Var.getBoolean(13) && ((h24) q04Var.getCustom(14)) != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = getResources().getDisplayMetrics().widthPixels;
                if (this.isLongVideo) {
                    h24 h24Var = (h24) q04Var.getCustom(14);
                    layoutParams.height = h24Var != null ? h24Var.getInteger(5) : 0;
                } else {
                    float integer = ((h24) q04Var.getCustom(14)) != null ? r8.getInteger(5) / r8.getInteger(4) : 1.1666666f;
                    if (integer > 1.1666666666666667d) {
                        layoutParams.height = (int) ((layoutParams.width * 3.5f) / 3.0f);
                    } else {
                        layoutParams.height = (int) (layoutParams.width * integer);
                    }
                }
                setLayoutParams(layoutParams);
            }
        }
        o9Var.h();
        o9Var.setIsShowBasicControls(false);
        o9Var.setLoop(this.isLoop);
        o9Var.setVideoPlayLifecycle(this.lifecycle);
        o9Var.setVideoMuteListener(this);
        o9Var.setPreloadedView(false);
    }

    public final void T(long j16, String str, int i16, int i17) {
        FinderSeekEvent finderSeekEvent = new FinderSeekEvent();
        zc zcVar = finderSeekEvent.f51666g;
        zcVar.getClass();
        zcVar.f214735a = str;
        zcVar.getClass();
        zcVar.f214736b = i17;
        finderSeekEvent.e();
    }

    public final void U() {
        getVideoCallBackList().clear();
    }

    public final void V(p9 callBack) {
        o.g(callBack, "callBack");
        getVideoCallBackList().remove(callBack);
    }

    public final View W() {
        View videoView;
        View videoView2;
        this.f122931f = getVideoImageView();
        o9 videoView3 = getVideoView();
        if (videoView3 != null && (videoView2 = videoView3.getVideoView()) != null) {
            videoView2.setTag(R.id.szl, Boolean.TRUE);
        }
        o9 videoView4 = getVideoView();
        if (videoView4 != null && (videoView = videoView4.getVideoView()) != null) {
            v.A(videoView);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/FinderVideoLayout", "removeVideoViewAndKeepSnapshot", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(this, "com/tencent/mm/plugin/finder/video/FinderVideoLayout", "removeVideoViewAndKeepSnapshot", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(this, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = this.f122931f;
        if (imageView != null) {
            v.A(imageView);
        }
        if (this.f122931f != null && getChildCount() > 0) {
            addView(this.f122931f, 1);
        }
        o9 videoView5 = getVideoView();
        if (videoView5 != null) {
            return videoView5.getVideoView();
        }
        return null;
    }

    public final void X(Runnable runnable) {
        if (o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y(long r12, boolean r14, int r15) {
        /*
            r11 = this;
            xm2.o9 r0 = r11.getVideoView()
            if (r0 != 0) goto L7
            return
        L7:
            if (r14 == 0) goto Le
            xm2.n9 r14 = r11.seekBarLayout
            if (r14 != 0) goto Le
            return
        Le:
            xm2.n9 r14 = r11.seekBarLayout
            r0 = 0
            if (r14 == 0) goto L19
            int r14 = r14.getF122923p1()
            r5 = r14
            goto L1a
        L19:
            r5 = r0
        L1a:
            xm2.o9 r14 = r11.getVideoView()
            boolean r1 = r14 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            r2 = 0
            if (r1 == 0) goto L26
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r14 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r14
            goto L27
        L26:
            r14 = r2
        L27:
            if (r14 == 0) goto L40
            boolean r1 = r14.isPlaying()
            if (r1 != 0) goto L3b
            int r1 = r14.currentPlayState
            r3 = 6
            if (r1 != r3) goto L35
            r0 = 1
        L35:
            if (r0 == 0) goto L38
            goto L3b
        L38:
            long r0 = r11.f122941p1
            goto L4d
        L3b:
            long r0 = r14.getCurrentPlayMs()
            goto L4d
        L40:
            to2.i2 r14 = r11.f122932g
            to2.e2 r14 = r14.F3(r12, r0)
            if (r14 == 0) goto L4b
            long r0 = r14.f366204d
            goto L4d
        L4b:
            r0 = 0
        L4d:
            r6 = r0
            xm2.o9 r14 = r11.getVideoView()
            boolean r0 = r14 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            if (r0 == 0) goto L59
            r2 = r14
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r2 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r2
        L59:
            if (r2 == 0) goto L60
            float r14 = r2.getPlaySpeedRatio()
            goto L62
        L60:
            r14 = 1065353216(0x3f800000, float:1.0)
        L62:
            r8 = r14
            to2.i2 r1 = r11.f122932g
            int r4 = r11.L
            android.content.Context r14 = r11.getContext()
            boolean r10 = r14 instanceof com.tencent.mm.plugin.finder.feed.ui.FinderFeedListUI
            r2 = r12
            r9 = r15
            r1.L3(r2, r4, r5, r6, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.Y(long, boolean, int):void");
    }

    @Override // xm2.h9
    public String a() {
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            playInfo.f425061a.getExpectId();
            StringBuilder sb6 = new StringBuilder("[FinderVideoLayout#loginfo] layout=[");
            sb6.append(getWidth());
            sb6.append(':');
            sb6.append(getHeight());
            sb6.append("] videoView=[");
            sb6.append(getWidth());
            sb6.append(':');
            sb6.append(getHeight());
            sb6.append("] video=[");
            p4 p4Var = playInfo.f425063c;
            sb6.append(p4Var.f319079e.getFloat(4));
            sb6.append(':');
            sb6.append(p4Var.f319079e.getFloat(5));
            sb6.append("] ");
            sb6.append(d0());
            sb6.append(" media=");
            sb6.append(p4Var);
            sb6.append(" mediaList=");
            sb6.append(playInfo.f425065e.size());
            String string = sb6.toString();
            if (string != null) {
                return string;
            }
        }
        return "[FinderVideoLayout#loginfo] playInfo is null";
    }

    public final void a0(boolean z16) {
        X(new n8(this, z16));
    }

    @Override // xm2.h9
    /* renamed from: b, reason: from getter */
    public boolean getIsPreRenderFirstFrame() {
        return this.isPreRenderFirstFrame;
    }

    public final void b0(boolean z16) {
        if (z16) {
            N();
        } else {
            L(true, true);
        }
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    public final void c0(long j16, long j17) {
        long currentPlayMs;
        long videoDurationMs;
        long j18;
        FeedData feedData;
        long expectId = 0;
        if (j16 == -1) {
            o9 videoView = getVideoView();
            currentPlayMs = videoView != null ? videoView.getCurrentPlayMs() : 0L;
        } else {
            currentPlayMs = j16;
        }
        if (j17 == -1) {
            o9 videoView2 = getVideoView();
            videoDurationMs = videoView2 != null ? videoView2.getVideoDurationMs() : 0L;
        } else {
            videoDurationMs = j17;
        }
        long j19 = 1000;
        int i16 = (int) (currentPlayMs / j19);
        int i17 = (int) (videoDurationMs / j19);
        if (videoDurationMs - currentPlayMs <= 100) {
            FeedMegaVideoAnimPlayEvent feedMegaVideoAnimPlayEvent = new FeedMegaVideoAnimPlayEvent();
            m7 playInfo = getPlayInfo();
            if (playInfo != null && (feedData = playInfo.f425061a) != null) {
                expectId = feedData.getExpectId();
            }
            ga gaVar = feedMegaVideoAnimPlayEvent.f51596g;
            gaVar.f212917a = expectId;
            gaVar.f212921e = true;
            feedMegaVideoAnimPlayEvent.e();
        }
        n9 n9Var = this.seekBarLayout;
        if (n9Var != null) {
            j18 = currentPlayMs;
            post(new q8(n9Var, videoDurationMs, this, currentPlayMs, i16, i17));
        } else {
            j18 = currentPlayMs;
        }
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.longVideoSeekBar;
        if (finderLongVideoPlayerSeekBar != null) {
            finderLongVideoPlayerSeekBar.post(new r8(finderLongVideoPlayerSeekBar, i17, i16, this));
        }
        Iterator<T> it = getVideoCallBackList().iterator();
        while (it.hasNext()) {
            ((p9) it.next()).x2(j18, videoDurationMs);
        }
    }

    public final String d0() {
        StringBuilder sb6 = new StringBuilder("mediaId:");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? videoView.getVideoMediaId() : null);
        sb6.append(' ');
        sb6.append(hashCode());
        sb6.append(':');
        o9 videoView2 = getVideoView();
        sb6.append(videoView2 != null ? videoView2.hashCode() : 0);
        sb6.append(" alpha=");
        o9 videoView3 = getVideoView();
        sb6.append(videoView3 != null ? Float.valueOf(videoView3.getAlpha()) : null);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x02ef  */
    @Override // xm2.h9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r26, aq2.a r27, com.tencent.mm.plugin.finder.model.BaseFinderFeed r28) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.e(int, aq2.a, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    @Override // xm2.h9
    public void f(boolean z16) {
        g42.g videoPlayBehavior;
        FeedData feedData;
        m7 playInfo = getPlayInfo();
        if (!((playInfo == null || playInfo.f425067g) ? false : true) || z16) {
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("[FinderVideoLayout#pause] ");
            sb6.append(d0());
            sb6.append(" isForceRemoveVideoView=");
            sb6.append(z16);
            sb6.append(" isSeekMode=");
            m7 playInfo2 = getPlayInfo();
            sb6.append(playInfo2 != null ? Boolean.valueOf(playInfo2.f425068h) : null);
            sb6.append(" media=");
            m7 playInfo3 = getPlayInfo();
            sb6.append(playInfo3 != null ? playInfo3.f425062b : null);
            m2.j(fTPPTag, sb6.toString(), null);
            m7 playInfo4 = getPlayInfo();
            ((FinderVideoRecycler) getVideoCore().v()).O3(this, z16 && !this.reuseSamePlayer, playInfo4 != null ? playInfo4.f425068h : false);
            x();
            m7 playInfo5 = getPlayInfo();
            if (playInfo5 != null) {
                playInfo5.f425067g = false;
            }
            this.f122935l1 = -1;
            m7 playInfo6 = getPlayInfo();
            if (playInfo6 != null && (feedData = playInfo6.f425061a) != null) {
                FeedMegaVideoAnimPlayEvent feedMegaVideoAnimPlayEvent = new FeedMegaVideoAnimPlayEvent();
                long localId = feedData.getLocalId() != 0 ? feedData.getLocalId() : feedData.getFeedId();
                ga gaVar = feedMegaVideoAnimPlayEvent.f51596g;
                gaVar.f212917a = localId;
                gaVar.f212918b = feedData.getLocalId() != 0;
                gaVar.f212919c = true;
                feedMegaVideoAnimPlayEvent.e();
            }
            m7 playInfo7 = getPlayInfo();
            if (playInfo7 != null) {
                p4 p4Var = playInfo7.f425063c;
                if (p4Var.f319079e.getInteger(2) != 9 || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
                    return;
                }
                ((g42.h) videoPlayBehavior).a(playInfo7.f425061a.getExpectId(), p4Var.f319079e, playInfo7.f425065e, p4Var, null);
            }
        }
    }

    @Override // xm2.ia
    public void g(boolean z16) {
        ia iaVar = this.muteListener;
        if (iaVar != null) {
            iaVar.g(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        g42.g videoPlayBehavior;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onVideoWaitingEnd] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        sb6.append(" isCancelLoading:");
        sb6.append(z16);
        m2.j(fTPPTag, sb6.toString(), null);
        if (z16) {
            x();
        }
        m7 playInfo = getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
            return;
        }
        long expectId = playInfo.f425061a.getExpectId();
        p4 video = playInfo.f425063c;
        q04 q04Var = video.f319079e;
        o.g(video, "video");
        f fVar = new f(5);
        fVar.f236022j = expectId;
        fVar.f236018f = q04Var;
        fVar.f236019g = video;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    public final Bitmap getBitmap() {
        Bitmap bitmap;
        o9 videoView = getVideoView();
        if (videoView != null && (bitmap = videoView.getBitmap()) != null) {
            return bitmap;
        }
        Drawable drawable = getThumbView().getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null) {
            return bitmapDrawable.getBitmap();
        }
        return null;
    }

    public final e1 getBulletLifecycle() {
        return this.bulletLifecycle;
    }

    public long getCurrentPosMs() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getCurrentPlayMs();
        }
        return 0L;
    }

    public int getCurrentPosSec() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getCurrentPlaySecond();
        }
        return 0;
    }

    public final String getFTPPTag() {
        return String.valueOf(this.f122929d);
    }

    public final u8 getLifecycle() {
        return this.lifecycle;
    }

    public final FinderLongVideoPlayerSeekBar getLongVideoSeekBar() {
        return this.longVideoSeekBar;
    }

    public final int getMaxPlayPercent() {
        o9 videoView = getVideoView();
        if (videoView == null) {
            return 0;
        }
        long videoDurationMs = videoView.getVideoDurationMs();
        if (videoDurationMs <= 0) {
            return 0;
        }
        int iB = d.b((this.f122943q1 / videoDurationMs) * 100);
        if (iB > 100) {
            return 100;
        }
        return iB;
    }

    public final ia getMuteListener() {
        return this.muteListener;
    }

    public final FinderFeedNewSeekBarLayout getNewSeekBarLayout() {
        return this.newSeekBarLayout;
    }

    public final int getPlayAdapterPosition() {
        return this.playAdapterPosition;
    }

    public final i getPlayEventSubscriber() {
        return getVideoCore().x();
    }

    @Override // xm2.h9
    public m7 getPlayInfo() {
        return this.playInfo;
    }

    public final int getPlayPercent() {
        o9 videoView = getVideoView();
        if (videoView == null) {
            return 0;
        }
        long videoDurationMs = videoView.getVideoDurationMs();
        if (videoDurationMs > 0) {
            return d.b((videoView.getCurrentPlayMs() / videoDurationMs) * 100);
        }
        return 0;
    }

    public final boolean getRequestNotPlay() {
        return this.requestNotPlay;
    }

    public final View getRetryBtn() {
        Object value = this.retryBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final boolean getReuseSamePlayer() {
        return this.reuseSamePlayer;
    }

    public final k1 getScaleType() {
        return this.scaleType;
    }

    public final m4 getScalingInfoWrapper() {
        return this.scalingInfoWrapper;
    }

    public final n9 getSeekBarLayout() {
        return this.seekBarLayout;
    }

    public final p getThumbShowCallback() {
        return this.thumbShowCallback;
    }

    public final k9 getVideoCore() {
        k9 k9Var = this.videoCore;
        if (k9Var != null) {
            return k9Var;
        }
        o.o("videoCore");
        throw null;
    }

    public long getVideoDurationMs() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getVideoDurationMs();
        }
        return 0L;
    }

    public int getVideoDurationSec() {
        o9 videoView = getVideoView();
        if (videoView != null) {
            return videoView.getVideoDuration();
        }
        return 0;
    }

    public final p getVideoPauseCallback() {
        return this.videoPauseCallback;
    }

    public final g42.g getVideoPlayBehavior() {
        i iVarX = getVideoCore().x();
        if (iVarX != null) {
            return new g42.h(iVarX);
        }
        return null;
    }

    public final m getVideoScaleCleanHelper() {
        return this.videoScaleCleanHelper;
    }

    @Override // xm2.h9
    public o9 getVideoView() {
        return this.videoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        FeedData feedData;
        Window window;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onVideoPause] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        m2.j(fTPPTag, sb6.toString(), null);
        x();
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            m2.j(getFTPPTag(), "releaseScreenOn", null);
            window.clearFlags(128);
        }
        z0 z0Var = z0.f230706a;
        m7 playInfo = getPlayInfo();
        Long lValueOf = (playInfo == null || (feedData = playInfo.f425061a) == null) ? null : Long.valueOf(feedData.getId());
        if (lValueOf != null) {
            lValueOf.longValue();
            y0 y0VarA = z0Var.a(lValueOf.longValue());
            y0 y0Var = (y0VarA.f230692a > 0L ? 1 : (y0VarA.f230692a == 0L ? 0 : -1)) > 0 && (y0VarA.f230696e > 0L ? 1 : (y0VarA.f230696e == 0L ? 0 : -1)) == 0 && (y0VarA.f230693b > 0L ? 1 : (y0VarA.f230693b == 0L ? 0 : -1)) == 0 ? y0VarA : null;
            if (y0Var != null) {
                y0Var.f230693b = kc.c();
                z0.f230708c.add(y0Var);
                z0.f230707b.remove(lValueOf);
            }
        }
    }

    @Override // xm2.h9
    public void i(int i16) {
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            playInfo.f425061a.setPosition(i16);
            ia0.I1(getVideoCore().v(), this, indexOfChild(getThumbView()) + 1, playInfo.f425063c, false, new f8(this, playInfo), 8, null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        FeedData feedData;
        FeedData feedData2;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onVideoFirstFrameDraw] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        m2.j(fTPPTag, sb6.toString(), null);
        y("onVideoFirstFrameDraw");
        p1 p1Var = p1.f230543a;
        int i16 = this.L;
        String tag = getFTPPTag();
        m7 playInfo = getPlayInfo();
        long id6 = (playInfo == null || (feedData2 = playInfo.f425061a) == null) ? 0L : feedData2.getId();
        o9 videoView2 = getVideoView();
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
        aq2.a l16 = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getL() : null;
        o.g(tag, "tag");
        ConcurrentHashMap concurrentHashMap = p1.f230549g;
        l1 l1Var = (l1) concurrentHashMap.get(Integer.valueOf(i16));
        if (l1Var != null) {
            long j16 = l1Var.f230442n0;
            if (!(j16 == 0 || j16 == id6 || l1Var.f230448s == 0)) {
                l1Var = null;
            }
            if (l1Var != null) {
                m2.j("Finder.FinderLoadingTimeReporter", "notifyVideoFirstFrame: " + tag + ", feedId=" + v.t(id6), null);
                l1Var.f230448s = kc.c();
                if (l16 != null) {
                    String string = l16.d().toString();
                    o.f(string, "toString(...)");
                    l1Var.f230455z = i0.r(string, ",", ";", false);
                    l1Var.f230454y = l16.f8727d;
                }
                p1Var.u(l1Var, i16);
                concurrentHashMap.remove(Integer.valueOf(i16));
            }
        }
        z0 z0Var = z0.f230706a;
        m7 playInfo2 = getPlayInfo();
        Long lValueOf = (playInfo2 == null || (feedData = playInfo2.f425061a) == null) ? null : Long.valueOf(feedData.getId());
        if (lValueOf != null) {
            lValueOf.longValue();
            y0 y0VarA = z0Var.a(lValueOf.longValue());
            y0 y0Var = (y0VarA.f230694c > 0 || y0VarA.f230692a > 0) && y0VarA.f230696e == 0 ? y0VarA : null;
            if (y0Var != null) {
                y0Var.f230696e = kc.c();
                z0.f230708c.add(y0Var);
                z0.f230707b.clear();
            }
        }
        u uVar = u.f207372a;
        Context context = getContext();
        o.f(context, "getContext(...)");
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) uVar.b(context).e(FinderHomeUIC.class);
        if (finderHomeUIC != null) {
            finderHomeUIC.J3();
        }
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        if (((fl) uVar.b(context2).e(fl.class)) != null && ((w1) ((v0) n0.c(v0.class))).ma()) {
            ((w1) ((v0) n0.c(v0.class))).Ka(123, 14);
        }
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        uVar.b(context3).a(to2.z0.class);
    }

    @Override // xm2.h9
    /* renamed from: isMute, reason: from getter */
    public boolean getIsMute() {
        return this.isMute;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        FeedData feedData;
        e2 e2VarF3;
        FeedData feedData2;
        FeedData feedData3;
        Window window;
        FeedData feedData4;
        float f16;
        FeedData feedData5;
        xe2 dramaInfo;
        tb2 tb2Var;
        o9 videoView = getVideoView();
        int videoDuration = videoView != null ? videoView.getVideoDuration() : 0;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onVideoPlay] videoView=");
        o9 videoView2 = getVideoView();
        sb6.append(videoView2 != null ? Integer.valueOf(videoView2.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        sb6.append(" duration=");
        sb6.append(videoDuration);
        sb6.append(" isHasPlayed=");
        m7 playInfo = getPlayInfo();
        sb6.append(playInfo != null ? Boolean.valueOf(playInfo.f425069i) : null);
        m2.j(fTPPTag, sb6.toString(), null);
        m7 playInfo2 = getPlayInfo();
        boolean z16 = (playInfo2 == null || playInfo2.f425069i) ? false : true;
        i2 i2Var = this.f122932g;
        if (z16) {
            m7 playInfo3 = getPlayInfo();
            if (playInfo3 != null && (feedData4 = playInfo3.f425061a) != null) {
                e2 e2VarF32 = i2Var.F3(feedData4.getFeedId(), true);
                if (e2VarF32 != null) {
                    Q(this, videoDuration, e2VarF32);
                    f16 = e2VarF32.f366205e;
                } else {
                    f16 = 1.0f;
                }
                m7 playInfo4 = getPlayInfo();
                Long lValueOf = (playInfo4 == null || (feedData5 = playInfo4.f425061a) == null || (dramaInfo = feedData5.getDramaInfo()) == null || (tb2Var = (tb2) dramaInfo.getCustom(0)) == null) ? null : Long.valueOf(tb2Var.getLong(0));
                o9 videoView3 = getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView3 : null;
                float fD3 = i2Var.D3(lValueOf, finderThumbPlayerProxy != null ? Integer.valueOf(finderThumbPlayerProxy.getCommentScene()) : null);
                if (!(fD3 == -1.0f)) {
                    f16 = fD3;
                }
                o9 videoView4 = getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy2 = videoView4 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView4 : null;
                if (finderThumbPlayerProxy2 != null) {
                    finderThumbPlayerProxy2.setPlaySpeed(f16);
                }
            }
        } else {
            m7 playInfo5 = getPlayInfo();
            if (playInfo5 != null && playInfo5.f425069i) {
                y("VideoPlayLifecycle.onPlay");
                m7 playInfo6 = getPlayInfo();
                if (playInfo6 != null && (feedData = playInfo6.f425061a) != null && (e2VarF3 = i2Var.F3(feedData.getFeedId(), true)) != null) {
                    if (!e2VarF3.f366207g) {
                        e2VarF3 = null;
                    }
                    if (e2VarF3 != null) {
                        Q(this, videoDuration, e2VarF3);
                    }
                }
            }
        }
        m7 playInfo7 = getPlayInfo();
        if (playInfo7 != null) {
            playInfo7.f425069i = true;
        }
        x();
        X(new v7(this));
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            m2.j(getFTPPTag(), "keepScreenOn", null);
            window.addFlags(128);
        }
        this.f122956y0 = -1.0f;
        c0(-1L, -1L);
        z0 z0Var = z0.f230706a;
        m7 playInfo8 = getPlayInfo();
        z0Var.c((playInfo8 == null || (feedData3 = playInfo8.f425061a) == null) ? null : Long.valueOf(feedData3.getId()));
        p1 p1Var = p1.f230543a;
        int i16 = this.L;
        String tag = getFTPPTag();
        m7 playInfo9 = getPlayInfo();
        long id6 = (playInfo9 == null || (feedData2 = playInfo9.f425061a) == null) ? 0L : feedData2.getId();
        o.g(tag, "tag");
        l1 l1Var = (l1) p1.f230549g.get(Integer.valueOf(i16));
        if (l1Var != null) {
            long j16 = l1Var.f230442n0;
            if (!(j16 == 0 || j16 == id6 || l1Var.f230447r == 0)) {
                l1Var = null;
            }
            if (l1Var != null) {
                m2.j("Finder.FinderLoadingTimeReporter", "notifyVideoPlay: " + tag + ", feedId=" + v.t(id6), null);
                l1Var.f230447r = kc.c();
            }
        }
    }

    @Override // xm2.oa
    public void m(s4 video) {
        FeedData feedData;
        FeedData feedData2;
        g42.g videoPlayBehavior;
        o.g(video, "video");
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onStartDownload] videoView=");
        o9 videoView = getVideoView();
        Long lValueOf = null;
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" FinderVideo=");
        sb6.append(video);
        sb6.append(" thumbVisible=");
        sb6.append(getThumbView().getVisibility());
        m2.j(fTPPTag, sb6.toString(), null);
        X(new v7(this));
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            if (playInfo != null && (videoPlayBehavior = getVideoPlayBehavior()) != null) {
                long expectId = playInfo.f425061a.getExpectId();
                p4 p4Var = playInfo.f425063c;
                q04 q04Var = p4Var.f319079e;
                f fVar = new f(16);
                fVar.f236018f = q04Var;
                fVar.f236022j = expectId;
                fVar.f236019g = p4Var;
                ((g42.h) videoPlayBehavior).f236039a.a(fVar);
            }
        }
        p1 p1Var = p1.f230543a;
        int i16 = this.L;
        String tag = getFTPPTag();
        m7 playInfo2 = getPlayInfo();
        long id6 = (playInfo2 == null || (feedData2 = playInfo2.f425061a) == null) ? 0L : feedData2.getId();
        o.g(tag, "tag");
        l1 l1Var = (l1) p1.f230549g.get(Integer.valueOf(i16));
        if (l1Var != null) {
            long j16 = l1Var.f230442n0;
            if (!(j16 == 0 || j16 == id6 || l1Var.f230445p == 0)) {
                l1Var = null;
            }
            if (l1Var != null) {
                m2.j("Finder.FinderLoadingTimeReporter", "notifyVideoDownload: " + tag + ", feedId=" + v.t(id6), null);
                l1Var.f230445p = kc.c();
            }
        }
        z0 z0Var = z0.f230706a;
        m7 playInfo3 = getPlayInfo();
        if (playInfo3 != null && (feedData = playInfo3.f425061a) != null) {
            lValueOf = Long.valueOf(feedData.getId());
        }
        z0Var.b(lValueOf);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        o9 videoView = getVideoView();
        Integer numValueOf = videoView != null ? Integer.valueOf(videoView.getVideoDuration()) : null;
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onPrepared] videoView=");
        o9 videoView2 = getVideoView();
        sb6.append(videoView2 != null ? Integer.valueOf(videoView2.hashCode()) : null);
        sb6.append(" mediaId=");
        sb6.append(str2);
        sb6.append(" thumbVisible=");
        sb6.append(getThumbView().getVisibility());
        sb6.append(" duration=");
        sb6.append(numValueOf);
        m2.j(fTPPTag, sb6.toString(), null);
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        g42.g videoPlayBehavior;
        o.g(mediaId, "mediaId");
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            if (playInfo == null || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
                return;
            }
            long expectId = playInfo.f425061a.getExpectId();
            p4 video = playInfo.f425063c;
            q04 q04Var = video.f319079e;
            o.g(video, "video");
            f fVar = new f(13);
            fVar.f236018f = q04Var;
            fVar.f236022j = expectId;
            fVar.f236020h = i16;
            fVar.f236019g = video;
            fVar.f236021i = i17;
            ((g42.h) videoPlayBehavior).f236039a.a(fVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("onAttachedToWindow ");
        m7 playInfo = getPlayInfo();
        sb6.append(playInfo != null ? playInfo.f425062b : null);
        m2.j(fTPPTag, sb6.toString(), null);
        ia0 ia0VarV = getVideoCore().v();
        b listener = this.f122951v;
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) ia0VarV;
        finderVideoRecycler.getClass();
        o.g(listener, "listener");
        finderVideoRecycler.f125674s.add(listener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onDetachedFromWindow] ");
        m7 playInfo = getPlayInfo();
        sb6.append(playInfo != null ? playInfo.f425062b : null);
        m2.j(fTPPTag, sb6.toString(), null);
        m7 playInfo2 = getPlayInfo();
        if (playInfo2 != null) {
            Y(playInfo2.f425061a.getFeedId(), true, 1);
        }
        f(!this.f122934i);
        ia0 ia0VarV = getVideoCore().v();
        b listener = this.f122951v;
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) ia0VarV;
        finderVideoRecycler.getClass();
        o.g(listener, "listener");
        finderVideoRecycler.f125674s.remove(listener);
        m7 playInfo3 = getPlayInfo();
        if (playInfo3 == null) {
            return;
        }
        n9 n9Var = this.seekBarLayout;
        playInfo3.f425068h = n9Var != null ? n9Var.getF122924q1() : false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        o.g(child, "child");
        super.onViewAdded(child);
        if (child instanceof o9) {
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("[onViewAdded] isPreviewing=");
            o9 o9Var = (o9) child;
            sb6.append(o9Var.getF122894x());
            sb6.append(' ');
            sb6.append(d0());
            m2.j(fTPPTag, sb6.toString(), null);
            if (o9Var.getF122894x()) {
                setVisibility(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        o.g(child, "child");
        super.onViewRemoved(child);
        if (o.b(child, getVideoView()) && (child instanceof o9)) {
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("[onViewRemoved] isPreviewing=");
            o9 o9Var = (o9) child;
            sb6.append(o9Var.getF122894x());
            sb6.append(' ');
            sb6.append(d0());
            m2.j(fTPPTag, sb6.toString(), null);
            n9 n9Var = this.seekBarLayout;
            if (n9Var != null) {
                n9Var.u();
            }
            m7 playInfo = getPlayInfo();
            if (playInfo != null && playInfo.f425068h) {
                i2 i2Var = this.f122932g;
                m7 playInfo2 = getPlayInfo();
                o.d(playInfo2);
                long feedId = playInfo2.f425061a.getFeedId();
                int i16 = this.L;
                n9 n9Var2 = this.seekBarLayout;
                int f122923p1 = n9Var2 != null ? n9Var2.getF122923p1() : 0;
                o9 videoView = getVideoView();
                long currentPlayMs = videoView != null ? videoView.getCurrentPlayMs() : 0L;
                o9 videoView2 = getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView2 : null;
                i2Var.J3(feedId, i16, f122923p1, currentPlayMs, finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getPlaySpeedRatio() : 1.0f);
            }
            m7 playInfo3 = getPlayInfo();
            if (playInfo3 != null) {
                Y(playInfo3.f425061a.getFeedId(), true, 1);
            }
            if (o9Var.getF122894x()) {
                setVisibility(4);
                return;
            }
            String fTPPTag2 = getFTPPTag();
            StringBuilder sb7 = new StringBuilder("[videoView = null] mediaId=");
            m7 playInfo4 = getPlayInfo();
            sb7.append(playInfo4 != null ? playInfo4.f425062b : null);
            m2.j(fTPPTag2, sb7.toString(), null);
            X(new m8(this));
            x();
            setVideoView(null);
        }
    }

    @Override // xm2.oa
    public void q(s4 video, dm.n nVar, dm.g gVar) {
        g42.g videoPlayBehavior;
        o.g(video, "video");
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onStopDownload] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append(" FinderVideo=");
        sb6.append(video);
        sb6.append(" thumbVisible=");
        sb6.append(getThumbView().getVisibility());
        m2.j(fTPPTag, sb6.toString(), null);
        m7 playInfo = getPlayInfo();
        if (playInfo == null || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
            return;
        }
        long expectId = playInfo.f425061a.getExpectId();
        p4 video2 = playInfo.f425063c;
        q04 q04Var = video2.f319079e;
        o.g(video2, "video");
        f fVar = new f(15);
        fVar.f236018f = q04Var;
        fVar.f236022j = expectId;
        fVar.f236029q = gVar;
        fVar.f236019g = video2;
        fVar.f236028p = nVar;
        ((g42.h) videoPlayBehavior).f236039a.a(fVar);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        g42.g videoPlayBehavior;
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            if (playInfo == null || (videoPlayBehavior = getVideoPlayBehavior()) == null) {
                return;
            }
            long expectId = playInfo.f425061a.getExpectId();
            p4 video = playInfo.f425063c;
            q04 q04Var = video.f319079e;
            o.g(video, "video");
            f fVar = new f(21);
            fVar.f236022j = expectId;
            fVar.f236018f = q04Var;
            fVar.f236019g = video;
            fVar.f236036x = i16;
            fVar.f236037y = i17;
            fVar.f236038z = i18;
            ((g42.h) videoPlayBehavior).f236039a.a(fVar);
        }
    }

    public final void s(p9 callBack) {
        o.g(callBack, "callBack");
        getVideoCallBackList().add(callBack);
    }

    public final void setBulletLifecycle(e1 e1Var) {
        this.bulletLifecycle = e1Var;
    }

    public final void setEnablePlay(boolean z16) {
        this.isEnablePlay = z16;
    }

    public final void setEnableShowLoading(boolean z16) {
        this.isEnableShowLoading = z16;
    }

    public final void setLongVideo(boolean z16) {
        this.isLongVideo = z16;
    }

    public final void setLongVideoSeekBar(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar) {
        this.longVideoSeekBar = finderLongVideoPlayerSeekBar;
    }

    public final void setLoop(boolean z16) {
        this.isLoop = z16;
    }

    @Override // xm2.h9
    public void setMute(boolean z16) {
        this.isMute = z16;
        g(z16);
    }

    public final void setMuteListener(ia iaVar) {
        this.muteListener = iaVar;
    }

    public final void setNewSeekBarLayout(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.newSeekBarLayout = finderFeedNewSeekBarLayout;
    }

    public final void setPlayAdapterPosition(int i16) {
        this.playAdapterPosition = i16;
    }

    public void setPlayInfo(m7 m7Var) {
        this.playInfo = m7Var;
    }

    public void setPreRenderFirstFrame(boolean z16) {
        this.isPreRenderFirstFrame = z16;
    }

    public final void setRequestNotPlay(boolean z16) {
        this.requestNotPlay = z16;
        m2.j("Finder.VideoLayout", "requestNotPlay: " + z16, null);
    }

    public final void setReuseSamePlayer(boolean z16) {
        this.reuseSamePlayer = z16;
    }

    public final void setScaleType(k1 k1Var) {
        this.scaleType = k1Var;
    }

    public final void setScalingInfoWrapper(m4 m4Var) {
        this.scalingInfoWrapper = m4Var;
    }

    public final void setSeekBarLayout(n9 n9Var) {
        this.seekBarLayout = n9Var;
    }

    @Override // xm2.h9
    public void setSelectedToPlay(boolean z16) {
        this.isSelectedToPlay = z16;
    }

    public final void setThumbBg(int i16) {
        getThumbView().setBackgroundColor(i16);
    }

    public final void setThumbShowCallback(p pVar) {
        this.thumbShowCallback = pVar;
    }

    public final void setVideoCore(k9 k9Var) {
        o.g(k9Var, "<set-?>");
        this.videoCore = k9Var;
    }

    public final void setVideoPauseCallback(p pVar) {
        this.videoPauseCallback = pVar;
    }

    public final void setVideoScaleCleanHelper(m mVar) {
        this.videoScaleCleanHelper = mVar;
    }

    public void setVideoView(o9 o9Var) {
        this.videoView = o9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final xm2.l7 t(long r24, long r26, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoLayout.t(long, long, java.lang.String):xm2.l7");
    }

    public final void u(o9 o9Var, p4 p4Var, LinkedList linkedList) {
        FeedData feedData;
        FeedData feedData2;
        m2.j(getFTPPTag(), "checkVideoLivePlay isSeekMode:" + I(), null);
        boolean z16 = o9Var instanceof FinderThumbPlayerProxy;
        FinderThumbPlayerProxy finderThumbPlayerProxy = z16 ? (FinderThumbPlayerProxy) o9Var : null;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setEnterSeekMode(I());
        }
        long id6 = 0;
        if (I()) {
            m7 playInfo = getPlayInfo();
            if (playInfo != null && (feedData = playInfo.f425061a) != null) {
                id6 = feedData.getId();
            }
            h2 h2VarE3 = this.f122932g.E3(id6);
            String fTPPTag = getFTPPTag();
            StringBuilder sb6 = new StringBuilder("checkVideoLivePlay firstPlay:");
            sb6.append(h2VarE3 != null ? Boolean.valueOf(h2VarE3.f366247d) : null);
            sb6.append(" isPauseOnStart:");
            sb6.append(h2VarE3 != null ? Boolean.valueOf(h2VarE3.f366245b) : null);
            m2.j(fTPPTag, sb6.toString(), null);
            if ((h2VarE3 != null && h2VarE3.f366247d) && z16 && h2VarE3.f366245b) {
                o9Var.setVideoViewFocused(true);
                k4.o(o9Var, null, 1, null);
                h2VarE3.f366247d = false;
                o9Var.setIsShouldPlayResume(false);
                return;
            }
            return;
        }
        o9Var.setVideoViewFocused(true);
        p1 p1Var = p1.f230543a;
        int i16 = this.L;
        String fTPPTag2 = getFTPPTag();
        m7 playInfo2 = getPlayInfo();
        if (playInfo2 != null && (feedData2 = playInfo2.f425061a) != null) {
            id6 = feedData2.getId();
        }
        p1Var.i(i16, fTPPTag2, id6, true);
        if (k4.o(o9Var, null, 1, null)) {
            m2.j(getFTPPTag(), "[FinderVideoLayout#start] layout=[" + getWidth() + ':' + getHeight() + "] videoView=[" + getWidth() + ':' + getHeight() + "] video=[" + p4Var.f319079e.getFloat(4) + ':' + p4Var.f319079e.getFloat(5) + "] " + d0() + " media=" + p4Var + " mediaList=" + linkedList.size() + ' ', null);
            x();
        }
        o9Var.setMute(getVideoCore().r() || this.isMute);
    }

    public final void x() {
        X(new u7(this));
    }

    public final void y(String str) {
        X(new w7(this, str));
    }

    @Override // xm2.oa
    public void z(int i16, int i17, s4 video, boolean z16) {
        FeedData feedData;
        FeedData feedData2;
        o.g(video, "video");
        String fTPPTag = getFTPPTag();
        StringBuilder sb6 = new StringBuilder("[onMoovReadyDownload] videoView=");
        o9 videoView = getVideoView();
        sb6.append(videoView != null ? Integer.valueOf(videoView.hashCode()) : null);
        sb6.append("  offset=");
        sb6.append(i16);
        sb6.append(" total=");
        sb6.append(i17);
        sb6.append(" video=");
        sb6.append(video);
        sb6.append(" moovFirstDownloaded=");
        sb6.append(z16);
        m2.j(fTPPTag, sb6.toString(), null);
        m7 playInfo = getPlayInfo();
        if (playInfo != null) {
            if (!playInfo.f425067g) {
                playInfo = null;
            }
            if (playInfo != null) {
                g5 g5Var = g5.f230342a;
                p4 video2 = playInfo.f425063c;
                String string = video2.f319079e.getString(9);
                if (string == null) {
                    string = "";
                }
                e.a(g5.f230343b.get(string));
                g42.g videoPlayBehavior = getVideoPlayBehavior();
                if (videoPlayBehavior != null) {
                    long expectId = playInfo.f425061a.getExpectId();
                    q04 q04Var = video2.f319079e;
                    o.g(video2, "video");
                    f fVar = new f(7);
                    fVar.f236020h = i16;
                    fVar.f236021i = i17;
                    fVar.f236022j = expectId;
                    fVar.f236018f = q04Var;
                    fVar.f236019g = video2;
                    ((g42.h) videoPlayBehavior).f236039a.a(fVar);
                }
            }
        }
        p1 p1Var = p1.f230543a;
        int i18 = this.L;
        String fTPPTag2 = getFTPPTag();
        m7 playInfo2 = getPlayInfo();
        p1Var.i(i18, fTPPTag2, (playInfo2 == null || (feedData2 = playInfo2.f425061a) == null) ? 0L : feedData2.getId(), false);
        z0 z0Var = z0.f230706a;
        m7 playInfo3 = getPlayInfo();
        Long lValueOf = (playInfo3 == null || (feedData = playInfo3.f425061a) == null) ? null : Long.valueOf(feedData.getId());
        if (lValueOf != null) {
            lValueOf.longValue();
            y0 y0VarA = z0Var.a(lValueOf.longValue());
            y0 y0Var = (y0VarA.f230694c > 0L ? 1 : (y0VarA.f230694c == 0L ? 0 : -1)) > 0 && (y0VarA.f230695d > 0L ? 1 : (y0VarA.f230695d == 0L ? 0 : -1)) == 0 ? y0VarA : null;
            if (y0Var != null) {
                y0Var.f230695d = kc.c();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setTag("Finder.VideoLayout");
        setId(R.id.e_k);
        setImportantForAccessibility(2);
        this.f122929d = "Finder.VideoLayout";
        this.isEnableShowLoading = true;
        c1 c1VarA = u.f207372a.e(w6.class).a(i2.class);
        o.f(c1VarA, "get(...)");
        this.f122932g = (i2) c1VarA;
        this.loading = h.a(new b8(this));
        this.autoSeekHeadThreshold = h.a(o7.f425108d);
        this.autoSeekTailThreshold = h.a(t7.f425201d);
        this.autoSeekRollbackTime = h.a(s7.f425175d);
        this.autoSeekIntervalThreshold = h.a(p7.f425118d);
        this.autoSeekLocalInterval = h.a(r7.f425152d);
        this.autoSeekIsOpen = h.a(q7.f425132d);
        this.videoCallBackList = h.a(s8.f425176d);
        this.f122951v = new d8(this);
        this.muteBtn = h.a(new c8(this));
        this.thumbView = h.a(new p8(this));
        this.isLoop = true;
        this.G = new LinkedList();
        this.retryBtn = h.a(new h8(this));
        this.videoTypeIv = h.a(new t8(this));
        this.lifecycle = new a8(this);
        this.isEnablePlay = true;
        this.teenModeTempAuthUIC = h.a(new o8(this));
        this.f122956y0 = -1.0f;
        this.f122935l1 = -1;
        this.f122947s1 = 1;
        this.f122949t1 = 1.0f;
    }
}
