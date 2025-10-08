package com.tencent.mm.sdk.statecenter;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import ft4.a;
import ft4.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/sdk/statecenter/RootProcessor;", "Lft4/a;", "State", "Lft4/c;", "Landroidx/lifecycle/x;", "<init>", "()V", "LifecycleBoundProcessor", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class RootProcessor<State extends a> implements c, x {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f182660d = new ConcurrentHashMap();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0096\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0017\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/sdk/statecenter/RootProcessor$LifecycleBoundProcessor;", "Landroidx/lifecycle/x;", "Loh5/f0;", "onLifecycleDestroy", "Landroidx/lifecycle/y;", "owner", "Lft4/c;", "processor", "<init>", "(Lcom/tencent/mm/sdk/statecenter/RootProcessor;Landroidx/lifecycle/y;Lft4/c;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
    public class LifecycleBoundProcessor implements x {

        /* renamed from: d, reason: collision with root package name */
        public final y f182661d;

        /* renamed from: e, reason: collision with root package name */
        public final c f182662e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ RootProcessor f182663f;

        public LifecycleBoundProcessor(RootProcessor rootProcessor, y owner, c processor) {
            o.g(owner, "owner");
            o.g(processor, "processor");
            this.f182663f = rootProcessor;
            this.f182661d = owner;
            this.f182662e = processor;
        }

        public final void a(a state) {
            o.g(state, "state");
            if (this.f182661d.getLifecycle().b() != n.DESTROYED) {
                this.f182662e.a(state);
            }
        }

        @l0(m.ON_DESTROY)
        public void onLifecycleDestroy() {
            this.f182661d.hashCode();
            c cVar = this.f182662e;
            cVar.hashCode();
            LifecycleBoundProcessor lifecycleBoundProcessor = (LifecycleBoundProcessor) this.f182663f.f182660d.remove(Integer.valueOf(cVar.hashCode()));
            if (lifecycleBoundProcessor != null) {
                lifecycleBoundProcessor.f182661d.getLifecycle().c(lifecycleBoundProcessor);
            }
        }
    }

    @Override // ft4.c
    public void a(a state) {
        o.g(state, "state");
        ConcurrentHashMap concurrentHashMap = this.f182660d;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((LifecycleBoundProcessor) ((Map.Entry) it.next()).getValue());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((LifecycleBoundProcessor) it5.next()).a(state);
        }
    }

    public final void b(y lifecycleOwner, c processor) {
        o.g(lifecycleOwner, "lifecycleOwner");
        o.g(processor, "processor");
        ConcurrentHashMap concurrentHashMap = this.f182660d;
        LifecycleBoundProcessor lifecycleBoundProcessor = (LifecycleBoundProcessor) concurrentHashMap.get(Integer.valueOf(processor.hashCode()));
        if (lifecycleBoundProcessor != null) {
            y yVar = lifecycleBoundProcessor.f182661d;
            if (!(!o.b(yVar, lifecycleOwner))) {
                yVar = null;
            }
            if (yVar != null) {
                m2.e("MicroMsg.Mvvm.RootProcessor", "Cannot add the same processor with different lifecycles", null);
                return;
            }
        }
        Integer numValueOf = Integer.valueOf(processor.hashCode());
        LifecycleBoundProcessor lifecycleBoundProcessor2 = new LifecycleBoundProcessor(this, lifecycleOwner, processor);
        y yVar2 = lifecycleBoundProcessor2.f182661d;
        if (yVar2.getLifecycle().b() != n.DESTROYED) {
            yVar2.getLifecycle().a(lifecycleBoundProcessor2);
        } else {
            m2.e("MicroMsg.Mvvm.RootProcessor", "attachObserver fail, lifecycle is destroyed owner:" + yVar2.hashCode() + " observer:" + lifecycleBoundProcessor2.f182662e.hashCode(), null);
        }
        concurrentHashMap.put(numValueOf, lifecycleBoundProcessor2);
    }
}
