package bq;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.sync.EmojiUpdateReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import rg0.j1;
import vj.b7;
import wq4.nf0;
import wq4.r53;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes10.dex */
public class t {

    /* renamed from: o */
    public static t f17337o;

    /* renamed from: m */
    public String f17350m;

    /* renamed from: a */
    public boolean f17338a = true;

    /* renamed from: b */
    public boolean f17339b = true;

    /* renamed from: c */
    public boolean f17340c = true;

    /* renamed from: d */
    public boolean f17341d = true;

    /* renamed from: e */
    public boolean f17342e = true;

    /* renamed from: f */
    public final String[] f17343f = {null};

    /* renamed from: g */
    public ArrayList f17344g = new ArrayList();

    /* renamed from: h */
    public ArrayList f17345h = new ArrayList();

    /* renamed from: i */
    public final ReentrantLock f17346i = new ReentrantLock();

    /* renamed from: j */
    public final u2 f17347j = new s(this, 20000);

    /* renamed from: k */
    public final HashMap f17348k = new HashMap();

    /* renamed from: l */
    public final nf0[] f17349l = {null};

    /* renamed from: n */
    public final boolean[] f17351n = {false};

    public static synchronized t g() {
        if (f17337o == null) {
            f17337o = new t();
        }
        f17337o.i();
        return f17337o;
    }

    public ArrayList a() {
        ArrayList parcelableArrayList;
        u2 u2Var = this.f17347j;
        ArrayList arrayList = (ArrayList) u2Var.get("custom");
        if (arrayList == null || this.f17339b) {
            this.f17339b = false;
            m2.j("MicroMsg.EmojiStorageCache", "getAllCustomEmoji: %s", false);
            if (((vg0.c) j1.p().a()).a()) {
                uu4.l lVarC = r4.f().c();
                arrayList = lVarC != null ? (ArrayList) lVarC.K1(true) : new ArrayList(2);
            } else {
                arrayList = new ArrayList();
                Bundle bundleB = hs4.c.B(hs4.c.C(), "getAllCustomEmoji", null, null);
                bundleB.setClassLoader(EmojiInfo.class.getClassLoader());
                if (bundleB.containsKey("key_data") && (parcelableArrayList = bundleB.getParcelableArrayList("key_data")) != null) {
                    arrayList.addAll(parcelableArrayList);
                    m2.j("MicroMsg.EmojiStorageCache", "[getAllCustomEmojiExport] size:%s", Integer.valueOf(parcelableArrayList.size()));
                }
            }
            u2Var.put("custom", arrayList);
        }
        return arrayList;
    }

    public ArrayList b(boolean z16) {
        ArrayList parcelableArrayList;
        m2.j("MicroMsg.EmojiStorageCache", "getCaptureEmoji: needUpdateCaptureEmoji %s withFailed %s.", Boolean.valueOf(this.f17342e), Boolean.valueOf(z16));
        u2 u2Var = this.f17347j;
        ArrayList arrayList = (ArrayList) u2Var.get("capture");
        if (arrayList == null || this.f17342e) {
            this.f17342e = false;
            if (((vg0.c) j1.p().a()).a()) {
                uu4.l lVarC = r4.f().c();
                lVarC.getClass();
                ArrayList arrayList2 = new ArrayList();
                Cursor cursorJ = lVarC.f376137d.j("select * from EmojiInfo where groupId = \"capture\" order by idx asc  , captureEnterTime desc ", null);
                if (cursorJ != null) {
                    if (cursorJ.moveToFirst()) {
                        do {
                            EmojiInfo emojiInfo = new EmojiInfo();
                            emojiInfo.convertFrom(cursorJ);
                            arrayList2.add(emojiInfo);
                        } while (cursorJ.moveToNext());
                    }
                    cursorJ.close();
                }
                arrayList = arrayList2;
            } else {
                arrayList = new ArrayList();
                Bundle bundleB = hs4.c.B(hs4.c.C(), "getCaptureEmoji", null, null);
                bundleB.setClassLoader(EmojiInfo.class.getClassLoader());
                if (bundleB.containsKey("key_data") && (parcelableArrayList = bundleB.getParcelableArrayList("key_data")) != null) {
                    arrayList.addAll(parcelableArrayList);
                    m2.j("MicroMsg.EmojiStorageCache", "[getCaptureEmojiExport] size:%s", Integer.valueOf(parcelableArrayList.size()));
                }
            }
            m2.j("MicroMsg.EmojiStorageCache", "getCaptureEmoji: %s size %s", Boolean.valueOf(this.f17342e), Integer.valueOf(arrayList.size()));
            u2Var.put("capture", arrayList);
        }
        if (z16) {
            arrayList.size();
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EmojiInfo emojiInfo2 = (EmojiInfo) it.next();
            if (emojiInfo2.o1() == b7.STATUS_SUCCESS) {
                arrayList3.add(emojiInfo2);
            }
        }
        arrayList3.size();
        return arrayList3;
    }

