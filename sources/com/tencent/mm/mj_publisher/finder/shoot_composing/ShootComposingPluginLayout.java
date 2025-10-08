package com.tencent.mm.mj_publisher.finder.shoot_composing;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import androidx.lifecycle.y;
import br0.e;
import bv4.m;
import bv4.n0;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.camstudio.MJCaptureSession;
import com.tencent.maas.camstudio.MJExposureCheckParams;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.media.camera.view.control.CameraFocusView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.BaseRecordFragment;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.widget.ShootComposingCameraViewContainer;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigAsyncAIGCGenerateEnable;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingCancelRecordEnable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wxmm.v2helper;
import di5.q;
import dz0.a7;
import f50.j;
import fk2.k2;
import fn0.b;
import g4.u1;
import gf5.el;
import gi3.c;
import gj3.d;
import hr0.b1;
import hr0.f;
import hr0.g1;
import hr0.j0;
import hr0.k0;
import hr0.s0;
import hr0.v0;
import hr0.z0;
import ie0.a;
import ir0.k;
import ir0.n;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import jr0.g5;
import jr0.u;
import jr0.u5;
import jr0.z7;
import js0.c6;
import js0.d6;
import js0.f2;
import js0.j6;
import js0.m0;
import js0.m7;
import ki3.x3;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lq1.v;
import ls0.w2;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.i;
import org.json.JSONException;
import ph5.d0;
import ph5.p0;
import rg0.j1;
import rj2.p;
import rj2.t;
import s65.a1;
import si3.q0;
import wk5.i0;
import wq4.oh0;
import wq4.vt2;
import x61.b0;
import xq0.b4;
import xq0.b8;
import xq0.c7;
import xq0.c8;
import xq0.d1;
import xq0.d4;
import xq0.d8;
import xq0.d9;
import xq0.e4;
import xq0.e8;
import xq0.e9;
import xq0.f4;
import xq0.f5;
import xq0.f8;
import xq0.f9;
import xq0.g3;
import xq0.g4;
import xq0.g7;
import xq0.g8;
import xq0.g9;
import xq0.h4;
import xq0.h5;
import xq0.h8;
import xq0.i4;
import xq0.i8;
import xq0.j3;
import xq0.j4;
import xq0.j5;
import xq0.j8;
import xq0.k4;
import xq0.k8;
import xq0.k9;
import xq0.l1;
import xq0.l4;
import xq0.l5;
import xq0.l6;
import xq0.l8;
import xq0.l9;
import xq0.m4;
import xq0.m5;
import xq0.m6;
import xq0.m8;
import xq0.m9;
import xq0.ma;
import xq0.n4;
import xq0.n5;
import xq0.n6;
import xq0.n8;
import xq0.o1;
import xq0.o4;
import xq0.o5;
import xq0.o6;
import xq0.o7;
import xq0.o8;
import xq0.o9;
import xq0.p4;
import xq0.p5;
import xq0.p6;
import xq0.p9;
import xq0.q4;
import xq0.q6;
import xq0.q8;
import xq0.q9;
import xq0.r1;
import xq0.r6;
import xq0.r8;
import xq0.r9;
import xq0.s4;
import xq0.s6;
import xq0.s7;
import xq0.s8;
import xq0.t8;
import xq0.t9;
import xq0.u4;
import xq0.v2;
import xq0.v4;
import xq0.v6;
import xq0.w1;
import xq0.w6;
import xq0.w8;
import xq0.x;
import xq0.x4;
import xq0.x6;
import xq0.x9;
import xq0.y3;
import xq0.y4;
import xq0.y6;
import xq0.y8;
import xq0.z;
import xq0.z3;
import xq0.z4;
import xq0.z8;
import yt4.e1;
import zj0.h0;
import zj0.l0;

