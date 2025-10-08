package wl3;

import androidx.lifecycle.c1;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class j extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final yl3.h f393474d;

    /* renamed from: e, reason: collision with root package name */
    public final x0 f393475e;

    /* renamed from: f, reason: collision with root package name */
    public final i2 f393476f;

    /* renamed from: g, reason: collision with root package name */
    public final int f393477g;

    /* renamed from: h, reason: collision with root package name */
    public final e3 f393478h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f393479i;

    public j(yl3.h ringtoneRepository) {
        o.g(ringtoneRepository, "ringtoneRepository");
        this.f393474d = ringtoneRepository;
        this.f393475e = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        i2 i2VarA = h3.a(new a(null, 1));
        this.f393476f = i2VarA;
        this.f393477g = 10;
        this.f393478h = i2VarA;
    }

    public final void A3(ArrayList availData) {
        o.g(availData, "availData");
        this.f393479i = l.d(this.f393475e, null, null, new h(this, availData, null), 3, null);
    }
}
