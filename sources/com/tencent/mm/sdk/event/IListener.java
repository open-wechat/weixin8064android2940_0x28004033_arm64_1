package com.tencent.mm.sdk.event;

import androidx.lifecycle.l0;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.i2;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class IListener<T extends IEvent> implements x {
    protected int __eventId;
    private final y lifecycleOwner;
    private z55.b mCallbackProperty;
    private final int priority;

    public IListener(y yVar) {
        this(yVar, 0);
    }

    public static /* synthetic */ void b(IListener iListener) {
        if (iListener.lifecycleOwner.getLifecycle().b() != androidx.lifecycle.n.DESTROYED) {
            iListener.lifecycleOwner.getLifecycle().a(iListener);
        } else {
            iListener.onLifecycleDestroy();
        }
    }

    public int __getEventID() {
        if (this.__eventId == 0) {
            System.currentTimeMillis();
            Type genericSuperclass = getClass().getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                genericSuperclass = getClass().getSuperclass().getGenericSuperclass();
            }
            this.__eventId = ((Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]).getName().hashCode();
            System.currentTimeMillis();
        }
        return this.__eventId;
    }

    public synchronized void alive() {
        if (this.mCallbackProperty == null) {
            i2.b(this);
            this.mCallbackProperty = d.f181880d.a(this);
        }
        if (!(this.lifecycleOwner.getLifecycle() instanceof et4.a)) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.sdk.event.IListener$$a
                @Override // java.lang.Runnable
                public final void run() {
                    IListener.b(this.f181877d);
                }
            });
        } else if (this.lifecycleOwner.getLifecycle().b() != androidx.lifecycle.n.DESTROYED) {
            this.lifecycleOwner.getLifecycle().a(this);
        } else {
            onLifecycleDestroy();
        }
    }

    public abstract boolean callback(T t16);

    public synchronized void dead() {
        z55.b bVar = this.mCallbackProperty;
        if (bVar != null) {
            i2.c((IListener) bVar.f442009e);
            this.mCallbackProperty.dead();
            this.mCallbackProperty = null;
        }
        if (this.lifecycleOwner.getLifecycle() instanceof et4.a) {
            this.lifecycleOwner.getLifecycle().c(this);
        } else {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.sdk.event.IListener$$b
                @Override // java.lang.Runnable
                public final void run() {
                    IListener iListener = this.f181878d;
                    iListener.lifecycleOwner.getLifecycle().c(iListener);
                }
            });
        }
    }

    int getPriority() {
        return this.priority;
    }

    @l0(androidx.lifecycle.m.ON_DESTROY)
    public void onLifecycleDestroy() {
        z55.b bVar = this.mCallbackProperty;
        if (bVar != null) {
            i2.c((IListener) bVar.f442009e);
            this.mCallbackProperty.dead();
            this.mCallbackProperty = null;
        }
    }

    public IListener(y yVar, int i16) {
        this.__eventId = 0;
        this.lifecycleOwner = yVar;
        this.priority = i16;
    }
}
