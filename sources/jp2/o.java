package jp2;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes9.dex */
public final class o extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f281740d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f281741e;

    /* renamed from: f, reason: collision with root package name */
    public int f281742f;

    /* renamed from: g, reason: collision with root package name */
    public final List f281743g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f281744h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, String tag) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f281740d = tag;
        this.f281741e = new AtomicInteger(0);
        setOrientation(0);
        this.f281743g = new ArrayList();
        this.f281744h = new LinkedHashMap();
    }

    public final Integer a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return Integer.valueOf(Color.parseColor(d(str)));
        } catch (Throwable th6) {
            m2.n(this.f281740d, th6, "", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x028b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(gf5.k4 r17, int r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jp2.o.b(gf5.k4, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c() {
        removeAllViews();
        this.f281742f = 0;
        ((ArrayList) this.f281743g).clear();
        Map map = this.f281744h;
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            o2.a((q2) ((Map.Entry) it.next()).getValue(), null, 1, null);
        }
        ((LinkedHashMap) map).clear();
    }

    public final String d(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() != 9) {
            return str;
        }
        char cCharAt = str.charAt(0);
        String strSubstring = str.substring(1, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(3, 5);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(5, 7);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(7, 9);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3;
    }

    @Override // android.view.View
    public final String getTag() {
        return this.f281740d;
    }
}