    public zv4 c(String str) {
        zv4 zv4Var;
        HashMap map = this.f17348k;
        if (!map.containsKey(str)) {
            byte[] byteArray = null;
            if (((vg0.c) j1.p().a()).a()) {
                uu4.s sVarX0 = r4.f().d().x0(str);
                if (sVarX0 != null) {
                    byteArray = sVarX0.field_content;
                }
            } else {
                Bundle bundleB = hs4.c.B(hs4.c.C(), "getDesignerInfo", str, null);
                if (bundleB.containsKey("buffer")) {
                    byteArray = bundleB.getByteArray("buffer");
                }
            }
            if (byteArray != null) {
                r53 r53Var = new r53();
                try {
                    r53Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    m2.n("MicroMsg.EmojiStorageCache", e16, "", new Object[0]);
                }
                xf0 xf0Var = r53Var.f408766d;
                if (xf0Var != null && (zv4Var = xf0Var.E) != null) {
                    map.put(str, zv4Var);
                }
            }
        }
        return (zv4) map.get(str);
    }

    public ArrayList d() {
        ReentrantLock reentrantLock = this.f17346i;
        try {
            reentrantLock.lock();
            if (this.f17341d) {
                this.f17341d = false;
                if (((vg0.c) j1.p().a()).a()) {
                    this.f17344g = r4.f().b().v1(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_panel_store_group_limit, 10000));
                    this.f17345h = null;
                } else {
                    ArrayList arrayListE = e();
                    this.f17344g = new ArrayList();
                    this.f17345h = null;
                    Iterator it = arrayListE.iterator();
                    while (it.hasNext()) {
                        EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) it.next();
                        if (emojiGroupInfo.field_sync == 2 || x8.D0(emojiGroupInfo.field_productID, String.valueOf(17))) {
                            this.f17344g.add(emojiGroupInfo);
                        }
                    }
                }
            }
            return this.f17344g;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ArrayList e() {
        ArrayList parcelableArrayList;
        ArrayList arrayList = new ArrayList();
        Bundle bundleB = hs4.c.B(hs4.c.C(), "getEmojiGroupInfoList", null, null);
        bundleB.setClassLoader(EmojiGroupInfo.class.getClassLoader());
        if (bundleB.containsKey("data") && (parcelableArrayList = bundleB.getParcelableArrayList("data")) != null) {
            arrayList.addAll(parcelableArrayList);
            m2.j("MicroMsg.EmojiStorageCache", "[getEmojiGroupInfoListExport] size: %s", Integer.valueOf(parcelableArrayList.size()));
        }
        return arrayList;
    }

    public ArrayList f(String str) {
        ArrayList parcelableArrayList;
        boolean z16 = this.f17340c;
        u2 u2Var = this.f17347j;
        if (z16) {
            u2Var.c(-1);
            this.f17340c = false;
        }
        ArrayList arrayList = (ArrayList) u2Var.get(str);
        if (arrayList == null) {
            if (((vg0.c) j1.p().a()).a()) {
                arrayList = (ArrayList) r4.f().c().v2(str);
            } else {
                arrayList = new ArrayList();
                Bundle bundleB = hs4.c.B(hs4.c.C(), "getEmojiListByGroupId", str + "", null);
                bundleB.setClassLoader(EmojiInfo.class.getClassLoader());
                if (bundleB.containsKey("data") && (parcelableArrayList = bundleB.getParcelableArrayList("data")) != null) {
                    arrayList.addAll(parcelableArrayList);
                    m2.j("MicroMsg.EmojiStorageCache", "[getEmojiListByGroupIdExport] size%s", Integer.valueOf(parcelableArrayList.size()));
                }
            }
            u2Var.put(str, arrayList);
        }
        return arrayList;
    }

