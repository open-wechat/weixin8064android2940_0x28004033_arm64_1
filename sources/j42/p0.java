package j42;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f276633d = new p0();

    public p0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        try {
            InputStream inputStreamOpen = a3.f181960a.getAssets().open("email/WCFinderStringHighlightToolTopHost.txt");
            kotlin.jvm.internal.o.f(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                ArrayList arrayList = new ArrayList();
                ai5.v.a(bufferedReader, new ai5.u(arrayList));
                ai5.b.a(bufferedReader, null);
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(wk5.n0.q0((String) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    if (((String) next).length() > 0) {
                        arrayList3.add(next);
                    }
                }
                return ph5.n0.V0(arrayList3);
            } finally {
            }
        } catch (Exception e16) {
            m2.e("Finder.FinderStringExt", "load tld file error", e16);
            return ph5.r0.f327433d;
        }
    }
}
