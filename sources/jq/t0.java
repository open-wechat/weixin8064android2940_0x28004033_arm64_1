package jq;

import android.util.Base64;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import rg0.j1;

/* loaded from: classes10.dex */
public final class t0 {

    /* renamed from: a */
    public final int f282003a;

    /* renamed from: b */
    public final String f282004b;

    /* renamed from: c */
    public final di5.q f282005c;

    /* renamed from: d */
    public final LinkedList f282006d;

    /* renamed from: e */
    public final LinkedList f282007e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f282008f;

    /* renamed from: g */
    public final Set f282009g;

    public t0(int i16, String str, di5.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f282003a = i16;
        this.f282004b = str;
        this.f282005c = callback;
        this.f282006d = new LinkedList();
        this.f282007e = new LinkedList();
        this.f282009g = ph5.r0.f327433d;
        Object objM = j1.u().d().m(y2.USERINFO_EMOJI_LAST_DOWNLOAD_REQ_BUFF_STRING, null);
        String str2 = objM instanceof String ? (String) objM : null;
        if (str2 != null) {
            this.f282008f = new com.tencent.mm.protobuf.g(Base64.decode(str2, 2));
        }
        ArrayList arrayListA = bq.t.g().a();
        ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(((EmojiInfo) it.next()).getMd5());
        }
        this.f282009g = ph5.n0.O0(arrayList);
        a();
    }

    public final void a() {
        com.tencent.mm.protobuf.g gVar;
        int i16 = this.f282003a;
        com.tencent.mm.protobuf.g gVar2 = this.f282008f;
        String str = this.f282004b;
        if (str != null) {
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            gVar = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        } else {
            gVar = null;
        }
        new cq.a(2, i16, null, gVar2, gVar, 4, null).j().K(new s0(this));
    }
}
