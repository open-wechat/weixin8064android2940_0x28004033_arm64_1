package com.tencent.mm.sdk.event.pending;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.x;
import com.tencent.mm.sdk.platformtools.q3;
import ht4.f0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kt4.c;
import oh5.g;
import oh5.h;
import oh5.n;
import ws4.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/sdk/event/pending/StoragePendingEventNotifier;", "Lht4/f0;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/x;", "", "delay", "", "handleThreadTag", "Lws4/b;", "Lkt4/c;", "handler", "<init>", "(JLjava/lang/String;Lws4/b;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class StoragePendingEventNotifier<T extends f0> implements x {

    /* renamed from: d, reason: collision with root package name */
    public final long f181900d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181901e;

    /* renamed from: f, reason: collision with root package name */
    public final b f181902f;

    /* renamed from: g, reason: collision with root package name */
    public final c f181903g;

    /* renamed from: h, reason: collision with root package name */
    public final g f181904h;

    public StoragePendingEventNotifier(long j16, String handleThreadTag, b handler) {
        o.g(handleThreadTag, "handleThreadTag");
        o.g(handler, "handler");
        this.f181900d = j16;
        this.f181901e = handleThreadTag;
        this.f181902f = handler;
        if (j16 <= 0) {
            throw new IllegalArgumentException("not allow use zero or smaller delay");
        }
        kt4.b bVar = kt4.b.f294019b;
        c cVar = new c(kt4.b.f294023f, "BATCH_PENDING_KEY", "MicroMsg.Mvvm.StoragePendingEventNotifier");
        cVar.f294029e = new HashMap();
        this.f181903g = cVar;
        this.f181904h = h.a(new ws4.g(this));
    }

    public final q3 a() {
        return (q3) ((n) this.f181904h).getValue();
    }

    public /* synthetic */ StoragePendingEventNotifier(long j16, String str, b bVar, int i16, i iVar) {
        this(j16, (i16 & 2) != 0 ? "StoragePendingEventNotifierTag" : str, bVar);
    }
}
