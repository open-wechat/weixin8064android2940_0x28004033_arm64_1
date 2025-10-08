package kj1;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.repairer.config.global.RepairerConfigHotWordLoadChange;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mh4.i2;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import sb0.a2;
import tb0.v0;

@cv4.b
/* loaded from: classes7.dex */
public class y extends bv4.w implements x {

    /* renamed from: g */
    public static final List f290553g = new ArrayList();

    /* renamed from: h */
    public static final int[] f290554h = {3, 3, 3, 3, 3, 3, 3, 3, 6, 6, 6, 6, 6, 6, 6, 6};

    /* renamed from: i */
    public static final HashMap f290555i = new HashMap();

    /* renamed from: m */
    public static long f290556m = 0;

    /* renamed from: n */
    public static final int[] f290557n;

    /* renamed from: d */
    public final a f290558d = new a();

    /* renamed from: e */
    public Pair f290559e = new Pair("", new w());

    /* renamed from: f */
    public boolean f290560f = false;

    static {
        String[] strArr = {"(|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\u201c(.{2,36}?)\u201d(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\u3010(.{2,36}?)\u3011(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\\[(.{2,36}?)\\](\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\\((.{2,36}?)\\)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\uff08(.{2,36}?)\uff09(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\"(.{2,36}?)\"(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?\u300c(.{2,36}?)\u300d(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)( )?'(.{2,36}?)'(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\u201c(.{2,36}?)\u201d", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\"(.{2,36}?)\"", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\u3010(.{2,36}?)\u3011", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\\[(.{2,36}?)\\]", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\\((.{2,36}?)\\)", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\uff08(.{2,36}?)\uff09", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?\u300c(.{2,36}?)\u300d", "(\u641c\u7d22\u5e76\u5173\u6ce8|\u641c\u7d22\u5173\u6ce8|\u641c\u7d22|\u641c\u4e00\u641c|\u641c\u4e00\u4e0b|\u5173\u6ce8\u4e00\u4e0b|\u5173\u6ce8|\u8fdb\u5165|\u6253\u5f00|\u524d\u5f80|\u767b\u5f55|\u767b\u9646|\u8fdb)(\u5fae\u4fe1)?(\u5b98\u65b9)?(\u516c\u4f17\u53f7|\u5c0f\u7a0b\u5e8f|\u89c6\u9891\u53f7|\u516c\u4f17\u670d\u52a1\u5e73\u53f0|\u516c\u4f17\u5e73\u53f0)( )?'(.{2,36}?)'"};
        for (int i16 = 0; i16 < 16; i16++) {
            f290553g.add(Pattern.compile(strArr[i16]));
        }
        f290557n = new int[]{64};
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0027, code lost:
    
        r3 = new java.util.Properties();
        r3.load(new kj1.t(r2));
        r3 = java.lang.Integer.parseInt(r3.getProperty(com.google.android.gms.dynamite.ProviderConstants.API_COLNAME_FEATURE_VERSION, java.lang.String.valueOf(1)).trim());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0048, code lost:
    
        r2.close();
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Fa(java.lang.String r6, boolean r7) throws java.io.IOException {
        /*
            int r0 = kj1.v.c()
            r1 = -1
            java.util.zip.ZipInputStream r2 = new java.util.zip.ZipInputStream     // Catch: java.io.IOException -> L5b
            java.io.InputStream r3 = com.tencent.mm.vfs.w6.F(r6)     // Catch: java.io.IOException -> L5b
            r2.<init>(r3)     // Catch: java.io.IOException -> L5b
        Le:
            java.util.zip.ZipEntry r3 = r2.getNextEntry()     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto L4d
            java.lang.String r4 = "config.conf"
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L51
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L51
            if (r4 == 0) goto Le
            boolean r3 = r3.isDirectory()     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto L27
            goto Le
        L27:
            java.util.Properties r3 = new java.util.Properties     // Catch: java.lang.Throwable -> L51
            r3.<init>()     // Catch: java.lang.Throwable -> L51
            kj1.t r4 = new kj1.t     // Catch: java.lang.Throwable -> L51
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L51
            r3.load(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "version"
            r5 = 1
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r3.getProperty(r4, r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r3.trim()     // Catch: java.lang.Throwable -> L51
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L51
            r2.close()     // Catch: java.io.IOException -> L5b
            r1 = r3
            goto L73
        L4d:
            r2.close()     // Catch: java.io.IOException -> L5b
            goto L73
        L51:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L56
            goto L5a
        L56:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch: java.io.IOException -> L5b
        L5a:
            throw r3     // Catch: java.io.IOException -> L5b
        L5b:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "unzip fail, zipFilePath = "
            r3.<init>(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "MicroMsg.HotWordSearchUtil"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r2, r3, r4)
        L73:
            java.lang.String r2 = "MicroMsg.Box.PluginBox"
            if (r1 >= r0) goto L8c
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            java.lang.String r7 = "[updateWordBankRes] currVersion=%s, recvVersion: %d, pass"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r6)
            goto Lab
        L8c:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r0}
            java.lang.String r0 = "[updateWordBankRes] currVersion=%s, recvVersion: %d, start to update"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r7)
            rd5.u0 r7 = rd5.t0.f344539d
            kj1.z r0 = new kj1.z
            r0.<init>(r6)
            java.lang.String r6 = "box.HotWordSearchModel"
            rd5.t0 r7 = (rd5.t0) r7
            r7.h(r0, r6)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kj1.y.Fa(java.lang.String, boolean):void");
    }

    public static String ga() {
        return new r6(new r6(o1.f(2).l()).r(), "flight.txt").o();
    }

    public String Ba() {
        AtomicBoolean atomicBoolean = v.f290533a;
        return v.c() + "_" + v.f290539g;
    }

    public void Ca() {
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_flight_num_flag, 0) == 0) {
            return;
        }
        ((t0) t0.f344539d).h(new a0(this), "Box.LoadFlightNumberAsync");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kj1.w aa(java.lang.String r11) {
        /*
            r10 = this;
            kj1.w r0 = new kj1.w
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.regex.Pattern r3 = lj1.b.f298332a
            java.util.regex.Matcher r3 = r3.matcher(r11)
            boolean r4 = r3.find()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L3e
            java.lang.String r3 = r3.group()
            int r4 = r3.length()
            r7 = 15
            if (r4 > r7) goto L3e
            int r3 = r3.length()
            r4 = 13
            if (r3 < r4) goto L3e
            java.lang.String r3 = "$Express$"
            r1.add(r3)
            java.lang.String r4 = "2"
            r2.add(r4)
            r4 = 2
            r7 = r5
            goto L42
        L3e:
            java.lang.String r3 = ""
            r4 = -1
            r7 = r6
        L42:
            java.lang.String r8 = r10.sa(r11)
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r9 != 0) goto L58
            r1.add(r8)
            if (r7 != 0) goto L53
            r4 = 3
            r3 = r8
        L53:
            java.lang.String r8 = "3"
            r2.add(r8)
        L58:
            java.util.LinkedList r11 = kj1.v.f(r11)
            kj1.b0 r8 = new kj1.b0
            r8.<init>(r10)
            java.util.Collections.sort(r11, r8)
            java.util.Iterator r8 = r11.iterator()
        L68:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L7f
            java.lang.Object r9 = r8.next()
            wq4.bz6 r9 = (wq4.bz6) r9
            java.lang.String r9 = r9.f396010d
            r1.add(r9)
            java.lang.String r9 = "1"
            r2.add(r9)
            goto L68
        L7f:
            int r8 = r11.size()
            if (r8 <= 0) goto L90
            if (r7 != 0) goto L90
            java.lang.Object r11 = r11.get(r6)
            wq4.bz6 r11 = (wq4.bz6) r11
            java.lang.String r3 = r11.f396010d
            goto L91
        L90:
            r5 = r4
        L91:
            java.lang.String r11 = "|"
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.x8.c1(r1, r11)
            r0.f290550c = r1
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.x8.c1(r2, r11)
            r0.f290551d = r11
            r0.f290548a = r3
            r0.f290549b = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kj1.y.aa(java.lang.String):kj1.w");
    }

    public String da(String str) throws JSONException {
        w wVarFa = fa(str);
        return wVarFa == null ? "" : wVarFa.f290548a;
    }

    public w fa(final String str) throws JSONException {
        int i16;
        Pair pair = this.f290559e;
        if (pair != null && ((String) pair.first).equals(str)) {
            return (w) this.f290559e.second;
        }
        ((a2) ((v0) n0.c(v0.class))).getClass();
        final JSONObject jSONObjectD = i2.d("chatSearchPattern");
        try {
            i16 = jSONObjectD.getInt("timeout");
        } catch (Exception unused) {
            i16 = 300;
        }
        final AtomicReference atomicReference = new AtomicReference();
        rd5.f fVarO = ((t0) t0.f344539d).o("PluginBox.checkFirstHotWord");
        try {
            fVarO.submit(new Runnable() { // from class: kj1.y$$a
                /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
                
                    r1 = new android.util.Pair(r11.replace("$keyword", r12), java.lang.Integer.valueOf(r10.getInt("pattern_type")));
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 343
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kj1.y$$a.run():void");
                }
            }).get(i16, TimeUnit.MILLISECONDS);
            fVarO.shutdown();
            this.f290559e = new Pair(((w) atomicReference.get()).f290548a, (w) atomicReference.get());
            return (w) atomicReference.get();
        } catch (Exception unused2) {
            fVarO.shutdown();
            return null;
        } catch (Throwable th6) {
            fVarO.shutdown();
            throw th6;
        }
    }

    public String ma(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (!"$Express$".equals(str)) {
            return str;
        }
        ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) n0.c(mh4.t0.class))).getClass();
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(" { \"exposedWords\": { \"express\": { \"zh_CN\": \"\u67e5\u5feb\u9012\", \"zh_HK\": \"\u67e5\u5feb\u905e\", \"zh_TW\": \"\u67e5\u5feb\u905e\", \"en\": \"express\" } } }").optJSONObject("exposedWords");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("express")) != null) {
                String strD = k2.d();
                String strOptString = jSONObjectOptJSONObject.optString(strD);
                return (!TextUtils.isEmpty(strOptString) || TextUtils.equals(strD, "en")) ? strOptString : jSONObjectOptJSONObject.optString("en");
            }
            return "";
        } catch (Throwable th6) {
            m2.n("MicroMsg.WebSearch.PluginWebSearch", th6, "getExposedWord:%s", "express");
            return "";
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        Ca();
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigHotWordLoadChange()) == 0) {
            ((t0) t0.f344539d).h(v.f290545m, "box.HotWordSearchModel");
        }
        r4 r4VarM = r4.M("MicroMsg.Box.PluginBox");
        long jP = r4VarM.p("last_check_res_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAbs = Math.abs(jCurrentTimeMillis - jP);
        if (jAbs < 86400000) {
            m2.j("MicroMsg.Box.PluginBox", "manualCheckRes return lastCheckTime %d, current %d, gap %d", Long.valueOf(jP), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jAbs));
            return;
        }
        r4VarM.y("last_check_res_time", jCurrentTimeMillis);
        m2.j("MicroMsg.Box.PluginBox", "manualCheckRes", null);
        x3.i(new c0(this), 3000L);
    }

    public final String sa(String str) {
        boolean z16;
        if (!(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_hotword_tmp_match_outshow_switch, 0) == 1)) {
            return null;
        }
        HashMap map = f290555i;
        if (map.containsKey(str)) {
            m2.j("MicroMsg.Box.PluginBox", " getHotWordHighPriority text = %s, hit = %s.", str, map.get(str));
            return (String) map.get(str);
        }
        if (map.size() > 32 || f290556m > 500) {
            map.clear();
            f290556m = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            List list = f290553g;
            if (i16 >= ((ArrayList) list).size()) {
                break;
            }
            Pattern pattern = (Pattern) ((ArrayList) list).get(i16);
            int i17 = f290554h[i16];
            Matcher matcher = pattern.matcher(str);
            if (matcher.find() && i17 <= matcher.groupCount()) {
                String strGroup = matcher.group(i17);
                if (!x8.K0(strGroup) && !arrayList.contains(strGroup)) {
                    int i18 = 0;
                    while (true) {
                        if (i18 >= arrayList.size()) {
                            z16 = false;
                            break;
                        }
                        String str2 = (String) arrayList.get(i18);
                        if (!x8.K0(str2) && str2.contains(strGroup)) {
                            z16 = true;
                            break;
                        }
                        i18++;
                    }
                    if (z16) {
                        arrayList.remove(i18);
                        arrayList.add(i18, strGroup);
                    } else {
                        arrayList.add(strGroup);
                    }
                }
            }
            i16++;
        }
        m2.j("MicroMsg.Box.PluginBox", "getHotWordHighPriority time = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        if (arrayList.size() < 1 || x8.K0((String) arrayList.get(0))) {
            return null;
        }
        f290556m += ((String) arrayList.get(0)).length();
        map.put(str, (String) arrayList.get(0));
        return (String) arrayList.get(0);
    }

    public String ya(String str, String str2) {
        if ("$Express$".equals(str)) {
            Matcher matcher = lj1.b.f298332a.matcher(str2);
            if (matcher.find()) {
                String strGroup = matcher.group();
                if (strGroup.length() <= 15 && strGroup.length() >= 13) {
                    return strGroup;
                }
            }
        }
        String strSa = sa(str2);
        return !x8.K0(strSa) ? strSa : str;
    }
}
