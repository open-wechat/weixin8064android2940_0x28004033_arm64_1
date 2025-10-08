package jq;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.yd;

/* loaded from: classes10.dex */
public final class s0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f282000a;

    public s0(t0 t0Var) {
        this.f282000a = t0Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        long jB;
        xu4.a0 a0Var;
        int i16;
        int i17;
        int i18;
        LinkedList linkedList;
        LinkedList linkedList2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i19 = fVar.f66520a;
        int i26 = fVar.f66521b;
        yd ydVar = (yd) fVar.f66523d;
        StringBuilder sb6 = new StringBuilder("requestNext: ");
        sb6.append(i19);
        sb6.append(", ");
        sb6.append(i26);
        sb6.append(", ");
        sb6.append(this.f282000a.f282004b);
        sb6.append("end:");
        sb6.append(ydVar != null ? Integer.valueOf(ydVar.f415113f) : null);
        sb6.append(", size:");
        sb6.append((ydVar == null || (linkedList2 = ydVar.f415112e) == null) ? null : Integer.valueOf(linkedList2.size()));
        sb6.append(", first:");
        sb6.append((ydVar == null || (linkedList = ydVar.f415112e) == null) ? null : (String) ph5.n0.X(linkedList));
        m2.j("MicroMsg.EmojiSyncMd5List", sb6.toString(), null);
        if (i19 == 0 && i26 == 0) {
            t0 t0Var = this.f282000a;
            t0Var.f282008f = ydVar.f415115h;
            LinkedList linkedList3 = ydVar.f415112e;
            boolean z16 = false;
            int i27 = 1;
            if (linkedList3 != null) {
                t0Var.f282007e.addAll(linkedList3);
                LinkedList linkedList4 = t0Var.f282006d;
                LinkedList Md5List = ydVar.f415112e;
                kotlin.jvm.internal.o.f(Md5List, "Md5List");
                ArrayList arrayList = new ArrayList();
                int i28 = 0;
                for (Object obj2 : Md5List) {
                    int i29 = i28 + 1;
                    if (i28 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str = (String) obj2;
                    LinkedList NeedUpdate = ydVar.f415116i;
                    kotlin.jvm.internal.o.f(NeedUpdate, "NeedUpdate");
                    if (kotlin.jvm.internal.o.b(ph5.n0.Y(NeedUpdate, i28), Boolean.TRUE) || !t0Var.f282009g.contains(str)) {
                        arrayList.add(obj2);
                    }
                    i28 = i29;
                }
                linkedList4.addAll(arrayList);
            }
            if (ydVar.f415113f != 1) {
                t0Var.a();
            } else {
                com.tencent.mm.protobuf.g gVar = t0Var.f282008f;
                if (gVar != null) {
                    byte[] bArrEncode = Base64.encode(gVar.f181696a, 2);
                    kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
                    j1.u().d().x(y2.USERINFO_EMOJI_LAST_DOWNLOAD_REQ_BUFF_STRING, new String(bArrEncode, wk5.c.f393260a));
                }
                j1.u().d().x(du1.g.K(t0Var.f282003a), ydVar.f415117m);
                uu4.l lVarC = r4.f().c();
                int i36 = t0Var.f282003a;
                LinkedList linkedList5 = t0Var.f282007e;
                synchronized (lVarC) {
                    m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] begin preparedDownloadCustomMd5List %s, %s", Integer.valueOf(i36), Integer.valueOf(linkedList5.size()));
                    new LinkedList();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (linkedList5.size() <= 0) {
                        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] preparedDownloadCustomMd5List failed. list is null", null);
                    } else {
                        ht4.i0 i0Var = lVarC.f376137d;
                        if (i0Var instanceof xu4.a0) {
                            a0Var = (xu4.a0) i0Var;
                            jB = a0Var.b(Thread.currentThread().getId());
                        } else {
                            jB = -1;
                            a0Var = null;
                        }
                        Iterator it = linkedList5.iterator();
                        int i37 = 1;
                        while (true) {
                            if (it.hasNext()) {
                                String str2 = (String) it.next();
                                EmojiInfo emojiInfoX1 = lVarC.X1(str2);
                                if (emojiInfoX1 == null || x8.K0(emojiInfoX1.getMd5())) {
                                    emojiInfoX1 = new EmojiInfo();
                                    emojiInfoX1.field_md5 = str2;
                                    emojiInfoX1.field_source = i27;
                                    i16 = i37;
                                    emojiInfoX1.field_lastUseTime = System.currentTimeMillis();
                                } else {
                                    emojiInfoX1.field_source = i27;
                                    i16 = i37;
                                }
                                if (i36 == 1) {
                                    int i38 = emojiInfoX1.field_catalog;
                                    ht4.e0 e0Var = EmojiInfo.f183366z2;
                                    if (i38 != 81) {
                                        emojiInfoX1.field_catalog = 65;
                                    }
                                    emojiInfoX1.field_groupId = "capture";
                                    i17 = i16;
                                    emojiInfoX1.field_idx = i17;
                                } else {
                                    i17 = i16;
                                    ht4.e0 e0Var2 = EmojiInfo.f183366z2;
                                    emojiInfoX1.field_catalog = 81;
                                    emojiInfoX1.field_reserved3 = i17;
                                }
                                if (emojiInfoX1.E0()) {
                                    emojiInfoX1.field_reserved4 |= 1;
                                    emojiInfoX1.field_state = 3;
                                    i18 = i36;
                                    emojiInfoX1.field_size = (int) w6.l(emojiInfoX1.X0());
                                } else {
                                    i18 = i36;
                                    emojiInfoX1.field_state = 4;
                                }
                                Iterator it5 = it;
                                m2.j("MicroMsg.emoji.EmojiInfoStorage", "preparedDownloadCustomMd5List: %s, %s, %s", emojiInfoX1.getMd5(), Integer.valueOf(emojiInfoX1.field_state), Integer.valueOf(emojiInfoX1.field_size));
                                i37 = i17 + 1;
                                if (lVarC.f376137d.d("EmojiInfo", "md5", emojiInfoX1.convertTo()) < 0) {
                                    if (a0Var != null) {
                                        a0Var.h(jB);
                                    }
                                    m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end preparedDownloadCustomMd5List user time:%d faild ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    z16 = false;
                                } else {
                                    i36 = i18;
                                    it = it5;
                                    i27 = 1;
                                }
                            } else {
                                if (a0Var != null) {
                                    a0Var.h(jB);
                                }
                                m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end preparedDownloadCustomMd5List user time:%d succes. size:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(linkedList5.size()));
                                z16 = true;
                            }
                        }
                    }
                }
                r4.f().c().C3(t0Var.f282003a, t0Var.f282007e);
                m2.j("MicroMsg.EmojiSyncMd5List", "preparedDownloadCustomMd5List: " + z16 + ", versionKey = " + ydVar.f415117m, null);
                di5.q qVar = t0Var.f282005c;
                Boolean bool = Boolean.TRUE;
                LinkedList linkedList6 = t0Var.f282006d;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : linkedList6) {
                    if (!ru1.m.m((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                qVar.invoke(bool, arrayList2, t0Var.f282008f);
            }
        } else {
            this.f282000a.f282005c.invoke(Boolean.FALSE, ph5.p0.f327427d, null);
        }
        return oh5.f0.f319900a;
    }
}
