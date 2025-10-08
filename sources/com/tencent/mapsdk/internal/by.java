package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.sdk.comps.offlinemap.OfflineItem;
import com.tencent.map.sdk.comps.offlinemap.OfflineItemController;
import com.tencent.map.sdk.comps.offlinemap.OfflineStatus;
import com.tencent.map.sdk.comps.offlinemap.OfflineStatusChangedListener;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ko;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
final class by implements OfflineItemController {

    /* renamed from: a, reason: collision with root package name */
    OfflineStatusChangedListener f30493a;

    /* renamed from: b, reason: collision with root package name */
    a f30494b;

    /* renamed from: c, reason: collision with root package name */
    private final mv f30495c;

    /* renamed from: d, reason: collision with root package name */
    private final bz f30496d;

    /* renamed from: e, reason: collision with root package name */
    private final OfflineItem f30497e;

    /* renamed from: f, reason: collision with root package name */
    private final String f30498f;

    /* renamed from: g, reason: collision with root package name */
    private final File f30499g;

    /* renamed from: h, reason: collision with root package name */
    private final File f30500h;

    /* renamed from: i, reason: collision with root package name */
    private final File f30501i;

    /* renamed from: j, reason: collision with root package name */
    private String f30502j;

    /* renamed from: k, reason: collision with root package name */
    private final lw f30503k;

    /* renamed from: l, reason: collision with root package name */
    private final b f30504l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f30505m;

    /* renamed from: n, reason: collision with root package name */
    private final bn f30506n;

    public interface a {
        void a(OfflineItem offlineItem, int i16);

        void a(OfflineItem offlineItem, boolean z16);

        void b(OfflineItem offlineItem, boolean z16);
    }

    public class b extends ly implements lv {

        /* renamed from: c, reason: collision with root package name */
        private lx f30511c;

        /* renamed from: d, reason: collision with root package name */
        private File f30512d;

        private b() {
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str) {
            this.f30512d = new File(by.this.f30498f, this.f31841b + ".tmp");
            LogUtil.c(kx.f31659v, "\u5f00\u59cb\u4e0b\u8f7d:[" + this.f30512d + "]");
            if (by.this.f30493a != null) {
                by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.START);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void b(String str) {
            if (this.f30512d != null) {
                LogUtil.d(kx.f31659v, "\u53d6\u6d88\u4e0b\u8f7d:[" + this.f30512d + "]");
                ks.b(this.f30512d);
            }
            if (by.this.f30493a != null) {
                by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.CANCEL);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void c(String str) throws NoSuchAlgorithmException {
            File file = this.f30512d;
            if (file == null || !file.exists()) {
                return;
            }
            LogUtil.c(kx.f31659v, "\u5b8c\u6210\u4e0b\u8f7d:[" + this.f30512d + "]");
            LogUtil.c(kx.f31659v, "\u521b\u5efa\u57ce\u5e02\u7f13\u5b58\u6587\u4ef6:[" + by.this.f30500h + "]");
            ks.b(by.this.f30500h);
            ks.a(this.f30512d, by.this.f30499g);
            by.this.a();
            if (!by.this.f30500h.exists()) {
                LogUtil.d(kx.f31659v, "\u7f13\u5b58\u6587\u4ef6\u521b\u5efa\u5931\u8d25\uff01");
                return;
            }
            LogUtil.c(kx.f31659v, "\u89e3\u538b\u6210\u529f:[" + by.this.f30500h + "]");
            bz bzVar = by.this.f30496d;
            mv mvVar = by.this.f30495c;
            if (mvVar != null) {
                mvVar.a(bzVar.f30515c + "-md5", bzVar.f30514b);
                mvVar.a(bzVar.f30515c + "-version", bzVar.f30517e);
            }
            LogUtil.c(kx.f31659v, "\u4fdd\u6301\u57ce\u5e02\u7f13\u5b58\u4fe1\u606f:[" + bzVar + "]");
            by.this.f30503k.b(by.this.f30504l);
            if (by.this.f30494b != null) {
                by.this.f30494b.a(by.this.f30497e, 100);
                by.this.f30494b.b(by.this.f30497e, false);
            }
            if (by.this.f30493a != null) {
                by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.COMPLETED);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void d(String str) {
            if (this.f30512d != null) {
                LogUtil.d(kx.f31659v, "\u7f13\u5b58\u6587\u4ef6\u4e0b\u8f7d\u5931\u8d25\uff01");
                ks.b(this.f30512d);
            }
            if (by.this.f30493a != null) {
                by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.ERROR);
            }
        }

        public /* synthetic */ b(by byVar, byte b16) {
            this();
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str, byte[] bArr) throws Throwable {
            File file;
            if (TextUtils.isEmpty(str) || !str.equals(by.this.f30502j) || bArr == null) {
                return;
            }
            if (this.f30511c == lx.RUNNING && (file = this.f30512d) != null) {
                int length = (int) ((file.length() * 100) / by.this.f30496d.f30516d);
                if (by.this.f30494b != null) {
                    by.this.f30494b.a(by.this.f30497e, length);
                }
                LogUtil.c(kx.f31659v, "\u7f13\u5b58\u6587\u4ef6\u4e0b\u8f7d\u4e2d:\uff1alength: " + this.f30512d.length() + "\uff1a" + length + "%");
                ks.b(this.f30512d, bArr);
            }
            if (by.this.f30493a != null) {
                by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.DOWNLOADING);
            }
        }

        @Override // com.tencent.mapsdk.internal.lv
        public final void a(String str, lx lxVar) {
            LogUtil.c(kx.f31659v, "\u4e0b\u8f7d\u72b6\u6001\uff1a".concat(String.valueOf(lxVar)));
            this.f30511c = lxVar;
        }
    }

