package ot4;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class b implements Future {

    /* renamed from: d, reason: collision with root package name */
    public final String f322357d;

    /* renamed from: e, reason: collision with root package name */
    public final Future f322358e;

    public b(String str) {
        this.f322357d = str;
        this.f322358e = null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            Future future = this.f322358e;
            return future != null ? (String) future.get() : this.f322357d;
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        String str;
        try {
            Future future = this.f322358e;
            str = future != null ? (String) future.get() : this.f322357d;
        } catch (InterruptedException | ExecutionException unused) {
            str = null;
        }
        return String.valueOf(str);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) {
        try {
            Future future = this.f322358e;
            return future != null ? (String) future.get() : this.f322357d;
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    public b(Future future) {
        this.f322357d = null;
        this.f322358e = future;
    }
}
