package jd2;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import kotlin.jvm.internal.o;
import ma5.g;
import rb2.n2;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f279352a = new d();

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(d dVar, Context context, String str, int i16, long j16, long j17, String userName, l lVar, int i17, Object obj) {
        l lVar2 = (i17 & 64) != 0 ? null : lVar;
        dVar.getClass();
        o.g(context, "context");
        o.g(userName, "userName");
        g gVarJ = new n2(str, i16, System.currentTimeMillis(), j16, j17, userName, null, 64, null).j();
        gVarJ.K(new c(lVar2));
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
    }
}
