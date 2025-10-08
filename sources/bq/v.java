package bq;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final v f17352a = new v();

    /* renamed from: b, reason: collision with root package name */
    public static final Boolean[] f17353b = {Boolean.FALSE};

    /* renamed from: c, reason: collision with root package name */
    public static final u f17354c = new u();

    public static /* synthetic */ void b(v vVar, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        vVar.a(z16);
    }

    public final void a(boolean z16) {
        Boolean[] boolArr = f17353b;
        if (!boolArr[0].booleanValue() || z16) {
            synchronized (boolArr) {
                if (!boolArr[0].booleanValue() || z16) {
                    u uVar = f17354c;
                    Object obj = uVar.get();
                    Boolean bool = Boolean.TRUE;
                    if (kotlin.jvm.internal.o.b(obj, bool)) {
                        return;
                    }
                    try {
                        uVar.set(bool);
                        ArrayList arrayListA = t.g().a();
                        kotlin.jvm.internal.o.d(arrayListA);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : arrayListA) {
                            if (true ^ ru1.m.l((EmojiInfo) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        int size = arrayList.size();
                        boolean z17 = size >= z.a();
                        v vVar = f17352a;
                        vVar.c().putInt("normal_custom_size", size);
                        vVar.c().putBoolean("custom_full", z17);
                        int size2 = t.g().b(false).size();
                        boolean z18 = size2 >= x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CaptureEmojiMaxSize"), 300);
                        vVar.c().putInt("capture_custom_size", size2);
                        vVar.c().putBoolean("capture_full", z18);
                        m2.j("MicroMsg.EmojiStorageState", "init: normal size is " + size + ' ' + z17 + "; capture size is " + size2 + ' ' + z18, null);
                    } finally {
                        f17354c.set(Boolean.FALSE);
                    }
                }
            }
        }
    }

    public final r4 c() {
        b(this, false, 1, null);
        r4 r4VarH = r4.H("emoji_stg");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final boolean d() {
        if (!a3.q()) {
            return true;
        }
        boolean zO = j1.u().d().o(y2.USERINFO_EMOJI_STORE_IP_INTRO_SHOWN_BOOLEAN, false);
        m2.j("MicroMsg.EmojiStorageState", "hasShowIpIntro: " + zO, null);
        return zO;
    }

    public final void e() {
        if (a3.q()) {
            m2.j("MicroMsg.EmojiStorageState", "setIpIntroShow: ", null);
            j1.u().d().x(y2.USERINFO_EMOJI_STORE_IP_INTRO_SHOWN_BOOLEAN, Boolean.TRUE);
        }
    }
}
