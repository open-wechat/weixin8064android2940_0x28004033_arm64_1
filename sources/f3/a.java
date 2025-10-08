package f3;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.o;
import ph5.d0;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f225742a = new a();

    public final Object a(d3.d localeList) {
        o.g(localeList, "localeList");
        ArrayList arrayList = new ArrayList(d0.q(localeList, 10));
        Iterator it = localeList.iterator();
        while (it.hasNext()) {
            d3.b bVar = (d3.b) it.next();
            o.g(bVar, "<this>");
            arrayList.add(((d3.a) bVar.f207648a).f207647a);
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Locale[] localeArr = (Locale[]) array;
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(e3.f textPaint, d3.d localeList) {
        o.g(textPaint, "textPaint");
        o.g(localeList, "localeList");
        ArrayList arrayList = new ArrayList(d0.q(localeList, 10));
        Iterator it = localeList.iterator();
        while (it.hasNext()) {
            d3.b bVar = (d3.b) it.next();
            o.g(bVar, "<this>");
            arrayList.add(((d3.a) bVar.f207648a).f207647a);
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Locale[] localeArr = (Locale[]) array;
        textPaint.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
