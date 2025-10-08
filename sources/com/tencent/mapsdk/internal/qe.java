package com.tencent.mapsdk.internal;

import android.content.Context;
import com.tencent.map.tools.Callback;
import com.tencent.mapsdk.internal.ko;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;

/* loaded from: classes11.dex */
public final class qe {
    private static void a(final Context context, final String str, final Callback<Boolean> callback) {
        ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.qe.2
            private Boolean a() throws Throwable {
                qe.a(context, str);
                return Boolean.TRUE;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() throws Throwable {
                qe.a(context, str);
                return Boolean.TRUE;
            }
        }).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) (callback != null ? new ko.a<Boolean>() { // from class: com.tencent.mapsdk.internal.qe.1
            private void a(Boolean bool) {
                callback.callback(bool);
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* bridge */ /* synthetic */ void callback(Object obj) {
                callback.callback((Boolean) obj);
            }
        } : null));
    }

    private static void b(Context context, String str) throws Throwable {
        if (context == null) {
            return;
        }
        String strA = mz.a(context, (TencentMapOptions) null).a(str);
        my myVarA = my.a(context);
        a(myVarA);
        int iB = hn.b(hn.n(), myVarA.a(er.f30824e));
        mv mvVarA = mx.a(context, str);
        mw.b(mvVarA, strA);
        mw.a(context, mvVarA, strA, ep.f30794a);
        if (iB > 0) {
            myVarA.a(er.f30824e, hn.n());
        }
    }

    private static void c(Context context, String str) throws Throwable {
        if (context == null) {
            return;
        }
        String strA = mz.a(context, (TencentMapOptions) null).a(str);
        mv mvVarA = mx.a(context, str);
        mw.c(mvVarA, strA);
        mw.d(mvVarA, strA);
        mw.a(context, mvVarA, strA, ep.f30797d);
        mw.a(context, mvVarA, strA, ep.f30795b);
        mw.a(context, mvVarA, strA, ep.f30796c);
        mw.a(context, mvVarA, strA, ep.f30798e);
        mw.a(context, mvVarA, strA, ep.f30799f);
        mw.a(context, mvVarA, strA, ep.f30800g);
        mw.a(context, mvVarA, strA, ep.f30801h);
    }

    public static void a(mv mvVar) {
        if (hn.b(mvVar.a(er.f30824e), "4.0.9.1") < 0) {
            mvVar.a(new String[]{er.f30836q, er.f30838s});
        }
    }

    public static void a(Context context, String str) throws Throwable {
        if (context == null) {
            return;
        }
        String strA = mz.a(context, (TencentMapOptions) null).a(str);
        my myVarA = my.a(context);
        a(myVarA);
        int iB = hn.b(hn.n(), myVarA.a(er.f30824e));
        mv mvVarA = mx.a(context, str);
        mw.a(mvVarA, strA);
        mw.a(context, mvVarA, strA, ep.f30794a);
        mw.a(context, mvVarA, strA, ep.f30797d);
        mw.a(context, mvVarA, strA, ep.f30795b);
        mw.a(context, mvVarA, strA, ep.f30796c);
        mw.a(context, mvVarA, strA, ep.f30798e);
        mw.a(context, mvVarA, strA, ep.f30799f);
        mw.a(context, mvVarA, strA, ep.f30800g);
        mw.a(context, mvVarA, strA, ep.f30801h);
        if (iB > 0) {
            myVarA.a(er.f30824e, hn.n());
        }
    }
}
