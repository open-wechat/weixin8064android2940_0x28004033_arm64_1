package com.tencent.mm.smiley;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.tencent.mm.emoji.decode.MMGIFJNIFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.SmileyInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class s1 {

    /* renamed from: n */
    public static s1 f182885n;

    /* renamed from: o */
    public static boolean f182886o;

    /* renamed from: a */
    public final String[] f182893a;

    /* renamed from: b */
    public final String[] f182894b;

    /* renamed from: c */
    public final String[] f182895c;

    /* renamed from: d */
    public final String[] f182896d;

    /* renamed from: e */
    public final String[] f182897e;

    /* renamed from: f */
    public final String[] f182898f;

    /* renamed from: g */
    public ArrayList f182899g = new ArrayList();

    /* renamed from: h */
    public final HashMap f182900h = new HashMap();

    /* renamed from: i */
    public final HashMap f182901i = new HashMap();

    /* renamed from: j */
    public boolean f182902j = true;

    /* renamed from: k */
    public l1 f182903k = new l1();

    /* renamed from: l */
    public final boolean f182904l = true;

    /* renamed from: m */
    public static final m1 f182884m = new m1(null);

    /* renamed from: p */
    public static final String f182887p = vj0.b.h() + "emoji/newemoji/";

    /* renamed from: q */
    public static final String f182888q = vj0.b.h() + "emoji/qqemoji/";

    /* renamed from: r */
    public static final String f182889r = "assets:///newemoji/";

    /* renamed from: s */
    public static final String f182890s = "assets:///emoji/qqemoji/";

    /* renamed from: t */
    public static final String f182891t = "config.conf";

    /* renamed from: u */
    public static final String f182892u = "newemoji-config.xml";

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public s1(android.content.Context r19, kotlin.jvm.internal.i r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.s1.<init>(android.content.Context, kotlin.jvm.internal.i):void");
    }

    public static final s1 a() {
        return f182884m.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable b(java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.s1.b(java.lang.String):android.graphics.drawable.Drawable");
    }

    public final Drawable c(int i16) throws Throwable {
        String str = i16 + ".wxam";
        bq.q.f17332a.getClass();
        Bitmap bitmapC = bq.q.f17333b.c(str);
        if (bitmapC == null) {
            byte[] bArrO = w6.O("assets:///emoji/qqemoji/" + str, 0, -1);
            MMGIFJNIFactory.Companion companion = MMGIFJNIFactory.INSTANCE;
            boolean z16 = this.f182904l;
            bitmapC = companion.decodeThumb(bArrO, str, z16);
            if (bitmapC == null) {
                m2.e("MicroMsg.QQSmileyManager", "qqemoji decoder error", null);
            } else {
                bq.q.f17332a.getClass();
                bq.q.f17333b.e(str, z16, bitmapC);
            }
        }
        return new BitmapDrawable(a3.f181960a.getResources(), bitmapC);
    }

    public final g1 d(CharSequence charSequence, int i16) {
        if (x8.J0(charSequence)) {
            return null;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        this.f182903k.b(charSequence, i16, -1, new p1(i16, h0Var));
        return (g1) h0Var.f292782d;
    }

    public final Drawable e(g1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        int i16 = item.f182776a;
        return i16 >= 0 ? c(i16) : b(item.f182779d);
    }

    public final SmileyInfo f(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        SmileyInfo smileyInfo = (SmileyInfo) this.f182900h.get(key);
        if (smileyInfo == null) {
            smileyInfo = (SmileyInfo) this.f182901i.get(key);
        }
        if (smileyInfo != null) {
            return smileyInfo;
        }
        m2.j("MicroMsg.QQSmileyManager", "getSmileyInfo failed. smiley map no contains key:%s", wk5.i0.r(key, "\\", "\\\\", false));
        return null;
    }

    public final synchronized void g(boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f182903k = new l1();
        Collection<SmileyInfo> collectionValues = this.f182900h.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (SmileyInfo smileyInfo : collectionValues) {
            l1 l1Var = this.f182903k;
            int i16 = smileyInfo.field_position;
            String field_key = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key, "field_key");
            String field_key2 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key2, "field_key");
            l1Var.a(new g1(i16, field_key, field_key2, smileyInfo.field_fileName));
            l1 l1Var2 = this.f182903k;
            int i17 = smileyInfo.field_position;
            String field_key3 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key3, "field_key");
            String field_qqValue = smileyInfo.field_qqValue;
            kotlin.jvm.internal.o.f(field_qqValue, "field_qqValue");
            l1Var2.a(new g1(i17, field_key3, field_qqValue, smileyInfo.field_fileName));
            l1 l1Var3 = this.f182903k;
            int i18 = smileyInfo.field_position;
            String field_key4 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key4, "field_key");
            String field_cnValue = smileyInfo.field_cnValue;
            kotlin.jvm.internal.o.f(field_cnValue, "field_cnValue");
            l1Var3.a(new g1(i18, field_key4, field_cnValue, smileyInfo.field_fileName));
            l1 l1Var4 = this.f182903k;
            int i19 = smileyInfo.field_position;
            String field_key5 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key5, "field_key");
            String field_twValue = smileyInfo.field_twValue;
            kotlin.jvm.internal.o.f(field_twValue, "field_twValue");
            l1Var4.a(new g1(i19, field_key5, field_twValue, smileyInfo.field_fileName));
            l1 l1Var5 = this.f182903k;
            int i26 = smileyInfo.field_position;
            String field_key6 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key6, "field_key");
            String field_enValue = smileyInfo.field_enValue;
            kotlin.jvm.internal.o.f(field_enValue, "field_enValue");
            l1Var5.a(new g1(i26, field_key6, field_enValue, smileyInfo.field_fileName));
            l1 l1Var6 = this.f182903k;
            int i27 = smileyInfo.field_position;
            String field_key7 = smileyInfo.field_key;
            kotlin.jvm.internal.o.f(field_key7, "field_key");
            String field_thValue = smileyInfo.field_thValue;
            kotlin.jvm.internal.o.f(field_thValue, "field_thValue");
            l1Var6.a(new g1(i27, field_key7, field_thValue, smileyInfo.field_fileName));
        }
        this.f182901i.clear();
        if (!z16) {
            bq.q.f17332a.getClass();
            bq.q.f17333b.a(this.f182904l);
        }
        StringBuilder sb6 = new StringBuilder();
        String str = f182887p;
        sb6.append(str);
        String str2 = f182891t;
        sb6.append(str2);
        int iD = lq.t.d(sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        String str3 = f182889r;
        sb7.append(str3);
        sb7.append(str2);
        int iD2 = lq.t.d(sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append(str);
        String str4 = f182892u;
        sb8.append(str4);
        String string = sb8.toString();
        String str5 = str3 + str4;
        m2.j("MicroMsg.QQSmileyManager", "updateSmiley: local:%s, asset:%s", Integer.valueOf(iD), Integer.valueOf(iD2));
        if (iD <= 0 || iD < iD2 || !w6.k(string)) {
            this.f182899g = new ArrayList();
        } else {
            this.f182902j = false;
            ArrayList arrayListC = lq.t.c(new r6(string));
            this.f182899g = arrayListC;
            m2.j("MicroMsg.QQSmileyManager", "updateSmiley: local size: %s", Integer.valueOf(arrayListC.size()));
        }
        if (this.f182899g.size() <= 0) {
            this.f182902j = true;
            ArrayList arrayListC2 = lq.t.c(new r6(str5));
            this.f182899g = arrayListC2;
            m2.j("MicroMsg.QQSmileyManager", "updateSmiley: asset size: %s", Integer.valueOf(arrayListC2.size()));
        }
        for (SmileyInfo smileyInfo2 : this.f182899g) {
            HashMap map = this.f182901i;
            String field_key8 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key8, "field_key");
            map.put(field_key8, smileyInfo2);
            l1 l1Var7 = this.f182903k;
            int i28 = smileyInfo2.field_position;
            String field_key9 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key9, "field_key");
            String field_key10 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key10, "field_key");
            l1Var7.a(new g1(i28, field_key9, field_key10, smileyInfo2.field_fileName));
            l1 l1Var8 = this.f182903k;
            int i29 = smileyInfo2.field_position;
            String field_key11 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key11, "field_key");
            String field_qqValue2 = smileyInfo2.field_qqValue;
            kotlin.jvm.internal.o.f(field_qqValue2, "field_qqValue");
            l1Var8.a(new g1(i29, field_key11, field_qqValue2, smileyInfo2.field_fileName));
            l1 l1Var9 = this.f182903k;
            int i36 = smileyInfo2.field_position;
            String field_key12 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key12, "field_key");
            String field_cnValue2 = smileyInfo2.field_cnValue;
            kotlin.jvm.internal.o.f(field_cnValue2, "field_cnValue");
            l1Var9.a(new g1(i36, field_key12, field_cnValue2, smileyInfo2.field_fileName));
            l1 l1Var10 = this.f182903k;
            int i37 = smileyInfo2.field_position;
            String field_key13 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key13, "field_key");
            String field_twValue2 = smileyInfo2.field_twValue;
            kotlin.jvm.internal.o.f(field_twValue2, "field_twValue");
            l1Var10.a(new g1(i37, field_key13, field_twValue2, smileyInfo2.field_fileName));
            l1 l1Var11 = this.f182903k;
            int i38 = smileyInfo2.field_position;
            String field_key14 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key14, "field_key");
            String field_enValue2 = smileyInfo2.field_enValue;
            kotlin.jvm.internal.o.f(field_enValue2, "field_enValue");
            l1Var11.a(new g1(i38, field_key14, field_enValue2, smileyInfo2.field_fileName));
            l1 l1Var12 = this.f182903k;
            int i39 = smileyInfo2.field_position;
            String field_key15 = smileyInfo2.field_key;
            kotlin.jvm.internal.o.f(field_key15, "field_key");
            String field_thValue2 = smileyInfo2.field_thValue;
            kotlin.jvm.internal.o.f(field_thValue2, "field_thValue");
            l1Var12.a(new g1(i39, field_key15, field_thValue2, smileyInfo2.field_fileName));
        }
        m2.j("MicroMsg.QQSmileyManager", "updateSmiley end use time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
