package com.tencent.mm.sdk.event.pending;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ws4.a;
import ws4.b;
import ws4.c;
import ws4.e;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B/\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/sdk/event/pending/PendingEventNotifier;", "Lws4/a;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/x;", "Loh5/f0;", "onDestroy", "", "delay", "", "handleThreadTag", "Lws4/b;", "handler", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(JLjava/lang/String;Lws4/b;Landroidx/lifecycle/y;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class PendingEventNotifier<T extends a> implements x {

    /* renamed from: d, reason: collision with root package name */
    public final long f181893d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181894e;

    /* renamed from: f, reason: collision with root package name */
    public final b f181895f;

    /* renamed from: g, reason: collision with root package name */
    public final y f181896g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f181897h;

    /* renamed from: i, reason: collision with root package name */
    public final g f181898i;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f181899m;

    public PendingEventNotifier(long j16, String handleThreadTag, b handler, y lifecycleOwner) {
        o.g(handleThreadTag, "handleThreadTag");
        o.g(handler, "handler");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.f181893d = j16;
        this.f181894e = handleThreadTag;
        this.f181895f = handler;
        this.f181896g = lifecycleOwner;
        if (j16 <= 0) {
            throw new IllegalArgumentException("not allow use zero or smaller delay");
        }
        zs4.b.g(new c(this));
        this.f181897h = new HashMap();
        this.f181898i = h.a(new e(this));
        this.f181899m = true;
    }

    public final q3 a() {
        return (q3) ((n) this.f181898i).getValue();
    }

    @l0(m.ON_DESTROY)
    public final void onDestroy() {
        a().removeCallbacksAndMessages(null);
        a().sendEmptyMessage(2);
    }

    public /* synthetic */ PendingEventNotifier(long j16, String str, b bVar, y yVar, int i16, i iVar) {
        this(j16, (i16 & 2) != 0 ? "PendingEventNotifierTag" : str, bVar, yVar);
    }
}
