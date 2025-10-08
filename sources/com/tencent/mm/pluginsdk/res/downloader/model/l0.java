package com.tencent.mm.pluginsdk.res.downloader.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f179383a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f179384b;

    /* renamed from: c, reason: collision with root package name */
    public final s f179385c;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f179386d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f179387e;

    /* renamed from: f, reason: collision with root package name */
    public volatile q3 f179388f = null;

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l0(com.tencent.mm.pluginsdk.res.downloader.model.i0 r14) {
        /*
            r13 = this;
            r13.<init>()
            r14 = 0
            r13.f179388f = r14
            java.util.HashMap r0 = com.tencent.mm.pluginsdk.res.downloader.model.m0.f179390a
            java.lang.String[] r0 = com.tencent.mm.pluginsdk.res.downloader.model.p0.f179397e
            java.lang.String r0 = "MicroMsg.ResDownloaderStorage"
            r1 = 1
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L5d
            java.lang.String r3 = com.tencent.mm.pluginsdk.res.downloader.model.p0.f179398f     // Catch: java.lang.Exception -> L5d
            r2.<init>(r3)     // Catch: java.lang.Exception -> L5d
            r2.mkdirs()     // Catch: java.lang.Exception -> L5d
            xu4.a0 r2 = new xu4.a0     // Catch: java.lang.Exception -> L5d
            r2.<init>()     // Catch: java.lang.Exception -> L5d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5d
            r4.<init>()     // Catch: java.lang.Exception -> L5d
            r4.append(r3)     // Catch: java.lang.Exception -> L5d
            java.lang.String r5 = "ResDown.db"
            r4.append(r5)     // Catch: java.lang.Exception -> L5d
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> L5d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5d
            r4.<init>()     // Catch: java.lang.Exception -> L5d
            r4.append(r3)     // Catch: java.lang.Exception -> L5d
            java.lang.String r3 = "EnResDown.db"
            r4.append(r3)     // Catch: java.lang.Exception -> L5d
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Exception -> L5d
            r8 = -2147483648(0xffffffff80000000, double:NaN)
            java.lang.String r10 = vn.w0.g(r1)     // Catch: java.lang.Exception -> L5d
            java.util.HashMap r11 = com.tencent.mm.pluginsdk.res.downloader.model.p0.f179399g     // Catch: java.lang.Exception -> L5d
            r12 = 1
            java.lang.String r7 = ""
            r4 = r2
            boolean r3 = r4.w(r5, r6, r7, r8, r10, r11, r12)     // Catch: java.lang.Exception -> L5d
            if (r3 != 0) goto L57
            java.lang.String r2 = "res downloader db init failed"
            com.tencent.mm.sdk.platformtools.m2.f(r0, r2, r14)     // Catch: java.lang.Exception -> L5d
            goto L67
        L57:
            com.tencent.mm.pluginsdk.res.downloader.model.p0 r3 = new com.tencent.mm.pluginsdk.res.downloader.model.p0     // Catch: java.lang.Exception -> L5d
            r3.<init>(r2)     // Catch: java.lang.Exception -> L5d
            goto L68
        L5d:
            r2 = move-exception
            java.lang.String r3 = "new storage failed, exception = %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
        L67:
            r3 = r14
        L68:
            r13.f179383a = r3
            if (r3 != 0) goto L76
            r0 = 0
            r13.f179387e = r0
            r13.f179384b = r14
            r13.f179386d = r14
            r13.f179385c = r14
            goto L93
        L76:
            r13.f179387e = r1
            com.tencent.mm.sdk.platformtools.q3 r14 = new com.tencent.mm.sdk.platformtools.q3
            java.lang.String r0 = "ResDownloader-EventThread"
            r14.<init>(r0)
            r13.f179386d = r14
            com.tencent.mm.pluginsdk.res.downloader.model.s r14 = new com.tencent.mm.pluginsdk.res.downloader.model.s
            com.tencent.mm.sdk.platformtools.q3 r1 = r13.b()
            r14.<init>(r1)
            r13.f179385c = r14
            com.tencent.mm.pluginsdk.res.downloader.model.b0 r1 = new com.tencent.mm.pluginsdk.res.downloader.model.b0
            r1.<init>(r0, r14)
            r13.f179384b = r1
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.model.l0.<init>(com.tencent.mm.pluginsdk.res.downloader.model.i0):void");
    }

    public int a(u uVar) {
        if (!this.f179387e) {
            return -1;
        }
        boolean zK0 = x8.K0(uVar.f179418f);
        String str = uVar.f179413a;
        if (zK0) {
            m2.j("MicroMsg.ResDownloaderCore", "request#%s with null url, ignore", str);
            return 3;
        }
        m2.j("MicroMsg.ResDownloaderCore", "request#%s post to network worker", str);
        return this.f179384b.g(uVar);
    }

    public q3 b() {
        if (this.f179388f == null) {
            this.f179388f = new q3("ResDownloader-WorkerThread");
            this.f179388f.setLogging(false);
        }
        return this.f179388f;
    }

    public boolean c(String str) {
        if (this.f179387e) {
            b0 b0Var = this.f179384b;
            if (((ConcurrentHashMap) b0Var.f179393b).containsKey(str) || b0Var.d(str)) {
                return true;
            }
        }
        return false;
    }

    public void d(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        b().postToWorker(new k0(runnable, null));
    }

    public n0 e(String str) {
        if (!this.f179387e) {
            return null;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        n0 n0VarG0 = this.f179383a.G0(str);
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(n0VarG0 != null);
        objArr[2] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        m2.j("MicroMsg.ResDownloaderCore", "doQuery: urlKey = %s, ret = %b, cost = %d", objArr);
        return n0VarG0;
    }

    public void f(int i16) {
        LinkedList linkedList;
        Object[] objArr;
        Iterator it;
        int i17;
        Set setNewSetFromMap;
        m2.j("MicroMsg.ResDownloaderCore", "resumeAllAndEvictExpired, networkType = %d", Integer.valueOf(i16));
        Object[] objArr2 = null;
        if (i16 == 0) {
            m2.j("MicroMsg.ResDownloaderCore", "resumeAllAndEvictExpired, networkType is unavailable", null);
            return;
        }
        boolean z16 = this.f179387e;
        if (!z16) {
            m2.e("MicroMsg.ResDownloaderCore", "resumeAllAndEvictExpired, core can not work", null);
            return;
        }
        if (z16) {
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Cursor all = this.f179383a.getAll();
            if (all == null) {
                linkedList = null;
                m2.j("MicroMsg.ResDownloaderCore", "queryAll: cost = %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else if (all.getCount() <= 0) {
                all.close();
                linkedList = null;
                m2.j("MicroMsg.ResDownloaderCore", "queryAll: cost = %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                linkedList = new LinkedList();
                all.moveToFirst();
                do {
                    n0 n0Var = new n0();
                    n0Var.convertFrom(all);
                    linkedList.add(n0Var);
                } while (all.moveToNext());
                all.close();
                m2.j("MicroMsg.ResDownloaderCore", "queryAll: cost = %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } else {
            linkedList = null;
        }
        if (x8.L0(linkedList)) {
            m2.j("MicroMsg.ResDownloaderCore", "resumeAllAndEvictExpired, no record stored, skip this resumeAll-op", null);
            return;
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            n0 n0Var2 = (n0) it5.next();
            if (!x8.K0(n0Var2.field_groupId1)) {
                int iHashCode = n0Var2.field_groupId1.hashCode();
                for (o oVar : m0.a()) {
                    oVar.getClass();
                    if (iHashCode == -1894509183) {
                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a0 a0Var = ((com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n) oVar).f179328c;
                        a0Var.getClass();
                        long j16 = n0Var2.field_expireTime;
                        if (j16 != 0 && j16 <= x8.i1()) {
                            m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "urlKey(%s) exceed expire time(%d), delete", n0Var2.field_urlKey, Long.valueOf(n0Var2.field_expireTime));
                            l0 l0Var = j0.f179380a;
                            String str = n0Var2.field_urlKey;
                            if (l0Var.f179387e) {
                                l0Var.f179383a.e(str);
                            }
                            up4.a.a(n0Var2.field_filePath);
                            up4.a.a(n0Var2.field_filePath + ".decompressed");
                            up4.a.a(n0Var2.field_filePath + ".decrypted");
                            String str2 = n0Var2.field_urlKey;
                            if (l0Var.f179387e) {
                                l0Var.f179384b.a(str2);
                            }
                        } else if (i16 == 0) {
                            m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "network unavailable, skip", objArr2);
                        } else if (2 == i16 && 1 == n0Var2.field_networkType) {
                            m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "network type = gprs, record network type = wifi, skip this ", objArr2);
                        } else if (n0Var2.field_deleted) {
                            m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "record(%s), should have been deleted", n0Var2.field_urlKey);
                            up4.a.a(n0Var2.field_filePath);
                            up4.a.a(n0Var2.field_filePath + ".decompressed");
                            up4.a.a(n0Var2.field_filePath + ".decrypted");
                        } else if (n0Var2.field_needRetry) {
                            int i18 = n0Var2.field_status;
                            if (i18 == 2) {
                                long jF = up4.a.f(n0Var2.field_filePath);
                                if (n0Var2.field_contentLength <= jF || com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a0.b(n0Var2)) {
                                    it = it5;
                                    if (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a0.b(n0Var2)) {
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "md5 check ok, file download complete, throw event to do decrypt", null);
                                        a0Var.c(n0Var2);
                                        objArr = null;
                                    } else {
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "file invalid, re-download", null);
                                        a0Var.a(n0Var2, 1 == i16);
                                        objArr = null;
                                    }
                                } else {
                                    it = it5;
                                    m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "%d.%d content-length(%d) > fileSize(%d), resume download", Integer.valueOf(n0Var2.field_resType), Integer.valueOf(n0Var2.field_subType), Long.valueOf(n0Var2.field_contentLength), Long.valueOf(jF));
                                    if (0 != jF) {
                                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.e(n0Var2.field_resType, n0Var2.field_subType, x8.O(n0Var2.field_fileVersion, 0), (int) n0Var2.field_reportId, 76);
                                        j0.f179380a.a(com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t.d(n0Var2));
                                        objArr = null;
                                    } else if (!n0Var2.field_needRetry) {
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "no need retry, resType %d, subType %d, version %s", Integer.valueOf(n0Var2.field_resType), Integer.valueOf(n0Var2.field_subType), n0Var2.field_fileVersion);
                                        objArr = null;
                                    } else if (1 != i16) {
                                        objArr = null;
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "fileSize = 0, completed file may be deleted by user, skip this because it's not wifi", null);
                                    } else {
                                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p pVarC = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c();
                                        synchronized (pVarC.f179333a) {
                                            setNewSetFromMap = Collections.newSetFromMap(new t0.b(pVarC.f179333a.size()));
                                            setNewSetFromMap.addAll(pVarC.f179333a);
                                        }
                                        Iterator it6 = setNewSetFromMap.iterator();
                                        if (it6.hasNext()) {
                                            s.e.a(it6.next());
                                            x8.O(n0Var2.field_fileVersion, 0);
                                            throw null;
                                        }
                                        n0Var2.field_fileUpdated = true;
                                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p pVarC2 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c();
                                        int i19 = n0Var2.field_resType;
                                        int i26 = n0Var2.field_subType;
                                        String str3 = n0Var2.field_groupId2;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        pVarC2.i(i19, i26, 0, str3.equals("NewXml"));
                                        j0.f179380a.g(n0Var2, true);
                                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.e(n0Var2.field_resType, n0Var2.field_subType, x8.O(n0Var2.field_fileVersion, 0), (int) n0Var2.field_reportId, 76);
                                        j0.f179380a.a(com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t.d(n0Var2));
                                        objArr = null;
                                    }
                                }
                            } else {
                                it = it5;
                                if (i18 == 1 || i18 == 0) {
                                    m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "db status: downloading or waiting, db content-length %d", Long.valueOf(n0Var2.field_contentLength));
                                    l0 l0Var2 = j0.f179380a;
                                    if (l0Var2.c(n0Var2.field_urlKey)) {
                                        objArr = null;
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "request already in downloading queue", null);
                                    } else if (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a0.b(n0Var2)) {
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "md5 match, request complete, throw event to do decrypt", null);
                                        n0Var2.field_status = 2;
                                        n0Var2.field_contentLength = up4.a.f(n0Var2.field_filePath);
                                        l0Var2.g(n0Var2, true);
                                        a0Var.c(n0Var2);
                                    } else {
                                        if (0 == up4.a.f(n0Var2.field_filePath)) {
                                            n0Var2.field_fileUpdated = true;
                                            l0Var2.g(n0Var2, true);
                                            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p pVarC3 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c();
                                            int i27 = n0Var2.field_resType;
                                            int i28 = n0Var2.field_subType;
                                            String str4 = n0Var2.field_groupId2;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            i17 = 0;
                                            pVarC3.i(i27, i28, 0, str4.equals("NewXml"));
                                        } else {
                                            i17 = 0;
                                        }
                                        m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "md5 not match,  download", null);
                                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.e(n0Var2.field_resType, n0Var2.field_subType, x8.O(n0Var2.field_fileVersion, i17), (int) n0Var2.field_reportId, 76);
                                        l0Var2.a(com.tencent.mm.pluginsdk.res.downloader.checkresupdate.t.d(n0Var2));
                                    }
                                } else if (i18 == 4 || i18 == 3) {
                                    m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "file invalid, re-download", null);
                                    n0Var2.field_status = 0;
                                    a0Var.a(n0Var2, true);
                                }
                                objArr = null;
                            }
                        } else {
                            m2.j("MicroMsg.ResDownloader.CheckResUpdateResumeRecordHandler", "no need retry, resType %d, subType %d, version %s", Integer.valueOf(n0Var2.field_resType), Integer.valueOf(n0Var2.field_subType), n0Var2.field_fileVersion);
                        }
                        objArr = objArr2;
                        it = it5;
                    } else {
                        objArr = objArr2;
                        it = it5;
                    }
                    objArr2 = objArr;
                    it5 = it;
                }
            }
            objArr2 = objArr2;
            it5 = it5;
        }
    }

    public void g(n0 n0Var, boolean z16) {
        boolean z17;
        if (this.f179387e) {
            boolean z18 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = n0Var.field_urlKey;
            p0 p0Var = this.f179383a;
            if (p0Var.G0(str) != null) {
                p0Var.R0(n0Var);
                z17 = false;
            } else {
                p0Var.insert(n0Var);
                z17 = true;
            }
            m2.j("MicroMsg.ResDownloaderCore", "doUpdate: urlKey = %s, opIsInsert(%b) cost = %d", n0Var.field_urlKey, Boolean.valueOf(z17), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
