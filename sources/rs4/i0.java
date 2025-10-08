package rs4;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.pr4;
import wq4.qr4;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f349280a;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f349282c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f349283d;

    /* renamed from: e, reason: collision with root package name */
    public final String f349284e;

    /* renamed from: f, reason: collision with root package name */
    public final String f349285f;

    /* renamed from: g, reason: collision with root package name */
    public final String f349286g;

    /* renamed from: h, reason: collision with root package name */
    public final int f349287h;

    /* renamed from: i, reason: collision with root package name */
    public final String f349288i;

    /* renamed from: j, reason: collision with root package name */
    public final String f349289j;

    /* renamed from: k, reason: collision with root package name */
    public final int f349290k;

    /* renamed from: l, reason: collision with root package name */
    public final String f349291l;

    /* renamed from: m, reason: collision with root package name */
    public final String f349292m;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f349281b = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final boolean f349293n = true;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f349294o = true;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f349295p = true;

    public i0(rr4 rr4Var) {
        if (rr4Var == null) {
            this.f349280a = 1;
            this.f349284e = "";
            this.f349285f = "";
            this.f349282c = -1;
            this.f349283d = -1;
            this.f349286g = "";
            this.f349287h = 0;
            this.f349288i = "";
            this.f349289j = "";
            this.f349290k = 0;
            this.f349291l = "";
            this.f349292m = "";
            return;
        }
        rf5 rf5Var = rr4Var.f409240i;
        if (rf5Var != null) {
            this.f349285f = rf5Var.f409024d;
            this.f349284e = rf5Var.f409026f;
            this.f349287h = rf5Var.f409031n;
        } else {
            this.f349285f = "";
            this.f349284e = "";
            this.f349287h = 0;
        }
        this.f349280a = Integer.valueOf(rr4Var.f409236e);
        this.f349283d = Integer.valueOf(rr4Var.f409239h);
        LinkedList linkedList = rr4Var.f409237f;
        if (linkedList != null && !linkedList.isEmpty()) {
            int size = linkedList.size();
            for (int i16 = 0; i16 < size; i16++) {
                qr4 qr4Var = (qr4) linkedList.get(i16);
                LinkedList linkedList2 = qr4Var.f408467e;
                if (linkedList2 != null && !linkedList2.isEmpty()) {
                    this.f349281b.put(Integer.valueOf(qr4Var.f408466d), qr4Var.f408467e);
                }
            }
        }
        this.f349282c = Integer.valueOf(rr4Var.f409238g);
        this.f349286g = rr4Var.f409235d;
        LinkedList linkedList3 = rr4Var.f409242n;
        if (linkedList3 == null || linkedList3.isEmpty()) {
            this.f349288i = "";
            this.f349289j = "";
            this.f349290k = 0;
            this.f349291l = "";
            this.f349292m = "";
            return;
        }
        Iterator it = linkedList3.iterator();
        while (it.hasNext()) {
            pr4 pr4Var = (pr4) it.next();
            if (pr4Var != null && !x8.K0(pr4Var.f407586d)) {
                if (pr4Var.f407586d.equalsIgnoreCase("newApkMd5")) {
                    this.f349288i = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase("oldApkMd5")) {
                    this.f349289j = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE)) {
                    this.f349290k = x8.D1(pr4Var.f407587e, 0);
                } else if (pr4Var.f407586d.equalsIgnoreCase("clientVersion")) {
                    this.f349291l = pr4Var.f407587e;
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaTitle")) {
                    String str = pr4Var.f407587e;
                    if (!x8.K0(str)) {
                        new String(Base64.decode(str, 0));
                    }
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaContent")) {
                    String str2 = pr4Var.f407587e;
                    if (!x8.K0(str2)) {
                        new String(Base64.decode(str2, 0));
                    }
                } else if (pr4Var.f407586d.equalsIgnoreCase("alphaUrl")) {
                    this.f349292m = pr4Var.f407587e;
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("\nupdater, packageType:");
        sb6.append(this.f349282c);
        sb6.append("\nresponseState:");
        sb6.append(this.f349280a);
        sb6.append("\ncdnUrl:");
        sb6.append(this.f349284e);
        sb6.append("\nfileMd5:");
        sb6.append(this.f349285f);
        sb6.append("\nnetworkType:");
        sb6.append(this.f349283d);
        sb6.append("\npatchId:");
        sb6.append(this.f349286g);
        sb6.append("\nisShowNotification:");
        sb6.append(this.f349293n);
        sb6.append("\nisShowDialog:");
        sb6.append(this.f349295p);
        sb6.append("\nisShowRedot:");
        sb6.append(this.f349294o);
        sb6.append("\nnewApkMd5:");
        sb6.append(this.f349288i);
        sb6.append("\noldApkMd5:");
        sb6.append(this.f349289j);
        sb6.append("\nclientVersion:");
        String str = this.f349291l;
        sb6.append(str);
        sb6.append("\ngetClientVersionCode:");
        Object[] objArr = new Object[2];
        int iIntValue = 0;
        objArr[0] = str == null ? "" : str;
        objArr[1] = com.tencent.mm.sdk.platformtools.z.f182622g;
        m2.j("Tinker.TinkerSyncResponse", "clientVersion %s currentVersion %s", objArr);
        if (!x8.K0(str)) {
            try {
                iIntValue = Integer.decode(str).intValue();
            } catch (Exception e16) {
                m2.n("Tinker.TinkerSyncResponse", e16, "getClientVersionCode", new Object[0]);
            }
        }
        sb6.append(iIntValue);
        return sb6.toString();
    }
}
