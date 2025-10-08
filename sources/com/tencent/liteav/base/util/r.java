package com.tencent.liteav.base.util;

import android.text.TextUtils;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
public final class r<T> {

    /* renamed from: a */
    private T f27996a;

    /* renamed from: b */
    private Callable<T> f27997b;

    public r(Callable<T> callable) {
        this.f27997b = callable;
    }

    public final void a(T t16) {
        synchronized (this) {
            this.f27996a = t16;
        }
    }

    public final T a() {
        T t16 = this.f27996a;
        if (t16 instanceof String) {
            if (!TextUtils.isEmpty((CharSequence) t16)) {
                return this.f27996a;
            }
        } else if (t16 != null) {
            return t16;
        }
        synchronized (this) {
            T t17 = this.f27996a;
            if (t17 instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) t17)) {
                    return this.f27996a;
                }
            } else if (t17 != null) {
                return t17;
            }
            try {
                this.f27996a = this.f27997b.call();
            } catch (Exception e16) {
                LiteavLog.e("Stash", "Get value failed. msg:" + e16.getMessage());
            }
            return this.f27996a;
        }
    }
}
