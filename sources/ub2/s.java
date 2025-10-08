package ub2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.style.ImageSpan;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.h0;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import qb2.fd;
import ud2.j1;
import ud2.l1;
import ud2.m1;
import vn.q1;
import wq4.a16;
import zd2.b2;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a */
    public static final s f371850a = new s();

    /* JADX WARN: Removed duplicated region for block: B:168:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(tb2.e r24, android.view.View r25, qb2.fd r26, java.lang.String r27, boolean r28) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 792
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ub2.s.a(tb2.e, android.view.View, qb2.fd, java.lang.String, boolean):void");
    }

    public final ImageSpan b(tb2.e liveBuContext, fd finderLiveMsg) {
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        kotlin.jvm.internal.o.g(finderLiveMsg, "finderLiveMsg");
        if (finderLiveMsg.o() != 7) {
            return null;
        }
        h0 h0Var = new h0();
        a16 a16VarI3 = ((b2) liveBuContext.a(b2.class)).I3();
        String string = a16VarI3 != null ? a16VarI3.getString(1) : null;
        h0Var.f292782d = string;
        if (string == null || string.length() == 0) {
            return null;
        }
        int i16 = m1.f372307m;
        r rVar = new r(h0Var);
        j1 j1Var = new j1();
        rVar.invoke(j1Var);
        int i17 = j1Var.f372293b;
        int i18 = j1Var.f372294c + i17 + j1Var.f372295d;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUrlDrawableSpan$Config", "createPlaceHolderDrawable", "()Landroid/graphics/drawable/BitmapDrawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUrlDrawableSpan$Config", "createPlaceHolderDrawable", "()Landroid/graphics/drawable/BitmapDrawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(a3.f181960a.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, i18, j1Var.f372293b);
        m1 m1Var = new m1(bitmapDrawable);
        m1Var.f372309i = j1Var;
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(m1Var.f372309i.f372292a, f40.f119622f), p1Var.h(o1.f319025d));
        l1 l1Var = new l1(m1Var);
        cVarB.getClass();
        cVarB.f247285d = l1Var;
        cVarB.a();
        int i19 = j1Var.f372293b;
        ud2.c.b(m1Var, bitmapDrawable, new q1(j1Var.f372294c + i19 + j1Var.f372295d, i19), 0, 4, null);
        m1Var.f372192g = 0;
        return m1Var;
    }
}
