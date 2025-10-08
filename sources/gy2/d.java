package gy2;

import android.content.Context;
import com.tencent.tinker.loader.TinkerRuntimeException;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    public static d f257034c;

    /* renamed from: a, reason: collision with root package name */
    public final Context f257035a;

    /* renamed from: b, reason: collision with root package name */
    public final i f257036b;

    public d(Context context, i iVar, c cVar) {
        this.f257035a = context;
        this.f257036b = iVar;
    }

    public static d a(Context context) {
        synchronized (d.class) {
            if (f257034c == null) {
                if (context == null) {
                    throw new TinkerRuntimeException("Context must not be null.");
                }
                f257034c = new d(context, new h(context), null);
            }
        }
        return f257034c;
    }
}
