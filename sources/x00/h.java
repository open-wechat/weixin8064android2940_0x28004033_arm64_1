package x00;

import android.content.Context;
import b94.n1;
import b94.u1;
import b94.w1;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.finder_audio.FinderAudioViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.bc0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import oh5.f0;
import ph5.q0;
import vj.i9;

/* loaded from: classes9.dex */
public final class h {

    /* renamed from: a */
    public p1 f419111a;

    /* renamed from: b */
    public final n1 f419112b;

    public h() {
        n1 n1VarG0;
        ((k8) ((i9) n0.c(i9.class))).getClass();
        u1 u1VarA = w1.f13530d.a();
        if (u1VarA != null) {
            n1VarG0 = ((w1) u1VarA).g0(bc0.FinderAudio);
        } else {
            n1VarG0 = null;
        }
        this.f419112b = n1VarG0;
        ((k8) ((i9) n0.c(i9.class))).Ka();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(x00.h r9, java.lang.String r10, java.util.Map r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x00.h.a(x00.h, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object b(h hVar, p1 p1Var, Context context, Continuation continuation) {
        Object objV;
        hVar.getClass();
        boolean z16 = FinderAudioViewActivity.f128779v;
        f0 f0Var = f0.f319900a;
        return (z16 || (objV = p1Var.v(context, new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null), FinderAudioViewActivity.class, null, null, 603979776, continuation)) != uh5.a.f373049d) ? f0Var : objV;
    }

    public final Object c(p1 p1Var, String str, Map map, Continuation continuation) throws Throwable {
        m2.j("MicroMsg.FinderAudioRoute", "pushWithDefaultParams, routeName: " + str + ", params: " + map, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map == null) {
            map = q0.f327432d;
        }
        linkedHashMap.putAll(map);
        Object objN = p1Var.n(str, linkedHashMap, continuation);
        return objN == uh5.a.f373049d ? objN : f0.f319900a;
    }
}