    public by(bn bnVar, String str, OfflineItem offlineItem, bz bzVar, mv mvVar, OfflineStatusChangedListener offlineStatusChangedListener) {
        this.f30506n = bnVar;
        this.f30495c = mvVar;
        this.f30497e = offlineItem;
        this.f30496d = bzVar;
        this.f30493a = offlineStatusChangedListener;
        lw lwVar = new lw();
        this.f30503k = lwVar;
        this.f30504l = new b(this, (byte) 0);
        lwVar.f31818b = ht.d();
        this.f30498f = str;
        this.f30499g = new File(str, bzVar.f30515c + ".zip");
        this.f30500h = new File(str, bzVar.a());
        this.f30501i = new File(mz.a(bnVar.getContext(), (TencentMapOptions) null).d(), bzVar.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean checkInvalidate() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.tencent.mapsdk.internal.bz r0 = r7.f30496d     // Catch: java.lang.Throwable -> Lb7
            r1 = 0
            if (r0 == 0) goto Lac
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            r2.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = r0.f30513a     // Catch: java.lang.Throwable -> Lb7
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = java.io.File.separator     // Catch: java.lang.Throwable -> Lb7
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = r0.f30515c     // Catch: java.lang.Throwable -> Lb7
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb7
            int r3 = r0.f30517e     // Catch: java.lang.Throwable -> Lb7
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = ".zip"
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lb7
            r7.f30502j = r2     // Catch: java.lang.Throwable -> Lb7
            com.tencent.mapsdk.internal.mv r2 = r7.f30495c     // Catch: java.lang.Throwable -> Lb7
            r3 = 1
            if (r2 == 0) goto L6e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            r4.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = r0.f30515c     // Catch: java.lang.Throwable -> Lb7
            r4.append(r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = "-md5"
            r4.append(r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r4 = r2.a(r4)     // Catch: java.lang.Throwable -> Lb7
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            r5.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r6 = r0.f30515c     // Catch: java.lang.Throwable -> Lb7
            r5.append(r6)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r6 = "-version"
            r5.append(r6)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lb7
            r6 = -1
            int r2 = r2.b(r5, r6)     // Catch: java.lang.Throwable -> Lb7
            int r5 = r0.f30517e     // Catch: java.lang.Throwable -> Lb7
            if (r5 != r2) goto L6c
            if (r4 == 0) goto L6e
            java.lang.String r0 = r0.f30514b     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L6e
        L6c:
            r0 = r3
            goto L6f
        L6e:
            r0 = r1
        L6f:
            java.lang.String r2 = "OM"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = "\u68c0\u67e5\u662f\u5426\u9700\u8981\u66f4\u65b0:["
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lb7
            r4.append(r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = "]"
            r4.append(r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lb7
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r2, r4)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto Lab
            boolean r2 = r7.f30505m     // Catch: java.lang.Throwable -> Lb7
            if (r2 != 0) goto Lab
            java.io.File r2 = r7.f30500h     // Catch: java.lang.Throwable -> Lb7
            boolean r2 = r2.exists()     // Catch: java.lang.Throwable -> Lb7
            if (r2 != 0) goto Lab
            java.io.File r0 = r7.f30499g     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto La9
            r7.a()     // Catch: java.lang.Throwable -> Lb7
            java.io.File r0 = r7.f30500h     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto Lac
        La9:
            r1 = r3
            goto Lac
        Lab:
            r1 = r0
        Lac:
            com.tencent.mapsdk.internal.by$a r0 = r7.f30494b     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto Lb5
            com.tencent.map.sdk.comps.offlinemap.OfflineItem r2 = r7.f30497e     // Catch: java.lang.Throwable -> Lb7
            r0.b(r2, r1)     // Catch: java.lang.Throwable -> Lb7
        Lb5:
            monitor-exit(r7)
            return r1
        Lb7:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.by.checkInvalidate():boolean");
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    public final boolean close() {
        return b(this.f30506n);
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    public final boolean open() {
        return a(this.f30506n);
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    public final boolean removeCache() {
        boolean z16 = ks.b(this.f30499g) && ks.b(this.f30500h);
        LogUtil.c(kx.f31659v, "\u5220\u9664[" + this.f30496d.f30515c + "]\u79bb\u7ebf\u7f13\u5b58");
        return z16;
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    public final void startDownload() {
        if (this.f30506n == null) {
            OfflineStatusChangedListener offlineStatusChangedListener = this.f30493a;
            if (offlineStatusChangedListener != null) {
                offlineStatusChangedListener.onStatusChanged(this.f30497e, OfflineStatus.ERROR);
                return;
            }
            return;
        }
        if (this.f30499g.exists()) {
            ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.by.2
                private Boolean a() {
                    by byVar = by.this;
                    return Boolean.valueOf(byVar.a(byVar.f30506n));
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    by byVar = by.this;
                    return Boolean.valueOf(byVar.a(byVar.f30506n));
                }
            }).a((ko.a) new ko.a<Boolean>() { // from class: com.tencent.mapsdk.internal.by.1
                private void a(Boolean bool) {
                    if (!bool.booleanValue()) {
                        by.this.startDownload();
                    } else if (by.this.f30493a != null) {
                        by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.COMPLETED);
                    }
                }

                @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
                public final /* synthetic */ void callback(Object obj) {
                    if (!((Boolean) obj).booleanValue()) {
                        by.this.startDownload();
                    } else if (by.this.f30493a != null) {
                        by.this.f30493a.onStatusChanged(by.this.f30497e, OfflineStatus.COMPLETED);
                    }
                }
            });
            return;
        }
        if (!checkInvalidate() || TextUtils.isEmpty(this.f30502j)) {
            OfflineStatusChangedListener offlineStatusChangedListener2 = this.f30493a;
            if (offlineStatusChangedListener2 != null) {
                offlineStatusChangedListener2.onStatusChanged(this.f30497e, OfflineStatus.ERROR);
                return;
            }
            return;
        }
        if (this.f30493a != null) {
            this.f30503k.a(this.f30504l);
        }
        LogUtil.c(kx.f31659v, "\u8bf7\u6c42\u4e0b\u8f7d:[" + this.f30502j + "]");
        this.f30503k.a(this.f30502j, this.f30504l);
        OfflineStatusChangedListener offlineStatusChangedListener3 = this.f30493a;
        if (offlineStatusChangedListener3 != null) {
            offlineStatusChangedListener3.onStatusChanged(this.f30497e, OfflineStatus.READY);
        }
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineItemController
    public final void stopDownload() {
        if (TextUtils.isEmpty(this.f30502j)) {
            return;
        }
        LogUtil.c(kx.f31659v, "\u505c\u6b62\u4e0b\u8f7d:[" + this.f30502j + "]");
        this.f30503k.b(this.f30502j);
    }

    private void a(OfflineStatusChangedListener offlineStatusChangedListener) {
        this.f30493a = offlineStatusChangedListener;
    }

    public final synchronized boolean b(bn bnVar) {
        if (this.f30501i.exists() && bnVar != null) {
            bs bsVarJ = bnVar.J();
            bsVarJ.c();
            ks.a(this.f30501i, this.f30500h);
            bsVarJ.d();
            bsVarJ.f();
            a aVar = this.f30494b;
            if (aVar != null) {
                aVar.a(this.f30497e, false);
            }
            OfflineStatusChangedListener offlineStatusChangedListener = this.f30493a;
            if (offlineStatusChangedListener != null) {
                offlineStatusChangedListener.onStatusChanged(this.f30497e, OfflineStatus.CLOSE);
            }
            this.f30505m = false;
            LogUtil.c(kx.f31659v, "\u5173\u95ed[" + this.f30496d.f30515c + "]\u79bb\u7ebf");
            return true;
        }
        return false;
    }

    private void a(a aVar) {
        this.f30494b = aVar;
    }

    public final synchronized boolean a(bn bnVar) {
        if (bnVar == null) {
            return false;
        }
        a();
        if (!this.f30500h.exists()) {
            return false;
        }
        bs bsVarJ = bnVar.J();
        bsVarJ.c();
        ks.a(this.f30500h, this.f30501i);
        bsVarJ.d();
        bsVarJ.f();
        this.f30505m = true;
        a aVar = this.f30494b;
        if (aVar != null) {
            aVar.a(this.f30497e, true);
        }
        OfflineStatusChangedListener offlineStatusChangedListener = this.f30493a;
        if (offlineStatusChangedListener != null) {
            offlineStatusChangedListener.onStatusChanged(this.f30497e, OfflineStatus.OPEN);
        }
        LogUtil.c(kx.f31659v, "\u5f00\u542f[" + this.f30496d.f30515c + "]\u79bb\u7ebf");
        return true;
    }

    private void b() {
        this.f30494b = null;
        this.f30493a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() throws NoSuchAlgorithmException {
        if (this.f30499g.exists()) {
            try {
                LogUtil.c(kx.f31659v, "\u5f00\u59cb\u7f13\u5b58\u6587\u4ef6\u6821\u9a8c...");
                String strA = lh.a(this.f30499g);
                LogUtil.c(kx.f31659v, "\u7ed3\u675f\u7f13\u5b58\u6587\u4ef6\u6821\u9a8c...");
                if (!this.f30496d.f30514b.equals(strA)) {
                    LogUtil.d(kx.f31659v, "\u7f13\u5b58\u6587\u4ef6MD5\u4e0d\u4e00\u81f4\uff01");
                    ks.b(this.f30499g);
                } else {
                    ks.b(this.f30500h);
                    kv.a(this.f30499g, this.f30500h.getParent(), new FilenameFilter() { // from class: com.tencent.mapsdk.internal.by.3
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file, String str) {
                            return by.this.f30500h.getName().equals(str);
                        }
                    });
                }
            } catch (IOException unused) {
            }
        }
    }
}
