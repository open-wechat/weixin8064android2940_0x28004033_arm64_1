package com.tencent.mm.plugin.finder.live.multistream.adapter;

import c75.r;
import c75.s;
import fc2.b;
import gc2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/multistream/adapter/MultiStreamItemConvertFactory;", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "Lgc2/a;", "service", "Lgc2/a;", "getService", "()Lgc2/a;", "<init>", "(Lgc2/a;)V", "fc2/a", "fc2/b", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiStreamItemConvertFactory implements s {
    private final a service;

    public MultiStreamItemConvertFactory(a service) {
        o.g(service, "service");
        this.service = service;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return new b(this);
    }

    public final a getService() {
        return this.service;
    }
}