@Metadata(d1 = {"\u0000\u00cc\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\b\u00cd\u0001\u00ce\u0001\u00cf\u0001\u00d0\u0001B!\u0012\b\u0010\u00c8\u0001\u001a\u00030\u00c7\u0001\u0012\f\b\u0002\u0010\u00ca\u0001\u001a\u0005\u0018\u00010\u00c9\u0001\u00a2\u0006\u0006\b\u00cb\u0001\u0010\u00cc\u0001J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\u001f\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010\u001f\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010\u001f\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\u001f\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010\u001f\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\u001f\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010\u001f\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010\u001f\u001a\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b^\u0010\u001f\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010\u001f\u001a\u0004\bd\u0010eR\u001b\u0010k\u001a\u00020g8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010\u001f\u001a\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020l8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bm\u0010\u001f\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\br\u0010\u001f\u001a\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020v8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bw\u0010\u001f\u001a\u0004\bx\u0010yR\u001b\u0010\u007f\u001a\u00020{8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b|\u0010\u001f\u001a\u0004\b}\u0010~R \u0010\u0084\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0081\u0001\u0010\u001f\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u0089\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0086\u0001\u0010\u001f\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u008b\u0001\u0010\u001f\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u0094\u0001\u001a\r \u0090\u0001*\u0005\u0018\u00010\u008f\u00010\u008f\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0091\u0001\u0010\u001f\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R'\u0010\u0097\u0001\u001a\u000b \u0090\u0001*\u0004\u0018\u00010:0:8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u001f\u001a\u0005\b\u0096\u0001\u0010=R*\u0010\u009c\u0001\u001a\r \u0090\u0001*\u0005\u0018\u00010\u0098\u00010\u0098\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0099\u0001\u0010\u001f\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010\u00a1\u0001\u001a\u00030\u009d\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u009e\u0001\u0010\u001f\u001a\u0006\b\u009f\u0001\u0010\u00a0\u0001R\u001f\u0010\u00a5\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00a2\u0001\u0010\u001f\u001a\u0006\b\u00a3\u0001\u0010\u00a4\u0001R \u0010\u00aa\u0001\u001a\u00030\u00a6\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00a7\u0001\u0010\u001f\u001a\u0006\b\u00a8\u0001\u0010\u00a9\u0001R \u0010\u00af\u0001\u001a\u00030\u00ab\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00ac\u0001\u0010\u001f\u001a\u0006\b\u00ad\u0001\u0010\u00ae\u0001R\u001f\u0010\u00b3\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00b0\u0001\u0010\u001f\u001a\u0006\b\u00b1\u0001\u0010\u00b2\u0001R\u001f\u0010\u00b6\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00b4\u0001\u0010\u001f\u001a\u0006\b\u00b5\u0001\u0010\u00b2\u0001R\u001f\u0010\u00b9\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00b7\u0001\u0010\u001f\u001a\u0006\b\u00b8\u0001\u0010\u00b2\u0001R\u001f\u0010\u00bc\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00ba\u0001\u0010\u001f\u001a\u0006\b\u00bb\u0001\u0010\u00b2\u0001R \u0010\u00c1\u0001\u001a\u00030\u00bd\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00be\u0001\u0010\u001f\u001a\u0006\b\u00bf\u0001\u0010\u00c0\u0001R*\u0010\u00c6\u0001\u001a\r \u0090\u0001*\u0005\u0018\u00010\u00c2\u00010\u00c2\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00c3\u0001\u0010\u001f\u001a\u0006\b\u00c4\u0001\u0010\u00c5\u0001\u00a8\u0006\u00d1\u0001"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordCheckAudioPermissionPluginLayout;", "Landroidx/lifecycle/y;", "Lf50/j;", "Lxq0/z;", "", "getMaxMegaVideoDuration", "", b0.NAME, "()Ljava/lang/Float;", "Ljr0/z7;", "getCorePlugin", "", "disable", "Loh5/f0;", "setShouldDisableBeautyAndMakeup", "Landroidx/lifecycle/o;", "getLifecycle", "getCurrentCameraIsFront", "getCurrentMicIsMute", "Lem0/j;", "camoCameraUsage", "setCameraUsage", "Lcom/tencent/maas/model/time/MJTime;", "getNormalMaxRecordingDuration", "Lcom/tencent/maas/camstudio/MJCamTemplateInfo;", "getCurrentTemplateInfo", "", "getSelfFinderUsername", "Landroidx/constraintlayout/widget/ConstraintLayout;", "o", "Loh5/g;", "getRootView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "p", "getRecordControlContainer", "recordControlContainer", "Lxq0/g3;", "r", "getRecordPlugin", "()Lxq0/g3;", "recordPlugin", "Lxq0/c;", "s", "getClosePlugin", "()Lxq0/c;", "closePlugin", "Lki3/x3;", "t", "getOrientationPlugin", "()Lki3/x3;", "orientationPlugin", "Lxq0/j3;", "u", "getRecordTimePlugin", "()Lxq0/j3;", "recordTimePlugin", "Landroid/view/ViewGroup;", "w", "getSideToolbar", "()Landroid/view/ViewGroup;", "sideToolbar", "Lxq0/l;", "x", "getFavoritePlugin", "()Lxq0/l;", "favoritePlugin", "Lxq0/r1;", "y", "getMicMutePlugin", "()Lxq0/r1;", "micMutePlugin", "Lhr0/e0;", "z", "getCameraSwitchPlugin", "()Lhr0/e0;", "cameraSwitchPlugin", "Lhr0/s0;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getFlashControlPlugin", "()Lhr0/s0;", "flashControlPlugin", "Lhr0/b1;", "B", "getReplayPlugin", "()Lhr0/b1;", "replayPlugin", "Lhr0/c0;", "C", "getBeautifyPlugin", "()Lhr0/c0;", "beautifyPlugin", "Lhr0/g1;", "D", "getSubtitlePlugin", "()Lhr0/g1;", "subtitlePlugin", "Lhr0/v0;", ExifInterface.LONGITUDE_EAST, "getGenderSwitchPlugin", "()Lhr0/v0;", "genderSwitchPlugin", "Lhr0/k0;", "F", "getCountdownPlugin", "()Lhr0/k0;", "countdownPlugin", "Lhr0/z0;", "G", "getMaxRecordDurationPlugin", "()Lhr0/z0;", "maxRecordDurationPlugin", "Lhr0/f;", "H", "getBackgroundPlugin", "()Lhr0/f;", "backgroundPlugin", "Lxq0/v2;", ExifInterface.LATITUDE_SOUTH, "getOpenAlbumPlugin", "()Lxq0/v2;", "openAlbumPlugin", "Lxq0/w1;", ExifInterface.GPS_DIRECTION_TRUE, "getMoreTemplatePlugin", "()Lxq0/w1;", "moreTemplatePlugin", "Lxq0/o1;", "U", "getMaterialImportUIPlugin", "()Lxq0/o1;", "materialImportUIPlugin", "Lxq0/l1;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "getMaterialImportPreviewUIPlugin", "()Lxq0/l1;", "materialImportPreviewUIPlugin", "Lxq0/ma;", ExifInterface.LONGITUDE_WEST, "getTemplateUIPlugin", "()Lxq0/ma;", "templateUIPlugin", "Lcom/tencent/mm/mj_publisher/finder/shoot_composing/widget/ShootComposingCameraViewContainer;", "kotlin.jvm.PlatformType", "p0", "getTemplateSurfaceParent", "()Lcom/tencent/mm/mj_publisher/finder/shoot_composing/widget/ShootComposingCameraViewContainer;", "templateSurfaceParent", "x0", "getBottomMenuBarContainer", "bottomMenuBarContainer", "Landroid/view/View;", "y0", "getBottomMenuBar", "()Landroid/view/View;", "bottomMenuBar", "Lxq0/x;", "l1", "getMusicTipsPlugin", "()Lxq0/x;", "musicTipsPlugin", "x1", "getShowShootGuideDelay", "()J", "showShootGuideDelay", "", "y1", "getMaxShowShootGuideCount", "()I", "maxShowShootGuideCount", "Lcom/tencent/mm/media/camera/view/control/CameraFocusView;", "K1", "getCameraFocusView", "()Lcom/tencent/mm/media/camera/view/control/CameraFocusView;", "cameraFocusView", "N1", "getAigcWordingReject", "()Ljava/lang/String;", "aigcWordingReject", "O1", "getAigcWordingTimeout", "aigcWordingTimeout", "P1", "getAigcWordingInsecurity", "aigcWordingInsecurity", "Q1", "getAigcWordingFailed", "aigcWordingFailed", "Lsi3/q0;", "R1", "getLoadingDialog", "()Lsi3/q0;", "loadingDialog", "Lcom/tencent/mm/ui/widget/dialog/g0;", "S1", "getAigcAgreementAlert", "()Lcom/tencent/mm/ui/widget/dialog/g0;", "aigcAgreementAlert", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "xq0/y3", "xq0/z3", "xq0/a4", "xq0/b4", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ShootComposingPluginLayout extends RecordCheckAudioPermissionPluginLayout implements y, j, z {
    public static final /* synthetic */ int T1 = 0;

    /* renamed from: A */
    public final g flashControlPlugin;
    public boolean A1;

    /* renamed from: B, reason: from kotlin metadata */
    public final g replayPlugin;
    public boolean B1;

    /* renamed from: C, reason: from kotlin metadata */
    public final g beautifyPlugin;
    public volatile long C1;

    /* renamed from: D, reason: from kotlin metadata */
    public final g subtitlePlugin;
    public n D1;

    /* renamed from: E */
    public final g genderSwitchPlugin;
    public CropView E1;

    /* renamed from: F, reason: from kotlin metadata */
    public final g countdownPlugin;
    public int F1;

    /* renamed from: G, reason: from kotlin metadata */
    public final g maxRecordDurationPlugin;
    public final HashMap G1;

    /* renamed from: H, reason: from kotlin metadata */
    public final g backgroundPlugin;
    public int H1;
    public uh3.y I;
    public String I1;

    /* renamed from: J */
    public RecordConfigProvider f65455J;
    public volatile boolean J1;
    public boolean K;

    /* renamed from: K1, reason: from kotlin metadata */
    public final g cameraFocusView;
    public VideoTransPara L;
    public boolean L1;
    public long M;
    public b4 M1;
    public CameraKitView N;

    /* renamed from: N1, reason: from kotlin metadata */
    public final g aigcWordingReject;

    /* renamed from: O1, reason: from kotlin metadata */
    public final g aigcWordingTimeout;
    public View P;

    /* renamed from: P1, reason: from kotlin metadata */
    public final g aigcWordingInsecurity;
    public MoreTemplateFakeView Q;

    /* renamed from: Q1, reason: from kotlin metadata */
    public final g aigcWordingFailed;
    public final String R;

    /* renamed from: R1, reason: from kotlin metadata */
    public final g loadingDialog;

    /* renamed from: S */
    public final g openAlbumPlugin;

    /* renamed from: S1, reason: from kotlin metadata */
    public final g aigcAgreementAlert;

    /* renamed from: T */
    public final g moreTemplatePlugin;

    /* renamed from: U, reason: from kotlin metadata */
    public final g materialImportUIPlugin;

    /* renamed from: V */
    public final g materialImportPreviewUIPlugin;

    /* renamed from: W */
    public final g templateUIPlugin;

    /* renamed from: l1, reason: from kotlin metadata */
    public final g musicTipsPlugin;

    /* renamed from: n */
    public final androidx.lifecycle.b0 f65457n;

    /* renamed from: o, reason: from kotlin metadata */
    public final g rootView;

    /* renamed from: p, reason: from kotlin metadata */
    public final g recordControlContainer;

    /* renamed from: p0, reason: from kotlin metadata */
    public final g templateSurfaceParent;

    /* renamed from: p1 */
    public q2 f65461p1;

    /* renamed from: q */
    public em0.j f65462q;

    /* renamed from: q1 */
    public boolean f65463q1;

    /* renamed from: r, reason: from kotlin metadata */
    public final g recordPlugin;

    /* renamed from: r1 */
    public q2 f65465r1;

    /* renamed from: s, reason: from kotlin metadata */
    public final g closePlugin;

    /* renamed from: s1 */
    public volatile boolean f65467s1;

    /* renamed from: t, reason: from kotlin metadata */
    public final g orientationPlugin;

    /* renamed from: t1 */
    public volatile boolean f65469t1;

    /* renamed from: u, reason: from kotlin metadata */
    public final g recordTimePlugin;

    /* renamed from: u1 */
    public c f65471u1;

    /* renamed from: v */
    public final z7 f65472v;

    /* renamed from: v1 */
    public volatile q2 f65473v1;

    /* renamed from: w, reason: from kotlin metadata */
    public final g sideToolbar;

    /* renamed from: w1 */
    public final e f65475w1;

    /* renamed from: x, reason: from kotlin metadata */
    public final g favoritePlugin;

    /* renamed from: x0, reason: from kotlin metadata */
    public final g bottomMenuBarContainer;

    /* renamed from: x1, reason: from kotlin metadata */
    public final g showShootGuideDelay;

    /* renamed from: y, reason: from kotlin metadata */
    public final g micMutePlugin;

    /* renamed from: y0, reason: from kotlin metadata */
    public final g bottomMenuBar;

    /* renamed from: y1, reason: from kotlin metadata */
    public final g maxShowShootGuideCount;

    /* renamed from: z, reason: from kotlin metadata */
    public final g cameraSwitchPlugin;

    /* renamed from: z1 */
    public int f65483z1;

    static {
        new y3(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootComposingPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f65457n = new androidx.lifecycle.b0(this);
        i iVar = i.f319905f;
        this.rootView = h.b(iVar, new t8(this));
        this.recordControlContainer = h.b(iVar, new o8(this));
        this.recordPlugin = h.b(iVar, new q8(this));
        this.closePlugin = h.b(iVar, new u4(this));
        this.orientationPlugin = h.b(iVar, new n8(context, this));
        this.recordTimePlugin = h.b(iVar, new r8(this));
        z7 z7Var = new z7(this, this, new z3(this));
        this.f65472v = z7Var;
        this.sideToolbar = h.b(iVar, new g9(this));
        this.favoritePlugin = h.b(iVar, new m5(this));
        this.micMutePlugin = h.b(iVar, new q6(this));
        this.cameraSwitchPlugin = h.b(iVar, new q4(this));
        this.flashControlPlugin = h.b(iVar, new o5(this));
        this.replayPlugin = h.b(iVar, new s8(this));
        this.beautifyPlugin = h.b(iVar, new j4(this));
        this.subtitlePlugin = h.b(iVar, new l9(this));
        this.genderSwitchPlugin = h.b(iVar, new p5(this));
        this.countdownPlugin = h.b(iVar, new v4(this));
        this.maxRecordDurationPlugin = h.b(iVar, new o6(this));
        this.backgroundPlugin = h.b(iVar, new i4(this));
        this.R = String.valueOf(hashCode());
        this.openAlbumPlugin = h.b(iVar, new b8(this));
        this.moreTemplatePlugin = h.b(iVar, new r6(this));
        this.materialImportUIPlugin = h.b(iVar, new n6(this));
        this.materialImportPreviewUIPlugin = h.b(iVar, new m6(this));
        this.templateUIPlugin = h.b(iVar, new r9(this));
        this.templateSurfaceParent = h.b(iVar, new q9(this));
        this.bottomMenuBarContainer = h.b(iVar, new o4(this));
        this.bottomMenuBar = h.b(iVar, new n4(this));
        this.musicTipsPlugin = h.b(iVar, new s6(this));
        e eVar = new e(context, null);
        View contentView = eVar.getContentView();
        if (contentView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(contentView, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/guide/StartShootingGuideBubble", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(contentView, "com/tencent/mm/mj_publisher/finder/shoot_composing/guide/StartShootingGuideBubble", "setVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        eVar.f17487e = true;
        this.f65475w1 = eVar;
        this.showShootGuideDelay = h.b(iVar, d9.f426305d);
        this.maxShowShootGuideCount = h.b(iVar, p6.f426624d);
        HashMap map = new HashMap();
        this.G1 = map;
        this.I1 = "";
        this.cameraFocusView = h.b(iVar, new p4(this, context));
        this.M1 = b4.f426247d;
        this.aigcWordingReject = h.b(iVar, new g4(context));
        this.aigcWordingTimeout = h.b(iVar, new h4(context));
        this.aigcWordingInsecurity = h.b(iVar, new f4(context));
        this.aigcWordingFailed = h.b(iVar, new e4(context));
        LayoutInflater.from(context).inflate(R.layout.ddc, (ViewGroup) this, true);
        w2 w2Var = w2.f300102d;
        if (!w2Var.d() || w2Var.a() == null) {
            View viewFindViewById = findViewById(R.id.b5a);
            o.f(viewFindViewById, "findViewById(...)");
            CameraKitView cameraKitView = (CameraKitView) viewFindViewById;
            cameraKitView.setVisibility(4);
            this.N = cameraKitView;
            this.f65462q = cameraKitView;
            cameraKitView.m0(this);
            l.d(getScope(), null, null, new c7(this, null), 3, null);
        } else {
            l.d(getScope(), null, null, new l4(this, null), 3, null);
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_finder_maas_preview_when_sdk_ready, 0) == 1) {
                SurfaceView surfaceView = new SurfaceView(getContext());
                surfaceView.setVisibility(0);
                surfaceView.getHolder().addCallback(new m4());
                getTemplateSurfaceParent().addView(surfaceView, new ViewGroup.LayoutParams(-1, -1));
                surfaceView.setZ(1.0f);
                this.P = surfaceView;
            }
        }
        map.clear();
        getPluginList().add(getClosePlugin());
        getPluginList().add(getFavoritePlugin());
        getPluginList().add(getCameraSwitchPlugin());
        getPluginList().add(getOrientationPlugin());
        getPluginList().add(getFlashControlPlugin());
        getPluginList().add(getMicMutePlugin());
        getPluginList().add(getGenderSwitchPlugin());
        getPluginList().add(getReplayPlugin());
        getPluginList().add(getBeautifyPlugin());
        getPluginList().add(getSubtitlePlugin());
        getPluginList().add(getCountdownPlugin());
        getPluginList().add(getMaxRecordDurationPlugin());
        getPluginList().add(getBackgroundPlugin());
        getPluginList().add(getOpenAlbumPlugin());
        getPluginList().add(getMoreTemplatePlugin());
        getPluginList().add(getRecordTimePlugin());
        getPluginList().add(getTemplateUIPlugin());
        getPluginList().add(z7Var);
        getPluginList().add(getMusicTipsPlugin());
        getPluginList().add(getMaterialImportUIPlugin());
        getPluginList().add(getMaterialImportPreviewUIPlugin());
        this.loadingDialog = h.b(iVar, new l6(context));
        this.aigcAgreementAlert = h.b(iVar, new d4(context, this));
    }

    public static final Object B(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        shootComposingPluginLayout.getClass();
        o0 o0Var = p1.f293214a;
        Object objG = l.g(kotlinx.coroutines.internal.b0.f293133a, new z4(shootComposingPluginLayout, z16, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r26, hi3.o r27, int r28, long r29, java.util.List r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.C(com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout, hi3.o, int, long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final g0 getAigcAgreementAlert() {
        return (g0) this.aigcAgreementAlert.getValue();
    }

    public final String getAigcWordingFailed() {
        Object value = this.aigcWordingFailed.getValue();
        o.f(value, "getValue(...)");
        return (String) value;
    }

    public final String getAigcWordingInsecurity() {
        Object value = this.aigcWordingInsecurity.getValue();
        o.f(value, "getValue(...)");
        return (String) value;
    }

    public final String getAigcWordingReject() {
        Object value = this.aigcWordingReject.getValue();
        o.f(value, "getValue(...)");
        return (String) value;
    }

    public final String getAigcWordingTimeout() {
        Object value = this.aigcWordingTimeout.getValue();
        o.f(value, "getValue(...)");
        return (String) value;
    }

    public final f getBackgroundPlugin() {
        return (f) this.backgroundPlugin.getValue();
    }

    public final hr0.c0 getBeautifyPlugin() {
        return (hr0.c0) this.beautifyPlugin.getValue();
    }

    private final View getBottomMenuBar() {
        return (View) this.bottomMenuBar.getValue();
    }

    public final ViewGroup getBottomMenuBarContainer() {
        return (ViewGroup) this.bottomMenuBarContainer.getValue();
    }

    private final CameraFocusView getCameraFocusView() {
        Object value = this.cameraFocusView.getValue();
        o.f(value, "getValue(...)");
        return (CameraFocusView) value;
    }

    public final hr0.e0 getCameraSwitchPlugin() {
        return (hr0.e0) this.cameraSwitchPlugin.getValue();
    }

    public final xq0.c getClosePlugin() {
        return (xq0.c) this.closePlugin.getValue();
    }

    public final k0 getCountdownPlugin() {
        return (k0) this.countdownPlugin.getValue();
    }

    public final xq0.l getFavoritePlugin() {
        return (xq0.l) this.favoritePlugin.getValue();
    }

    public final s0 getFlashControlPlugin() {
        return (s0) this.flashControlPlugin.getValue();
    }

    public final v0 getGenderSwitchPlugin() {
        return (v0) this.genderSwitchPlugin.getValue();
    }

    public final q0 getLoadingDialog() {
        return (q0) this.loadingDialog.getValue();
    }

    public final l1 getMaterialImportPreviewUIPlugin() {
        return (l1) this.materialImportPreviewUIPlugin.getValue();
    }

    public final o1 getMaterialImportUIPlugin() {
        return (o1) this.materialImportUIPlugin.getValue();
    }

    private final long getMaxMegaVideoDuration() {
        return (((a7) ((m00.k0) n0.c(m00.k0.class))).aa() == 1 ? ((p) ((w00.e) n0.c(w00.e.class))).Ca() : ((a7) ((m00.k0) n0.c(m00.k0.class))).Fa()) * 1000;
    }

    public final z0 getMaxRecordDurationPlugin() {
        return (z0) this.maxRecordDurationPlugin.getValue();
    }

    private final int getMaxShowShootGuideCount() {
        return ((Number) this.maxShowShootGuideCount.getValue()).intValue();
    }

    public final r1 getMicMutePlugin() {
        return (r1) this.micMutePlugin.getValue();
    }

    private final w1 getMoreTemplatePlugin() {
        return (w1) this.moreTemplatePlugin.getValue();
    }

    public final x getMusicTipsPlugin() {
        return (x) this.musicTipsPlugin.getValue();
    }

    private final v2 getOpenAlbumPlugin() {
        return (v2) this.openAlbumPlugin.getValue();
    }

    public final x3 getOrientationPlugin() {
        return (x3) this.orientationPlugin.getValue();
    }

    private final ConstraintLayout getRecordControlContainer() {
        return (ConstraintLayout) this.recordControlContainer.getValue();
    }

    public final g3 getRecordPlugin() {
        return (g3) this.recordPlugin.getValue();
    }

    public final j3 getRecordTimePlugin() {
        return (j3) this.recordTimePlugin.getValue();
    }

    public final b1 getReplayPlugin() {
        return (b1) this.replayPlugin.getValue();
    }

    public final ConstraintLayout getRootView() {
        Object value = this.rootView.getValue();
        o.f(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final Float getScreenBrightness() {
        try {
            return Float.valueOf(Settings.System.getInt(getContext().getContentResolver(), "screen_brightness") / 255.0f);
        } catch (Settings.SettingNotFoundException e16) {
            m2.n("MicroMsg.ShootComposingPluginLayout", e16, "", new Object[0]);
            return null;
        }
    }

    public final long getShowShootGuideDelay() {
        return ((Number) this.showShootGuideDelay.getValue()).longValue();
    }

    public final ViewGroup getSideToolbar() {
        Object value = this.sideToolbar.getValue();
        o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final g1 getSubtitlePlugin() {
        return (g1) this.subtitlePlugin.getValue();
    }

    public final ShootComposingCameraViewContainer getTemplateSurfaceParent() {
        return (ShootComposingCameraViewContainer) this.templateSurfaceParent.getValue();
    }

    public final ma getTemplateUIPlugin() {
        return (ma) this.templateUIPlugin.getValue();
    }

    public static final void h0(ShootComposingPluginLayout shootComposingPluginLayout) {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        shootComposingPluginLayout.getClass();
        if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigAsyncAIGCGenerateEnable()) != 1) {
            return;
        }
        shootComposingPluginLayout.getClosePlugin().setVisibility(0);
        Context context = shootComposingPluginLayout.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MaterialImportPreviewFragment")) == null) {
            return;
        }
        i2 i2VarBeginTransaction = supportFragmentManager.beginTransaction();
        i2VarBeginTransaction.j(fragmentFindFragmentByTag);
        i2VarBeginTransaction.g();
    }

    public static final Object i0(ShootComposingPluginLayout shootComposingPluginLayout, String input, vt2 vt2Var, List list, Continuation continuation) {
        shootComposingPluginLayout.getClass();
        boolean zFa = ((m0) ((h0) n0.c(h0.class))).Fa();
        f0 f0Var = f0.f319900a;
        if (zFa) {
            Object objC0 = shootComposingPluginLayout.C0(ph5.c0.d(input), true, vt2Var, null, null, null, false, list, continuation);
            return objC0 == uh5.a.f373049d ? objC0 : f0Var;
        }
        RecordConfigProvider recordConfigProvider = shootComposingPluginLayout.f65455J;
        Bundle bundle = recordConfigProvider != null ? recordConfigProvider.M : null;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelableArrayList("media_list", ph5.c0.d(GalleryItem$MediaItem.b(1, 0L, input, "", "")));
        RecordConfigProvider recordConfigProvider2 = shootComposingPluginLayout.f65455J;
        if (recordConfigProvider2 != null) {
            recordConfigProvider2.M = bundle;
        }
        o.g(input, "input");
        b bVar = new b(null, null, true, 0, 0, null, null, 0, 0, input, null, null, false, null, null, 0, 65019, null);
        uh3.y yVar = shootComposingPluginLayout.I;
        if (yVar == null) {
            return f0Var;
        }
        ((vh3.h) yVar).e(1, bVar);
        return f0Var;
    }

    public static final void j0(ShootComposingPluginLayout shootComposingPluginLayout) {
        shootComposingPluginLayout.getClass();
        if (i0.n("CN", j1.u().d().u(274436, "CN"), true)) {
            r4.G().C("kv_shoot_ai_permission", true);
            return;
        }
        ((js0.o0) ((zj0.k0) n0.c(zj0.k0.class))).getClass();
        l0 l0Var = (l0) n0.c(l0.class);
        v vVar = (v) n0.c(v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put(TPReportKeys.PlayerStep.PLAYER_REASON, "RegNotInChina");
        mapDa.put("view_id", "aigc_request_deny");
        ((kq1.a) vVar).Qb("aigc_request_deny", null, mapDa, 6, false);
        Context context = shootComposingPluginLayout.getContext();
        int i16 = c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = shootComposingPluginLayout.getAigcWordingReject();
        b4Var.c();
    }

    public static final void k0(ShootComposingPluginLayout shootComposingPluginLayout, String str) {
        if (str == null) {
            p0 p0Var = p0.f327427d;
            shootComposingPluginLayout.getClass();
            if (!shootComposingPluginLayout.B1) {
                l.d(shootComposingPluginLayout.getScope(), null, null, new o9(true, shootComposingPluginLayout, p0Var, null), 3, null);
            }
        }
        shootComposingPluginLayout.getTemplateUIPlugin().b(str, true);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public void A(boolean z16) {
        if (z16) {
            getRecordPlugin().getClass();
        } else {
            getRecordPlugin().getClass();
        }
        r1 micMutePlugin = getMicMutePlugin();
        boolean z17 = micMutePlugin.f426675h;
        micMutePlugin.f426675h = z16;
        if (z16 != z17) {
            if (z16) {
                micMutePlugin.a(micMutePlugin.f426674g);
            } else {
                micMutePlugin.a(true);
            }
        }
    }

    public final void A0(boolean z16) {
        if (z16) {
            getClosePlugin().b(R.drawable.ckw);
            getClosePlugin().setVisibility(8);
        } else {
            getClosePlugin().b(R.drawable.cqr);
            getClosePlugin().setVisibility(0);
        }
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(8);
        if (xq0.p1.a(this.f65472v.M)) {
            getRecordPlugin().setVisibility(8);
            getRecordTimePlugin().setVisibility(8);
            R0();
        } else {
            getRecordPlugin().setVisibility(0);
            getRecordTimePlugin().setVisibility(0);
        }
        getFavoritePlugin().setVisibility(8);
        getSideToolbar().setVisibility(8);
        View bottomMenuBar = getBottomMenuBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "hideViewsForShooting", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "hideViewsForShooting", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMaterialImportUIPlugin().setVisibility(8);
        getBackgroundPlugin().setVisibility(8);
    }

    public boolean B0() {
        return getTemplateUIPlugin().f426564n;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0384 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C0(java.util.ArrayList r30, boolean r31, wq4.vt2 r32, java.lang.String r33, jr0.u r34, com.tencent.maas.model.time.MJTime r35, boolean r36, java.util.List r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.C0(java.util.ArrayList, boolean, wq4.vt2, java.lang.String, jr0.u, com.tencent.maas.model.time.MJTime, boolean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object D0(ArrayList arrayList, vt2 vt2Var, String str, u uVar, MJTime mJTime, boolean z16, List list, Continuation continuation) {
        gi3.e.f247261c.f247262a = this.f65471u1;
        if (vt2Var != null) {
            String str2 = vt2Var.f412819d;
            if (str2 == null || str2.length() == 0) {
                vt2Var.f412820e = 4;
            }
        }
        boolean zFa = ((m0) ((h0) n0.c(h0.class))).Fa();
        f0 f0Var = f0.f319900a;
        if (zFa) {
            Object objC0 = C0(arrayList, false, vt2Var, str, uVar, mJTime, z16, list, continuation);
            return objC0 == uh5.a.f373049d ? objC0 : f0Var;
        }
        b bVar = new b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        Object obj = arrayList.get(0);
        o.f(obj, "get(...)");
        bVar.f231923a = (String) obj;
        bVar.f231934l = arrayList;
        bVar.f231925c = true;
        RecordConfigProvider recordConfigProvider = this.f65455J;
        Bundle bundle = recordConfigProvider != null ? recordConfigProvider.M : null;
        if (bundle == null) {
            bundle = new Bundle();
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(GalleryItem$MediaItem.b(2, 0L, (String) it.next(), "", ""));
        }
        Object[] array = arrayList2.toArray(new GalleryItem$MediaItem[0]);
        o.g(array, "<this>");
        bundle.putParcelableArrayList("media_list", (ArrayList) ph5.z.x0(array));
        RecordConfigProvider recordConfigProvider2 = this.f65455J;
        if (recordConfigProvider2 != null) {
            recordConfigProvider2.M = bundle;
        }
        if (bVar.f231936n == null) {
            bVar.f231936n = new Bundle();
        }
        Bundle bundle2 = bVar.f231936n;
        if (bundle2 != null) {
            bundle2.putAll(bundle);
        }
        Bundle bundle3 = bVar.f231936n;
        if (bundle3 != null) {
            bundle3.remove("KEY_ORIGIN_MUSIC_PATH");
        }
        if (vt2Var != null) {
            Bundle bundle4 = bVar.f231936n;
            if (bundle4 != null) {
                bundle4.putByteArray("KEY_POST_VIDEO_TEMPLATE", vt2Var.toByteArray());
            }
            w0();
        }
        uh3.y yVar = this.I;
        if (yVar != null) {
            ((vh3.h) yVar).e(4, bVar);
        }
        return f0Var;
    }

    public void E0(boolean z16, boolean z17) {
        if (z16 == getMicMutePlugin().f426674g) {
            return;
        }
        if (z16 || getMicMutePlugin().f426675h) {
            l.d(getScope(), null, null, new w6(this, z16, null), 3, null);
        } else {
            if (!z17) {
                m2.j("MicroMsg.ShootComposingPluginLayout", "enable mic fail but no toast", null);
                return;
            }
            x0 scope = getScope();
            o0 o0Var = p1.f293214a;
            l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new v6(this, null), 2, null);
        }
    }

    public void F0(String templateId, boolean z16, boolean z17) {
        Object next;
        o.g(templateId, "templateId");
        if (!z17) {
            a1.f(new y6(this, z16));
            return;
        }
        vj2.u uVar = vj2.u.f383463a;
        synchronized (vj2.u.f383469g) {
            Iterator it = ((HashMap) vj2.u.f383470h).values().iterator();
            while (it.hasNext()) {
                Iterator it5 = ((Map) it.next()).values().iterator();
                while (it5.hasNext()) {
                    for (hi3.o oVar : ((vj2.a) it5.next()).f383383b.f383386c) {
                        if (o.b(oVar.f261957b, templateId)) {
                            oVar.f261964i = z16;
                        }
                    }
                }
            }
        }
        ir0.i iVar = this.f65472v.f283128z1;
        if (iVar != null) {
            synchronized (iVar.f272120f) {
                if (z16) {
                    hi3.o oVar2 = (hi3.o) ((LinkedHashMap) iVar.f272122h).get(templateId);
                    if (oVar2 != null) {
                        Iterator it6 = ((ArrayList) iVar.f272123i).iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next = it6.next();
                                if (o.b(((hi3.o) next).f261957b, oVar2.f261957b)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (((hi3.o) next) == null) {
                            ((ArrayList) iVar.f272123i).add(0, oVar2);
                        }
                    }
                } else {
                    ph5.h0.A(iVar.f272123i, new ir0.h(templateId));
                }
            }
        }
        x0 scope = getScope();
        o0 o0Var = p1.f293214a;
        l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new x6(this, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G0(ir0.i r6) {
        /*
            r5 = this;
            java.lang.String r0 = "templateDataProvider"
            kotlin.jvm.internal.o.g(r6, r0)
            java.util.List r0 = r6.f272118d
            jr0.z7 r1 = r5.f65472v
            wq4.vt2 r1 = r1.C1
            if (r1 == 0) goto L11
            java.lang.String r1 = r1.f412819d
            goto L12
        L11:
            r1 = 0
        L12:
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L17
            goto L43
        L17:
            boolean r4 = r0.isEmpty()
            r4 = r4 ^ r3
            if (r4 == 0) goto L43
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L25
            goto L3f
        L25:
            java.util.Iterator r0 = r0.iterator()
        L29:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L3f
            java.lang.Object r4 = r0.next()
            hi3.o r4 = (hi3.o) r4
            java.lang.String r4 = r4.f261957b
            boolean r4 = kotlin.jvm.internal.o.b(r1, r4)
            if (r4 == 0) goto L29
            r0 = r2
            goto L40
        L3f:
            r0 = r3
        L40:
            if (r0 == 0) goto L43
            r2 = r3
        L43:
            xq0.ma r0 = r5.getTemplateUIPlugin()
            r0.getClass()
            java.util.List r6 = r6.f272118d
            java.util.ArrayList r1 = r0.f426562i
            r1.clear()
            r1.addAll(r6)
            xq0.x9 r6 = r0.f426561h
            r6.getClass()
            java.util.ArrayList r4 = r6.f426836f
            r4.clear()
            r4.addAll(r1)
            r6.notifyDataSetChanged()
            boolean r6 = r0.f426565o
            if (r6 == 0) goto L69
            goto L7d
        L69:
            r0.f426565o = r3
            xq0.ea r6 = new xq0.ea
            r6.<init>()
            androidx.recyclerview.widget.RecyclerView r1 = r0.f426557d
            r6.b(r1)
            xq0.la r3 = new xq0.la
            r3.<init>(r0, r6)
            r1.f(r3)
        L7d:
            if (r2 == 0) goto L91
            android.content.Context r6 = r5.getContext()
            android.content.Context r0 = r5.getContext()
            r1 = 2131778021(0x7f1059e5, float:1.918756E38)
            java.lang.String r0 = is4.a.r(r0, r1)
            tw4.u7.n(r6, r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.G0(ir0.i):void");
    }

    public void H0() {
        if (this.f65472v.S()) {
            t0(true);
            return;
        }
        if (getRecordPlugin().f426373g.f65426q) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigShootComposingCancelRecordEnable()) == 1) {
                o0();
                return;
            }
        }
        u0();
    }

    public void I0() {
        l0 l0Var = (l0) n0.c(l0.class);
        MJCamMusicDesc mJCamMusicDesc = this.f65472v.Q;
        String musicID = mJCamMusicDesc != null ? mJCamMusicDesc.getMusicID() : null;
        if (musicID == null) {
            musicID = "";
        }
        boolean z16 = ((xq0.q2) getMusicTipsPlugin()).f426644i;
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        l.d(m7Var.ga(), null, null, new f2(m7Var, musicID, z16, null), 3, null);
        c1(true);
    }

    public void J0(boolean z16) {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        r0();
        d1(false);
        getRecordTimePlugin().b();
        l.d(getScope(), null, null, new s7(this, z16, c0Var, null), 3, null);
    }

    public void K0(Intent movieComposingIntent) throws JSONException {
        int i16;
        int i17;
        o.g(movieComposingIntent, "movieComposingIntent");
        getRootView().setEnabled(false);
        z7 z7Var = this.f65472v;
        ReentrantLock reentrantLock = z7.P1;
        z7Var.a0(false);
        ((js0.o0) ((zj0.k0) n0.c(zj0.k0.class))).sa(System.currentTimeMillis() - this.f65472v.f283114t1);
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        l.d(m7Var.ga(), null, null, new c6(m7Var, null), 3, null);
        m7Var.Ma("UserExit");
        if (((m0) ((h0) n0.c(h0.class))).Fa()) {
            m7Var.Pa();
        }
        m7Var.vb("");
        m7Var.Mb("");
        m7Var.Hb(0);
        m7Var.Jb(null);
        m7Var.Qb(0);
        m7Var.Rb(1);
        v vVar = (v) n0.c(v.class);
        Map mapDa = m7Var.da();
        mapDa.put("view_id", "sc_enter_album");
        kq1.a aVar = (kq1.a) vVar;
        aVar.Qb("sc_enter_album", null, mapDa, 6, false);
        mapDa.put("view_id", "photo_library_entry_button");
        aVar.Qb("view_clk", null, mapDa, 6, false);
        ((p) ((w00.e) n0.c(w00.e.class))).cb("SCMaasInit", "MJShootComposing", "", 3);
        ((p) ((w00.e) n0.c(w00.e.class))).cb("SCFirstImpression", "MJShootComposing", "", 3);
        ((p) ((w00.e) n0.c(w00.e.class))).cb("SCLoadFirstTemplate", "MJShootComposing", "", 3);
        ((p) ((w00.e) n0.c(w00.e.class))).cb("SCLoadTemplateList", "MJShootComposing", "", 3);
        m mVarC = n0.c(w00.e.class);
        o.f(mVarC, "getService(...)");
        w00.e.i4((w00.e) mVarC, "andr_Album_Expose", null, 2, null);
        this.f65472v.f283114t1 = 0L;
        if (((m0) ((h0) n0.c(h0.class))).Fa()) {
            this.f65467s1 = true;
        }
        movieComposingIntent.putExtra("KEY_FROM_SHOOT_COMPOSING", true);
        w00.e eVar = (w00.e) n0.c(w00.e.class);
        gb4.b.f237161a.e(null, el.FinderMusicReportInfoSceneShoot);
        if (!((m0) ((h0) n0.c(h0.class))).Fa()) {
            ((f60.v) n0.c(f60.v.class)).getClass();
        }
        int i18 = this.F1;
        if (60 == i18 || 61 == i18) {
            movieComposingIntent.putExtra("key_can_select_video_and_pic", true);
            i17 = 5;
            i16 = 40;
        } else {
            i16 = 25;
            i17 = 20;
        }
        eVar.getClass();
        t tVar = t.f346601a;
        Context context = getContext();
        o.f(context, "getContext(...)");
        tVar.b(context, movieComposingIntent, 3, i17, Boolean.TRUE, Integer.valueOf(i31.i.CTRL_INDEX), i16);
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        k2 k2Var = k2.f230402a;
        k2Var.A(1);
        k2.M(k2Var, context2, 64, null, 0L, 0, 28, null);
    }

    public void L0(int i16) {
        mr0.c cVar = mr0.c.f306290a;
        Context context = getContext();
        o.f(context, "getContext(...)");
        Activity activityA = cVar.a(context);
        if (activityA == null) {
            m2.e("MicroMsg.ShootComposingPluginLayout", "openImportAlbum: activity is null ", null);
            return;
        }
        this.f65469t1 = true;
        o1 materialImportUIPlugin = getMaterialImportUIPlugin();
        materialImportUIPlugin.getClass();
        Intent intent = new Intent();
        intent.setClassName(activityA, "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
        intent.putExtra("key_can_select_video_and_pic", false);
        intent.putExtra("show_header_view", false);
        intent.putExtra("query_source_type", 39);
        intent.putExtra("query_media_type", materialImportUIPlugin.f426597i);
        intent.putExtra("is_hide_album_footer", false);
        intent.putExtras(materialImportUIPlugin.f426595g);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.k(activityA, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "openImportAlbum", "(I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void M0() throws Resources.NotFoundException {
        ((js0.o0) ((zj0.k0) n0.c(zj0.k0.class))).getClass();
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        l.d(m7Var.ga(), null, null, new d6(m7Var, null), 3, null);
        v vVar = (v) n0.c(v.class);
        Map mapDa = m7Var.da();
        mapDa.put("view_id", "sc_open_more_template_panel");
        kq1.a aVar = (kq1.a) vVar;
        aVar.Qb("sc_open_more_template_panel", null, mapDa, 6, false);
        mapDa.put("view_id", "shoot_more_template_button");
        aVar.Qb("view_clk", null, mapDa, 6, false);
        ir0.i iVar = this.f65472v.f283128z1;
        if (iVar == null) {
            return;
        }
        n0();
        int height = (int) (getRootView().getHeight() * 0.4f);
        n nVar = this.D1;
        if (nVar == null) {
            nVar = new n(this, us4.m.a(this), iVar, height);
        }
        n nVar2 = nVar;
        nVar2.f272135i = new c8(this);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        Context context = getContext();
        o.f(context, "getContext(...)");
        MoreTemplateFakeView moreTemplateFakeView = new MoreTemplateFakeView(context, null, 0, 6, null);
        moreTemplateFakeView.setId(View.generateViewId());
        moreTemplateFakeView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        moreTemplateFakeView.setMarginBottom(((int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 30)) + height);
        moreTemplateFakeView.setOnClickListener(new g8(this));
        moreTemplateFakeView.setSwitchOnClickListener(new h8(this));
        moreTemplateFakeView.setShootOnClickListener(new i8(c0Var, moreTemplateFakeView, this));
        o1 materialImportUIPlugin = getMaterialImportUIPlugin();
        j8 j8Var = new j8(moreTemplateFakeView);
        materialImportUIPlugin.f426598m = j8Var;
        j8Var.invoke(Integer.valueOf(materialImportUIPlugin.f426592d.getVisibility()));
        k8 k8Var = new k8(moreTemplateFakeView);
        materialImportUIPlugin.f426599n = k8Var;
        k8Var.invoke(materialImportUIPlugin.f426600o);
        moreTemplateFakeView.setImportOnClickListener(new l8(c0Var2, moreTemplateFakeView, this));
        moreTemplateFakeView.setEnabled(false);
        moreTemplateFakeView.setAlpha(0.0f);
        getRootView().addView(moreTemplateFakeView);
        this.Q = moreTemplateFakeView;
        m8 m8Var = new m8(this, moreTemplateFakeView);
        getClosePlugin().setVisibility(8);
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(8);
        getSideToolbar().setVisibility(8);
        View view = getFavoritePlugin().f426200d;
        view.setElevation(1.0f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        getTemplateUIPlugin().f426568r = false;
        String strG = this.f65472v.G();
        nVar2.f272132f = new d8(moreTemplateFakeView, this);
        nVar2.f272133g = new e8(this, m8Var, strG, c0Var, c0Var2);
        getTemplateSurfaceParent().setPivotX(getTemplateSurfaceParent().getWidth() / 2.0f);
        getTemplateSurfaceParent().setPivotY(0.0f);
        float fN = height - (oj.n(1.0f) - getTemplateSurfaceParent().getHeight());
        getRootView().setEnabled(false);
        nVar2.f272134h = new f8(this, (oj.n(1.0f) - height) / getTemplateSurfaceParent().getHeight(), fN, moreTemplateFakeView);
        this.L1 = true;
        if (nVar2.f272131e == null) {
            ViewGroup viewGroup = nVar2.f272127a;
            Context context2 = viewGroup.getContext();
            o.f(context2, "getContext(...)");
            gj3.h hVar = new gj3.h(context2, 0, 0, 0, false, 30, null);
            fj3.f fVar = new fj3.f();
            fVar.f229798a = nVar2.f272130d;
            fVar.f229799b = hVar;
            Context context3 = viewGroup.getContext();
            o.f(context3, "getContext(...)");
            fVar.f229800c = new d(new ir0.c(context3, nVar2.f272128b, nVar2.f272129c, nVar2.f272135i));
            fVar.a(new k(nVar2));
            ((ArrayList) fVar.f229804g).add(new ir0.m(hVar));
            nVar2.f272131e = fVar.b(viewGroup);
        }
        fj3.u uVar = nVar2.f272131e;
        if (uVar != null) {
            uVar.l(-uVar.edgeAttached, false);
        }
        nVar2.f272136j = true;
        this.D1 = nVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final zn0.b N0(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r7, java.lang.String r8, jr0.u r9) {
        /*
            r6 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            jr0.z7 r1 = r6.f65472v
            r1.getClass()
            xq0.a4 r2 = r1.E1
            r3 = 1
            if (r2 == 0) goto L1c
            xq0.a4 r2 = r1.E1
            if (r2 == 0) goto L15
            java.lang.String r2 = r2.f426218i
            goto L16
        L15:
            r2 = r0
        L16:
            boolean r2 = kotlin.jvm.internal.o.b(r8, r2)
            if (r2 != 0) goto L28
        L1c:
            java.lang.String r2 = r1.D1
            if (r2 == 0) goto L2a
            java.lang.String r1 = r1.D1
            boolean r1 = kotlin.jvm.internal.o.b(r8, r1)
            if (r1 == 0) goto L2a
        L28:
            r1 = r3
            goto L2b
        L2a:
            r1 = 0
        L2b:
            java.lang.String r2 = "KEY_FINDER_POST_ORIGIN_MUSIC_INFO"
            java.lang.String r4 = "KEY_FINDER_POST_ORIGIN_MUSIC_ID"
            java.lang.String r5 = "MicroMsg.ShootComposingPluginLayout"
            if (r1 == 0) goto L4e
            java.lang.String r9 = "PassMusicInfo: using follow music, musicId:"
            java.lang.String r8 = r9.concat(r8)
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r0)
            android.os.Bundle r8 = r7.M
            java.lang.String r8 = r8.getString(r4)
            android.os.Bundle r7 = r7.M
            byte[] r7 = r7.getByteArray(r2)
            zn0.b r9 = new zn0.b
            r9.<init>(r8, r7, r0, r0)
            return r9
        L4e:
            boolean r1 = r9 instanceof jr0.s
            if (r1 == 0) goto Lae
            jr0.s r9 = (jr0.s) r9
            jr0.o r1 = r9.f282889b
            int r1 = r1.ordinal()
            if (r1 == 0) goto La9
            if (r1 == r3) goto L8e
            r7 = 2
            if (r1 != r7) goto L88
            java.lang.String r7 = "PassMusicInfo: using music from music panel, musicId:"
            java.lang.String r7 = r7.concat(r8)
            com.tencent.mm.sdk.platformtools.m2.j(r5, r7, r0)
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r7 = r9.f282890c
            if (r7 == 0) goto L82
            int r7 = r7.f146504p
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r8 = r9.f282890c
            wq4.v64 r8 = r8.f146495d
            byte[] r8 = r8.toByteArray()
            zn0.b r9 = new zn0.b
            r9.<init>(r0, r0, r7, r8)
            return r9
        L82:
            java.lang.String r7 = "PassMusicInfo: using music from music panel, but originMusic is null"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r0)
            return r0
        L88:
            oh5.j r7 = new oh5.j
            r7.<init>()
            throw r7
        L8e:
            java.lang.String r9 = "PassMusicInfo: using follow music. musicId:"
            java.lang.String r8 = r9.concat(r8)
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r0)
            android.os.Bundle r8 = r7.M
            java.lang.String r8 = r8.getString(r4)
            android.os.Bundle r7 = r7.M
            byte[] r7 = r7.getByteArray(r2)
            zn0.b r9 = new zn0.b
            r9.<init>(r8, r7, r0, r0)
            return r9
        La9:
            java.lang.String r7 = "PassMusicInfo: using template built-in music. pass nothing"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r7, r0)
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.N0(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, java.lang.String, jr0.u):zn0.b");
    }

    public final void O0() {
        s0();
        P0();
    }

    public final void P0() {
        if (this.B1) {
            return;
        }
        int i16 = this.f65472v.f283110r1;
        if (i16 == 1) {
            X0();
        } else {
            if (i16 != 2) {
                return;
            }
            MJCamTemplateInfo mJCamTemplateInfo = this.f65472v.M;
            Y0(mJCamTemplateInfo != null ? xq0.p1.a(mJCamTemplateInfo) : false);
        }
    }

    public void Q0(hi3.o templateItem, int i16, long j16, List needPreloadTemplateIDs) {
        o.g(templateItem, "templateItem");
        o.g(needPreloadTemplateIDs, "needPreloadTemplateIDs");
        n0();
        l.d(getScope(), null, null, new w8(this, templateItem, i16, j16, needPreloadTemplateIDs, null), 3, null);
    }

    public final void R0() {
        FragmentManager supportFragmentManager;
        i2 i2VarBeginTransaction;
        if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigAsyncAIGCGenerateEnable()) != 1) {
            return;
        }
        getClosePlugin().setVisibility(8);
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (i2VarBeginTransaction = supportFragmentManager.beginTransaction()) == null) {
            return;
        }
        i2VarBeginTransaction.k(R.id.sbs, new MaterialImportPreviewFragment(this), "MaterialImportPreviewFragment");
        i2VarBeginTransaction.d();
    }

    public void S0(String str) {
        if (getLoadingDialog().isShowing()) {
            return;
        }
        getLoadingDialog().show();
        getLoadingDialog().b(str);
    }

    public void T0(boolean z16) {
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        l.d(m7Var.ga(), null, null, new j6(m7Var, null), 3, null);
        a1.f(new e9(this, z16));
    }

    public void U0(xq0.y type) {
        o.g(type, "type");
        a1.f(new f9(this, type));
    }

    public final void V0() {
        if (this.f65472v.f283111s != jr0.v.f282944f) {
            getRecordPlugin().b(false);
            getRecordPlugin().reset();
            getRecordPlugin().b(true);
            return;
        }
        m2.j("MicroMsg.ShootComposingPluginLayout", "recordStart >> " + this.f65472v.f283110r1, null);
        A0(false);
        getRecordTimePlugin().c(0);
        String strG = this.f65472v.G();
        this.f65461p1 = l.d(getScope(), null, null, new k9(this, (strG == null || wk5.n0.K(strG)) ^ true ? 0 : ((-getOrientationPlugin().f290316f) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1, getMicMutePlugin().f426674g, null), 3, null);
    }

    public void W0(boolean z16) {
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        l.d(m7Var.ga(), null, null, new js0.c7(m7Var, null), 3, null);
        this.f65472v.F1 = z16 ? 2 : 1;
        getCameraSwitchPlugin().b(z16);
        l.d(getScope(), null, null, new m9(this, z16, null), 3, null);
    }

    public final void X0() {
        getClosePlugin().b(R.drawable.ckw);
        getClosePlugin().setVisibility(0);
        getRecordTimePlugin().setVisibility(8);
        getRecordPlugin().setVisibility(0);
        getFavoritePlugin().setVisibility(8);
        getSideToolbar().setVisibility(0);
        getCameraSwitchPlugin().setVisibility(0);
        getFlashControlPlugin().setVisibility(0);
        getGenderSwitchPlugin().setVisibility(8);
        getReplayPlugin().setVisibility(8);
        getBeautifyPlugin().setVisibility(0);
        getCountdownPlugin().setVisibility(0);
        getMaxRecordDurationPlugin().setVisibility(0);
        getBackgroundPlugin().setVisibility(0);
        getOpenAlbumPlugin().setVisibility(0);
        getMoreTemplatePlugin().setVisibility(0);
        View bottomMenuBar = getBottomMenuBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "switchToNormalShootingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "switchToNormalShootingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getTemplateUIPlugin().setVisibility(0);
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y0(boolean r11) {
        /*
            r10 = this;
            ir0.n r0 = r10.D1
            r1 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r0.f272136j
            r2 = 1
            if (r0 != r2) goto Lb
            goto Lc
        Lb:
            r2 = r1
        Lc:
            if (r2 == 0) goto Lf
            return
        Lf:
            xq0.c r0 = r10.getClosePlugin()
            r2 = 2131231564(0x7f08034c, float:1.8079213E38)
            r0.b(r2)
            xq0.c r0 = r10.getClosePlugin()
            r0.setVisibility(r1)
            xq0.j3 r0 = r10.getRecordTimePlugin()
            r2 = 8
            r0.setVisibility(r2)
            xq0.g3 r0 = r10.getRecordPlugin()
            r0.setVisibility(r1)
            android.view.ViewGroup r0 = r10.getSideToolbar()
            r0.setVisibility(r1)
            hr0.e0 r0 = r10.getCameraSwitchPlugin()
            r0.setVisibility(r1)
            hr0.s0 r0 = r10.getFlashControlPlugin()
            r0.setVisibility(r1)
            hr0.v0 r0 = r10.getGenderSwitchPlugin()
            r0.setVisibility(r1)
            hr0.b1 r0 = r10.getReplayPlugin()
            if (r11 == 0) goto L54
            r11 = r2
            goto L55
        L54:
            r11 = r1
        L55:
            r0.setVisibility(r11)
            hr0.c0 r11 = r10.getBeautifyPlugin()
            r11.setVisibility(r2)
            r10.T0(r1)
            hr0.k0 r11 = r10.getCountdownPlugin()
            r11.setVisibility(r1)
            hr0.z0 r11 = r10.getMaxRecordDurationPlugin()
            r11.setVisibility(r2)
            hr0.f r11 = r10.getBackgroundPlugin()
            r11.setVisibility(r2)
            xq0.v2 r11 = r10.getOpenAlbumPlugin()
            r11.setVisibility(r1)
            xq0.w1 r11 = r10.getMoreTemplatePlugin()
            r11.setVisibility(r1)
            android.view.View r11 = r10.getBottomMenuBar()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.add(r2)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r3 = r0.toArray()
            java.lang.String r4 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout"
            java.lang.String r5 = "switchToTemplateShootingUI"
            java.lang.String r6 = "(Z)V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r11
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r11.setVisibility(r0)
            java.lang.String r3 = "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout"
            java.lang.String r4 = "switchToTemplateShootingUI"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r2 = r11
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            xq0.ma r11 = r10.getTemplateUIPlugin()
            r11.setVisibility(r1)
            xq0.x r11 = r10.getMusicTipsPlugin()
            xq0.q2 r11 = (xq0.q2) r11
            r11.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.Y0(boolean):void");
    }

    public void Z0() {
        int i16 = this.f65472v.f283110r1;
        m2.j("MicroMsg.ShootComposingPluginLayout", "RECORD_PICTURE >> " + i16, null);
        if (i16 == 1) {
            A0(true);
            getRecordPlugin().b(false);
            l.d(getScope(), null, null, new p9(this, null), 3, null);
        } else {
            if (i16 != 2) {
                return;
            }
            m2.j("MicroMsg.ShootComposingPluginLayout", "effect no support picture", null);
            getRecordPlugin().b(true);
            getRecordPlugin().reset();
        }
    }

    public void a1(boolean z16) {
        if (z16) {
            X0();
            T0(((xq0.q2) getMusicTipsPlugin()).f426644i);
            getSideToolbar().setElevation(0.0f);
            return;
        }
        getClosePlugin().setVisibility(8);
        getRecordPlugin().setVisibility(8);
        View bottomMenuBar = getBottomMenuBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForBeautifyPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForBeautifyPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMaterialImportUIPlugin().setVisibility(8);
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(8);
        getSideToolbar().setVisibility(0);
        getCameraSwitchPlugin().setVisibility(0);
        getBeautifyPlugin().setVisibility(8);
        T0(false);
        getFlashControlPlugin().setVisibility(8);
        getCountdownPlugin().setVisibility(8);
        getMaxRecordDurationPlugin().setVisibility(8);
        getBackgroundPlugin().setVisibility(8);
        getSideToolbar().setElevation(1.0f);
    }

    public final void b1(boolean z16, boolean z17) {
        if (!z16) {
            getClosePlugin().setVisibility(0);
            getClosePlugin().b(R.drawable.ckw);
            g3 recordPlugin = getRecordPlugin();
            recordPlugin.f426370d.setEnabled(true);
            RecordButton recordButton = recordPlugin.f426373g;
            recordButton.setTouchEnable(true);
            recordButton.setAlpha(1.0f);
            getRecordPlugin().setVisibility(0);
            getSideToolbar().setVisibility(0);
            getFavoritePlugin().c();
            View bottomMenuBar = getBottomMenuBar();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForImportPreview", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForImportPreview", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getMaterialImportUIPlugin().setVisibility(0);
            ((xq0.q2) getMusicTipsPlugin()).setVisibility(0);
            getMaterialImportPreviewUIPlugin().f426507d.setVisibility(8);
            return;
        }
        getClosePlugin().setVisibility(0);
        getClosePlugin().b(R.drawable.cqr);
        getRecordPlugin().a();
        getRecordPlugin().setVisibility(8);
        getSideToolbar().setVisibility(8);
        getFavoritePlugin().b();
        View bottomMenuBar2 = getBottomMenuBar();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(bottomMenuBar2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForImportPreview", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(bottomMenuBar2, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForImportPreview", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMaterialImportUIPlugin().setVisibility(8);
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(8);
        getMaterialImportPreviewUIPlugin().f426507d.setVisibility(0);
        MJCamTemplateInfo mJCamTemplateInfo = this.f65472v.M;
        if (mJCamTemplateInfo != null && xq0.p1.a(mJCamTemplateInfo)) {
            l1 materialImportPreviewUIPlugin = getMaterialImportPreviewUIPlugin();
            View view = (View) materialImportPreviewUIPlugin.f426509f.getValue();
            if (view != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                a.d(view, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = (View) materialImportPreviewUIPlugin.f426510g.getValue();
            if (view2 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                a.d(view2, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = (View) materialImportPreviewUIPlugin.f426511h.getValue();
            if (view3 != null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                a.d(view3, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "hideButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SideBarItemView sideBarItemViewC = materialImportPreviewUIPlugin.c();
            if (sideBarItemViewC != null) {
                sideBarItemViewC.setVisibility(8);
            }
        } else {
            getMaterialImportPreviewUIPlugin().e();
        }
        if (z17) {
            R0();
        }
    }

    public final void c1(boolean z16) {
        int i16 = z16 ? 0 : 8;
        getClosePlugin().setVisibility(i16);
        getRecordPlugin().setVisibility(i16);
        getSideToolbar().setVisibility(i16);
        View bottomMenuBar = getBottomMenuBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForMusicPicker", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "toggleViewVisibilitiesForMusicPicker", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMaterialImportUIPlugin().setVisibility(i16);
        ((xq0.q2) getMusicTipsPlugin()).setVisibility(0);
        if (z16) {
            getFavoritePlugin().c();
        } else {
            getFavoritePlugin().b();
        }
    }

    public void d1(boolean z16) {
        a1.f(new t9(z16, this));
    }

    public void e1(MJCamTemplateInfo mJCamTemplateInfo) {
        o1 materialImportUIPlugin = getMaterialImportUIPlugin();
        Bundle bundle = materialImportUIPlugin.f426595g;
        if (mJCamTemplateInfo != null) {
            mJCamTemplateInfo.getSupportedImportedAssetCount();
            if (!(mJCamTemplateInfo.getSupportedImportedAssetCount() == 0)) {
                materialImportUIPlugin.f426597i = xq0.p1.a(mJCamTemplateInfo) ? 1 : 3;
                m2.j("MicroMsg.MaterialImportPlugin", "updateMaterialImportInfo: templateSupport true", null);
                boolean zA = xq0.p1.a(mJCamTemplateInfo);
                bundle.clear();
                bundle.putInt("max_select_count", 1);
                ((a7) ((m00.k0) n0.c(m00.k0.class))).getClass();
                int iE1 = a20.f118939a.e1();
                bundle.putInt("album_video_max_duration", iE1);
                bundle.putInt("album_video_min_duration", 0);
                bundle.putInt("key_max_video_duration", iE1);
                bundle.putInt("key_min_video_duration", 0);
                if (zA) {
                    bundle.putString("KEY_FINDER_AIGC_UPLOAD_HINT", js4.m.a(materialImportUIPlugin.f426592d.getContext()).getString(R.string.o8e));
                }
                materialImportUIPlugin.setVisibility(0);
                return;
            }
        }
        bundle.clear();
        materialImportUIPlugin.setVisibility(8);
        m2.j("MicroMsg.MaterialImportPlugin", "updateMaterialImportInfo: templateSupport false", null);
    }

    public final void f1(boolean z16) {
        Activity activity;
        Context context = getContext();
        o.f(context, "getContext(...)");
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
                o.f(context, "getBaseContext(...)");
            }
        }
        Window window = activity != null ? activity.getWindow() : null;
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (z16) {
            attributes.screenBrightness = 1.0f;
            window.setAttributes(attributes);
            return;
        }
        Float screenBrightness = getScreenBrightness();
        if (screenBrightness != null) {
            attributes.screenBrightness = screenBrightness.floatValue();
            window.setAttributes(attributes);
        }
    }

    /* renamed from: getCorePlugin, reason: from getter */
    public final z7 getF65472v() {
        return this.f65472v;
    }

    @Override // xq0.z
    public boolean getCurrentCameraIsFront() {
        return getCameraSwitchPlugin().f264431g;
    }

    @Override // xq0.z
    public boolean getCurrentMicIsMute() {
        return getMicMutePlugin().f426674g;
    }

    @Override // xq0.z
    public MJCamTemplateInfo getCurrentTemplateInfo() {
        return this.f65472v.M;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f65457n;
    }

    @Override // xq0.z
    public MJTime getNormalMaxRecordingDuration() {
        int i16;
        int iOrdinal = getMaxRecordDurationPlugin().f264531g.ordinal();
        if (iOrdinal == 0) {
            i16 = 15;
        } else if (iOrdinal == 1) {
            i16 = 60;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i16 = 180;
        }
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(i16);
        o.f(mJTimeFromSeconds, "fromSeconds(...)");
        return mJTimeFromSeconds;
    }

    @Override // xq0.z
    public String getSelfFinderUsername() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        return np2.c.e(context);
    }

    @Override // ui3.z
    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
    }

    public void l0() {
        n0();
        if (this.f65483z1 < getMaxShowShootGuideCount()) {
            o0 o0Var = p1.f293214a;
            this.f65473v1 = BaseScopePluginLayout.y(this, kotlinx.coroutines.internal.b0.f293133a, null, new k4(this, null), 2, null);
        }
    }

    public boolean m0() {
        return getCountdownPlugin().b();
    }

    /* JADX WARN: Removed duplicated region for block: B:306:0x0175  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(uh3.y r38, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r39, android.os.Bundle r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.n(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, android.os.Bundle):void");
    }

    public final void n0() {
        try {
            Result.Companion companion = Result.INSTANCE;
            q2 q2Var = this.f65473v1;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f65473v1 = null;
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }

    public final void o0() {
        r0();
        d1(getFlashControlPlugin().f264497m == hr0.m0.f264470e);
        getRecordTimePlugin().b();
        l.d(getScope(), null, null, new s4(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00ba  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r33, int r34, android.content.Intent r35) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "onAttach: ", null);
        getRecordPlugin().b(true);
        super.onAttach();
        O0();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        FragmentManager supportFragmentManager;
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            List<Fragment> fragments = supportFragmentManager.getFragments();
            o.f(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if ((fragment instanceof BaseRecordFragment) && ((BaseRecordFragment) fragment).onBackPressed()) {
                    return true;
                }
            }
        }
        if (super.onBackPress()) {
            return true;
        }
        CropView cropView = this.E1;
        boolean z16 = false;
        if ((cropView != null && cropView.e()) || this.L1) {
            return true;
        }
        n nVar = this.D1;
        if (nVar != null && nVar.f272136j) {
            z16 = true;
        }
        if (z16) {
            n nVar2 = this.D1;
            if (nVar2 != null) {
                nVar2.b();
            }
            return true;
        }
        this.D1 = null;
        if (getRecordPlugin().f426373g.f65426q) {
            if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigShootComposingCancelRecordEnable()) == 1) {
                o0();
                return true;
            }
        }
        H0();
        return true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged orientation:");
        sb6.append(configuration != null ? Integer.valueOf(configuration.orientation) : null);
        m2.j("MicroMsg.ShootComposingPluginLayout", sb6.toString(), null);
        super.onConfigurationChanged(configuration);
        boolean z16 = false;
        if (configuration != null && configuration.orientation == 2) {
            z16 = true;
        }
        if (z16) {
            this.K = true;
        }
        RecordConfigProvider recordConfigProvider = this.f65455J;
        if (recordConfigProvider == null) {
            return;
        }
        recordConfigProvider.f146462n = this.L;
        sh3.b.f356476a.a(recordConfigProvider);
        post(new g7(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "onDetach: ", null);
        super.onDetach();
        getClosePlugin().setVisibility(8);
        getRecordPlugin().setVisibility(8);
        getRecordTimePlugin().setVisibility(8);
        getSideToolbar().setVisibility(8);
        getFavoritePlugin().setVisibility(8);
        View bottomMenuBar = getBottomMenuBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(bottomMenuBar, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "hideViewsForDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMenuBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(bottomMenuBar, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "hideViewsForDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMaterialImportUIPlugin().setVisibility(8);
        n0();
        this.G1.clear();
        f1(false);
        em0.j jVar = this.f65462q;
        if (jVar != null) {
            jVar.setLightTorch(false);
        }
        this.f65471u1 = null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        if (z16) {
            n0();
        }
        if (this.L1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        l.d(getScope(), null, null, new xq0.m7(this, i16, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "onPause", null);
        super.onPause();
        getCountdownPlugin().b();
        if (this.C1 != 0) {
            l0 l0Var = (l0) n0.c(l0.class);
            v vVar = (v) n0.c(v.class);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.C1;
            Map mapDa = ((m7) l0Var).da();
            mapDa.put("out_time", Long.valueOf(jCurrentTimeMillis));
            mapDa.put("stay_time", Long.valueOf(jCurrentTimeMillis2));
            mapDa.put("page_name", "MJPublisherShootComposingUI");
            mapDa.put("page_id", "30097");
            mapDa.put("view_id", "30097");
            ((kq1.a) vVar).Qb("page_out", null, mapDa, 6, false);
            this.C1 = 0L;
        }
        try {
            m2.j("MicroMsg.ShootComposingPluginLayout", "lifecycleRegistry.currentState = " + this.f65457n.f7280c, null);
            androidx.lifecycle.b0 b0Var = this.f65457n;
            if (b0Var.f7280c != androidx.lifecycle.n.RESUMED) {
                return;
            }
            b0Var.f(androidx.lifecycle.m.ON_PAUSE);
            lp1.g.f299044a.j("SnsPublishProcess", "cameraPageStaytime_", Long.valueOf(SystemClock.elapsedRealtime() - this.M), jp1.u.f281697e);
        } catch (Exception e16) {
            m2.n("MicroMsg.ShootComposingPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "onResume", null);
        super.onResume();
        l0 l0Var = (l0) n0.c(l0.class);
        v vVar = (v) n0.c(v.class);
        this.C1 = System.currentTimeMillis();
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("in_time", Long.valueOf(this.C1));
        mapDa.put("page_name", "MJPublisherShootComposingUI");
        mapDa.put("page_id", "30097");
        mapDa.put("view_id", "30097");
        ((kq1.a) vVar).Qb("page_in", null, mapDa, 6, false);
        yt4.n0 n0Var = (yt4.n0) n0.c(yt4.n0.class);
        yt4.h0 h0Var = yt4.h0.CAMERA;
        boolean zNa = ((e1) n0Var).Na(h0Var);
        if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).ma(h0Var, new o7(zNa, this))) {
            m2.j("MicroMsg.ShootComposingPluginLayout", "camera business permission denied", null);
        } else {
            try {
                this.f65457n.f(androidx.lifecycle.m.ON_RESUME);
                this.M = SystemClock.elapsedRealtime();
            } catch (Exception e16) {
                m2.n("MicroMsg.ShootComposingPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
            }
        }
        if (this.f65463q1) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((g70.f) jVar).getClass();
            A(pp4.u.h((Activity) context, "android.permission.RECORD_AUDIO"));
            this.f65463q1 = false;
        }
    }

    public final boolean p0(MJCamTemplateInfo mJCamTemplateInfo) {
        if (mJCamTemplateInfo != null && xq0.p1.a(mJCamTemplateInfo)) {
            if (!(r4.G().i("kv_shoot_ai_permission", false) && i0.n("CN", j1.u().d().u(274436, "CN"), true))) {
                a1.f(new z8(this));
                return false;
            }
        }
        return true;
    }

    public void q0() {
        int i16;
        int iOrdinal = getCountdownPlugin().f264459g.ordinal();
        if (iOrdinal == 0) {
            i16 = 0;
        } else if (iOrdinal == 1) {
            i16 = 3;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i16 = 10;
        }
        int i17 = i16 * 1000;
        s0 flashControlPlugin = getFlashControlPlugin();
        if (flashControlPlugin.f264497m == hr0.m0.f264469d) {
            hr0.p0 p0Var = new hr0.p0(flashControlPlugin, flashControlPlugin.f264495h);
            z7 templateCorePlugin = flashControlPlugin.f264496i;
            o.g(templateCorePlugin, "templateCorePlugin");
            float f16 = p0Var.f264485c;
            if (f16 >= 0.0f && f16 <= 1.0f) {
                l.d(templateCorePlugin.f283093J, null, null, new g5(templateCorePlugin, new MJExposureCheckParams(true, 3, 3, 16.0f), new hr0.o0(p0Var), null), 3, null);
            }
        }
        getFavoritePlugin().b();
        if (i17 == 0) {
            V0();
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setId(View.generateViewId());
        textView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        textView.setTextSize(200.0f);
        textView.setTextColor(-1);
        A0(true);
        getRecordPlugin().setVisibility(8);
        getRecordTimePlugin().setVisibility(8);
        getRootView().addView(textView);
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(getRootView());
        cVar.e(textView.getId(), 6, getTemplateSurfaceParent().getId(), 6, 0);
        cVar.e(textView.getId(), 7, getTemplateSurfaceParent().getId(), 7, 0);
        cVar.e(textView.getId(), 3, getTemplateSurfaceParent().getId(), 3, 0);
        cVar.e(textView.getId(), 4, getTemplateSurfaceParent().getId(), 4, 0);
        ConstraintLayout rootView = getRootView();
        cVar.a(rootView);
        rootView.setConstraintSet(null);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f, 1.0f, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "scaleX", 0.5f, 1.0f, 0.9f, 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "scaleY", 0.5f, 1.0f, 0.9f, 1.0f, 0.5f);
        animatorSet.setDuration(1000L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        k0 countdownPlugin = getCountdownPlugin();
        long j16 = i17;
        x4 x4Var = new x4(animatorSet, textView, this);
        countdownPlugin.getClass();
        countdownPlugin.f264462m = false;
        countdownPlugin.f264463n = x4Var;
        countdownPlugin.f264461i = new j0(j16, 1000L, countdownPlugin).start();
        l.d(getScope(), null, null, new y4(this, null), 3, null);
    }

    public void r0() {
        getRootView().setEnabled(false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "release: ", null);
        super.release();
        this.f65472v.a0(!this.f65467s1);
        try {
            this.f65457n.f(androidx.lifecycle.m.ON_DESTROY);
        } catch (Exception e16) {
            m2.n("MicroMsg.ShootComposingPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
        y0.d(getScope(), this + " release.", null, 2, null);
        tl0.a aVar = tl0.a.f365394a;
        m2.j("MicroMsg.Camera.CameraKitConfig", "setCameraInstance >> -1", null);
        ql0.a.f337915a.a();
        vj2.u uVar = vj2.u.f383463a;
        synchronized (uVar) {
            m2.j("ShootComposingTemplateManager", "release", null);
            synchronized (vj2.u.f383468f) {
                try {
                    uVar.b(vj2.u.f383472j);
                    if (vj2.u.f383467e != null) {
                        m2.j("ShootComposingTemplateManager", "release scope >> " + vj2.u.f383467e, null);
                        x0 x0Var = vj2.u.f383467e;
                        if (x0Var != null) {
                            y0.c(x0Var, null);
                        }
                        vj2.u.f383467e = null;
                    }
                } catch (Throwable th6) {
                    vi.j.d("Matrix.Safe", th6, "", new Object[0]);
                }
            }
            uVar.c("");
        }
        if (this.f65469t1) {
            ((js0.o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_publisher_sc_detach_on_enter_album", ph5.b1.d(new oh5.l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa())));
            m2.e("MicroMsg.ShootComposingPluginLayout", "detach on enterAlbum", null);
        }
        w2 w2Var = w2.f300102d;
        MJCaptureSession mJCaptureSession = w2.f300104f;
        if (mJCaptureSession != null) {
            mJCaptureSession.a();
        }
        w2.f300104f = null;
        Handler handler = w2.f300111p;
        if (handler != null) {
            handler.post(ls0.v2.f300073d);
        }
        HandlerThread handlerThread = w2.f300110o;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        w2.f300111p = null;
        w2.f300110o = null;
        w2.E = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        m2.j("MicroMsg.ShootComposingPluginLayout", "reset: ", null);
        super.reset();
        getRecordPlugin().reset();
    }

    public void s0() {
        getRootView().setEnabled(true);
    }

    @Override // xq0.z
    public void setCameraUsage(em0.j jVar) {
        if (jVar != null) {
            this.f65462q = jVar;
            l.d(getScope(), null, null, new c7(this, null), 3, null);
        }
    }

    @Override // xq0.z
    public void setShouldDisableBeautyAndMakeup(boolean z16) {
        z7 z7Var = this.f65472v;
        y8 y8Var = new y8(this, z16);
        z7Var.getClass();
        xq0.e1 e1Var = z7Var.M1;
        if (e1Var != null) {
            if (e1Var.d()) {
                m2.j("MicroMsg.MaterialImportHelper", "setShouldDisableBeautyAndMakeup: importPreviewState " + e1Var.f426317b, null);
                l.d(e1Var.f426320e, null, null, new xq0.a1(e1Var, z16, y8Var, null), 3, null);
                return;
            }
            m2.e("MicroMsg.MaterialImportHelper", "setShouldDisableBeautyAndMakeup: importPreviewState " + e1Var.f426317b, null);
            y8Var.invoke(Boolean.FALSE);
        }
    }

    public void t0(boolean z16) {
        z7 z7Var = this.f65472v;
        if (z7Var.S()) {
            z.i(this, null, 1, null);
            z7Var.D(new f5(this));
        }
    }

    public final void u0() {
        ((js0.o7) ((zj0.m0) n0.c(zj0.m0.class))).ga("mjtc_publisher", null, "UserExit", ph5.b1.d(new oh5.l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa())));
        z.i(this, null, 1, null);
        l.d(getScope(), null, null, new h5(this, null), 3, null);
    }

    public final void v0(boolean z16, q qVar) {
        Context context = getContext();
        o.f(context, "getContext(...)");
        as0.f0 f0Var = new as0.f0(context);
        String strB = js4.m.b(getContext(), R.string.m6i);
        o.f(strB, "safeGetString(...)");
        f0Var.d(strB);
        f0Var.e(false);
        m7 m7Var = (m7) ((l0) n0.c(l0.class));
        l.d(m7Var.ga(), null, null, new js0.k2(m7Var, null), 3, null);
        z7 z7Var = this.f65472v;
        j5 j5Var = new j5(this, f0Var);
        l5 l5Var = new l5(this, f0Var, qVar);
        z7Var.getClass();
        z7Var.I1 = j5Var;
        xq0.e1 e1Var = z7Var.M1;
        if (e1Var != null) {
            u5 u5Var = new u5(l5Var, z7Var);
            m2.j("MicroMsg.MaterialImportHelper", "startExportingVideoForMaterialImport: importPreviewState " + e1Var.f426317b, null);
            if (e1Var.f426317b != xq0.d0.f426280f && e1Var.f426317b != xq0.d0.f426288q) {
                l5Var.invoke(null, Boolean.FALSE);
                return;
            }
            e1Var.f426321f = u5Var;
            e1Var.f(xq0.d0.f426282h);
            l.d(e1Var.f426320e, null, null, new d1(e1Var, z16, null), 3, null);
        }
    }

    public final void w0() {
        f0 f0Var;
        if (this.f65472v.B1 == null) {
            x9 x9Var = getTemplateUIPlugin().f426561h;
            hi3.o oVar = (hi3.o) ph5.n0.Y(x9Var.f426836f, x9Var.w(x9Var.f426834d));
            oh0 oh0Var = oVar != null ? oVar.f261962g : null;
            if (oh0Var != null) {
                q2 q2Var = this.f65465r1;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                o0 o0Var = p1.f293214a;
                this.f65465r1 = BaseScopePluginLayout.y(this, kotlinx.coroutines.internal.b0.f293133a, null, new n5(oh0Var, null), 2, null);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                q2 q2Var2 = this.f65465r1;
                if (q2Var2 != null) {
                    o2.a(q2Var2, null, 1, null);
                }
                gi3.e.f247261c.f247263b.clear();
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void x(Bundle outState) {
        o.g(outState, "outState");
        outState.putBoolean("ShootComposingPluginLayout.isFirstTimeSwitchToTemplate", this.J1);
    }

    public void y0(Vec2 position) {
        o.g(position, "position");
        ShootComposingCameraViewContainer templateSurfaceParent = getTemplateSurfaceParent();
        o.f(templateSurfaceParent, "<get-templateSurfaceParent>(...)");
        View templateSurfaceParent2 = (View) vk5.d0.k(new u1(templateSurfaceParent));
        if (templateSurfaceParent2 == null) {
            templateSurfaceParent2 = getTemplateSurfaceParent();
        }
        oh5.l lVar = o.b(templateSurfaceParent2.getParent(), getTemplateSurfaceParent()) ? new oh5.l(Float.valueOf(templateSurfaceParent2.getX()), Float.valueOf(templateSurfaceParent2.getY())) : new oh5.l(Float.valueOf(0.0f), Float.valueOf(0.0f));
        float fFloatValue = ((Number) lVar.f319907d).floatValue();
        float fFloatValue2 = ((Number) lVar.f319908e).floatValue();
        float width = (position.f29312x * templateSurfaceParent2.getWidth()) + fFloatValue;
        float height = ((1 - position.f29313y) * templateSurfaceParent2.getHeight()) + fFloatValue2;
        em0.j jVar = this.f65462q;
        if (jVar != null) {
            jVar.h(width, height);
        }
        getCameraFocusView().getClass();
        getCameraFocusView().b(width, height, false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public boolean z() {
        boolean z16 = super.z();
        r1 micMutePlugin = getMicMutePlugin();
        boolean z17 = micMutePlugin.f426675h;
        micMutePlugin.f426675h = z16;
        if (z16 != z17) {
            if (z16) {
                micMutePlugin.a(micMutePlugin.f426674g);
            } else {
                micMutePlugin.a(true);
            }
        }
        return z16;
    }

    public void z0() {
        if (getLoadingDialog().isShowing()) {
            getLoadingDialog().dismiss();
        }
    }
}
