package fi2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: a */
    public final Context f229557a;

    /* renamed from: b */
    public final int f229558b;

    /* renamed from: c */
    public final ci2.c f229559c;

    /* renamed from: d */
    public int f229560d;

    public o(Context context, int i16, ci2.c cVar) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f229557a = context;
        this.f229558b = i16;
        this.f229559c = cVar;
        this.f229560d = -1;
    }

    public final String a(Bundle bundle) {
        lf0.g gVar = new lf0.g();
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
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(int r17, android.view.View r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi2.o.b(int, android.view.View, java.lang.String):java.lang.String");
    }
}
