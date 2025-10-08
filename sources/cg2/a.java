package cg2;

import android.graphics.Rect;
import android.view.View;
import b32.i1;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import pp2.f5;
import to2.c0;
import wq4.i52;
import x52.nl;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f23645a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f23646b;

    static {
        nl nlVar = nl.f420402a;
        f23646b = ((Number) ((g) ((n) nl.Y1).getValue()).p()).intValue() == 0;
    }

    public final boolean a(String invokeSource, i52 i52Var, int i16) {
        o.g(invokeSource, "invokeSource");
        if (((c0) ((i1) u.f207372a.e(f5.class).c(i1.class))).A3()) {
            return true;
        }
        if (i16 != -1) {
            if (i16 == 9500001 || i16 == 9500002 || i16 == 9500004 || i16 == 9500003) {
                return true;
            }
        }
        if (!(i52Var != null && i52Var.getInteger(0) == 88889)) {
            return true;
        }
        m2.s(invokeSource, "canLoadNearbyCityFeeds FINDER_LIVE_SQUARE_TAB_NEARBY_CITY", null);
        return false;
    }

    public final boolean b(int i16, View view, float f16) {
        o.g(view, "view");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return (((float) rect.height()) * 1.0f) / ((float) view.getHeight()) < f16 || (((float) rect.width()) * 1.0f) / ((float) view.getWidth()) < f16;
    }
}
