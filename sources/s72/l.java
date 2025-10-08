package s72;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ih1;
import wq4.jp1;
import wq4.k00;
import wq4.p81;
import wq4.v61;

/* loaded from: classes3.dex */
public final class l extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f353087e;

    /* renamed from: f */
    public boolean f353088f;

    /* renamed from: g */
    public zd2.n0 f353089g;

    /* renamed from: h */
    public zd2.o0 f353090h;

    /* renamed from: i */
    public long f353091i;

    /* renamed from: m */
    public long f353092m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353087e = "Finder.LiveConvertCheerDataController";
        this.f353089g = new zd2.n0(false, null, null, 0, 0, 31, null);
    }

    @Override // u42.c
    public void D3() {
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = false;
        if (b2Var != null && b2Var.f352809i) {
            z16 = true;
        }
        this.f353088f = z16;
    }

    @Override // u42.c
    public void I3() {
        this.f353088f = false;
        this.f353089g = new zd2.n0(false, null, null, 0, 0, 31, null);
        this.f353090h = null;
        this.f353091i = 0L;
        this.f353092m = 0L;
    }

    public final void M3(LinkedList linkedList, String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f353087e, "updateCheerInfos. cheerInfos:" + linkedList + " iconBtnUrl:" + str + " enable:" + i16, null);
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(this.f353089g.f443950d));
        List list = this.f353089g.f443948b;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k00 k00Var = (k00) it.next();
                stringBuffer.append(k00Var.getString(0));
                stringBuffer.append(k00Var.getInteger(1));
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(i16));
        if (linkedList != null) {
            synchronized (linkedList) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    k00 k00Var2 = (k00) it5.next();
                    stringBuffer2.append(k00Var2.getString(0));
                    stringBuffer2.append(k00Var2.getInteger(1));
                }
            }
        }
        if (!x8.C0(stringBuffer, stringBuffer2)) {
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f353087e, "updateCheerInfos. disable custom cheer info", null);
                this.f353089g.f443948b.clear();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(this.f353087e, "updateCheerInfos. new cheerInfo:" + linkedList, null);
                this.f353089g.f443948b.clear();
                if (!(linkedList == null || linkedList.isEmpty())) {
                    this.f353089g.f443948b.addAll(linkedList);
                }
            }
            this.f353089g.f443947a = true;
        } else {
            this.f353089g.f443947a = false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f353087e, "updateCheerInfos. skip by no differences", null);
        }
        zd2.n0 n0Var = this.f353089g;
        n0Var.f443949c = str;
        n0Var.f443950d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ae  */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c2(wq4.g21 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.o.g(r10, r0)
            boolean r0 = r9.f353088f
            if (r0 != 0) goto La
            return
        La:
            r0 = 32
            com.tencent.mm.protobuf.f r0 = r10.getCustom(r0)
            wq4.ih1 r0 = (wq4.ih1) r0
            java.lang.String r1 = r9.f353087e
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L80
            r5 = 6
            boolean r6 = r0.getBoolean(r5)
            if (r6 == 0) goto L7a
            zd2.o0 r6 = new zd2.o0
            r7 = 4
            java.lang.String r7 = r0.getString(r7)
            r8 = 5
            int r8 = r0.getInteger(r8)
            r6.<init>(r7, r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "[canUpdateCheerInfo]  is_modified = "
            r7.<init>(r8)
            boolean r5 = r0.getBoolean(r5)
            r7.append(r5)
            java.lang.String r5 = ",localCheerInfoVersion = "
            r7.append(r5)
            zd2.o0 r5 = r9.f353090h
            r7.append(r5)
            java.lang.String r5 = ", newVersionInfo = "
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            zd2.o0 r5 = r9.f353090h
            if (r5 == 0) goto L65
            boolean r5 = r5.a(r6)
            if (r5 == 0) goto L63
            r9.f353090h = r6
            goto L67
        L63:
            r5 = r4
            goto L68
        L65:
            r9.f353090h = r6
        L67:
            r5 = r3
        L68:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[canUpdateCheerInfo] result = "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            goto L86
        L7a:
            java.lang.String r5 = "[canUpdateCheerInfo] is_modified = false,  not need update"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            goto L85
        L80:
            java.lang.String r5 = "[canUpdateCheerInfo] newCheerInfo = null , not need update"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
        L85:
            r5 = r4
        L86:
            if (r5 == 0) goto La2
            if (r0 == 0) goto L8f
            java.util.LinkedList r5 = r0.getList(r4)
            goto L90
        L8f:
            r5 = r2
        L90:
            if (r0 == 0) goto L97
            java.lang.String r3 = r0.getString(r3)
            goto L98
        L97:
            r3 = r2
        L98:
            if (r0 == 0) goto L9f
            r4 = 2
            int r4 = r0.getInteger(r4)
        L9f:
            r9.M3(r5, r3, r4)
        La2:
            long r3 = r9.f353091i
            r0 = 18
            long r5 = r10.getLong(r0)
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 >= 0) goto Laf
            r3 = r5
        Laf:
            long r5 = r9.f353091i
            long r5 = r3 - r5
            r9.f353092m = r5
            r9.f353091i = r3
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "processLiveMsgResp curLikeCount:"
            r10.<init>(r0)
            long r3 = r9.f353091i
            r10.append(r3)
            java.lang.String r0 = ", diffLikes:"
            r10.append(r0)
            long r3 = r9.f353092m
            r10.append(r3)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.l.c2(wq4.g21):void");
    }

    @Override // u42.h
    public void x3(v61 resp) {
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        LinkedList list4;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (this.f353088f) {
            LinkedList linkedList = new LinkedList();
            ih1 ih1Var = (ih1) resp.getCustom(29);
            int i16 = 0;
            LinkedList list5 = ih1Var != null ? ih1Var.getList(0) : null;
            boolean z16 = list5 == null || list5.isEmpty();
            String str = this.f353087e;
            if (z16) {
                p81 p81Var = (p81) resp.getCustom(19);
                LinkedList list6 = p81Var != null ? p81Var.getList(0) : null;
                if (list6 == null || list6.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "handleCheerIconsInfo skip, no custom cheer info.", null);
                } else {
                    StringBuilder sb6 = new StringBuilder("handleCheerIconsInfo custom ad cheer info:");
                    p81 p81Var2 = (p81) resp.getCustom(19);
                    sb6.append((p81Var2 == null || (list2 = p81Var2.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                    p81 p81Var3 = (p81) resp.getCustom(19);
                    if (p81Var3 != null && (list = p81Var3.getList(0)) != null) {
                        linkedList.addAll(list);
                        this.f353089g.f443951e = 1;
                        i16 = 1;
                    }
                }
            } else {
                StringBuilder sb7 = new StringBuilder("handleCheerIconsInfo custom cheer info:");
                ih1 ih1Var2 = (ih1) resp.getCustom(29);
                sb7.append((ih1Var2 == null || (list4 = ih1Var2.getList(0)) == null) ? null : Integer.valueOf(list4.size()));
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                ih1 ih1Var3 = (ih1) resp.getCustom(29);
                if (ih1Var3 != null && (list3 = ih1Var3.getList(0)) != null) {
                    linkedList.addAll(list3);
                    ih1 ih1Var4 = (ih1) resp.getCustom(29);
                    int integer = ih1Var4 != null ? ih1Var4.getInteger(2) : 0;
                    this.f353089g.f443951e = 0;
                    i16 = integer;
                }
                ih1 ih1Var5 = (ih1) resp.getCustom(29);
                if (ih1Var5 != null) {
                    this.f353090h = new zd2.o0(ih1Var5.getString(4), ih1Var5.getInteger(5));
                }
            }
            ih1 ih1Var6 = (ih1) resp.getCustom(29);
            M3(linkedList, ih1Var6 != null ? ih1Var6.getString(1) : null, i16);
            jp1 jp1Var = (jp1) resp.getCustom(3);
            this.f353091i = jp1Var != null ? jp1Var.getLong(19) : 0L;
            com.tencent.mm.sdk.platformtools.m2.j(str, "processJoinLiveResp curLikeCount:" + this.f353091i, null);
        }
    }
}
