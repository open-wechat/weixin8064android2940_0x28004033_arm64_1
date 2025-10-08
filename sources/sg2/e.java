package sg2;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lf0.g;
import rg2.j;
import wq4.al2;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: g */
    public static boolean f356012g;

    /* renamed from: a */
    public final al2 f356013a;

    /* renamed from: b */
    public final MMActivity f356014b;

    /* renamed from: c */
    public final Fragment f356015c;

    /* renamed from: d */
    public final int f356016d;

    /* renamed from: e */
    public final j f356017e;

    /* renamed from: f */
    public int f356018f;

    public e(al2 contextObj, MMActivity baseContext, Fragment fragment, int i16, j jVar) {
        o.g(contextObj, "contextObj");
        o.g(baseContext, "baseContext");
        this.f356013a = contextObj;
        this.f356014b = baseContext;
        this.f356015c = fragment;
        this.f356016d = i16;
        this.f356017e = jVar;
        this.f356018f = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:484:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(sg2.e r35, int r36, sf2.j5 r37, java.util.ArrayList r38, android.view.View r39, java.lang.String r40, java.lang.String r41, boolean r42, int r43, android.os.Bundle r44, sf2.j5 r45, long r46, ih2.a r48, long r49, android.content.Intent r51, java.util.List r52, int r53, java.lang.Object r54) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg2.e.b(sg2.e, int, sf2.j5, java.util.ArrayList, android.view.View, java.lang.String, java.lang.String, boolean, int, android.os.Bundle, sf2.j5, long, ih2.a, long, android.content.Intent, java.util.List, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(sg2.e r26, sf2.j5 r27, int r28, int r29, android.view.View r30, java.util.ArrayList r31, java.lang.String r32, int r33, android.os.Bundle r34, sf2.j5 r35, ih2.a r36, long r37, int r39, java.lang.Object r40) {
        /*
            Method dump skipped, instructions count: 1101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg2.e.d(sg2.e, sf2.j5, int, int, android.view.View, java.util.ArrayList, java.lang.String, int, android.os.Bundle, sf2.j5, ih2.a, long, int, java.lang.Object):void");
    }

    public final String a(Bundle bundle) {
        g gVar = new g();
        try {
            Set<String> setKeySet = bundle.keySet();
            Iterator<String> it = setKeySet != null ? setKeySet.iterator() : null;
            if (it != null) {
                while (it.hasNext()) {
                    String next = it.next();
                    gVar.s(next, bundle.get(next));
                }
            }
        } catch (Exception e16) {
            m2.s("NewEntranceViewItemClick", "bundleToString err:" + e16.getMessage(), null);
        }
        String string = gVar.toString();
        o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c(int r12, android.view.View r13, java.lang.String r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg2.e.c(int, android.view.View, java.lang.String):java.lang.String");
    }

    public /* synthetic */ e(al2 al2Var, MMActivity mMActivity, Fragment fragment, int i16, j jVar, int i17, i iVar) {
        this(al2Var, mMActivity, fragment, i16, (i17 & 16) != 0 ? null : jVar);
    }
}
