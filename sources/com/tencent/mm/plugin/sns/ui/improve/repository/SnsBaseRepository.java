package com.tencent.mm.plugin.sns.ui.improve.repository;

import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pz3.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/repository/SnsBaseRepository;", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/y;", "lifecycle", "<init>", "(Landroidx/lifecycle/y;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class SnsBaseRepository implements v {

    /* renamed from: d, reason: collision with root package name */
    public final y f159199d;

    public SnsBaseRepository(y lifecycle) {
        o.g(lifecycle, "lifecycle");
        this.f159199d = lifecycle;
        lifecycle.getLifecycle().a(this);
    }

    public abstract void a();

    public abstract void b();

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        SnsMethodCalculate.markStartTimeMs("onStateChanged", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsBaseRepository");
        o.g(source, "source");
        o.g(event, "event");
        int i16 = c.f331941a[event.ordinal()];
        if (i16 == 1) {
            a();
        } else if (i16 == 2) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("onStateChanged", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsBaseRepository");
    }
}