    public nf0 h() {
        nf0[] nf0VarArr = this.f17349l;
        if (nf0VarArr[0] == null) {
            synchronized (nf0VarArr) {
                if (this.f17349l[0] == null) {
                    nf0 nf0Var = new nf0();
                    if (a3.q()) {
                        byte[] bArrX0 = r4.f().e().x0("cache_type_user_data");
                        if (!x8.M0(bArrX0)) {
                            try {
                                nf0Var.parseFrom(bArrX0);
                            } catch (IOException e16) {
                                m2.n("MicroMsg.EmojiStorageCache", e16, "parse user data error", new Object[0]);
                            }
                        }
                    }
                    this.f17349l[0] = nf0Var;
                }
            }
        }
        return this.f17349l[0];
    }

    public final void i() {
        boolean[] zArr = this.f17351n;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            if (!this.f17351n[0]) {
                if (!a3.q()) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("key", -29414086);
                    this.f17350m = hs4.c.B(Uri.parse("content://" + vj.d0.f382995a + "/userinfo/"), "ConfigStorage.getString", null, bundle).getString("key", "smiley");
                    this.f17351n[0] = true;
                } else if (!j1.a()) {
                    m2.e("MicroMsg.EmojiStorageCache", "Not login, skip rest logic this time.", null);
                    this.f17350m = "smiley";
                } else {
                    this.f17350m = (String) j1.u().d().l(-29414086, "smiley");
                    this.f17351n[0] = true;
                }
            }
        }
    }

    public boolean j(IEmojiInfo iEmojiInfo) {
        synchronized (this.f17347j) {
            Iterator it = this.f17347j.values().iterator();
            while (it.hasNext()) {
                Iterator it5 = ((ArrayList) it.next()).iterator();
                while (it5.hasNext()) {
                    if (((EmojiInfo) it5.next()).getMd5().equals(iEmojiInfo.getMd5())) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public void k(String str) {
        this.f17347j.remove(str);
    }

    public void l(boolean z16) {
        this.f17339b = true;
        m2.j("MicroMsg.EmojiStorageCache", "setNeedUpdateAllCustomEmoji %s", Boolean.valueOf(z16));
        if (z16) {
            Intent intent = new Intent();
            int i16 = EmojiUpdateReceiver.f61825a;
            intent.setAction("com.tencent.mm.Emoji_Update");
            intent.putExtra("type", "update_all_custom_emoji");
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public void m(boolean z16) {
        m2.j("MicroMsg.EmojiStorageCache", "setNeedUpdateCaptureEmoji: ", null);
        this.f17342e = true;
        if (z16) {
            int i16 = EmojiUpdateReceiver.f61825a;
            Intent intent = new Intent();
            intent.setAction("com.tencent.mm.Emoji_Update");
            intent.putExtra("type", "update_capture_emoji");
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public void n(boolean z16) {
        this.f17338a = true;
        m2.j("MicroMsg.EmojiStorageCache", "setNeedUpdateAllCustomEmoji %s", Boolean.valueOf(z16));
        if (z16) {
            Intent intent = new Intent();
            int i16 = EmojiUpdateReceiver.f61825a;
            intent.setAction("com.tencent.mm.Emoji_Update");
            intent.putExtra("type", "update_download_custom_emoji");
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent);
        }
    }

    public void o(boolean z16) {
        this.f17341d = true;
        m2.j("MicroMsg.EmojiStorageCache", "setNeedUpdateGroupInfo: %s", Boolean.valueOf(z16));
        if (z16) {
            Intent intent = new Intent();
            int i16 = EmojiUpdateReceiver.f61825a;
            intent.setAction("com.tencent.mm.Emoji_Update");
            intent.putExtra("type", "update_group_info");
            intent.setPackage(a3.f181961b);
            a3.f181960a.sendBroadcast(intent);
        }
    }
}
