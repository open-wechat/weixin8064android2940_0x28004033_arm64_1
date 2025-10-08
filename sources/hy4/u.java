package hy4;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class u implements q {

    /* renamed from: d, reason: collision with root package name */
    public final v f265767d;

    /* renamed from: e, reason: collision with root package name */
    public final l f265768e;

    /* renamed from: f, reason: collision with root package name */
    public final nx4.c f265769f;

    /* renamed from: b, reason: collision with root package name */
    public AtomicBoolean f265765b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final Handler f265766c = new r(this, Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public final q3 f265764a = new q3("ListDataLoader$");

    public u(v vVar, l lVar, nx4.c cVar) {
        this.f265767d = vVar;
        this.f265768e = lVar;
        this.f265769f = cVar;
    }
}
