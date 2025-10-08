package com.tencent.mm.ui.vas;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.v0;
import androidx.lifecycle.l1;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.repairer.config.global.RepairerConfigGlobalToastActivityName;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.MMPreferenceFragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.ui.vas.launcher.FragmentContainerView;
import com.tencent.mm.ui.vas.launcher.VASLauncher;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.y9;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.a;
import gl.d4;
import j45.d;
import j45.e;
import j45.f;
import j45.i;
import j45.k;
import j45.l;
import j45.l0;
import j45.m;
import j45.n;
import j45.n0;
import j45.p;
import j45.r;
import j45.s;
import j45.t;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l45.c;
import oa.b;
import oh5.f0;
import oh5.g;
import oh5.h;
import tw4.u7;
import v55.c1;
import y45.p2;

@Metadata(d1 = {"\u0000\u00ea\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u00a5\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u00a6\u0002\u0089\u0002B\t\u00a2\u0006\u0006\b\u00a3\u0002\u0010\u00a4\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\nH\u0014J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0017J\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0004J\b\u0010\u0014\u001a\u00020\nH\u0015J\b\u0010\u0015\u001a\u00020\nH\u0015J\b\u0010\u0016\u001a\u00020\nH\u0015J\u0006\u0010\u0017\u001a\u00020\nJ\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\b\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\nH\u0015J\b\u0010\u001c\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\nH\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020&H\u0016J\f\u0010)\u001a\u00060(R\u00020$H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\u0006\u0010+\u001a\u00020\nJ\u0006\u0010,\u001a\u00020\nJ\b\u0010-\u001a\u00020\u0004H\u0014J#\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010/*\u0004\u0018\u00010.2\u0006\u00101\u001a\u000200H\u0004\u00a2\u0006\u0004\b2\u00103J#\u00104\u001a\u00028\u0000\"\n\b\u0000\u0010/*\u0004\u0018\u00010.2\u0006\u00101\u001a\u000200H\u0004\u00a2\u0006\u0004\b4\u00103J\u0010\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000200H\u0016J\u0012\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u000107H\u0016J\b\u0010:\u001a\u000200H\u0016J\u0010\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u000200H\u0016J\u0010\u0010=\u001a\u00020\n2\u0006\u0010;\u001a\u000200H\u0016J\b\u0010>\u001a\u00020\nH\u0016J\u0010\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u000200H\u0016J\u0012\u0010@\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016J\u0012\u0010@\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\b\u0010D\u001a\u00020\nH\u0016J\u0012\u0010D\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010.H\u0016J\b\u0010F\u001a\u00020\nH\u0016J\b\u0010H\u001a\u00020GH\u0016J\b\u0010I\u001a\u00020\u0004H\u0016J\b\u0010J\u001a\u00020\nH\u0016J\u0018\u0010M\u001a\u00020\u00042\u0006\u0010K\u001a\u0002002\u0006\u0010\t\u001a\u00020LH\u0016J\b\u0010N\u001a\u00020\u0004H\u0016J\b\u0010P\u001a\u00020OH\u0016J\b\u0010Q\u001a\u00020\nH\u0016J\u0010\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0004H\u0016J\b\u0010T\u001a\u000200H\u0014J\u0006\u0010U\u001a\u000200J\b\u0010V\u001a\u000200H\u0016J\u0010\u0010X\u001a\u00020\n2\u0006\u0010W\u001a\u000200H\u0016J$\u0010\\\u001a\u00020\n2\b\u0010Y\u001a\u0004\u0018\u00010\"2\u0006\u0010Z\u001a\u0002002\b\u0010[\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010^\u001a\u00020\u00042\u0006\u0010]\u001a\u000200H\u0016J\n\u0010`\u001a\u0004\u0018\u00010_H\u0016J\b\u0010b\u001a\u00020aH\u0016J\u0012\u0010e\u001a\u0004\u0018\u00010d2\u0006\u0010c\u001a\u00020CH\u0016J\u0012\u0010f\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010.H\u0016J\u001c\u0010f\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010.2\b\u0010h\u001a\u0004\u0018\u00010gH\u0016J\b\u0010i\u001a\u00020\nH\u0016J\u0018\u0010l\u001a\u00020\n2\u0006\u0010j\u001a\u0002002\u0006\u0010k\u001a\u000200H\u0016J%\u0010o\u001a\u00020\u00042\u000e\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0m2\u0006\u0010Z\u001a\u000200\u00a2\u0006\u0004\bo\u0010pJ\b\u0010r\u001a\u00020qH\u0016J\u0010\u0010u\u001a\u00020\u00042\u0006\u0010t\u001a\u00020sH\u0016J\u0010\u0010v\u001a\u00020\u00042\u0006\u0010t\u001a\u00020sH\u0016J\n\u0010x\u001a\u0004\u0018\u00010wH\u0016J\b\u0010z\u001a\u00020yH\u0016J\b\u0010{\u001a\u00020\u0004H\u0016J\b\u0010|\u001a\u00020\u0004H\u0016J\b\u0010}\u001a\u00020\nH\u0016J\b\u0010~\u001a\u00020\nH\u0016J\b\u0010\u007f\u001a\u00020\nH\u0016J\t\u0010\u0080\u0001\u001a\u00020\nH\u0016J\t\u0010\u0081\u0001\u001a\u00020\nH\u0016J\t\u0010\u0082\u0001\u001a\u00020\nH\u0016J\t\u0010\u0083\u0001\u001a\u00020\nH\u0016J\t\u0010\u0084\u0001\u001a\u00020\nH\u0016J\u0007\u0010\u0085\u0001\u001a\u000200J\u0007\u0010\u0086\u0001\u001a\u000200J\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\"J\u0007\u0010\u0088\u0001\u001a\u00020\nJ\u0007\u0010\u0089\u0001\u001a\u00020\nJ\u0007\u0010\u008a\u0001\u001a\u00020\nJ\u0007\u0010\u008b\u0001\u001a\u000200J\u0007\u0010\u008c\u0001\u001a\u00020\nJ\u0012\u0010\u008e\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\rH\u0016J%\u0010\u0091\u0001\u001a\u00020\n2\u0006\u0010Z\u001a\u0002002\u0007\u0010\u008f\u0001\u001a\u0002002\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\"H\u0016J\u0007\u0010\u0092\u0001\u001a\u00020\nJ\u0007\u0010\u0093\u0001\u001a\u00020\nJ\u0007\u0010\u0094\u0001\u001a\u00020\nJ\u0007\u0010\u0095\u0001\u001a\u00020\u0004J-\u0010\u0099\u0001\u001a\u00020\n2\u0007\u0010j\u001a\u00030\u0096\u00012\u0007\u0010k\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u00012\b\u0010\u0098\u0001\u001a\u00030\u0096\u0001J\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001J\u0007\u0010\u009c\u0001\u001a\u00020\u0018J\u0013\u0010\u009f\u0001\u001a\u00020\n2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0016J\n\u0010\u00a1\u0001\u001a\u0005\u0018\u00010\u00a0\u0001J\n\u0010\u00a3\u0001\u001a\u00030\u00a2\u0001H\u0016R)\u0010\u00a4\u0001\u001a\u00020C8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a4\u0001\u0010\u00a5\u0001\u001a\u0006\b\u00a6\u0001\u0010\u00a7\u0001\"\u0006\b\u00a8\u0001\u0010\u00a9\u0001R)\u0010\u00aa\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\b\u00aa\u0001\u0010\u00ab\u0001\u001a\u0006\b\u00ac\u0001\u0010\u00ad\u0001\"\u0006\b\u00ae\u0001\u0010\u00af\u0001R*\u0010\u00b1\u0001\u001a\u00030\u00b0\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\b\u00b1\u0001\u0010\u00b2\u0001\u001a\u0006\b\u00b3\u0001\u0010\u00b4\u0001\"\u0006\b\u00b5\u0001\u0010\u00b6\u0001R+\u0010\u00b7\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b7\u0001\u0010\u00b8\u0001\u001a\u0006\b\u00b9\u0001\u0010\u00ba\u0001\"\u0006\b\u00bb\u0001\u0010\u00bc\u0001R+\u0010\u00bd\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00bd\u0001\u0010\u00b8\u0001\u001a\u0006\b\u00be\u0001\u0010\u00ba\u0001\"\u0006\b\u00bf\u0001\u0010\u00bc\u0001R*\u0010\u00c1\u0001\u001a\u00030\u00c0\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\b\u00c1\u0001\u0010\u00c2\u0001\u001a\u0006\b\u00c3\u0001\u0010\u00c4\u0001\"\u0006\b\u00c5\u0001\u0010\u00c6\u0001R)\u0010\u00c7\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00c7\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00c7\u0001\u0010\u00c9\u0001\"\u0006\b\u00ca\u0001\u0010\u00cb\u0001R \u0010\u00ce\u0001\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00cc\u0001\u0010\u00cd\u0001\u001a\u0006\b\u00ce\u0001\u0010\u00c9\u0001R2\u0010\u00d0\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00cf\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00d0\u0001\u0010\u00d1\u0001\u001a\u0006\b\u00d2\u0001\u0010\u00d3\u0001\"\u0006\b\u00d4\u0001\u0010\u00d5\u0001R\u001d\u0010\u00d7\u0001\u001a\u00030\u00d6\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u00d7\u0001\u0010\u00d8\u0001\u001a\u0006\b\u00d9\u0001\u0010\u00da\u0001R)\u0010\u00db\u0001\u001a\u0002008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00db\u0001\u0010\u00dc\u0001\u001a\u0006\b\u00dd\u0001\u0010\u00de\u0001\"\u0006\b\u00df\u0001\u0010\u00e0\u0001R)\u0010\u00e1\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e1\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00e2\u0001\u0010\u00c9\u0001\"\u0006\b\u00e3\u0001\u0010\u00cb\u0001R)\u0010\u00e4\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e4\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00e4\u0001\u0010\u00c9\u0001\"\u0006\b\u00e5\u0001\u0010\u00cb\u0001R(\u0010\u00eb\u0001\u001a\n\u0012\u0005\u0012\u00030\u00e7\u00010\u00e6\u00018FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00e8\u0001\u0010\u00cd\u0001\u001a\u0006\b\u00e9\u0001\u0010\u00ea\u0001R!\u0010\u00f0\u0001\u001a\u00030\u00ec\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00ed\u0001\u0010\u00cd\u0001\u001a\u0006\b\u00ee\u0001\u0010\u00ef\u0001R)\u0010\u00f1\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f1\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00f2\u0001\u0010\u00c9\u0001\"\u0006\b\u00f3\u0001\u0010\u00cb\u0001R)\u0010\u00f4\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f4\u0001\u0010\u00c8\u0001\u001a\u0006\b\u00f5\u0001\u0010\u00c9\u0001\"\u0006\b\u00f6\u0001\u0010\u00cb\u0001R \u0010\u00fa\u0001\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00f7\u0001\u0010\u00cd\u0001\u001a\u0006\b\u00f8\u0001\u0010\u00f9\u0001R\u0019\u0010\u00fb\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\b\n\u0006\b\u00fb\u0001\u0010\u00c8\u0001R\u0019\u0010\u00fc\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\b\n\u0006\b\u00fc\u0001\u0010\u00c8\u0001R\u0018\u0010\u00fe\u0001\u001a\u00030\u00fd\u00018\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u00fe\u0001\u0010\u00ff\u0001R!\u0010\u0084\u0002\u001a\u00030\u0080\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0081\u0002\u0010\u00cd\u0001\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R \u0010\u0088\u0002\u001a\u00020_8FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0085\u0002\u0010\u00cd\u0001\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R*\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R!\u0010\u0093\u0002\u001a\u00030\u00a2\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u00cd\u0001\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0017\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0094\u00028F\u00a2\u0006\b\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0014\u0010\u0098\u0002\u001a\u00020\u00048F\u00a2\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u00c9\u0001R\u0014\u0010\u009a\u0002\u001a\u00020\u00048F\u00a2\u0006\b\u001a\u0006\b\u0099\u0002\u0010\u00c9\u0001R\u0014\u0010\u009b\u0002\u001a\u00020\u00048F\u00a2\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u00c9\u0001R\u0014\u0010\u009c\u0002\u001a\u00020\u00048F\u00a2\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u00c9\u0001R+\u0010\u00a2\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u009e\u00020\u009d\u0002j\n\u0012\u0005\u0012\u00030\u009e\u0002`\u009f\u00028TX\u0094\u0004\u00a2\u0006\b\u001a\u0006\b\u00a0\u0002\u0010\u00a1\u0002\u00a8\u0006\u00a7\u0002"}, d2 = {"Lcom/tencent/mm/ui/vas/VASActivity;", "Lcom/tencent/mm/ui/vas/VASActivityJava;", "Landroidx/lifecycle/v;", "Lfw4/b;", "", "isUseViewToSetFragmentBack", "Landroidx/lifecycle/y;", b.SOURCE, "Landroidx/lifecycle/m;", "event", "Loh5/f0;", "onStateChanged", "onVASBackPressedDispatcherCallback", "Landroid/os/Bundle;", "savedInstanceState", "onPostCreate", "onStart", "isSwipeBackEnable", "enable", "enableSwipeBackGesture", "onResume", "onPause", "onStop", "checkShouldFinishOnStop", "Landroid/app/Activity;", "getParentActivity", "onPreDestroyed", "onDestroy", "onPostDestroyed", "Landroidx/lifecycle/o;", "getLifecycle", "Landroidx/fragment/app/FragmentManager;", "getSupportFragmentManager", "registerActivityDetailedLifecycleCallbacks", "Landroid/content/Intent;", "getIntent", "Landroid/content/res/Resources;", "getResources", "Landroid/content/pm/ApplicationInfo;", "getApplicationInfo", "Landroid/content/res/Resources$Theme;", "getTheme", "finish", "finishAfterNewActivityStarted", "applyActivityResult", "isCallFindViewSuper", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "", d4.COL_ID, "findViewByIdInner", "(I)Landroid/view/View;", "findViewByIdInWrapActivityInner", "resid", "setTheme", "Landroid/view/MenuItem$OnMenuItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBackBtn", "getActionbarColor", "color", "setActionbarColor", "setNavigationbarColor", "hideActionbarLine", "resId", "setMMTitle", "", MimeTypes.BASE_TYPE_TEXT, "", "hideVKB", "view", "showVKB", "Lcom/tencent/mm/ui/y9;", "getController", "onVasBackPressed", "onBackPressed", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "isFinishing", "Landroid/view/Window;", "getWindow", "hideActionBarOperationArea", "hasFocus", "onWindowFocusChanged", "getCustomBounceId", "_getCustomBounceId", "getRequestedOrientation", "requestedOrientation", "setRequestedOrientation", "intent", "requestCode", "options", "startActivityForResult", "featureId", "supportRequestWindowFeature", "Landroidx/appcompat/app/b;", "getSupportActionBar", "Landroidx/lifecycle/l1;", "getViewModelStore", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "getSystemService", "setContentView", "Landroid/view/ViewGroup$LayoutParams;", "params", "supportInvalidateOptionsMenu", "enterAnim", "exitAnim", "overridePendingTransition", "", "permissions", "handleRequestPermissions", "([Ljava/lang/String;I)Z", "Landroid/view/WindowManager;", "getWindowManager", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "onPrepareOptionsMenu", "Landroid/content/ComponentName;", "getComponentName", "", "getActivityBrowseTimeMs", "isContentAtTop", "onClickDialogSpaceOnHalfScreenMode", "onPageEnterAnimBegin", "onPageEnterAnimEnd", "onPageExitAnimBegin", "onPageExitAnimEnd", "onPagePopEnterAnimBegin", "onPagePopEnterAnimEnd", "onPagePopExitAnimBegin", "onPagePopExitAnimEnd", "getCurLayoutId", "getResultCode", "getResultData", "finishWithNoAnim", "disableFinishAnim", "startWithNoAnim", "getBackStackCnt", "onInited", "argument", "onNewBundle", "resultCode", "data", "callOnActivityResult", "initVasController", "_showActionBar", "_hideActionBar", "isTabMode", "Lq45/g;", "popEnterAnim", "popExitAnim", "setPageAnim", "Lk45/a;", "getActionBarData", "getContainerActivity", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Lfw4/a;", "getActivityAnimLifecycle", "Lfw4/c;", "createVASAnimLifecycle", "_TAG", "Ljava/lang/String;", "get_TAG", "()Ljava/lang/String;", "set_TAG", "(Ljava/lang/String;)V", "_activity", "Landroid/app/Activity;", "get_activity", "()Landroid/app/Activity;", "set_activity", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "innerContext", "Landroid/content/Context;", "getInnerContext", "()Landroid/content/Context;", "setInnerContext", "(Landroid/content/Context;)V", "_parentFragmentManager", "Landroidx/fragment/app/FragmentManager;", "get_parentFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "set_parentFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "_childFragmentManager", "get_childFragmentManager", "set_childFragmentManager", "Lcom/tencent/mm/ui/vas/VASCommonFragment;", "_fragment", "Lcom/tencent/mm/ui/vas/VASCommonFragment;", "get_fragment", "()Lcom/tencent/mm/ui/vas/VASCommonFragment;", "set_fragment", "(Lcom/tencent/mm/ui/vas/VASCommonFragment;)V", "isInitFinished", "Z", "()Z", "setInitFinished", "(Z)V", "isDisableVASPageAnim$delegate", "Loh5/g;", "isDisableVASPageAnim", "Lkotlin/Function0;", "vasFinishInterceptor", "Ldi5/a;", "getVasFinishInterceptor", "()Ldi5/a;", "setVasFinishInterceptor", "(Ldi5/a;)V", "Ls45/g;", "browseHelper", "Ls45/g;", "getBrowseHelper", "()Ls45/g;", "backStackCount", "I", "getBackStackCount", "()I", "setBackStackCount", "(I)V", "_isFinishing", "get_isFinishing", "set_isFinishing", "isIgnoreOnResumeCalledFirst", "setIgnoreOnResumeCalledFirst", "Landroidx/fragment/app/v0;", "Landroidx/fragment/app/FragmentActivity;", "_hostCallback$delegate", "get_hostCallback", "()Landroidx/fragment/app/v0;", "_hostCallback", "Landroidx/activity/i;", "vasBackPressedDispatcher$delegate", "getVasBackPressedDispatcher", "()Landroidx/activity/i;", "vasBackPressedDispatcher", "hasCalledOnVASResume", "getHasCalledOnVASResume", "setHasCalledOnVASResume", "hasCalledOnStart", "getHasCalledOnStart", "setHasCalledOnStart", "_firstRender$delegate", "get_firstRender", "()Loh5/f0;", "_firstRender", "isTryFinishAfterOnStop", "hasRegisterNewActivityResumeReceiver", "Landroid/content/BroadcastReceiver;", "newActOnResumeReceiver", "Landroid/content/BroadcastReceiver;", "Lj45/n0;", "vasWindow$delegate", "getVasWindow", "()Lj45/n0;", "vasWindow", "mActionBar$delegate", "getMActionBar", "()Landroidx/appcompat/app/b;", "mActionBar", "Lj45/g;", "tempPageAnim", "Lj45/g;", "getTempPageAnim", "()Lj45/g;", "setTempPageAnim", "(Lj45/g;)V", "vasAnimLifecycle$delegate", "K6", "()Lfw4/c;", "vasAnimLifecycle", "Lr45/a;", "getReplaceController", "()Lr45/a;", "replaceController", "isVASValid", "getDisableCommonAreaControl", "disableCommonAreaControl", "isFragmentMode", "isPageFragmentMode", "Ljava/util/HashSet;", "Lcom/tencent/mm/ui/component/UIComponent;", "Lkotlin/collections/HashSet;", "getUiComponents", "()Ljava/util/HashSet;", "uiComponents", "<init>", "()V", "Companion", "j45/f", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class VASActivity extends VASActivityJava implements v, fw4.b {
    public static final f Companion = new f(null);
    public static final String KEY_ACTIVITY_SUPPORT_VAS = "KEY_ACTIVITY_SUPPORT_VAS";
    public static final String KEY_CLS = "VAS_CLASS";
    public static final String KEY_DISABLE_ACTIVITY_SWIPE_BACK = "KEY_DISABLE_ACTIVITY_SWIPE_BACK";
    public static final String KEY_DISABLE_COMMON_AREA_CONTROL = "KEY_DISABLE_COMMON_AREA_CONTROL";
    public static final String KEY_DISABLE_VAS_PAGE_ANIM = "KEY_DISABLE_VAS_PAGE_ANIM";
    public static final String KEY_IS_FRAGMENT_MODE = "KEY_GET_FRAGMENT";
    public static final String KEY_LAUNCH_MODE = "KEY_LAUNCH_MODE";
    public static final String KEY_VAS_LAUNCHER_ENTER_PAGE = "KEY_VAS_LAUNCHER_ENTER_PAGE";
    public static final String KEY_VAS_START_MODE = "KEY_VAS_START_MODE";
    public static final int LAUNCH_MODE_SINGLEINSTANCE = 3;
    public static final int LAUNCH_MODE_SINGLETASK = 2;
    public static final int LAUNCH_MODE_SINGLETOP = 1;
    public static final int LAUNCH_MODE_STANDARD = 0;
    public static final int VAS_START_MODE_COMMON_ACTIVITY = 1;
    public static final int VAS_START_MODE_COMMON_LAUNCHER = 2;
    public static final int VAS_START_MODE_DEFAULT = 3;
    public static final int VAS_START_MODE_NORMAL_ACTIVITY = 0;
    private static boolean enableActivitySupportVas;
    private static Intent protectIntent;
    private static c vasController;
    public Activity _activity;
    private FragmentManager _childFragmentManager;
    public VASCommonFragment _fragment;
    private byte _hellAccFlag_;
    private boolean _isFinishing;
    private FragmentManager _parentFragmentManager;
    private int backStackCount;
    private boolean hasCalledOnStart;
    private boolean hasCalledOnVASResume;
    private boolean hasRegisterNewActivityResumeReceiver;
    public Context innerContext;
    private boolean isIgnoreOnResumeCalledFirst;
    private boolean isInitFinished;
    private boolean isTryFinishAfterOnStop;
    private a vasFinishInterceptor;
    private String _TAG = "MicroMsg.VAS.VASActivity." + getClass().getSimpleName() + '@' + Integer.toHexString(hashCode());

    /* renamed from: isDisableVASPageAnim$delegate, reason: from kotlin metadata */
    private final g isDisableVASPageAnim = h.a(new l(this));
    private final s45.g browseHelper = new s45.g();

    /* renamed from: _hostCallback$delegate, reason: from kotlin metadata */
    private final g _hostCallback = h.a(new k(this));

    /* renamed from: vasBackPressedDispatcher$delegate, reason: from kotlin metadata */
    private final g vasBackPressedDispatcher = h.a(new r(this));

    /* renamed from: _firstRender$delegate, reason: from kotlin metadata */
    private final g _firstRender = h.a(new i(this));
    private final BroadcastReceiver newActOnResumeReceiver = new BroadcastReceiver() { // from class: com.tencent.mm.ui.vas.VASActivity$newActOnResumeReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            o.g(context, "context");
            o.g(intent, "intent");
            m2.j("MicroMsg.VAS.VasNavigator", "newActOnResumeReceiver onReceiveMsg()", null);
            VASActivity vASActivity = this.f197734a;
            VASActivity.access$unregisterNewActivityResumeReceiver(vASActivity);
            vASActivity.finish();
        }
    };

    /* renamed from: vasWindow$delegate, reason: from kotlin metadata */
    private final g vasWindow = h.a(new s(this));

    /* renamed from: mActionBar$delegate, reason: from kotlin metadata */
    private final g mActionBar = h.a(new m(this));
    private j45.g tempPageAnim = new j45.g();

    /* renamed from: vasAnimLifecycle$delegate, reason: from kotlin metadata */
    private final g vasAnimLifecycle = h.a(new p(this));

    static {
        int i16 = c.f295770a;
        vasController = l45.b.f295769a;
        protectIntent = new Intent();
    }

    public static final void access$unregisterNewActivityResumeReceiver(VASActivity vASActivity) {
        if (vASActivity.hasRegisterNewActivityResumeReceiver) {
            try {
                vASActivity.unregisterReceiver(vASActivity.newActOnResumeReceiver);
                vASActivity.hasRegisterNewActivityResumeReceiver = false;
            } catch (Throwable th6) {
                m2.n("MicroMsg.VAS.VasNavigator", th6, "unregisterNewActivityResumeReceiver err", new Object[0]);
            }
        }
    }

    public final fw4.c K6() {
        return (fw4.c) this.vasAnimLifecycle.getValue();
    }

    public final int _getCustomBounceId() {
        return getCustomBounceId();
    }

    public final void _hideActionBar() {
        VASCommonFragment vASCommonFragment = get_fragment();
        FrameLayout frameLayout = vASCommonFragment.N;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
        }
        VASActivity vASActivity = vASCommonFragment.f197740p;
        androidx.appcompat.app.b mActionBar = vASActivity != null ? vASActivity.getMActionBar() : null;
        e eVar = mActionBar instanceof e ? (e) mActionBar : null;
        ViewGroup viewGroup = eVar != null ? eVar.f276809b : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public final void _showActionBar() {
        get_fragment().j0();
    }

    public final void applyActivityResult() {
        int resultCode = getResultCode();
        Intent resultData = getResultData();
        int targetRequestCode = get_fragment().getTargetRequestCode();
        t45.a.f361446a = resultCode;
        t45.a.f361447b = resultData;
        t45.a.f361448c = targetRequestCode;
        t45.a.f361449d = true;
    }

    public void callOnActivityResult(int i16, int i17, Intent intent) {
        onActivityResult(i16, i17, intent);
    }

    public final void checkShouldFinishOnStop() {
        m2.j("MicroMsg.VAS.VasNavigator", "checkShouldFinishOnStop isTryFinishAfterOnStop:" + this.isTryFinishAfterOnStop + ", _isFinishing:" + this._isFinishing, null);
        if (!this.isTryFinishAfterOnStop || this._isFinishing) {
            return;
        }
        m2.j("MicroMsg.VAS.VasNavigator", "checkShouldFinishOnStop finish!!", null);
        finish();
    }

    public fw4.c createVASAnimLifecycle() {
        return new fw4.c();
    }

    public final void disableFinishAnim() {
        m2.j("MicroMsg.VAS.VasNavigator", "disableFinishAnim: " + getBackStackCnt(), null);
        if (getBackStackCnt() > 0) {
            l0.f276831a = true;
            l0.f276832b = true;
        }
    }

    public final void enableSwipeBackGesture(boolean z16) {
        if (isVASValid()) {
            get_fragment().X(z16);
            return;
        }
        SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setEnableGesture(z16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivityJava
    public final <T extends View> T findViewByIdInWrapActivityInner(int i16) {
        return (T) get_activity().findViewById(i16);
    }

    @Override // com.tencent.mm.ui.vas.VASActivityJava
    public final <T extends View> T findViewByIdInner(int i16) {
        if (i16 == 16908290) {
            return (T) findViewByIdInWrapActivity(i16);
        }
        T t16 = (T) getController().w().findViewById(i16);
        if (t16 != null) {
            return t16;
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (!isVASValid()) {
            super.finish();
            return;
        }
        if (((Boolean) this.isDisableVASPageAnim.getValue()).booleanValue()) {
            disableFinishAnim();
        }
        this._isFinishing = true;
        a aVar = this.vasFinishInterceptor;
        if (aVar != null && ((Boolean) aVar.invoke()).booleanValue()) {
            return;
        }
        applyActivityResult();
        oh5.o oVar = null;
        if (getBackStackCnt() > 0) {
            try {
                FrameLayout frameLayout = get_fragment().f197743s;
                FragmentContainerView fragmentContainerView = frameLayout instanceof FragmentContainerView ? (FragmentContainerView) frameLayout : null;
                if (fragmentContainerView != null) {
                    fragmentContainerView.setDrawDisappearingViewsLast(false);
                }
                FragmentManager fragmentManager = this._parentFragmentManager;
                if (fragmentManager != null) {
                    fragmentManager.popBackStackImmediate();
                    return;
                }
                return;
            } catch (Throwable th6) {
                m2.n("MicroMsg.VAS.VasNavigator", th6, "finish popBackStackImmediate", new Object[0]);
                try {
                    FragmentManager fragmentManager2 = this._parentFragmentManager;
                    if (fragmentManager2 != null) {
                        fragmentManager2.popBackStack();
                        return;
                    }
                    return;
                } catch (Throwable th7) {
                    m2.n("MicroMsg.VAS.VasNavigator", th7, "finish popBackStack", new Object[0]);
                    return;
                }
            }
        }
        Activity activity = get_activity();
        if (!(activity instanceof VASLauncher)) {
            activity.finish();
            return;
        }
        VASLauncher vASLauncher = (VASLauncher) activity;
        if (!vASLauncher.M6()) {
            vASLauncher.finish();
            return;
        }
        View viewK6 = vASLauncher.K6();
        if (viewK6 == null || viewK6.getVisibility() != 0) {
            vASLauncher.finish();
            return;
        }
        StringBuilder sb6 = new StringBuilder("finishVasContainer curWindowStyle:");
        Window window = vASLauncher.getWindow();
        o.f(window, "getWindow(...)");
        sb6.append(v45.c.b(window, false));
        sb6.append("lastWindowStyle:");
        sb6.append(vASLauncher.f197765e);
        sb6.append("decorview:");
        sb6.append(vASLauncher.getWindow().getDecorView().hashCode());
        m2.j("MicroMsg.VAS.VASLauncher", sb6.toString(), null);
        Window window2 = vASLauncher.getWindow();
        o.f(window2, "getWindow(...)");
        v45.c.a(window2, vASLauncher.f197765e);
        StringBuilder sb7 = new StringBuilder("after applyStyleInfo:");
        Window window3 = vASLauncher.getWindow();
        o.f(window3, "getWindow(...)");
        sb7.append(v45.c.b(window3, false));
        m2.j("MicroMsg.VAS.VASLauncher", sb7.toString(), null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewK6, arrayList.toArray(), "com/tencent/mm/ui/vas/launcher/VASLauncher", "finishVasContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewK6, "com/tencent/mm/ui/vas/launcher/VASLauncher", "finishVasContainer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (t45.a.f361449d) {
            oh5.o oVar2 = new oh5.o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
            t45.a.f361446a = 0;
            t45.a.f361447b = null;
            t45.a.f361448c = -1;
            t45.a.f361449d = false;
            oVar = oVar2;
        }
        if (oVar != null) {
            vASLauncher.onActivityResult(((Number) oVar.f319917f).intValue(), ((Number) oVar.f319915d).intValue(), (Intent) oVar.f319916e);
        }
        p2.c(vASLauncher);
        MMPreferenceFragment.O();
        vASLauncher.f197766f = false;
        p45.b.f324399d.u6(vASLauncher);
        vASLauncher.R6();
    }

    public final void finishAfterNewActivityStarted() {
        if (!isVASValid()) {
            super.finish();
            return;
        }
        m2.j("MicroMsg.VAS.VasNavigator", "finishAfterNewActivityStarted() called", null);
        this.isTryFinishAfterOnStop = true;
        try {
            IntentFilter intentFilter = new IntentFilter("com.tencent.mm.Intent.ACTION_ACT_ON_RESUME");
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(this.newActOnResumeReceiver, intentFilter, 4);
            } else {
                registerReceiver(this.newActOnResumeReceiver, intentFilter);
            }
            this.hasRegisterNewActivityResumeReceiver = true;
        } catch (Throwable th6) {
            m2.n("MicroMsg.VAS.VasNavigator", th6, "registerNewActivityResumeReceiver err", new Object[0]);
        }
    }

    public final void finishWithNoAnim() {
        disableFinishAnim();
        finish();
    }

    public final k45.a getActionBarData() {
        CharSequence mMTitle = getMMTitle();
        WeImageView weImageView = getController().f199222J;
        int iconColor = weImageView != null ? weImageView.getIconColor() : 0;
        int iU = getController().u();
        TextView textView = getController().G;
        int currentTextColor = textView != null ? textView.getCurrentTextColor() : 0;
        TextView textView2 = getController().G;
        return new k45.a(mMTitle, iconColor, iU, currentTextColor, textView2 != null ? textView2.getTextSize() : 0.0f);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getActionbarColor() {
        return !isVASValid() ? super.getActionbarColor() : getController().u();
    }

    public final fw4.a getActivityAnimLifecycle() {
        if (isVASValid()) {
            return K6();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public long getActivityBrowseTimeMs() {
        long jElapsedRealtime;
        long j16;
        if (!isVASValid()) {
            return super.getActivityBrowseTimeMs();
        }
        s45.g gVar = this.browseHelper;
        long j17 = gVar.f351870b;
        if (j17 != 0) {
            jElapsedRealtime = j17 - gVar.f351869a;
            j16 = gVar.f351871c;
        } else {
            boolean z16 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime() - gVar.f351869a;
            j16 = gVar.f351871c;
        }
        long j18 = jElapsedRealtime + j16;
        if (j18 < 0) {
            m2.s("VASBrowseHelper", "%d get activity browse time is error, may be something warn here.[%d %d %d %d]", Integer.valueOf(gVar.hashCode()), Long.valueOf(j18), Long.valueOf(gVar.f351869a), Long.valueOf(gVar.f351870b), Long.valueOf(gVar.f351871c));
        }
        return j18;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ApplicationInfo getApplicationInfo() {
        if (isVASValid()) {
            ApplicationInfo applicationInfo = getInnerContext().getApplicationInfo();
            o.f(applicationInfo, "getApplicationInfo(...)");
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = super.getApplicationInfo();
        o.f(applicationInfo2, "getApplicationInfo(...)");
        return applicationInfo2;
    }

    public final int getBackStackCnt() {
        FragmentManager fragmentManager = this._parentFragmentManager;
        if (fragmentManager != null) {
            return fragmentManager.getBackStackEntryCount();
        }
        return 0;
    }

    public final int getBackStackCount() {
        return this.backStackCount;
    }

    public final s45.g getBrowseHelper() {
        return this.browseHelper;
    }

    @Override // android.app.Activity
    public ComponentName getComponentName() {
        return !isVASValid() ? super.getComponentName() : getIntent().getComponent();
    }

    public final Activity getContainerActivity() {
        return isVASValid() ? get_activity() : this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public y9 getController() {
        if (isVASValid()) {
            return get_fragment().f197738J;
        }
        y9 controller = super.getController();
        o.f(controller, "getController(...)");
        return controller;
    }

    public final int getCurLayoutId() {
        return getLayoutId();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        if (isVASValid()) {
            return -1;
        }
        return super.getCustomBounceId();
    }

    public final boolean getDisableCommonAreaControl() {
        return getIntent().getBooleanExtra(KEY_DISABLE_COMMON_AREA_CONTROL, false);
    }

    public final boolean getHasCalledOnStart() {
        return this.hasCalledOnStart;
    }

    public final boolean getHasCalledOnVASResume() {
        return this.hasCalledOnVASResume;
    }

    public final Context getInnerContext() {
        Context context = this.innerContext;
        if (context != null) {
            return context;
        }
        o.o("innerContext");
        throw null;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public Intent getIntent() {
        Intent intent;
        if (isVASValid()) {
            intent = get_fragment().A;
        } else {
            intent = super.getIntent();
            if (intent == null) {
                intent = protectIntent;
            }
        }
        d.f276804a.f(intent);
        return intent;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        if (isVASValid()) {
            return get_fragment().getLifecycle();
        }
        androidx.lifecycle.o lifecycle = super.getLifecycle();
        o.f(lifecycle, "getLifecycle(...)");
        return lifecycle;
    }

    public final androidx.appcompat.app.b getMActionBar() {
        return (androidx.appcompat.app.b) this.mActionBar.getValue();
    }

    public final Activity getParentActivity() {
        if (this._activity != null) {
            return get_activity();
        }
        return null;
    }

    public final r45.a getReplaceController() {
        return get_fragment().G;
    }

    @Override // android.app.Activity
    public int getRequestedOrientation() {
        return !isVASValid() ? super.getRequestedOrientation() : get_activity().getRequestedOrientation();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (isVASValid()) {
            Resources resources = getInnerContext().getResources();
            o.f(resources, "getResources(...)");
            return resources;
        }
        Resources resources2 = super.getResources();
        o.f(resources2, "getResources(...)");
        return resources2;
    }

    public final int getResultCode() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mResultCode");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) obj).intValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final Intent getResultData() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mResultData");
            declaredField.setAccessible(true);
            return (Intent) declaredField.get(this);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity
    public androidx.appcompat.app.b getSupportActionBar() {
        return !isVASValid() ? super.getSupportActionBar() : getMActionBar();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public FragmentManager getSupportFragmentManager() {
        if (isVASValid()) {
            FragmentManager fragmentManager = this._childFragmentManager;
            o.d(fragmentManager);
            return fragmentManager;
        }
        FragmentManager supportFragmentManager = super.getSupportFragmentManager();
        o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        o.g(str, "name");
        if (!isVASValid()) {
            return super.getSystemService(str);
        }
        Object systemService = getInnerContext().getSystemService(str);
        return (o.b("layout_inflater", str) && (systemService instanceof LayoutInflater)) ? ad.a((LayoutInflater) systemService, this) : systemService;
    }

    public final j45.g getTempPageAnim() {
        return this.tempPageAnim;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        if (isVASValid()) {
            Resources.Theme theme = getInnerContext().getTheme();
            o.f(theme, "getTheme(...)");
            return theme;
        }
        Resources.Theme theme2 = super.getTheme();
        o.f(theme2, "getTheme(...)");
        return theme2;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public HashSet<UIComponent> getUiComponents() {
        return !isVASValid() ? super.getUiComponents() : get_fragment().f197753f;
    }

    public final a getVasFinishInterceptor() {
        return this.vasFinishInterceptor;
    }

    public final n0 getVasWindow() {
        return (n0) this.vasWindow.getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return !isVASValid() ? super.getViewModel() : get_fragment().getViewModel();
    }

    @Override // android.app.Activity
    public Window getWindow() {
        if (!isVASValid()) {
            Window window = super.getWindow();
            o.f(window, "getWindow(...)");
            return window;
        }
        if (isFragmentMode()) {
            return getVasWindow();
        }
        Window window2 = get_activity().getWindow();
        o.f(window2, "getWindow(...)");
        return window2;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public WindowManager getWindowManager() {
        if (isVASValid()) {
            WindowManager windowManager = get_activity().getWindowManager();
            o.f(windowManager, "getWindowManager(...)");
            return windowManager;
        }
        WindowManager windowManager2 = super.getWindowManager();
        o.f(windowManager2, "getWindowManager(...)");
        return windowManager2;
    }

    public final String get_TAG() {
        return this._TAG;
    }

    public final Activity get_activity() {
        Activity activity = this._activity;
        if (activity != null) {
            return activity;
        }
        o.o("_activity");
        throw null;
    }

    public final FragmentManager get_childFragmentManager() {
        return this._childFragmentManager;
    }

    public final f0 get_firstRender() {
        this._firstRender.getValue();
        return f0.f319900a;
    }

    public final VASCommonFragment get_fragment() {
        VASCommonFragment vASCommonFragment = this._fragment;
        if (vASCommonFragment != null) {
            return vASCommonFragment;
        }
        o.o("_fragment");
        throw null;
    }

    public final v0 get_hostCallback() {
        return (v0) this._hostCallback.getValue();
    }

    public final boolean get_isFinishing() {
        return this._isFinishing;
    }

    public final FragmentManager get_parentFragmentManager() {
        return this._parentFragmentManager;
    }

    public final boolean handleRequestPermissions(String[] permissions, int requestCode) {
        o.g(permissions, "permissions");
        if (!isVASValid()) {
            return false;
        }
        VASCommonFragment vASCommonFragment = get_fragment();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(requestCode));
        arrayList.add(permissions);
        Collections.reverse(arrayList);
        ie0.a.d(vASCommonFragment, arrayList.toArray(), "com/tencent/mm/ui/vas/VASActivity", "handleRequestPermissions", "([Ljava/lang/String;I)Z", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        vASCommonFragment.requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(vASCommonFragment, "com/tencent/mm/ui/vas/VASActivity", "handleRequestPermissions", "([Ljava/lang/String;I)Z", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void hideActionBarOperationArea() {
        if (!isVASValid()) {
            super.hideActionBarOperationArea();
            return;
        }
        y9 controller = getController();
        if (controller != null) {
            controller.H();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void hideActionbarLine() {
        if (!isVASValid()) {
            super.hideActionbarLine();
        } else {
            if (getDisableCommonAreaControl()) {
                return;
            }
            y9 controller = getController();
            if (controller.G() != null) {
                controller.G().G(0.0f);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB() {
        if (isVASValid()) {
            get_fragment().f197738J.L();
        } else {
            super.hideVKB();
        }
    }

    public final void initVasController() {
        setCurController(getController());
    }

    @Override // com.tencent.mm.ui.vas.VASActivityJava
    public boolean isCallFindViewSuper() {
        return !isVASValid();
    }

    public boolean isContentAtTop() {
        return false;
    }

    @Override // android.app.Activity
    public boolean isFinishing() {
        return !isVASValid() ? super.isFinishing() : get_fragment().isRemoving();
    }

    public final boolean isFragmentMode() {
        return t.c(getIntent());
    }

    /* renamed from: isIgnoreOnResumeCalledFirst, reason: from getter */
    public final boolean getIsIgnoreOnResumeCalledFirst() {
        return this.isIgnoreOnResumeCalledFirst;
    }

    /* renamed from: isInitFinished, reason: from getter */
    public final boolean getIsInitFinished() {
        return this.isInitFinished;
    }

    public final boolean isPageFragmentMode() {
        return isVASValid() && !isFragmentMode();
    }

    public final boolean isSwipeBackEnable() {
        if (isVASValid()) {
            return get_fragment().e0();
        }
        SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
        if (swipeBackLayout != null) {
            return swipeBackLayout.f198033h;
        }
        return false;
    }

    public final boolean isTabMode() {
        return get_activity() instanceof VASCommonForPadActivity;
    }

    public boolean isUseViewToSetFragmentBack() {
        return true;
    }

    public final boolean isVASValid() {
        return this.isInitFinished;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x003f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r6 = this;
            boolean r0 = r6.isVASValid()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L46
            androidx.fragment.app.FragmentManager r0 = r6.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            java.lang.String r4 = "getFragments(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L2d
            java.lang.Object r4 = r0.next()
            androidx.fragment.app.Fragment r4 = (androidx.fragment.app.Fragment) r4
            boolean r5 = r4 instanceof com.tencent.mm.ui.vas.VASCommonFragment
            if (r5 == 0) goto L1a
            r1 = r4
            com.tencent.mm.ui.vas.VASCommonFragment r1 = (com.tencent.mm.ui.vas.VASCommonFragment) r1
        L2d:
            if (r1 == 0) goto L3f
            com.tencent.mm.ui.vas.VASActivity r0 = r1.f197740p
            if (r0 == 0) goto L3b
            boolean r0 = r0.onVasBackPressed()
            if (r0 != r2) goto L3b
            r0 = r2
            goto L3c
        L3b:
            r0 = r3
        L3c:
            if (r0 != r2) goto L3f
            goto L40
        L3f:
            r2 = r3
        L40:
            if (r2 != 0) goto L45
            super.onBackPressed()
        L45:
            return
        L46:
            boolean r0 = r6.isTabMode()
            if (r0 == 0) goto L66
            java.util.HashSet r0 = j45.h0.f276819a
            java.lang.Class r0 = r6.getClass()
            java.lang.String r0 = r0.getName()
            java.util.HashSet r4 = j45.h0.f276819a
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L66
            android.app.Activity r0 = r6.get_activity()
            r0.finish()
            goto L84
        L66:
            java.util.List r0 = com.tencent.mm.ui.component.UIComponentActivity.activeUIComponents$default(r6, r3, r2, r1)
            java.util.Iterator r0 = r0.iterator()
        L6e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L81
            java.lang.Object r1 = r0.next()
            com.tencent.mm.ui.component.UIComponent r1 = (com.tencent.mm.ui.component.UIComponent) r1
            boolean r1 = r1.onBackPressed()
            if (r1 == 0) goto L6e
            return
        L81:
            r6.finish()
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.vas.VASActivity.onBackPressed():void");
    }

    public boolean onClickDialogSpaceOnHalfScreenMode() {
        Iterator it = UIComponentActivity.activeUIComponents$default(this, false, 1, null).iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onClickDialogSpaceOnHalfScreenMode()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        if (isVASValid()) {
            dispatchOnConfigurationChanged(newConfig);
        } else {
            super.onConfigurationChanged(newConfig);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (!isVASValid()) {
            MMFragmentActivity.aReporter.d(getIntent());
            super.onCreate(bundle);
            View bodyView = getBodyView();
            if (bodyView != null) {
                bodyView.post(new n(this));
                return;
            }
            return;
        }
        m2.j(this._TAG, "checktask onCreate " + getClass().getName() + ' ' + hashCode(), null);
        getIntent();
        if (c1.f378898a.g(new RepairerConfigGlobalToastActivityName()) == 1) {
            u7.makeText(this, "VAS-".concat(getClass().getSimpleName()), 0).show();
        }
        try {
            Field declaredField = ComponentActivity.class.getDeclaredField("mOnBackPressedDispatcher");
            declaredField.setAccessible(true);
            declaredField.set(this, (androidx.activity.i) this.vasBackPressedDispatcher.getValue());
            m2.j("MicroMsg.VAS.VasNavigator", "handleBackPressed finished.", null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.VAS.VasNavigator", th6, "handleBackPressed err", new Object[0]);
        }
        p45.b.f324399d.onActivityCreated(this, bundle);
        lifeCycleKeeperOnCreate();
        View bodyView2 = getBodyView();
        if (bodyView2 != null) {
            bodyView2.post(new j45.o(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        o.g(menu, "menu");
        return !isVASValid() ? super.onCreateOptionsMenu(menu) : this.mController.h0(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (!isVASValid()) {
            super.onDestroy();
            return;
        }
        m2.j(this._TAG, "checktask onDestroy " + getClass().getName() + ' ' + hashCode(), null);
        lifeCycleKeeperOnDestroy();
        p45.b.f324399d.onActivityDestroyed(this);
        if (this.hasRegisterNewActivityResumeReceiver) {
            try {
                unregisterReceiver(this.newActOnResumeReceiver);
                this.hasRegisterNewActivityResumeReceiver = false;
            } catch (Throwable th6) {
                m2.n("MicroMsg.VAS.VasNavigator", th6, "unregisterNewActivityResumeReceiver err", new Object[0]);
            }
        }
    }

    public final void onInited() {
        this.isInitFinished = true;
        try {
            Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
            declaredField.setAccessible(true);
            declaredField.set(this, get_activity());
        } catch (Throwable th6) {
            m2.n("MicroMsg.VAS.VasNavigator", th6, "attachVASBaseContext err", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        o.g(event, "event");
        if (!isVASValid()) {
            return super.onKeyDown(keyCode, event);
        }
        Iterator it = UIComponentActivity.activeUIComponents$default(this, false, 1, null).iterator();
        while (it.hasNext()) {
            if (((UIComponent) it.next()).onKeyDown(keyCode, event)) {
                return true;
            }
        }
        return false;
    }

    public void onNewBundle(Bundle argument) {
        o.g(argument, "argument");
        argument.toString();
    }

    @Override // fw4.b
    public void onPageEnterAnimBegin() {
        K6().onPageEnterAnimBegin();
    }

    public void onPageEnterAnimEnd() {
        K6().onPageEnterAnimEnd();
    }

    @Override // fw4.b
    public void onPageExitAnimBegin() {
        K6().onPageExitAnimBegin();
    }

    @Override // fw4.b
    public void onPageExitAnimEnd() {
        K6().onPageExitAnimEnd();
    }

    @Override // fw4.b
    public void onPagePopEnterAnimBegin() {
        K6().onPagePopEnterAnimBegin();
    }

    @Override // fw4.b
    public void onPagePopEnterAnimEnd() {
        K6().onPagePopEnterAnimEnd();
    }

    @Override // fw4.b
    public void onPagePopExitAnimBegin() {
        K6().onPagePopExitAnimBegin();
    }

    @Override // fw4.b
    public void onPagePopExitAnimEnd() {
        K6().onPagePopExitAnimEnd();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        if (!isVASValid()) {
            super.onPause();
            return;
        }
        hashCode();
        lifeCycleKeeperOnPause();
        p45.b.f324399d.onActivityPaused(this);
        s45.g gVar = this.browseHelper;
        gVar.getClass();
        boolean z16 = x8.f182599a;
        gVar.f351870b = SystemClock.elapsedRealtime();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        if (isVASValid()) {
            return;
        }
        super.onPostCreate(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void onPostDestroyed() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (isVASValid()) {
            return;
        }
        super.onPostDestroyed();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void onPreDestroyed() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (isVASValid()) {
            return;
        }
        super.onPreDestroyed();
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        o.g(menu, "menu");
        return !isVASValid() ? super.onPrepareOptionsMenu(menu) : this.mController.l0(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (!isVASValid()) {
            super.onResume();
            return;
        }
        hashCode();
        lifeCycleKeeperOnResume();
        p45.b.f324399d.onActivityResumed(this);
        s45.g gVar = this.browseHelper;
        long j16 = gVar.f351870b;
        long j17 = gVar.f351869a;
        if (j16 > j17) {
            gVar.f351871c += j16 - j17;
        }
        boolean z16 = x8.f182599a;
        gVar.f351869a = SystemClock.elapsedRealtime();
        gVar.f351870b = 0L;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (!isVASValid()) {
            super.onStart();
            return;
        }
        hashCode();
        if (!isFragmentMode()) {
            setMMOrientation();
        }
        lifeCycleKeeperOnStart();
        p45.b.f324399d.onActivityStarted(this);
        if (((Boolean) this.isDisableVASPageAnim.getValue()).booleanValue()) {
            startWithNoAnim();
        }
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, androidx.lifecycle.m event) {
        o.g(source, "source");
        o.g(event, "event");
        oh5.o oVar = null;
        m2.j("MicroMsg.VAS.VasNavigator", "VASActivity.onStateChanged: " + event, null);
        switch (j45.h.f276818a[event.ordinal()]) {
            case 1:
                p45.b bVar = p45.b.f324399d;
                bVar.onActivityPreCreated(this, null);
                onCreate(null);
                onPostCreate(null);
                bVar.onActivityPostCreated(this, null);
                return;
            case 2:
                if (this._isFinishing) {
                    return;
                }
                p45.b bVar2 = p45.b.f324399d;
                bVar2.onActivityPreStarted(this);
                onStart();
                this.hasCalledOnStart = true;
                bVar2.onActivityPostStarted(this);
                if (t45.a.f361449d) {
                    oh5.o oVar2 = new oh5.o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
                    t45.a.f361446a = 0;
                    t45.a.f361447b = null;
                    t45.a.f361448c = -1;
                    t45.a.f361449d = false;
                    oVar = oVar2;
                }
                if (oVar != null) {
                    onActivityResult(((Number) oVar.f319917f).intValue(), ((Number) oVar.f319915d).intValue(), (Intent) oVar.f319916e);
                    return;
                }
                return;
            case 3:
                if (this._isFinishing) {
                    return;
                }
                if (this.isIgnoreOnResumeCalledFirst) {
                    this.isIgnoreOnResumeCalledFirst = false;
                    return;
                }
                p45.b bVar3 = p45.b.f324399d;
                bVar3.onActivityPreResumed(this);
                onResume();
                onWindowFocusChanged(true);
                bVar3.onActivityPostResumed(this);
                return;
            case 4:
                p45.b bVar4 = p45.b.f324399d;
                bVar4.onActivityPrePaused(this);
                onPause();
                bVar4.onActivityPostPaused(this);
                return;
            case 5:
                if (this.hasCalledOnStart) {
                    p45.b bVar5 = p45.b.f324399d;
                    bVar5.onActivityPreStopped(this);
                    onStop();
                    onWindowFocusChanged(false);
                    bVar5.onActivityPostStopped(this);
                    return;
                }
                return;
            case 6:
                p45.b bVar6 = p45.b.f324399d;
                bVar6.onActivityPreDestroyed(this);
                onDestroy();
                bVar6.onActivityPostDestroyed(this);
                return;
            default:
                throw new IllegalStateException("VASActivity onStateChanged event illegal: " + event);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        if (!isVASValid()) {
            super.onStop();
            return;
        }
        hashCode();
        lifeCycleKeeperOnStop();
        p45.b.f324399d.onActivityStopped(this);
        checkShouldFinishOnStop();
    }

    public void onVASBackPressedDispatcherCallback() {
        onBackPressed();
    }

    public boolean onVasBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        if (isVASValid()) {
            return;
        }
        super.onWindowFocusChanged(z16);
    }

    @Override // android.app.Activity
    public void overridePendingTransition(int i16, int i17) {
        if (isVASValid()) {
            get_activity().overridePendingTransition(i16, i17);
        } else {
            super.overridePendingTransition(i16, i17);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public void registerActivityDetailedLifecycleCallbacks() {
        if (isVASValid()) {
            return;
        }
        super.registerActivityDetailedLifecycleCallbacks();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        if (isVASValid()) {
            getController().q0(i16);
        } else {
            super.setActionbarColor(i16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        if (isVASValid()) {
            getController().t0(onMenuItemClickListener, 0);
        } else {
            super.setBackBtn(onMenuItemClickListener);
        }
    }

    public final void setBackStackCount(int i16) {
        this.backStackCount = i16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m2.j("MicroMsg.VAS.VasNavigator", "VAS.setContentView:" + isVASValid() + ", " + view, null);
        if (!isVASValid()) {
            super.setContentView(view);
            return;
        }
        if (view != null) {
            FrameLayout frameLayout = get_fragment().M;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            FrameLayout frameLayout2 = get_fragment().M;
            if (frameLayout2 != null) {
                frameLayout2.addView(view);
            }
        }
    }

    public final void setHasCalledOnStart(boolean z16) {
        this.hasCalledOnStart = z16;
    }

    public final void setHasCalledOnVASResume(boolean z16) {
        this.hasCalledOnVASResume = z16;
    }

    public final void setIgnoreOnResumeCalledFirst(boolean z16) {
        this.isIgnoreOnResumeCalledFirst = z16;
    }

    public final void setInitFinished(boolean z16) {
        this.isInitFinished = z16;
    }

    public final void setInnerContext(Context context) {
        o.g(context, "<set-?>");
        this.innerContext = context;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMTitle(int i16) {
        if (!isVASValid()) {
            super.setMMTitle(i16);
        } else {
            y9 y9Var = get_fragment().f197738J;
            y9Var.D0(y9Var.f199261t.getString(i16));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setNavigationbarColor(int i16) {
        if (!isVASValid()) {
            super.setNavigationbarColor(i16);
        } else {
            if (getDisableCommonAreaControl()) {
                return;
            }
            getController().F0(i16);
        }
    }

    public final void setPageAnim(q45.g enterAnim, q45.g exitAnim, q45.g popEnterAnim, q45.g popExitAnim) {
        o.g(enterAnim, "enterAnim");
        o.g(exitAnim, "exitAnim");
        o.g(popEnterAnim, "popEnterAnim");
        o.g(popExitAnim, "popExitAnim");
        j45.g gVar = this.tempPageAnim;
        gVar.f276814a = enterAnim;
        gVar.f276815b = exitAnim;
        gVar.f276816c = popEnterAnim;
        gVar.f276817d = popExitAnim;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        if (isVASValid()) {
            get_activity().setRequestedOrientation(i16);
        } else {
            super.setRequestedOrientation(i16);
        }
    }

    public final void setTempPageAnim(j45.g gVar) {
        o.g(gVar, "<set-?>");
        this.tempPageAnim = gVar;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        if (isVASValid()) {
            get_activity().setTheme(i16);
        } else {
            super.setTheme(i16);
        }
    }

    public final void setVasFinishInterceptor(a aVar) {
        this.vasFinishInterceptor = aVar;
    }

    public final void set_TAG(String str) {
        o.g(str, "<set-?>");
        this._TAG = str;
    }

    public final void set_activity(Activity activity) {
        o.g(activity, "<set-?>");
        this._activity = activity;
    }

    public final void set_childFragmentManager(FragmentManager fragmentManager) {
        this._childFragmentManager = fragmentManager;
    }

    public final void set_fragment(VASCommonFragment vASCommonFragment) {
        o.g(vASCommonFragment, "<set-?>");
        this._fragment = vASCommonFragment;
    }

    public final void set_isFinishing(boolean z16) {
        this._isFinishing = z16;
    }

    public final void set_parentFragmentManager(FragmentManager fragmentManager) {
        this._parentFragmentManager = fragmentManager;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        if (!isVASValid()) {
            super.showVKB();
            return;
        }
        y9 controller = getController();
        if (controller != null) {
            y9.M0(controller.f199259s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startActivityForResult(android.content.Intent r4, int r5, android.os.Bundle r6) throws java.lang.ClassNotFoundException {
        /*
            r3 = this;
            boolean r0 = r3.isVASValid()
            if (r0 != 0) goto La
            super.startActivityForResult(r4, r5, r6)
            return
        La:
            if (r4 == 0) goto L11
            j45.c r0 = j45.d.f276804a
            r0.g(r4)
        L11:
            boolean r0 = r3.isFragmentMode()
            r1 = 0
            if (r0 != 0) goto L3d
            if (r4 == 0) goto L22
            r0 = 1
            boolean r2 = j45.t.d(r4, r0)
            if (r2 != r0) goto L22
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 == 0) goto L3d
            if (r4 == 0) goto L33
            android.content.ComponentName r0 = r4.getComponent()
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getClassName()
            if (r0 != 0) goto L35
        L33:
            java.lang.String r0 = ""
        L35:
            java.lang.Class r0 = java.lang.Class.forName(r0)
            j45.o0.f(r3, r0, r4, r6, r5)
            goto L4f
        L3d:
            com.tencent.mm.ui.vas.VASCommonFragment r0 = r3.get_fragment()     // Catch: java.lang.Throwable -> L45
            r0.startActivityForResult(r4, r5, r6)     // Catch: java.lang.Throwable -> L45
            goto L4f
        L45:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r0 = "MicroMsg.VAS.VasNavigator"
            java.lang.String r1 = "fragment startActivityForResult err"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r5, r1, r6)
        L4f:
            p45.b r5 = p45.b.f324399d
            r5.N2(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.vas.VASActivity.startActivityForResult(android.content.Intent, int, android.os.Bundle):void");
    }

    public final void startWithNoAnim() {
        l0.f276833c = true;
        l0.f276834d = true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        if (isVASValid()) {
            getController().N0();
        } else {
            super.supportInvalidateOptionsMenu();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean supportRequestWindowFeature(int featureId) {
        if (isVASValid()) {
            return true;
        }
        return super.supportRequestWindowFeature(featureId);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB(View view) {
        if (!isVASValid()) {
            super.hideVKB(view);
        } else {
            getController().N(view);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        if (!isVASValid()) {
            super.setMMTitle(charSequence);
        } else {
            get_fragment().f197738J.C0(charSequence);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2.j("MicroMsg.VAS.VasNavigator", "VAS.setContentView:" + isVASValid() + ", " + view + ", " + layoutParams, null);
        if (!isVASValid()) {
            super.setContentView(view, layoutParams);
            return;
        }
        if (view != null) {
            FrameLayout frameLayout = get_fragment().M;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            FrameLayout frameLayout2 = get_fragment().M;
            if (frameLayout2 != null) {
                frameLayout2.addView(view, layoutParams);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        if (!isVASValid()) {
            super.setMMTitle(str);
        } else {
            get_fragment().f197738J.C0(str);
        }
    }
}
