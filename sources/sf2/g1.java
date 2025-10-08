package sf2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.go2;
import wq4.jp1;
import x52.nl;

/* loaded from: classes2.dex */
public final class g1 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f355362d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f355363e;

    /* renamed from: f, reason: collision with root package name */
    public final long f355364f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f355365g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f355366h;

    public g1() {
        nl nlVar = nl.f420402a;
        this.f355366h = ((Number) ((o32.g) ((oh5.n) nl.M2).getValue()).p()).intValue() == 0;
        this.f355362d = null;
        this.f355363e = new ArrayList();
        new ArrayList();
        this.f355364f = g();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(long r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = r7.f355363e
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L8:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r0.next()
            sf2.j5 r3 = (sf2.j5) r3
            boolean r4 = r3 instanceof sf2.h1
            if (r4 == 0) goto L33
            sf2.h1 r3 = (sf2.h1) r3
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.f355383d
            r4 = 1
            if (r3 == 0) goto L2f
            wq4.jp1 r3 = r3.getLiveInfo()
            if (r3 == 0) goto L2f
            long r5 = r3.getLong(r1)
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 != 0) goto L2f
            r3 = r4
            goto L30
        L2f:
            r3 = r1
        L30:
            if (r3 == 0) goto L33
            goto L34
        L33:
            r4 = r1
        L34:
            if (r4 == 0) goto L37
            goto L3b
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            r2 = -1
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.g1.a(long):int");
    }

    public final h1 b(long j16) {
        Object next;
        jp1 liveInfo;
        Iterator it = f().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            FinderObject finderObject = ((h1) next).f355383d;
            boolean z16 = false;
            if (finderObject != null && (liveInfo = finderObject.getLiveInfo()) != null && liveInfo.getLong(0) == j16) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        return (h1) next;
    }

    public final ArrayList c() {
        return this.f355363e;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof g1 ? (g1) obj : null) == null || this.f355364f != ((g1) obj).f355364f) ? -1 : 0;
    }

    public final long e() {
        return this.f355364f;
    }

    public final ArrayList f() {
        try {
            ArrayList arrayList = this.f355363e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof h1) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedLiveList", "get liveList:" + e16.getMessage(), null);
            return new ArrayList();
        }
    }

    public final long g() {
        Iterator it = this.f355363e.iterator();
        long itemId = KeyboardMap.kValueMask;
        while (it.hasNext()) {
            itemId &= ((j5) it.next()).getItemId();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "listId:" + itemId, null);
        return itemId;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355364f;
    }

    @Override // c75.c
    public int h() {
        return 2003;
    }

    public final ArrayList i(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (qd2.a.f335566a.t((FinderObject) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new h1((FinderObject) it.next()));
        }
        return new ArrayList(arrayList2);
    }

    public final void j(int i16) {
        ArrayList arrayList = this.f355363e;
        if (i16 >= 0 && i16 < arrayList.size()) {
            arrayList.remove(i16);
        }
        if (f().isEmpty()) {
            arrayList.clear();
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveList", "removeItem clear list!", null);
        }
    }

    public final void k() {
        if (this.f355366h) {
            ArrayList arrayList = this.f355363e;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                kotlin.jvm.internal.o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    kotlin.jvm.internal.o.f(next, "next(...)");
                    if (((j5) next) instanceof k1) {
                        it.remove();
                    }
                }
                if (f().size() > 0) {
                    arrayList.add(new k1());
                }
            }
        }
    }

    public String toString() {
        ArrayList arrayList = this.f355363e;
        int size = arrayList.size();
        StringBuilder sb6 = new StringBuilder("liveListId,size:" + size + ':');
        for (int i16 = 0; i16 < size; i16++) {
            j5 j5Var = (j5) arrayList.get(i16);
            if (j5Var instanceof h1) {
                StringBuilder sb7 = new StringBuilder("[index:");
                sb7.append(i16);
                sb7.append(",username:");
                h1 h1Var = (h1) j5Var;
                sb7.append(h1Var.f355383d.getNickname());
                sb7.append(",feedId:");
                sb7.append(h1Var.f355383d.getId());
                sb7.append(",liveId:");
                jp1 liveInfo = h1Var.f355383d.getLiveInfo();
                sb7.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
                sb7.append("\uff0cfriendLikeCount:");
                sb7.append(h1Var.f355383d.getFriendLikeCount());
                sb7.append(']');
                sb6.append(sb7.toString());
            } else {
                sb6.append("[index:" + i16 + ",feedId:" + j5Var.getItemId() + ']');
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public g1(go2 finderStreamCard) {
        kotlin.jvm.internal.o.g(finderStreamCard, "finderStreamCard");
        nl nlVar = nl.f420402a;
        this.f355366h = ((Number) ((o32.g) ((oh5.n) nl.M2).getValue()).p()).intValue() == 0;
        ArrayList arrayList = new ArrayList();
        this.f355363e = arrayList;
        new ArrayList();
        LinkedList list = finderStreamCard.getList(4);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        arrayList.addAll(i(list));
        k();
        this.f355362d = finderStreamCard.getByteString(6);
        this.f355364f = g();
        this.f355365g = finderStreamCard.getBoolean(10);
    }
}
