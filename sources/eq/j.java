package eq;

import bv4.n0;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;
import qt1.s;
import wq4.y53;
import wq4.z53;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a */
    public static final j f223053a;

    /* renamed from: b */
    public static int f223054b = 3;

    /* renamed from: c */
    public static long f223055c;

    /* renamed from: d */
    public static final LinkedList f223056d;

    static {
        j jVar = new j();
        f223053a = jVar;
        f223056d = new LinkedList();
        jVar.c();
    }

    public final void a(z53 z53Var) {
        LinkedList linkedList = f223056d;
        linkedList.clear();
        LinkedList PersonalWords = z53Var.f415751d;
        kotlin.jvm.internal.o.f(PersonalWords, "PersonalWords");
        ArrayList arrayList = new ArrayList(d0.q(PersonalWords, 10));
        Iterator it = PersonalWords.iterator();
        while (it.hasNext()) {
            arrayList.add(((y53) it.next()).f414938d);
        }
        linkedList.addAll(arrayList);
        f223054b = z53Var.f415752e;
        f223055c = z53Var.f415753f;
    }

    public final void b() throws Throwable {
        LinkedList linkedList = f223056d;
        linkedList.clear();
        StringBuilder sb6 = new StringBuilder();
        ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).getClass();
        sb6.append(cu1.j.c());
        sb6.append("/suggest_word/word2emoji.txt");
        String string = sb6.toString();
        if (w6.k(string)) {
            String strN = w6.N(string);
            kotlin.jvm.internal.o.d(strN);
            linkedList.addAll(wk5.n0.b0(strN, new String[]{"\n"}, false, 0, 6, null));
        }
        f223054b = 3;
        f223055c = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0038 A[Catch: all -> 0x0089, TryCatch #1 {, blocks: (B:32:0x0005, B:40:0x0038, B:42:0x004f, B:46:0x005b, B:41:0x004a, B:35:0x0024, B:38:0x0029), top: B:54:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004a A[Catch: all -> 0x0089, TryCatch #1 {, blocks: (B:32:0x0005, B:40:0x0038, B:42:0x004f, B:46:0x005b, B:41:0x004a, B:35:0x0024, B:38:0x0029), top: B:54:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r12 = this;
            java.lang.String r0 = "initWordList: personal:"
            java.util.LinkedList r1 = eq.j.f223056d
            monitor-enter(r1)
            java.lang.String r2 = "MicroMsg.EmojiSuggestCache"
            java.lang.String r3 = "initWordList: start"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)     // Catch: java.lang.Throwable -> L89
            com.tencent.mm.storage.r4 r2 = com.tencent.mm.storage.r4.f()     // Catch: java.lang.Throwable -> L89
            uu4.x r2 = r2.e()     // Catch: java.lang.Throwable -> L89
            java.lang.String r3 = "cache_type_words_list"
            byte[] r2 = r2.x0(r3)     // Catch: java.lang.Throwable -> L89
            wq4.z53 r3 = new wq4.z53     // Catch: java.lang.Throwable -> L89
            r3.<init>()     // Catch: java.lang.Throwable -> L89
            if (r2 != 0) goto L24
        L22:
            r3 = r4
            goto L36
        L24:
            r3.parseFrom(r2)     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L89
            goto L36
        L28:
            r2 = move-exception
            java.lang.String r3 = "safeParser"
            java.lang.String r5 = ""
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L89
            com.tencent.mm.sdk.platformtools.m2.m(r3, r5, r2)     // Catch: java.lang.Throwable -> L89
            goto L22
        L36:
            if (r3 == 0) goto L4a
            com.tencent.mm.plugin.report.service.g0 r5 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> L89
            r6 = 1418(0x58a, double:7.006E-321)
            r2 = 31
            long r8 = (long) r2     // Catch: java.lang.Throwable -> L89
            r10 = 1
            r5.B(r6, r8, r10)     // Catch: java.lang.Throwable -> L89
            eq.j r2 = eq.j.f223053a     // Catch: java.lang.Throwable -> L89
            r2.a(r3)     // Catch: java.lang.Throwable -> L89
            goto L4f
        L4a:
            eq.j r2 = eq.j.f223053a     // Catch: java.lang.Throwable -> L89
            r2.b()     // Catch: java.lang.Throwable -> L89
        L4f:
            java.lang.String r2 = "MicroMsg.EmojiSuggestCache"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L89
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L89
            if (r3 == 0) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = 0
        L5b:
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = ", size:"
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            java.util.LinkedList r0 = eq.j.f223056d     // Catch: java.lang.Throwable -> L89
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L89
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = ", type:"
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            int r0 = eq.j.f223054b     // Catch: java.lang.Throwable -> L89
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = ", version:"
            r5.append(r0)     // Catch: java.lang.Throwable -> L89
            long r6 = eq.j.f223055c     // Catch: java.lang.Throwable -> L89
            r5.append(r6)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L89
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)     // Catch: java.lang.Throwable -> L89
            monitor-exit(r1)
            return
        L89:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: eq.j.c():void");
    }
}
