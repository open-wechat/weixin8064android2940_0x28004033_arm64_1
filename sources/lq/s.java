package lq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;

/* loaded from: classes10.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f299225a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f299226b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f299227c;

    static {
        s sVar = new s();
        f299225a = sVar;
        f299226b = sVar.c();
        f299227c = "_cover";
        m2.j("MicroMsg.EmojiFileUtil", "vfs root " + sVar.c(), null);
    }

    public final String a() {
        return vj0.b.h() + "emoji/";
    }

    public final String b() {
        return a() + "emoji_anim/";
    }

    public final String c() {
        return q7.b("emoji") + '/';
    }

    public final String d(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return f299226b + str + f299227c;
    }
}
